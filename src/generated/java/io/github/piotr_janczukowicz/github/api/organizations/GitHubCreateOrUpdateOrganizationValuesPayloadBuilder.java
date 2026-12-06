package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import java.util.List;

@Generated
public final class GitHubCreateOrUpdateOrganizationValuesPayloadBuilder {

    private List<String> repositoryNames;
    private List<GitHubCustomPropertyValue> properties;

    private GitHubCreateOrUpdateOrganizationValuesPayloadBuilder() {}

    public static GitHubCreateOrUpdateOrganizationValuesPayloadBuilder builder() {
        return new GitHubCreateOrUpdateOrganizationValuesPayloadBuilder();
    }

    public static GitHubCreateOrUpdateOrganizationValuesPayloadBuilder builder(final GitHubCreateOrUpdateOrganizationValuesPayload from) {
        return new GitHubCreateOrUpdateOrganizationValuesPayloadBuilder()
                .repositoryNames(from.repositoryNames())
                .properties(from.properties());
    }

    public GitHubCreateOrUpdateOrganizationValuesPayloadBuilder repositoryNames(final List<String> repositoryNames) {
        this.repositoryNames = repositoryNames;
        return this;
    }

    public GitHubCreateOrUpdateOrganizationValuesPayloadBuilder properties(final List<GitHubCustomPropertyValue> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubCreateOrUpdateOrganizationValuesPayload build() {
        return new GitHubCreateOrUpdateOrganizationValuesPayload(repositoryNames, properties);
    }
}
