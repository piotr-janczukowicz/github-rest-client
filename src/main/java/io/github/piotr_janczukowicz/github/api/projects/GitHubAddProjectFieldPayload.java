package io.github.piotr_janczukowicz.github.api.projects;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

@JsonSubTypes({
    @JsonSubTypes.Type(GitHubAddProjectFieldIssueField.class),
    @JsonSubTypes.Type(GitHubAddProjectFieldBasic.class),
    @JsonSubTypes.Type(GitHubAddProjectFieldSingleSelect.class),
    @JsonSubTypes.Type(GitHubAddProjectFieldIteration.class)
})
@JsonTypeInfo(use = JsonTypeInfo.Id.DEDUCTION, defaultImpl = GitHubAddProjectFieldBasic.class)
public sealed interface GitHubAddProjectFieldPayload
        permits GitHubAddProjectFieldIssueField,
                GitHubAddProjectFieldBasic,
                GitHubAddProjectFieldSingleSelect,
                GitHubAddProjectFieldIteration {}
