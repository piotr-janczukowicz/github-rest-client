package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreatePagesSitePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubCreatePagesSitePayloadBuilder builder = GitHubCreatePagesSitePayloadBuilder.builder(
                        PagesCatalogFixtures.createPagesSitePayload())
                .source(null)
                .buildType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of source or buildType is required");
    }

    private static GitHubCreatePagesSitePayloadBuilder valid() {
        return GitHubCreatePagesSitePayloadBuilder.builder(PagesCatalogFixtures.createPagesSitePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only source is given",
                        valid().source(PagesCatalogFixtures.createPagesSiteSource())
                                .buildType(null)),
                Arguments.of("only build type is given", valid().source(null).buildType(GitHubPagesBuildType.LEGACY)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreatePagesSitePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
