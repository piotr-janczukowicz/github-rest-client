package io.github.piotr_janczukowicz.github.api.apps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubInstallationTokenTest {

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitHubInstallationTokenBuilder builder = GitHubInstallationTokenBuilder.builder(
                        AppsCatalogFixtures.installationToken())
                .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldRefuseNull_whenExpiresAtIsNull() {
        final GitHubInstallationTokenBuilder builder = GitHubInstallationTokenBuilder.builder(
                        AppsCatalogFixtures.installationToken())
                .expiresAt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("expiresAt");
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitHubInstallationToken value = GitHubInstallationTokenBuilder.builder(
                        AppsCatalogFixtures.installationToken())
                .token("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
