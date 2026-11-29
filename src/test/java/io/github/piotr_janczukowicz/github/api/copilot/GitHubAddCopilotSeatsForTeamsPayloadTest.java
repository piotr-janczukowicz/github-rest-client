package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddCopilotSeatsForTeamsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSelectedTeamsIsNull() {
        final GitHubAddCopilotSeatsForTeamsPayloadBuilder builder = GitHubAddCopilotSeatsForTeamsPayloadBuilder.builder(
                        CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload())
                .selectedTeams(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedTeams");
    }

    @Test
    void constructor_shouldRefuse_whenSelectedTeamsHasTooFewItems() {
        final GitHubAddCopilotSeatsForTeamsPayloadBuilder builder = GitHubAddCopilotSeatsForTeamsPayloadBuilder.builder(
                        CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload())
                .selectedTeams(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopySelectedTeams_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAddCopilotSeatsForTeamsPayload value = GitHubAddCopilotSeatsForTeamsPayloadBuilder.builder(
                        CopilotCatalogFixtures.addCopilotSeatsForTeamsPayload())
                .selectedTeams(source)
                .build();

        source.clear();

        assertThat(value.selectedTeams()).isEqualTo(List.of("item-0"));
    }
}
