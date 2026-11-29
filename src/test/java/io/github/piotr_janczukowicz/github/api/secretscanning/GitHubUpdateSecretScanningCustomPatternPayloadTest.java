package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateSecretScanningCustomPatternPayloadTest {

    @Test
    void constructor_shouldCopyMustMatch_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateSecretScanningCustomPatternPayload value =
                GitHubUpdateSecretScanningCustomPatternPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload())
                        .pattern(null)
                        .startDelimiter(null)
                        .endDelimiter(null)
                        .mustNotMatch(null)
                        .mustMatch(source)
                        .build();

        source.clear();

        assertThat(value.mustMatch()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyMustNotMatch_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateSecretScanningCustomPatternPayload value =
                GitHubUpdateSecretScanningCustomPatternPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload())
                        .pattern(null)
                        .startDelimiter(null)
                        .endDelimiter(null)
                        .mustMatch(null)
                        .mustNotMatch(source)
                        .build();

        source.clear();

        assertThat(value.mustNotMatch()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuseNull_whenCustomPatternVersionIsNull() {
        final GitHubUpdateSecretScanningCustomPatternPayloadBuilder builder =
                GitHubUpdateSecretScanningCustomPatternPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload())
                        .customPatternVersion(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("customPatternVersion");
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubUpdateSecretScanningCustomPatternPayloadBuilder builder =
                GitHubUpdateSecretScanningCustomPatternPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload())
                        .pattern(null)
                        .startDelimiter(null)
                        .endDelimiter(null)
                        .mustMatch(null)
                        .mustNotMatch(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(
                        "at least one of pattern, startDelimiter, endDelimiter, mustMatch or mustNotMatch is required");
    }

    private static GitHubUpdateSecretScanningCustomPatternPayloadBuilder valid() {
        return GitHubUpdateSecretScanningCustomPatternPayloadBuilder.builder(
                SecretScanningCatalogFixtures.updateSecretScanningCustomPatternPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only pattern is given",
                        valid().pattern("item")
                                .startDelimiter(null)
                                .endDelimiter(null)
                                .mustMatch(null)
                                .mustNotMatch(null)),
                Arguments.of(
                        "only start delimiter is given",
                        valid().pattern(null)
                                .startDelimiter("item")
                                .endDelimiter(null)
                                .mustMatch(null)
                                .mustNotMatch(null)),
                Arguments.of(
                        "only end delimiter is given",
                        valid().pattern(null)
                                .startDelimiter(null)
                                .endDelimiter("item")
                                .mustMatch(null)
                                .mustNotMatch(null)),
                Arguments.of(
                        "only must match is given",
                        valid().pattern(null)
                                .startDelimiter(null)
                                .endDelimiter(null)
                                .mustMatch(List.of("item-0"))
                                .mustNotMatch(null)),
                Arguments.of(
                        "only must not match is given",
                        valid().pattern(null)
                                .startDelimiter(null)
                                .endDelimiter(null)
                                .mustMatch(null)
                                .mustNotMatch(List.of("item-0"))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdateSecretScanningCustomPatternPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
