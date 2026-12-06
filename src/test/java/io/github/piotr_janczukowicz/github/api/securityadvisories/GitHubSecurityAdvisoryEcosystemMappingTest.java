package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class GitHubSecurityAdvisoryEcosystemMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldReturnVsCode_whenTheEcosystemIsVsCode() {
        final GitHubSecurityAdvisoryEcosystem decoded =
                decodeText("\"vs code\"", GitHubSecurityAdvisoryEcosystem.class);

        assertThat(decoded).isEqualTo(GitHubSecurityAdvisoryEcosystem.VS_CODE);
        assertThat(decoded.value()).isEqualTo("vs code");
    }

    @Test
    void decode_shouldReturnEmpty_whenTheEcosystemIsAnEmptyString() {
        final GitHubSecurityAdvisoryEcosystem decoded = decodeText("\"\"", GitHubSecurityAdvisoryEcosystem.class);

        assertThat(decoded).isEqualTo(GitHubSecurityAdvisoryEcosystem.EMPTY);
        assertThat(decoded.value()).isEmpty();
    }
}
