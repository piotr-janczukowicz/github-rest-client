package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPublicMonitoringAlertTest {

    @Test
    void constructor_shouldRefuse_whenNumberIsBelowTheMinimum() {
        final GitHubPublicMonitoringAlertBuilder builder = GitHubPublicMonitoringAlertBuilder.builder(
                        SecretScanningCatalogFixtures.publicMonitoringAlert())
                .number(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNumberIsTheMinimum() {
        final GitHubPublicMonitoringAlertBuilder builder = GitHubPublicMonitoringAlertBuilder.builder(
                        SecretScanningCatalogFixtures.publicMonitoringAlert())
                .number(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubPublicMonitoringAlertBuilder builder = GitHubPublicMonitoringAlertBuilder.builder(
                        SecretScanningCatalogFixtures.publicMonitoringAlert())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void toString_shouldMaskTheValue_whenSecretIsACredential() {
        final GitHubPublicMonitoringAlert value = GitHubPublicMonitoringAlertBuilder.builder(
                        SecretScanningCatalogFixtures.publicMonitoringAlert())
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
