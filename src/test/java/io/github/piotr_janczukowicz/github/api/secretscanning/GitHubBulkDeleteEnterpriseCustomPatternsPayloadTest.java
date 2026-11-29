package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBulkDeleteEnterpriseCustomPatternsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPatternsIsNull() {
        final GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder builder =
                GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload())
                        .patterns(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("patterns");
    }

    @Test
    void constructor_shouldRefuse_whenPatternsHasTooManyItems() {
        final GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder builder =
                GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload())
                        .patterns(Collections.nCopies(
                                501, SecretScanningCatalogFixtures.secretScanningCustomPatternToDelete()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyPatterns_whenSourceChanges() {
        final List<GitHubSecretScanningCustomPatternToDelete> source =
                new ArrayList<>(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternToDelete()));
        final GitHubBulkDeleteEnterpriseCustomPatternsPayload value =
                GitHubBulkDeleteEnterpriseCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDeleteEnterpriseCustomPatternsPayload())
                        .patterns(source)
                        .build();

        source.clear();

        assertThat(value.patterns())
                .isEqualTo(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternToDelete()));
    }
}
