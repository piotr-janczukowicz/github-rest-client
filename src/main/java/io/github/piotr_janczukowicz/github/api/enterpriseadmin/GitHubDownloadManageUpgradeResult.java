package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import java.util.List;

/** The answers of {@code POST /manage/v1/upgrade/download}: one record per success status. */
public sealed interface GitHubDownloadManageUpgradeResult
        permits GitHubDownloadManageUpgradeResult.Ok, GitHubDownloadManageUpgradeResult.Accepted {

    /**
     * The HTTP 200 answer.
     *
     * @param body the body of the answer
     */
    record Ok(List<GitHubManageDownloadUpgradeNodeResult> body) implements GitHubDownloadManageUpgradeResult {
        public Ok {
            requireNonNull(body, "body");
        }
    }

    /**
     * The HTTP 202 answer.
     *
     * @param body the body of the answer
     */
    record Accepted(GitHubManageDownloadUpgradeOrchestration body) implements GitHubDownloadManageUpgradeResult {
        public Accepted {
            requireNonNull(body, "body");
        }
    }
}
