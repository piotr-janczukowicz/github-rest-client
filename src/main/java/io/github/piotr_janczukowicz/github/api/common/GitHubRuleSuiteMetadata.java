package io.github.piotr_janczukowicz.github.api.common;

import com.fasterxml.jackson.annotation.JsonSubTypes;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubRuleSuitePullRequest.class, name = "pull_request"),
    @JsonSubTypes.Type(value = GitHubRuleSuiteRequiredStatusChecks.class, name = "required_status_checks")
})
public sealed interface GitHubRuleSuiteMetadata
        permits GitHubRuleSuitePullRequest, GitHubRuleSuiteRequiredStatusChecks, GitHubRuleSuiteMetadataUnknown {}
