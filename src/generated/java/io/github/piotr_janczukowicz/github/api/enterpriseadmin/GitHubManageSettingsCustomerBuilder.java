package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsCustomerBuilder {

    private String name;
    private String email;
    private String uuid;
    private String secretKeyData;
    private String publicKeyData;

    private GitHubManageSettingsCustomerBuilder() {}

    public static GitHubManageSettingsCustomerBuilder builder() {
        return new GitHubManageSettingsCustomerBuilder();
    }

    public static GitHubManageSettingsCustomerBuilder builder(final GitHubManageSettingsCustomer from) {
        return new GitHubManageSettingsCustomerBuilder()
                .name(from.name())
                .email(from.email())
                .uuid(from.uuid())
                .secretKeyData(from.secretKeyData())
                .publicKeyData(from.publicKeyData());
    }

    public GitHubManageSettingsCustomerBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubManageSettingsCustomerBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitHubManageSettingsCustomerBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageSettingsCustomerBuilder secretKeyData(final String secretKeyData) {
        this.secretKeyData = secretKeyData;
        return this;
    }

    public GitHubManageSettingsCustomerBuilder publicKeyData(final String publicKeyData) {
        this.publicKeyData = publicKeyData;
        return this;
    }

    public GitHubManageSettingsCustomer build() {
        return new GitHubManageSettingsCustomer(name, email, uuid, secretKeyData, publicKeyData);
    }
}
