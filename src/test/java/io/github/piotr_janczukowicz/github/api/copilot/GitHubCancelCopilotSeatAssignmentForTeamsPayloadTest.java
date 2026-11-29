package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCancelCopilotSeatAssignmentForTeamsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSelectedTeamsIsNull() {
        final GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder builder =
                GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder.builder(
                                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload())
                        .selectedTeams(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedTeams");
    }

    @Test
    void constructor_shouldRefuse_whenSelectedTeamsHasTooFewItems() {
        final GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder builder =
                GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder.builder(
                                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload())
                        .selectedTeams(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopySelectedTeams_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCancelCopilotSeatAssignmentForTeamsPayload value =
                GitHubCancelCopilotSeatAssignmentForTeamsPayloadBuilder.builder(
                                CopilotCatalogFixtures.cancelCopilotSeatAssignmentForTeamsPayload())
                        .selectedTeams(source)
                        .build();

        source.clear();

        assertThat(value.selectedTeams()).isEqualTo(List.of("item-0"));
    }
}
