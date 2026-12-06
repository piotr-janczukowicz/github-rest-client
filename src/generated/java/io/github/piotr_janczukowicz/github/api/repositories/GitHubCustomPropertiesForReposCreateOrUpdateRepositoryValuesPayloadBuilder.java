package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import java.util.List;

@Generated
public final class GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadBuilder {

    private List<GitHubCustomPropertyValue> properties;

    private GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadBuilder() {}

    public static GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadBuilder builder() {
        return new GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadBuilder();
    }

    public static GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadBuilder builder(final GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayload from) {
        return new GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadBuilder()
                .properties(from.properties());
    }

    public GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayloadBuilder properties(final List<GitHubCustomPropertyValue> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayload build() {
        return new GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayload(properties);
    }
}
