package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import java.util.List;

@Generated
public final class GitHubEnterpriseOrgPropertyValuesBuilder {

    private long organizationId;
    private String organizationLogin;
    private List<GitHubCustomPropertyValue> properties;

    private GitHubEnterpriseOrgPropertyValuesBuilder() {}

    public static GitHubEnterpriseOrgPropertyValuesBuilder builder() {
        return new GitHubEnterpriseOrgPropertyValuesBuilder();
    }

    public static GitHubEnterpriseOrgPropertyValuesBuilder builder(final GitHubEnterpriseOrgPropertyValues from) {
        return new GitHubEnterpriseOrgPropertyValuesBuilder()
                .organizationId(from.organizationId())
                .organizationLogin(from.organizationLogin())
                .properties(from.properties());
    }

    public GitHubEnterpriseOrgPropertyValuesBuilder organizationId(final long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitHubEnterpriseOrgPropertyValuesBuilder organizationLogin(final String organizationLogin) {
        this.organizationLogin = organizationLogin;
        return this;
    }

    public GitHubEnterpriseOrgPropertyValuesBuilder properties(final List<GitHubCustomPropertyValue> properties) {
        this.properties = properties;
        return this;
    }

    public GitHubEnterpriseOrgPropertyValues build() {
        return new GitHubEnterpriseOrgPropertyValues(organizationId, organizationLogin, properties);
    }
}
