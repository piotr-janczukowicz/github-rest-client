package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatePagesDeploymentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPagesBuildVersionIsNull() {
        final GitHubCreatePagesDeploymentPayloadBuilder builder = GitHubCreatePagesDeploymentPayloadBuilder.builder(
                        PagesCatalogFixtures.createPagesDeploymentPayload())
                .pagesBuildVersion(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pagesBuildVersion");
    }

    @Test
    void constructor_shouldRefuseNull_whenOidcTokenIsNull() {
        final GitHubCreatePagesDeploymentPayloadBuilder builder = GitHubCreatePagesDeploymentPayloadBuilder.builder(
                        PagesCatalogFixtures.createPagesDeploymentPayload())
                .oidcToken(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("oidcToken");
    }

    @Test
    void toString_shouldMaskTheValue_whenOidcTokenIsACredential() {
        final GitHubCreatePagesDeploymentPayload value = GitHubCreatePagesDeploymentPayloadBuilder.builder(
                        PagesCatalogFixtures.createPagesDeploymentPayload())
                .oidcToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("oidcToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.oidcToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
