package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBulkDryRunEnterpriseCustomPatternsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPatternsIsNull() {
        final GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder builder =
                GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload())
                        .patterns(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("patterns");
    }

    @Test
    void constructor_shouldRefuse_whenPatternsHasTooFewItems() {
        final GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder builder =
                GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload())
                        .patterns(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenPatternsHasTooManyItems() {
        final GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder builder =
                GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload())
                        .patterns(Collections.nCopies(
                                101, SecretScanningCatalogFixtures.secretScanningCustomPatternToDryRun()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyPatterns_whenSourceChanges() {
        final List<GitHubSecretScanningCustomPatternToDryRun> source =
                new ArrayList<>(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternToDryRun()));
        final GitHubBulkDryRunEnterpriseCustomPatternsPayload value =
                GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload())
                        .patterns(source)
                        .build();

        source.clear();

        assertThat(value.patterns())
                .isEqualTo(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternToDryRun()));
    }

    @Test
    void constructor_shouldRefuseNull_whenSelectedRepositoryIdsIsNull() {
        final GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder builder =
                GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload())
                        .selectedRepositoryIds(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedRepositoryIds");
    }

    @Test
    void constructor_shouldRefuse_whenSelectedRepositoryIdsHasTooFewItems() {
        final GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder builder =
                GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload())
                        .selectedRepositoryIds(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenSelectedRepositoryIdsHasTooManyItems() {
        final GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder builder =
                GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload())
                        .selectedRepositoryIds(List.of(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L, 10L, 11L));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubBulkDryRunEnterpriseCustomPatternsPayload value =
                GitHubBulkDryRunEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDryRunEnterpriseCustomPatternsPayload())
                        .selectedRepositoryIds(source)
                        .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of(1L));
    }
}
