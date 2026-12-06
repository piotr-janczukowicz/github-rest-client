package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder {

    private List<GitHubOrganizationCustomProperty> properties;

    private GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder() {}

    public static GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder builder() {
        return new GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder();
    }

    public static GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder builder(final GitHubCreateOrUpdateEnterpriseDefinitionsPayload from) {
        return new GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder()
                .properties(from.properties());
    }

    public GitHubCreateOrUpdateEnterpriseDefinitionsPayloadBuilder properties(final List<GitHubOrganizationCustomProperty> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubCreateOrUpdateEnterpriseDefinitionsPayload build() {
        return new GitHubCreateOrUpdateEnterpriseDefinitionsPayload(properties);
    }
}
