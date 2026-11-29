package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrgWebhookConfigTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubUpdateOrgWebhookConfigBuilder builder = GitHubUpdateOrgWebhookConfigBuilder.builder(
                        OrganizationsCatalogFixtures.updateOrgWebhookConfig())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitHubUpdateOrgWebhookConfig value = GitHubUpdateOrgWebhookConfigBuilder.builder(
                        OrganizationsCatalogFixtures.updateOrgWebhookConfig())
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
