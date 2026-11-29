package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrgWebhookConfigTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubCreateOrgWebhookConfigBuilder builder = GitHubCreateOrgWebhookConfigBuilder.builder(
                        OrganizationsCatalogFixtures.createOrgWebhookConfig())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitHubCreateOrgWebhookConfig value = GitHubCreateOrgWebhookConfigBuilder.builder(
                        OrganizationsCatalogFixtures.createOrgWebhookConfig())
                .secret("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("secret=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.secret()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitHubCreateOrgWebhookConfig value = GitHubCreateOrgWebhookConfigBuilder.builder(
                        OrganizationsCatalogFixtures.createOrgWebhookConfig())
                .password("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("password=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.password()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
