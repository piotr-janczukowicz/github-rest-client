package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubCreateUserIssueFieldPayloadBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubCreateUserIssueFieldDataType dataType;
    private GitHubCreateUserIssueFieldVisibility visibility;
    private OptionalNull<List<GitHubCreateUserIssueFieldOption>> options;

    private GitHubCreateUserIssueFieldPayloadBuilder() {}

    public static GitHubCreateUserIssueFieldPayloadBuilder builder() {
        return new GitHubCreateUserIssueFieldPayloadBuilder();
    }

    public static GitHubCreateUserIssueFieldPayloadBuilder builder(final GitHubCreateUserIssueFieldPayload from) {
        return new GitHubCreateUserIssueFieldPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .dataType(from.dataType())
                .visibility(from.visibility())
                .options(from.options());
    }

    public GitHubCreateUserIssueFieldPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateUserIssueFieldPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubCreateUserIssueFieldPayloadBuilder dataType(final GitHubCreateUserIssueFieldDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubCreateUserIssueFieldPayloadBuilder visibility(final GitHubCreateUserIssueFieldVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubCreateUserIssueFieldPayloadBuilder options(final OptionalNull<List<GitHubCreateUserIssueFieldOption>> options) {
        this.options = options;
        return this;
    }

    public GitHubCreateUserIssueFieldPayload build() {
        return new GitHubCreateUserIssueFieldPayload(name, description, dataType, visibility, options);
    }
}
