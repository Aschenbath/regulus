package group.esploro.regulus.adk.plugins;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.EnumSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

class PrivacyDocumentationTest {

    @Test
    void builtInPatternTableMatchesEnum() throws IOException {
        Path documentation = repositoryRoot().resolve("documentation/docs/plugins/privacy.md");
        Set<String> documented = Pattern.compile("^\\|\\s*`([^`]+)`\\s*\\|", Pattern.MULTILINE)
                .matcher(Files.readString(documentation))
                .results()
                .map(match -> match.group(1))
                .collect(Collectors.toCollection(TreeSet::new));
        Set<String> builtIn = EnumSet.allOf(RegulusPrivacyPlugin.BuiltInPattern.class).stream()
                .map(Enum::name)
                .collect(Collectors.toCollection(TreeSet::new));

        assertThat(documented)
                .as("Built-in pattern names in %s must match BuiltInPattern", documentation)
                .containsExactlyInAnyOrderElementsOf(builtIn);
    }

    private static Path repositoryRoot() {
        Path start = Path.of(System.getProperty("user.dir")).toAbsolutePath();
        for (Path directory = start; directory != null; directory = directory.getParent()) {
            if (Files.isRegularFile(directory.resolve("settings.gradle.kts"))) {
                return directory;
            }
        }
        throw new AssertionError("Cannot find the repository root from " + start);
    }
}
