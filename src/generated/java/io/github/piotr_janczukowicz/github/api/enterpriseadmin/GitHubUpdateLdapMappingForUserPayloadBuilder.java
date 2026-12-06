package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateLdapMappingForUserPayloadBuilder {

    private String ldapDn;

    private GitHubUpdateLdapMappingForUserPayloadBuilder() {}

    public static GitHubUpdateLdapMappingForUserPayloadBuilder builder() {
        return new GitHubUpdateLdapMappingForUserPayloadBuilder();
    }

    public static GitHubUpdateLdapMappingForUserPayloadBuilder builder(final GitHubUpdateLdapMappingForUserPayload from) {
        return new GitHubUpdateLdapMappingForUserPayloadBuilder()
                .ldapDn(from.ldapDn());
    }

    public GitHubUpdateLdapMappingForUserPayloadBuilder ldapDn(final String ldapDn) {
        this.ldapDn = ldapDn;
        return this;
    }

    public GitHubUpdateLdapMappingForUserPayload build() {
        return new GitHubUpdateLdapMappingForUserPayload(ldapDn);
    }
}
