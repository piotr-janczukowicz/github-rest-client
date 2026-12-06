package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubIssueFieldValueBuilder {

    private long issueFieldId;
    private String issueFieldName;
    private String nodeId;
    private GitHubIssueFieldDataType dataType;
    private GitHubIssueFieldValueValue value;
    private GitHubIssueFieldValueSelectOption singleSelectOption;
    private List<GitHubIssueFieldValueSelectOption> multiSelectOptions;

    private GitHubIssueFieldValueBuilder() {}

    public static GitHubIssueFieldValueBuilder builder() {
        return new GitHubIssueFieldValueBuilder();
    }

    public static GitHubIssueFieldValueBuilder builder(final GitHubIssueFieldValue from) {
        return new GitHubIssueFieldValueBuilder()
                .issueFieldId(from.issueFieldId())
                .issueFieldName(from.issueFieldName())
                .nodeId(from.nodeId())
                .dataType(from.dataType())
                .value(from.value())
                .singleSelectOption(from.singleSelectOption())
                .multiSelectOptions(from.multiSelectOptions());
    }

    public GitHubIssueFieldValueBuilder issueFieldId(final long issueFieldId) {
        this.issueFieldId = issueFieldId;
        return this;
    }

    public GitHubIssueFieldValueBuilder issueFieldName(final String issueFieldName) {
        this.issueFieldName = issueFieldName;
        return this;
    }

    public GitHubIssueFieldValueBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubIssueFieldValueBuilder dataType(final GitHubIssueFieldDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubIssueFieldValueBuilder value(final GitHubIssueFieldValueValue value) {
        this.value = value;
        return this;
    }

    public GitHubIssueFieldValueBuilder singleSelectOption(final GitHubIssueFieldValueSelectOption singleSelectOption) {
        this.singleSelectOption = singleSelectOption;
        return this;
    }

    public GitHubIssueFieldValueBuilder multiSelectOptions(final List<GitHubIssueFieldValueSelectOption> multiSelectOptions) {
        this.multiSelectOptions = multiSelectOptions;
        return this;
    }

    public GitHubIssueFieldValue build() {
        return new GitHubIssueFieldValue(issueFieldId, issueFieldName, nodeId, dataType, value, singleSelectOption, multiSelectOptions);
    }
}
