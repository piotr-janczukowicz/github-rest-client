package io.github.piotr_janczukowicz.github.api.organizations;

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
class GitHubCreateIssueFieldPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateIssueFieldPayloadBuilder builder = GitHubCreateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenDataTypeIsNull() {
        final GitHubCreateIssueFieldPayloadBuilder builder = GitHubCreateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldPayload())
                .dataType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("dataType");
    }

    @Test
    void constructor_shouldCopyOptions_whenSourceChanges() {
        final List<GitHubCreateIssueFieldOption> source =
                new ArrayList<>(List.of(OrganizationsCatalogFixtures.createIssueFieldOption()));
        final GitHubCreateIssueFieldPayload value = GitHubCreateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldPayload())
                .options(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.options())
                .isEqualTo(OptionalNull.of(List.of(OrganizationsCatalogFixtures.createIssueFieldOption())));
    }

    @Test
    void constructor_shouldKeepOptionsCleared_whenOptionsIsOfNull() {
        final GitHubCreateIssueFieldPayload value = GitHubCreateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldPayload())
                .options(OptionalNull.ofNull())
                .build();

        assertThat(value.options()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveOptionsNull_whenOptionsIsNull() {
        final GitHubCreateIssueFieldPayload value = GitHubCreateIssueFieldPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldPayload())
                .options(null)
                .build();

        assertThat(value.options()).isNull();
    }

    private static GitHubCreateIssueFieldPayloadBuilder valid() {
        return GitHubCreateIssueFieldPayloadBuilder.builder(OrganizationsCatalogFixtures.createIssueFieldPayload());
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "options is missing and data type is single select",
                        valid().dataType(GitHubIssueFieldDataType.SINGLE_SELECT).options(null),
                        "options is required when dataType is single_select or multi_select"),
                Arguments.of(
                        "options is explicitly null and data type is single select",
                        valid().dataType(GitHubIssueFieldDataType.SINGLE_SELECT).options(OptionalNull.ofNull()),
                        "options is required when dataType is single_select or multi_select"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitHubCreateIssueFieldPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "options is given and data type is single select",
                        valid().dataType(GitHubIssueFieldDataType.SINGLE_SELECT)
                                .options(OptionalNull.of(
                                        List.of(OrganizationsCatalogFixtures.createIssueFieldOption())))),
                Arguments.of(
                        "options is given and data type is multi select",
                        valid().dataType(GitHubIssueFieldDataType.MULTI_SELECT)
                                .options(OptionalNull.of(
                                        List.of(OrganizationsCatalogFixtures.createIssueFieldOption())))),
                Arguments.of(
                        "options is missing and data type is another value",
                        valid().dataType(GitHubIssueFieldDataType.TEXT).options(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateIssueFieldPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
