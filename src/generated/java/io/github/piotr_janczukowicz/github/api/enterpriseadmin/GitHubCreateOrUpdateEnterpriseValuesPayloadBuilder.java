package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import java.util.List;

@Generated
public final class GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder {

    private List<String> organizationLogins;
    private List<GitHubCustomPropertyValue> properties;

    private GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder() {}

    public static GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder builder() {
        return new GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder();
    }

    public static GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder builder(final GitHubCreateOrUpdateEnterpriseValuesPayload from) {
        return new GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder()
                .organizationLogins(from.organizationLogins())
                .properties(from.properties());
    }

    public GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder organizationLogins(final List<String> organizationLogins) {
        this.organizationLogins = organizationLogins;
        return this;
    }

    public GitHubCreateOrUpdateEnterpriseValuesPayloadBuilder properties(final List<GitHubCustomPropertyValue> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubCreateOrUpdateEnterpriseValuesPayload build() {
        return new GitHubCreateOrUpdateEnterpriseValuesPayload(organizationLogins, properties);
    }
}
