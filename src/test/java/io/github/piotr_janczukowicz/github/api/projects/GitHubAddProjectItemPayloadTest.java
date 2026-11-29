package io.github.piotr_janczukowicz.github.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubAddProjectItemPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubAddProjectItemPayloadBuilder builder = GitHubAddProjectItemPayloadBuilder.builder(
                        ProjectsCatalogFixtures.addProjectItemPayload())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    private static GitHubAddProjectItemPayloadBuilder valid() {
        return GitHubAddProjectItemPayloadBuilder.builder(ProjectsCatalogFixtures.addProjectItemPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().id(null).owner(null).repo(null).number(null),
                        "exactly one of id or (owner and repo and number) is required"),
                Arguments.of(
                        "repo is missing from owner and repo and number",
                        valid().id(null).owner("item").repo(null).number(null),
                        "exactly one of id or (owner and repo and number) is required"),
                Arguments.of(
                        "repo is missing from owner and repo and number and id is given",
                        valid().id(3_000_000_000L).owner("item").repo(null).number(null),
                        "owner, repo and number must all be given or all be null"),
                Arguments.of(
                        "number is missing from owner and repo and number",
                        valid().id(null).owner("item").repo("item").number(null),
                        "exactly one of id or (owner and repo and number) is required"),
                Arguments.of(
                        "number is missing from owner and repo and number and id is given",
                        valid().id(3_000_000_000L).owner("item").repo("item").number(null),
                        "owner, repo and number must all be given or all be null"),
                Arguments.of(
                        "id and owner and repo and number are given",
                        valid().id(3_000_000_000L).owner("item").repo("item").number(1),
                        "exactly one of id or (owner and repo and number) is required"),
                Arguments.of(
                        "owner is missing from owner repo number",
                        valid().id(3_000_000_000L).owner(null).repo("item").number(1),
                        "owner, repo and number must all be given or all be null"),
                Arguments.of(
                        "repo is missing from owner repo number",
                        valid().id(3_000_000_000L).owner("item").repo(null).number(1),
                        "owner, repo and number must all be given or all be null"),
                Arguments.of(
                        "number is missing from owner repo number",
                        valid().id(3_000_000_000L).owner("item").repo("item").number(null),
                        "owner, repo and number must all be given or all be null"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitHubAddProjectItemPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only id is given",
                        valid().id(3_000_000_000L).owner(null).repo(null).number(null)),
                Arguments.of(
                        "only owner and repo and number are given",
                        valid().id(null).owner("item").repo("item").number(1)),
                Arguments.of(
                        "none of owner repo number is given",
                        valid().id(3_000_000_000L).owner(null).repo(null).number(null)),
                Arguments.of(
                        "owner repo number are given",
                        valid().id(null).owner("item").repo("item").number(1)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubAddProjectItemPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
