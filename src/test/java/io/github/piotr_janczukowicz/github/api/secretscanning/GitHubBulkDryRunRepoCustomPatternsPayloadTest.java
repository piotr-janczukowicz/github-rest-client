package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBulkDryRunRepoCustomPatternsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPatternsIsNull() {
        final GitHubBulkDryRunRepoCustomPatternsPayloadBuilder builder =
                GitHubBulkDryRunRepoCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload())
                        .patterns(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("patterns");
    }

    @Test
    void constructor_shouldRefuse_whenPatternsHasTooFewItems() {
        final GitHubBulkDryRunRepoCustomPatternsPayloadBuilder builder =
                GitHubBulkDryRunRepoCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload())
                        .patterns(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPatternsHasTooManyItems() {
        final GitHubBulkDryRunRepoCustomPatternsPayloadBuilder builder =
                GitHubBulkDryRunRepoCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload())
                        .patterns(Collections.nCopies(
                                101, SecretScanningCatalogFixtures.secretScanningCustomPatternToDryRun()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyPatterns_whenSourceChanges() {
        final List<GitHubSecretScanningCustomPatternToDryRun> source =
                new ArrayList<>(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternToDryRun()));
        final GitHubBulkDryRunRepoCustomPatternsPayload value =
                GitHubBulkDryRunRepoCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunRepoCustomPatternsPayload())
                        .patterns(source)
                        .build();

        source.clear();

        assertThat(value.patterns())
                .isEqualTo(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternToDryRun()));
    }
}
