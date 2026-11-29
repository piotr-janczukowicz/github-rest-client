package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.List;

/** The answers of {@code POST /manage/v1/upgrade/download}: one record per success status. */
public sealed interface GitHubManageDownloadUpgradeResult
        permits GitHubManageDownloadUpgradeResult.Ok, GitHubManageDownloadUpgradeResult.Accepted {

    /**
     * The HTTP 200 answer.
     *
     * @param body the body of the answer
     */
    record Ok(List<GitHubManageDownloadUpgradeNodeResult> body) implements GitHubManageDownloadUpgradeResult {
        public Ok {
            requireNonNull(body, "body");
        }
    }

    /**
     * The HTTP 202 answer.
     *
     * @param body the body of the answer
     */
    record Accepted(GitHubManageDownloadUpgradeOrchestration body) implements GitHubManageDownloadUpgradeResult {
        public Accepted {
            requireNonNull(body, "body");
        }
    }
}
