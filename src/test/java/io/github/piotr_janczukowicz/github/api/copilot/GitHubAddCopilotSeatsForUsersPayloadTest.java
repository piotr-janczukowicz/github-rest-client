package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddCopilotSeatsForUsersPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSelectedUsernamesIsNull() {
        final GitHubAddCopilotSeatsForUsersPayloadBuilder builder = GitHubAddCopilotSeatsForUsersPayloadBuilder.builder(
                        CopilotCatalogFixtures.addCopilotSeatsForUsersPayload())
                .selectedUsernames(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedUsernames");
    }

    @Test
    void constructor_shouldRefuse_whenSelectedUsernamesHasTooFewItems() {
        final GitHubAddCopilotSeatsForUsersPayloadBuilder builder = GitHubAddCopilotSeatsForUsersPayloadBuilder.builder(
                        CopilotCatalogFixtures.addCopilotSeatsForUsersPayload())
                .selectedUsernames(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopySelectedUsernames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAddCopilotSeatsForUsersPayload value = GitHubAddCopilotSeatsForUsersPayloadBuilder.builder(
                        CopilotCatalogFixtures.addCopilotSeatsForUsersPayload())
                .selectedUsernames(source)
                .build();

        source.clear();

        assertThat(value.selectedUsernames()).isEqualTo(List.of("item-0"));
    }
}
