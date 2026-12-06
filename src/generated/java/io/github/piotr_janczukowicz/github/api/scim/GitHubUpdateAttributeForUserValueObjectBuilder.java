package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateAttributeForUserValueObjectBuilder {

    private OptionalNull<Boolean> active;
    private OptionalNull<String> userName;
    private OptionalNull<String> externalId;
    private OptionalNull<String> givenName;
    private OptionalNull<String> familyName;

    private GitHubUpdateAttributeForUserValueObjectBuilder() {}

    public static GitHubUpdateAttributeForUserValueObjectBuilder builder() {
        return new GitHubUpdateAttributeForUserValueObjectBuilder();
    }

    public static GitHubUpdateAttributeForUserValueObjectBuilder builder(final GitHubUpdateAttributeForUserValueObject from) {
        return new GitHubUpdateAttributeForUserValueObjectBuilder()
                .active(from.active())
                .userName(from.userName())
                .externalId(from.externalId())
                .givenName(from.givenName())
                .familyName(from.familyName());
    }

    public GitHubUpdateAttributeForUserValueObjectBuilder active(final OptionalNull<Boolean> active) {
        this.active = active;
        return this;
    }

    public GitHubUpdateAttributeForUserValueObjectBuilder userName(final OptionalNull<String> userName) {
        this.userName = userName;
        return this;
    }

    public GitHubUpdateAttributeForUserValueObjectBuilder externalId(final OptionalNull<String> externalId) {
        this.externalId = externalId;
        return this;
    }

    public GitHubUpdateAttributeForUserValueObjectBuilder givenName(final OptionalNull<String> givenName) {
        this.givenName = givenName;
        return this;
    }

    public GitHubUpdateAttributeForUserValueObjectBuilder familyName(final OptionalNull<String> familyName) {
        this.familyName = familyName;
        return this;
    }

    public GitHubUpdateAttributeForUserValueObject build() {
        return new GitHubUpdateAttributeForUserValueObject(active, userName, externalId, givenName, familyName);
    }
}
