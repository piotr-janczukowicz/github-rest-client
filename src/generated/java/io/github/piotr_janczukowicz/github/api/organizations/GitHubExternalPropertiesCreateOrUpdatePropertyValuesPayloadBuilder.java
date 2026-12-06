package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder {

    private List<GitHubRepositoryExternalPropertyPayload> repositoryValues;

    private GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder() {}

    public static GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder builder() {
        return new GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder();
    }

    public static GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder builder(final GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload from) {
        return new GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder()
                .repositoryValues(from.repositoryValues());
    }

    public GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayloadBuilder repositoryValues(final List<GitHubRepositoryExternalPropertyPayload> repositoryValues) {
        this.repositoryValues = repositoryValues;
        return this;
    }

    public GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload build() {
        return new GitHubExternalPropertiesCreateOrUpdatePropertyValuesPayload(repositoryValues);
    }
}
