package io.github.piotr_janczukowicz.github.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubStartImportPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenVcsUrlIsNull() {
        final GitHubStartImportPayloadBuilder builder = GitHubStartImportPayloadBuilder.builder(
                        MigrationsCatalogFixtures.startImportPayload())
                .vcsUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("vcsUrl");
    }

    @Test
    void toString_shouldMaskTheValue_whenVcsPasswordIsACredential() {
        final GitHubStartImportPayload value = GitHubStartImportPayloadBuilder.builder(
                        MigrationsCatalogFixtures.startImportPayload())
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
