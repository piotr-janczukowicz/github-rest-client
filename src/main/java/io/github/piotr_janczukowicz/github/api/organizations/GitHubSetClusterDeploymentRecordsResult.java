package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

/**
 * The answers of {@code POST /orgs/{org}/artifacts/metadata/deployment-record/cluster/{cluster}}: one record per
 * success status.
 */
public sealed interface GitHubSetClusterDeploymentRecordsResult
        permits GitHubSetClusterDeploymentRecordsResult.Ok, GitHubSetClusterDeploymentRecordsResult.MultiStatus {

    /**
     * The HTTP 200 answer.
     *
     * @param body the body of the answer
     */
    record Ok(GitHubArtifactCreatedDeploymentRecords body) implements GitHubSetClusterDeploymentRecordsResult {
        public Ok {
            requireNonNull(body, "body");
        }
    }

    /**
     * The HTTP 207 answer.
     *
     * @param body the body of the answer
     */
    record MultiStatus(GitHubArtifactDeploymentRecordsPage body) implements GitHubSetClusterDeploymentRecordsResult {
        public MultiStatus {
            requireNonNull(body, "body");
        }
    }
}
