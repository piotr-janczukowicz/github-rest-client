package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyBatchItemPayload;
import java.util.List;

@Generated
public final class GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder {

    private List<GitHubCustomPropertyBatchItemPayload> properties;

    private GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder() {}

    public static GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder builder() {
        return new GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder();
    }

    public static GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder builder(final GitHubCreateOrUpdateOrganizationDefinitionsPayload from) {
        return new GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder()
                .properties(from.properties());
    }

    public GitHubCreateOrUpdateOrganizationDefinitionsPayloadBuilder properties(final List<GitHubCustomPropertyBatchItemPayload> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubCreateOrUpdateOrganizationDefinitionsPayload build() {
        return new GitHubCreateOrUpdateOrganizationDefinitionsPayload(properties);
    }
}
