package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import java.util.List;

@Generated
public final class GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder {

    private List<String> repositoryNames;
    private List<GitHubCustomPropertyValue> properties;

    private GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder() {}

    public static GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder builder() {
        return new GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder();
    }

    public static GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder builder(final GitHubExternalPropertiesCreateOrUpdateValuesPayload from) {
        return new GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder()
                .repositoryNames(from.repositoryNames())
                .properties(from.properties());
    }

    public GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder repositoryNames(final List<String> repositoryNames) {
        this.repositoryNames = repositoryNames;
        return this;
    }

    public GitHubExternalPropertiesCreateOrUpdateValuesPayloadBuilder properties(final List<GitHubCustomPropertyValue> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubExternalPropertiesCreateOrUpdateValuesPayload build() {
        return new GitHubExternalPropertiesCreateOrUpdateValuesPayload(repositoryNames, properties);
    }
}
