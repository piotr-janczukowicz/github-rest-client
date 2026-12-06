package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateIssueFieldPayloadBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubIssueFieldVisibility visibility;
    private List<GitHubUpdateIssueFieldOption> options;

    private GitHubUpdateIssueFieldPayloadBuilder() {}

    public static GitHubUpdateIssueFieldPayloadBuilder builder() {
        return new GitHubUpdateIssueFieldPayloadBuilder();
    }

    public static GitHubUpdateIssueFieldPayloadBuilder builder(final GitHubUpdateIssueFieldPayload from) {
        return new GitHubUpdateIssueFieldPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .visibility(from.visibility())
                .options(from.options());
    }

    public GitHubUpdateIssueFieldPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateIssueFieldPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateIssueFieldPayloadBuilder visibility(final GitHubIssueFieldVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUpdateIssueFieldPayloadBuilder options(final List<GitHubUpdateIssueFieldOption> options) {
        this.options = options;
        return this;
    }

    public GitHubUpdateIssueFieldPayload build() {
        return new GitHubUpdateIssueFieldPayload(name, description, visibility, options);
    }
}
