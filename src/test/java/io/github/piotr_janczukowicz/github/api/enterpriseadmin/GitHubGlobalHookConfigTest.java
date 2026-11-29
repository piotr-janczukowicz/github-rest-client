package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGlobalHookConfigTest {

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitHubGlobalHookConfig value = GitHubGlobalHookConfigBuilder.builder(
                        EnterpriseAdminCatalogFixtures.globalHookConfig())
                .secret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secret()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
