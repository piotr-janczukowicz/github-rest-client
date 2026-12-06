package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder {

    private List<String> includeClaimKeys;
    private Boolean useImmutableSubject;

    private GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder() {}

    public static GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder builder() {
        return new GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder();
    }

    public static GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder builder(final GitHubUpdateOidcCustomSubTemplateForOrgPayload from) {
        return new GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder()
                .includeClaimKeys(from.includeClaimKeys())
                .useImmutableSubject(from.useImmutableSubject());
    }

    public GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder includeClaimKeys(final List<String> includeClaimKeys) {
        this.includeClaimKeys = includeClaimKeys;
        return this;
    }

    public GitHubUpdateOidcCustomSubTemplateForOrgPayloadBuilder useImmutableSubject(final Boolean useImmutableSubject) {
        this.useImmutableSubject = useImmutableSubject;
        return this;
    }

    public GitHubUpdateOidcCustomSubTemplateForOrgPayload build() {
        return new GitHubUpdateOidcCustomSubTemplateForOrgPayload(includeClaimKeys, useImmutableSubject);
    }
}
