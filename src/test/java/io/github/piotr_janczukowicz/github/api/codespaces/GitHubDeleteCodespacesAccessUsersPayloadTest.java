package io.github.piotr_janczukowicz.github.api.codespaces;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteCodespacesAccessUsersPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSelectedUsernamesIsNull() {
        final GitHubDeleteCodespacesAccessUsersPayloadBuilder builder =
                GitHubDeleteCodespacesAccessUsersPayloadBuilder.builder(
                                CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload())
                        .selectedUsernames(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedUsernames");
    }

    @Test
    void constructor_shouldRefuse_whenSelectedUsernamesHasTooManyItems() {
        final GitHubDeleteCodespacesAccessUsersPayloadBuilder builder =
                GitHubDeleteCodespacesAccessUsersPayloadBuilder.builder(
                                CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload())
                        .selectedUsernames(IntStream.rangeClosed(0, 100)
                                .mapToObj(i -> "item-" + i)
                                .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopySelectedUsernames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubDeleteCodespacesAccessUsersPayload value = GitHubDeleteCodespacesAccessUsersPayloadBuilder.builder(
                        CodespacesCatalogFixtures.deleteCodespacesAccessUsersPayload())
                .selectedUsernames(source)
                .build();

        source.clear();

        assertThat(value.selectedUsernames()).isEqualTo(List.of("item-0"));
    }
}
