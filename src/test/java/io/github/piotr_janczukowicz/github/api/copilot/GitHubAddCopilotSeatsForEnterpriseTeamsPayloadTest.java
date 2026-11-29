package io.github.piotr_janczukowicz.github.api.copilot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAddCopilotSeatsForEnterpriseTeamsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenSelectedEnterpriseTeamsIsNull() {
        final GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder builder =
                GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder.builder(
                                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload())
                        .selectedEnterpriseTeams(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("selectedEnterpriseTeams");
    }

    @Test
    void constructor_shouldRefuse_whenSelectedEnterpriseTeamsHasTooFewItems() {
        final GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder builder =
                GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder.builder(
                                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload())
                        .selectedEnterpriseTeams(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopySelectedEnterpriseTeams_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubAddCopilotSeatsForEnterpriseTeamsPayload value =
                GitHubAddCopilotSeatsForEnterpriseTeamsPayloadBuilder.builder(
                                CopilotCatalogFixtures.addCopilotSeatsForEnterpriseTeamsPayload())
                        .selectedEnterpriseTeams(source)
                        .build();

        source.clear();

        assertThat(value.selectedEnterpriseTeams()).isEqualTo(List.of("item-0"));
    }
}
