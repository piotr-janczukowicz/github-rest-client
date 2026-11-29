package io.github.piotr_janczukowicz.github.rest.json;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.copilotspaces.CopilotSpacesStubFixtures;
import io.github.piotr_janczukowicz.github.api.copilotspaces.GitHubCopilotSpaceCollaborator;
import io.github.piotr_janczukowicz.github.api.copilotspaces.GitHubCopilotSpaceCollaboratorUnknown;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;

class GitHubCopilotSpaceCollaboratorDeserializerMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldReturnUserCollaborator_whenActorTypeUser() {
        final GitHubCopilotSpaceCollaborator decoded =
                decode("copilot-space-user-collaborator.json", GitHubCopilotSpaceCollaborator.class);

        assertThat(decoded).isEqualTo(CopilotSpacesStubFixtures.userCollaborator());
    }

    @Test
    void decode_shouldReturnTeamCollaborator_whenActorTypeTeam() {
        final GitHubCopilotSpaceCollaborator decoded =
                decode("copilot-space-team-collaborator.json", GitHubCopilotSpaceCollaborator.class);

        assertThat(decoded).isEqualTo(CopilotSpacesStubFixtures.teamCollaborator());
    }

    @Test
    void decode_shouldReturnUnknown_whenActorTypeUnknown() {
        final GitHubCopilotSpaceCollaborator decoded =
                decode("copilot-space-collaborator-unknown-actor-type.json", GitHubCopilotSpaceCollaborator.class);

        assertThat(decoded)
                .isInstanceOfSatisfying(
                        GitHubCopilotSpaceCollaboratorUnknown.class,
                        unknown -> assertThat(unknown.properties()).containsEntry("actor_type", "Robot"));
    }
}
