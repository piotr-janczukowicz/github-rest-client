package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubUpdateLdapMappingForTeamPayloadBuilder {

    private String ldapDn;

    private GitHubUpdateLdapMappingForTeamPayloadBuilder() {}

    public static GitHubUpdateLdapMappingForTeamPayloadBuilder builder() {
        return new GitHubUpdateLdapMappingForTeamPayloadBuilder();
    }

    public static GitHubUpdateLdapMappingForTeamPayloadBuilder builder(final GitHubUpdateLdapMappingForTeamPayload from) {
        return new GitHubUpdateLdapMappingForTeamPayloadBuilder()
                .ldapDn(from.ldapDn());
    }

    public GitHubUpdateLdapMappingForTeamPayloadBuilder ldapDn(final String ldapDn) {
        this.ldapDn = ldapDn;
        return this;
    }

    public GitHubUpdateLdapMappingForTeamPayload build() {
        return new GitHubUpdateLdapMappingForTeamPayload(ldapDn);
    }
}
