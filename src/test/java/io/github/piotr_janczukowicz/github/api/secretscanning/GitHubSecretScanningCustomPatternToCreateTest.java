package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningCustomPatternToCreateTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubSecretScanningCustomPatternToCreateBuilder builder =
                GitHubSecretScanningCustomPatternToCreateBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningCustomPatternToCreate())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenPatternIsNull() {
        final GitHubSecretScanningCustomPatternToCreateBuilder builder =
                GitHubSecretScanningCustomPatternToCreateBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningCustomPatternToCreate())
                        .pattern(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("pattern");
    }

    @Test
    void constructor_shouldCopyMustMatch_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubSecretScanningCustomPatternToCreate value =
                GitHubSecretScanningCustomPatternToCreateBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningCustomPatternToCreate())
                        .mustMatch(source)
                        .build();

        source.clear();

        assertThat(value.mustMatch()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyMustNotMatch_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubSecretScanningCustomPatternToCreate value =
                GitHubSecretScanningCustomPatternToCreateBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningCustomPatternToCreate())
                        .mustNotMatch(source)
                        .build();

        source.clear();

        assertThat(value.mustNotMatch()).isEqualTo(List.of("item-0"));
    }
}
