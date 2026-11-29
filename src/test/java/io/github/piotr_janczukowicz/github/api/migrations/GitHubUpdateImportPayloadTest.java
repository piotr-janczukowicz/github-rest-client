package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateImportPayloadTest {

    @Test
    void toString_shouldMaskTheValue_whenVcsPasswordIsACredential() {
        final GitHubUpdateImportPayload value = GitHubUpdateImportPayloadBuilder.builder(
                        MigrationsCatalogFixtures.updateImportPayload())
                .vcsPassword("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("vcsPassword=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.vcsPassword()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
