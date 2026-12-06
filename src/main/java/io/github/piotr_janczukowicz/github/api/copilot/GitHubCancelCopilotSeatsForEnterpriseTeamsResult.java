package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

/**
 * The answers of {@code DELETE /enterprises/{enterprise}/copilot/billing/selected_enterprise_teams}: one record per
 * success status.
 */
public sealed interface GitHubCancelCopilotSeatsForEnterpriseTeamsResult
        permits GitHubCancelCopilotSeatsForEnterpriseTeamsResult.Ok,
                GitHubCancelCopilotSeatsForEnterpriseTeamsResult.Accepted {

    /**
     * The HTTP 200 answer.
     *
     * @param body the body of the answer
     */
    record Ok(GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponse body)
            implements GitHubCancelCopilotSeatsForEnterpriseTeamsResult {
        public Ok {
            requireNonNull(body, "body");
        }
    }

    /**
     * The HTTP 202 answer.
     *
     * @param body the body of the answer
     */
    record Accepted(GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse body)
            implements GitHubCancelCopilotSeatsForEnterpriseTeamsResult {
        public Accepted {
            requireNonNull(body, "body");
        }
    }
}
