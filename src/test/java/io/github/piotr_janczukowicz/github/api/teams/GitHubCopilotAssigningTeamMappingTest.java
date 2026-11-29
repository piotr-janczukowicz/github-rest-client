package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.common.GitHubCopilotAssigningTeam;
import io.github.piotr_janczukowicz.github.api.common.GitHubCopilotAssigningTeamUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseTeam;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;

class GitHubCopilotAssigningTeamMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldReturnTeam_whenJsonIsFullTeam() {
        final GitHubCopilotAssigningTeam decoded =
                decode("copilot-assigning-team-team.json", GitHubCopilotAssigningTeam.class);

        assertThat(decoded).isEqualTo(decode("copilot-assigning-team-team.json", GitHubTeam.class));
    }

    @Test
    void decode_shouldReturnEnterpriseTeam_whenJsonIsFullEnterpriseTeam() {
        final GitHubCopilotAssigningTeam decoded =
                decode("copilot-assigning-team-enterprise-team.json", GitHubCopilotAssigningTeam.class);

        assertThat(decoded)
                .isEqualTo(decode("copilot-assigning-team-enterprise-team.json", GitHubEnterpriseTeam.class));
    }

    @Test
    void decode_shouldReturnTeam_whenOnlyTeamRequiredPropertiesPresent() {
        final GitHubCopilotAssigningTeam decoded =
                decode("copilot-assigning-team-team-required-only.json", GitHubCopilotAssigningTeam.class);

        assertThat(decoded).isInstanceOf(GitHubTeam.class);
    }

    @Test
    void decode_shouldReturnEnterpriseTeam_whenOnlyEnterpriseTeamRequiredPropertiesPresent() {
        final GitHubCopilotAssigningTeam decoded =
                decode("copilot-assigning-team-enterprise-team-required-only.json", GitHubCopilotAssigningTeam.class);

        assertThat(decoded).isInstanceOf(GitHubEnterpriseTeam.class);
    }

    @Test
    void decode_shouldReturnTheUnknownShape_whenShapeMatchesNeitherTeam() {
        final GitHubCopilotAssigningTeam decoded =
                decode("copilot-assigning-team-unknown-shape.json", GitHubCopilotAssigningTeam.class);

        assertThat(decoded).isInstanceOf(GitHubCopilotAssigningTeamUnknown.class);
    }
}
