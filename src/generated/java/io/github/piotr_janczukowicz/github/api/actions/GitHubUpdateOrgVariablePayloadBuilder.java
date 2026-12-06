package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateOrgVariablePayloadBuilder {

    private String name;
    private String value;
    private GitHubOrgVariableVisibility visibility;
    private List<Long> selectedRepositoryIds;

    private GitHubUpdateOrgVariablePayloadBuilder() {}

    public static GitHubUpdateOrgVariablePayloadBuilder builder() {
        return new GitHubUpdateOrgVariablePayloadBuilder();
    }

    public static GitHubUpdateOrgVariablePayloadBuilder builder(final GitHubUpdateOrgVariablePayload from) {
        return new GitHubUpdateOrgVariablePayloadBuilder()
                .name(from.name())
                .value(from.value())
                .visibility(from.visibility())
                .selectedRepositoryIds(from.selectedRepositoryIds());
    }

    public GitHubUpdateOrgVariablePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateOrgVariablePayloadBuilder value(final String value) {
        this.value = value;
        return this;
    }

    public GitHubUpdateOrgVariablePayloadBuilder visibility(final GitHubOrgVariableVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitHubUpdateOrgVariablePayloadBuilder selectedRepositoryIds(final List<Long> selectedRepositoryIds) {
        this.selectedRepositoryIds = selectedRepositoryIds;
        return this;
    }

    public GitHubUpdateOrgVariablePayload build() {
        return new GitHubUpdateOrgVariablePayload(name, value, visibility, selectedRepositoryIds);
    }
}
