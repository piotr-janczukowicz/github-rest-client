package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdatePagesSitePayloadTest {

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubUpdatePagesSitePayloadBuilder builder = GitHubUpdatePagesSitePayloadBuilder.builder(
                        PagesCatalogFixtures.updatePagesSitePayload())
                .buildType(null)
                .source(null)
                .cname(null)
                .sitePublic(null)
                .httpsEnforced(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of buildType, source, cname, sitePublic or httpsEnforced is required");
    }

    private static GitHubUpdatePagesSitePayloadBuilder valid() {
        return GitHubUpdatePagesSitePayloadBuilder.builder(PagesCatalogFixtures.updatePagesSitePayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only build type is given",
                        valid().buildType(GitHubPagesBuildType.LEGACY)
                                .source(null)
                                .cname(null)
                                .sitePublic(null)
                                .httpsEnforced(null)),
                Arguments.of(
                        "only source is given",
                        valid().buildType(null)
                                .source(GitHubUpdatePagesSiteSource.of(GitHubPagesSourcePreset.GH_PAGES))
                                .cname(null)
                                .sitePublic(null)
                                .httpsEnforced(null)),
                Arguments.of(
                        "only cname is given",
                        valid().buildType(null)
                                .source(null)
                                .cname(OptionalNull.of("item"))
                                .sitePublic(null)
                                .httpsEnforced(null)),
                Arguments.of(
                        "only site public is given",
                        valid().buildType(null)
                                .source(null)
                                .cname(null)
                                .sitePublic(true)
                                .httpsEnforced(null)),
                Arguments.of(
                        "only https enforced is given",
                        valid().buildType(null)
                                .source(null)
                                .cname(null)
                                .sitePublic(null)
                                .httpsEnforced(true)),
                Arguments.of(
                        "cname is explicitly null",
                        valid().buildType(null)
                                .source(null)
                                .cname(OptionalNull.ofNull())
                                .sitePublic(null)
                                .httpsEnforced(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubUpdatePagesSitePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
