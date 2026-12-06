package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubRemoveAssigneesPayloadBuilder {

    private List<String> assignees;

    private GitHubRemoveAssigneesPayloadBuilder() {}

    public static GitHubRemoveAssigneesPayloadBuilder builder() {
        return new GitHubRemoveAssigneesPayloadBuilder();
    }

    public static GitHubRemoveAssigneesPayloadBuilder builder(final GitHubRemoveAssigneesPayload from) {
        return new GitHubRemoveAssigneesPayloadBuilder()
                .assignees(from.assignees());
    }

    public GitHubRemoveAssigneesPayloadBuilder assignees(final List<String> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitHubRemoveAssigneesPayload build() {
        return new GitHubRemoveAssigneesPayload(assignees);
    }
}
