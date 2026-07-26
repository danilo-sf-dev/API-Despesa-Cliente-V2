package br.com.danilosilva.despesa.migration;

import org.junit.jupiter.api.Test;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilderFactory;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class PomXmlUpgradeTest {

    private Document loadPom() throws Exception {
        File pom = new File("pom.xml");
        assertTrue(pom.exists(), "pom.xml not found at project root");
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        return factory.newDocumentBuilder().parse(pom);
    }

    @Test
    void javaVersionAndParentAreUpgradedToTarget() throws Exception {
        Document doc = loadPom();

        Element parent = (Element) doc.getElementsByTagName("parent").item(0);
        String parentVersion = parent.getElementsByTagName("version").item(0).getTextContent().trim();
        assertTrue(parentVersion.startsWith("3."),
                "Expected spring-boot-starter-parent version to start with '3.' but was: " + parentVersion);

        Element properties = (Element) doc.getElementsByTagName("properties").item(0);
        NodeList javaVersionNodes = properties.getElementsByTagName("java.version");
        assertTrue(javaVersionNodes.getLength() > 0, "properties/java.version not declared in pom.xml");
        String javaVersion = javaVersionNodes.item(0).getTextContent().trim();
        assertEquals("21", javaVersion, "Expected java.version=21 in pom.xml");
    }

    @Test
    void h2DependencyIsRemoved() throws Exception {
        Document doc = loadPom();
        NodeList dependencies = doc.getElementsByTagName("dependency");
        List<String> foundH2Artifacts = new ArrayList<>();
        for (int i = 0; i < dependencies.getLength(); i++) {
            Element dep = (Element) dependencies.item(i);
            NodeList groupIdNodes = dep.getElementsByTagName("groupId");
            if (groupIdNodes.getLength() == 0) continue;
            String groupId = groupIdNodes.item(0).getTextContent().trim();
            if ("com.h2database".equals(groupId)) {
                foundH2Artifacts.add(dep.getElementsByTagName("artifactId").item(0).getTextContent().trim());
            }
        }
        assertTrue(foundH2Artifacts.isEmpty(),
                "Expected com.h2database dependency to be removed, but found: " + foundH2Artifacts);
    }

    @Test
    void springdocDependencyUsesBoot3CompatibleArtifact() throws Exception {
        Document doc = loadPom();
        NodeList dependencies = doc.getElementsByTagName("dependency");
        boolean foundLegacyArtifact = false;
        boolean foundBoot3Artifact = false;
        for (int i = 0; i < dependencies.getLength(); i++) {
            Element dep = (Element) dependencies.item(i);
            NodeList groupIdNodes = dep.getElementsByTagName("groupId");
            if (groupIdNodes.getLength() == 0) continue;
            String groupId = groupIdNodes.item(0).getTextContent().trim();
            if (!"org.springdoc".equals(groupId)) continue;
            String artifactId = dep.getElementsByTagName("artifactId").item(0).getTextContent().trim();
            if ("springdoc-openapi-ui".equals(artifactId)) {
                foundLegacyArtifact = true;
            }
            if (artifactId.startsWith("springdoc-openapi-starter")) {
                foundBoot3Artifact = true;
            }
        }
        assertFalse(foundLegacyArtifact,
                "Legacy springdoc-openapi-ui artifact must be replaced for Spring Boot 3 compatibility");
        assertTrue(foundBoot3Artifact,
                "Expected a springdoc-openapi-starter* artifact (Boot 3 compatible) to be declared");
    }
}
