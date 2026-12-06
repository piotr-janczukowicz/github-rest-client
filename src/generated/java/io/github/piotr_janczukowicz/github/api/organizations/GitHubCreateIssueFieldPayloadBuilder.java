package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCreateIssueFieldPayloadBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubIssueFieldDataType dataType;
    private GitHubIssueFieldVisibility visibility;
    private OptionalNull<List<GitHubCreateIssueFieldOption>> options;

    private GitHubCreateIssueFieldPayloadBuilder() {}

    public static GitHubCreateIssueFieldPayloadBuilder builder() {
        return new GitHubCreateIssueFieldPayloadBuilder();
    }

    public static GitHubCreateIssueFieldPayloadBuilder builder(final GitHubCreateIssueFieldPayload from) {
        return new GitHubCreateIssueFieldPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .dataType(from.dataType())
                .visibility(from.visibility())
                .options(from.options());
    }

    public GitHubCreateIssueFieldPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateIssueFieldPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCreateIssueFieldPayloadBuilder dataType(final GitHubIssueFieldDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubCreateIssueFieldPayloadBuilder visibility(final GitHubIssueFieldVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCreateIssueFieldPayloadBuilder options(final OptionalNull<List<GitHubCreateIssueFieldOption>> options) {
        this.options = options;
        return this;
    }

    public GitHubCreateIssueFieldPayload build() {
        return new GitHubCreateIssueFieldPayload(name, description, dataType, visibility, options);
    }
}
