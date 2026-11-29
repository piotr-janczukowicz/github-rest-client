package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubManageSettingsGithubOauthTest {

    @Test
    void toString_shouldMaskTheValue_whenClientSecretIsACredential() {
        final GitHubManageSettingsGithubOauth value = GitHubManageSettingsGithubOauthBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageSettingsGithubOauth())
                .clientSecret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("clientSecret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.clientSecret()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
