package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubSetCodespacesAccessPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenVisibilityIsNull() {
        final GitHubSetCodespacesAccessPayloadBuilder builder = GitHubSetCodespacesAccessPayloadBuilder.builder(
                        CodespacesCatalogFixtures.setCodespacesAccessPayload())
                .visibility(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("visibility");
    }

    @Test
    void constructor_shouldRefuse_whenSelectedUsernamesHasTooManyItems() {
        final GitHubSetCodespacesAccessPayloadBuilder builder = GitHubSetCodespacesAccessPayloadBuilder.builder(
                        CodespacesCatalogFixtures.setCodespacesAccessPayload())
                .selectedUsernames(
                        IntStream.rangeClosed(0, 100).mapToObj(i -> "item-" + i).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveSelectedUsernamesNull_whenSelectedUsernamesIsNull() {
        final GitHubSetCodespacesAccessPayload value = GitHubSetCodespacesAccessPayloadBuilder.builder(
                        CodespacesCatalogFixtures.setCodespacesAccessPayload())
                .selectedUsernames(null)
                .build();

        assertThat(value.selectedUsernames()).isNull();
    }

    @Test
    void constructor_shouldCopySelectedUsernames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubSetCodespacesAccessPayload value = GitHubSetCodespacesAccessPayloadBuilder.builder(
                        CodespacesCatalogFixtures.setCodespacesAccessPayload())
                .selectedUsernames(source)
                .build();

        source.clear();

        assertThat(value.selectedUsernames()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenSelectedUsernamesIsMissingAndVisibilityIsSelectedMembers() {
        final GitHubSetCodespacesAccessPayloadBuilder builder = GitHubSetCodespacesAccessPayloadBuilder.builder(
                        CodespacesCatalogFixtures.setCodespacesAccessPayload())
                .visibility(GitHubCodespacesAccessVisibility.SELECTED_MEMBERS)
                .selectedUsernames(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("selectedUsernames is required when visibility is selected_members");
    }

    private static GitHubSetCodespacesAccessPayloadBuilder valid() {
        return GitHubSetCodespacesAccessPayloadBuilder.builder(CodespacesCatalogFixtures.setCodespacesAccessPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "selected usernames is given and visibility is selected members",
                        valid().visibility(GitHubCodespacesAccessVisibility.SELECTED_MEMBERS)
                                .selectedUsernames(List.of("item-0"))),
                Arguments.of(
                        "selected usernames is missing and visibility is another value",
                        valid().visibility(GitHubCodespacesAccessVisibility.DISABLED)
                                .selectedUsernames(null)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubSetCodespacesAccessPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
