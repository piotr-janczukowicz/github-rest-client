package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;

@Generated
public final class GitHubUpdateUserIssueFieldPayloadBuilder {

    private String name;
    private OptionalNull<String> description;
    private GitHubUpdateUserIssueFieldVisibility visibility;
    private List<GitHubUpdateUserIssueFieldOption> options;

    private GitHubUpdateUserIssueFieldPayloadBuilder() {}

    public static GitHubUpdateUserIssueFieldPayloadBuilder builder() {
        return new GitHubUpdateUserIssueFieldPayloadBuilder();
    }

    public static GitHubUpdateUserIssueFieldPayloadBuilder builder(final GitHubUpdateUserIssueFieldPayload from) {
        return new GitHubUpdateUserIssueFieldPayloadBuilder()
                .name(from.name())
                .description(from.description())
                .visibility(from.visibility())
                .options(from.options());
    }

    public GitHubUpdateUserIssueFieldPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateUserIssueFieldPayloadBuilder description(final OptionalNull<String> description) {
        this.description = description;
        return this;
    }

    public GitHubUpdateUserIssueFieldPayloadBuilder visibility(final GitHubUpdateUserIssueFieldVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUpdateUserIssueFieldPayloadBuilder options(final List<GitHubUpdateUserIssueFieldOption> options) {
        this.options = options;
        return this;
    }

    public GitHubUpdateUserIssueFieldPayload build() {
        return new GitHubUpdateUserIssueFieldPayload(name, description, visibility, options);
    }
}
