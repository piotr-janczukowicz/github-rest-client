package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateHostedRunnerForEnterprisePayloadTest {

    private static GitHubCreateHostedRunnerForEnterprisePayloadBuilder valid() {
        return GitHubCreateHostedRunnerForEnterprisePayloadBuilder.builder(
                ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("image", valid().image(null)),
                Arguments.of("size", valid().size(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateHostedRunnerForEnterprisePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubCreateHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubCreateHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload())
                        .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubCreateHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubCreateHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload())
                        .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubCreateHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubCreateHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload())
                        .name("x".repeat(65));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubCreateHostedRunnerForEnterprisePayloadBuilder builder =
                GitHubCreateHostedRunnerForEnterprisePayloadBuilder.builder(
                                ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload())
                        .name("x".repeat(64));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
