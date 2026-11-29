package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBulkCreateSecretScanningCustomPatternsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenPatternsIsNull() {
        final GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder builder =
                GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload())
                        .patterns(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("patterns");
    }

    @Test
    void constructor_shouldRefuse_whenPatternsHasTooManyItems() {
        final GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder builder =
                GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload())
                        .patterns(Collections.nCopies(
                                101, SecretScanningCatalogFixtures.secretScanningCustomPatternToCreate()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyPatterns_whenSourceChanges() {
        final List<GitHubSecretScanningCustomPatternToCreate> source =
                new ArrayList<>(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternToCreate()));
        final GitHubBulkCreateSecretScanningCustomPatternsPayload value =
                GitHubBulkCreateSecretScanningCustomPatternsPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.bulkCreateSecretScanningCustomPatternsPayload())
                        .patterns(source)
                        .build();

        source.clear();

        assertThat(value.patterns())
                .isEqualTo(List.of(SecretScanningCatalogFixtures.secretScanningCustomPatternToCreate()));
    }
}
