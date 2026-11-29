package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateWebhookConfigForRepoPayloadTest {

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitHubUpdateWebhookConfigForRepoPayload value = GitHubUpdateWebhookConfigForRepoPayloadBuilder.builder(
                        CommonCatalogFixtures.updateWebhookConfigForRepoPayload())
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
