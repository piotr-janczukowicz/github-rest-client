package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class GitHubSpdxSbomPackageMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldLeaveVersionInfoNull_whenThePackageHasNone() {
        final String json = "{\"SPDXID\":\"SPDXRef-Package\",\"name\":\"npm:left-pad\","
                + "\"downloadLocation\":\"NOASSERTION\",\"filesAnalyzed\":false}";

        final GitHubSpdxSbomPackage decoded = decodeText(json, GitHubSpdxSbomPackage.class);

        assertThat(decoded.versionInfo()).isNull();
        assertThat(decoded.name()).isEqualTo("npm:left-pad");
    }
}
