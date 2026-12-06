package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubRepositoryTag(
        String name, GitHubRepositoryTagCommit commit, String zipballUrl, String tarballUrl, String nodeId) {
    public GitHubRepositoryTag {
        requireNonNull(name, "name");
        requireNonNull(commit, "commit");
        requireNonNull(zipballUrl, "zipballUrl");
        requireNonNull(tarballUrl, "tarballUrl");
        requireNonNull(nodeId, "nodeId");
    }
}
