package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCancelCopilotSeatAssignmentForUsersPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSelectedUsernamesIsNull() {
        final GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder builder =
                GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder.builder(
                                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload())
                        .selectedUsernames(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedUsernames");
    }

    @Test
    void constructor_shouldRefuse_whenSelectedUsernamesHasTooFewItems() {
        final GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder builder =
                GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder.builder(
                                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload())
                        .selectedUsernames(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopySelectedUsernames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCancelCopilotSeatAssignmentForUsersPayload value =
                GitHubCancelCopilotSeatAssignmentForUsersPayloadBuilder.builder(
                                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForUsersPayload())
                        .selectedUsernames(source)
                        .build();

        source.clear();

        assertThat(value.selectedUsernames()).isEqualTo(List.of("item-0"));
    }
}
