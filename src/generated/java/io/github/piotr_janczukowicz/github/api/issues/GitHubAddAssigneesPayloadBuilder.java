package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubAddAssigneesPayloadBuilder {

    private List<GitHubAddAssigneesAssignee> assignees;

    private GitHubAddAssigneesPayloadBuilder() {}

    public static GitHubAddAssigneesPayloadBuilder builder() {
        return new GitHubAddAssigneesPayloadBuilder();
    }

    public static GitHubAddAssigneesPayloadBuilder builder(final GitHubAddAssigneesPayload from) {
        return new GitHubAddAssigneesPayloadBuilder()
                .assignees(from.assignees());
    }

    public GitHubAddAssigneesPayloadBuilder assignees(final List<GitHubAddAssigneesAssignee> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubAddAssigneesPayload build() {
        return new GitHubAddAssigneesPayload(assignees);
    }
}
