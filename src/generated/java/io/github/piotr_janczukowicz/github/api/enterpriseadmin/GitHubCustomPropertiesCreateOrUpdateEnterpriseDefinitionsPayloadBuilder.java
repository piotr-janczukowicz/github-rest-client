package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyBatchItemPayload;
import java.util.List;

@Generated
public final class GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadBuilder {

    private List<GitHubCustomPropertyBatchItemPayload> properties;

    private GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadBuilder() {}

    public static GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadBuilder builder() {
        return new GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadBuilder();
    }

    public static GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadBuilder builder(final GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayload from) {
        return new GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadBuilder()
                .properties(from.properties());
    }

    public GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayloadBuilder properties(final List<GitHubCustomPropertyBatchItemPayload> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayload build() {
        return new GitHubCustomPropertiesCreateOrUpdateEnterpriseDefinitionsPayload(properties);
    }
}
