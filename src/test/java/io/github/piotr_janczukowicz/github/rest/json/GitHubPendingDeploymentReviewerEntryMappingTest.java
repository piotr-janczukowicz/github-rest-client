package io.github.piotr_janczukowicz.github.rest.json;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.api.actions.GitHubPendingDeploymentReviewerEntry;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;

class GitHubPendingDeploymentReviewerEntryMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldReturnUserReviewer_whenUserShape() {
        final GitHubPendingDeploymentReviewerEntry entry =
                decode("pending-deployment-reviewer-entry.json", GitHubPendingDeploymentReviewerEntry.class);

        assertThat(entry.reviewer()).isInstanceOf(GitHubSimpleUser.class);
    }

    @Test
    void decode_shouldReturnTeamReviewer_whenTeamShape() {
        final GitHubPendingDeploymentReviewerEntry entry =
                decode("pending-deployment-reviewer-entry-team.json", GitHubPendingDeploymentReviewerEntry.class);

        assertThat(entry.reviewer()).isInstanceOf(GitHubTeam.class);
    }
}
