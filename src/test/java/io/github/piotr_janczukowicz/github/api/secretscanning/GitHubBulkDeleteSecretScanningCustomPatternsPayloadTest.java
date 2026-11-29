package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBulkDeleteSecretScanningCustomPatternsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPatternsIsNull() {
        final GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder builder =
                GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload())
                        .patterns(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("patterns");
    }

    @Test
    void constructor_shouldRefuse_whenPatternsHasTooManyItems() {
        final GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder builder =
                GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload())
                        .patterns(Collections.nCopies(
                                501, SecretScanningCatalogFixtures.secretScanningCustomPatternToDelete()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyPatterns_whenSourceChanges() {
        final List<GitHubSecretScanningCustomPatternToDelete> source =
                new ArrayList<>(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternToDelete()));
        final GitHubBulkDeleteSecretScanningCustomPatternsPayload value =
                GitHubBulkDeleteSecretScanningCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkDeleteSecretScanningCustomPatternsPayload())
                        .patterns(source)
                        .build();

        source.clear();

        assertThat(value.patterns())
                .isEqualTo(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternToDelete()));
    }
}
