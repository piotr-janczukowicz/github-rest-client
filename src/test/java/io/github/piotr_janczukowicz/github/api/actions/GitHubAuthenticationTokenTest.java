package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAuthenticationTokenTest {

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitHubAuthenticationTokenBuilder builder = GitHubAuthenticationTokenBuilder.builder(
                        ActionsCatalogFixtures.authenticationToken())
                .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldRefuseNull_whenExpiresAtIsNull() {
        final GitHubAuthenticationTokenBuilder builder = GitHubAuthenticationTokenBuilder.builder(
                        ActionsCatalogFixtures.authenticationToken())
                .expiresAt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("expiresAt");
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitHubAuthenticationToken value = GitHubAuthenticationTokenBuilder.builder(
                        ActionsCatalogFixtures.authenticationToken())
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
