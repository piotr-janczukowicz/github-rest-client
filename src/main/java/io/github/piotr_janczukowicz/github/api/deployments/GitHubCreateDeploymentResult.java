package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.common.GitHubDeployment;

/** The answers of {@code POST /repos/{owner}/{repo}/deployments}: one record per success status. */
public sealed interface GitHubCreateDeploymentResult
        permits GitHubCreateDeploymentResult.Created, GitHubCreateDeploymentResult.Accepted {

    /**
     * The HTTP 201 answer.
     *
     * @param body the body of the answer
     */
    record Created(GitHubDeployment body) implements GitHubCreateDeploymentResult {
        public Created {
            requireNonNull(body, "body");
        }
    }

    /**
     * The HTTP 202 answer.
     *
     * @param body the body of the answer
     */
    record Accepted(GitHubDeploymentMergedBranch body) implements GitHubCreateDeploymentResult {
        public Accepted {
            requireNonNull(body, "body");
        }
    }
}
