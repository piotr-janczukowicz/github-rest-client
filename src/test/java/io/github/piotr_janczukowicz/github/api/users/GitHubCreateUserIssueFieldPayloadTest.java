package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateUserIssueFieldPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateUserIssueFieldPayloadBuilder builder = GitHubCreateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenDataTypeIsNull() {
        final GitHubCreateUserIssueFieldPayloadBuilder builder = GitHubCreateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldPayload())
                .dataType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("dataType");
    }

    @Test
    void constructor_shouldCopyOptions_whenSourceChanges() {
        final List<GitHubCreateUserIssueFieldOption> source =
                new ArrayList<>(List.of(UsersCatalogFixtures.createUserIssueFieldOption()));
        final GitHubCreateUserIssueFieldPayload value = GitHubCreateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldPayload())
                .options(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.options())
                .isEqualTo(OptionalNull.of(List.of(UsersCatalogFixtures.createUserIssueFieldOption())));
    }

    @Test
    void constructor_shouldKeepOptionsCleared_whenOptionsIsOfNull() {
        final GitHubCreateUserIssueFieldPayload value = GitHubCreateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldPayload())
                .options(OptionalNull.ofNull())
                .build();

        assertThat(value.options()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveOptionsNull_whenOptionsIsNull() {
        final GitHubCreateUserIssueFieldPayload value = GitHubCreateUserIssueFieldPayloadBuilder.builder(
                        UsersCatalogFixtures.createUserIssueFieldPayload())
                .options(null)
                .build();

        assertThat(value.options()).isNull();
    }

    private static GitHubCreateUserIssueFieldPayloadBuilder valid() {
        return GitHubCreateUserIssueFieldPayloadBuilder.builder(UsersCatalogFixtures.createUserIssueFieldPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "options is missing and data type is single select",
                        valid().dataType(GitHubCreateUserIssueFieldDataType.SINGLE_SELECT)
                                .options(null),
                        "options is required when dataType is single_select or multi_select"),
                Arguments.of(
                        "options is explicitly null and data type is single select",
                        valid().dataType(GitHubCreateUserIssueFieldDataType.SINGLE_SELECT)
                                .options(OptionalNull.ofNull()),
                        "options is required when dataType is single_select or multi_select"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitHubCreateUserIssueFieldPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "options is given and data type is single select",
                        valid().dataType(GitHubCreateUserIssueFieldDataType.SINGLE_SELECT)
                                .options(OptionalNull.of(List.of(UsersCatalogFixtures.createUserIssueFieldOption())))),
                Arguments.of(
                        "options is given and data type is multi select",
                        valid().dataType(GitHubCreateUserIssueFieldDataType.MULTI_SELECT)
                                .options(OptionalNull.of(List.of(UsersCatalogFixtures.createUserIssueFieldOption())))),
                Arguments.of(
                        "options is missing and data type is another value",
                        valid().dataType(GitHubCreateUserIssueFieldDataType.TEXT)
                                .options(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateUserIssueFieldPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
