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
class GitHubReviewCustomGatesForRunPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEnvironmentNameIsNull() {
        final GitHubReviewCustomGatesForRunPayloadBuilder builder = GitHubReviewCustomGatesForRunPayloadBuilder.builder(
                        ActionsCatalogFixtures.reviewCustomGatesForRunPayload())
                .environmentName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("environmentName");
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubReviewCustomGatesForRunPayloadBuilder builder = GitHubReviewCustomGatesForRunPayloadBuilder.builder(
                        ActionsCatalogFixtures.reviewCustomGatesForRunPayload())
                .comment(null)
                .state(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of comment or state is required");
    }

    private static GitHubReviewCustomGatesForRunPayloadBuilder valid() {
        return GitHubReviewCustomGatesForRunPayloadBuilder.builder(
                ActionsCatalogFixtures.reviewCustomGatesForRunPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only comment is given", valid().comment("item").state(null)),
                Arguments.of(
                        "only state is given", valid().comment(null).state(GitHubReviewCustomGatesState.APPROVED)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubReviewCustomGatesForRunPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
