package io.github.piotr_janczukowicz.github.api.pages;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdatePagesSitePayloadBuilder {

    private OptionalNull<String> cname;
    private Boolean httpsEnforced;
    private GitHubPagesBuildType buildType;
    private GitHubUpdatePagesSiteSource source;
    private Boolean isPublic;

    private GitHubUpdatePagesSitePayloadBuilder() {}

    public static GitHubUpdatePagesSitePayloadBuilder builder() {
        return new GitHubUpdatePagesSitePayloadBuilder();
    }

    public static GitHubUpdatePagesSitePayloadBuilder builder(final GitHubUpdatePagesSitePayload from) {
        return new GitHubUpdatePagesSitePayloadBuilder()
                .cname(from.cname())
                .httpsEnforced(from.httpsEnforced())
                .buildType(from.buildType())
                .source(from.source())
                .isPublic(from.isPublic());
    }

    public GitHubUpdatePagesSitePayloadBuilder cname(final OptionalNull<String> cname) {
        this.cname = cname;
        return this;
    }

    public GitHubUpdatePagesSitePayloadBuilder httpsEnforced(final Boolean httpsEnforced) {
        this.httpsEnforced = httpsEnforced;
        return this;
    }

    public GitHubUpdatePagesSitePayloadBuilder buildType(final GitHubPagesBuildType buildType) {
        this.buildType = buildType;
        return this;
    }

    public GitHubUpdatePagesSitePayloadBuilder source(final GitHubUpdatePagesSiteSource source) {
        this.source = source;
        return this;
    }

    public GitHubUpdatePagesSitePayloadBuilder isPublic(final Boolean isPublic) {
        this.isPublic = isPublic;
        return this;
    }

    public GitHubUpdatePagesSitePayload build() {
        return new GitHubUpdatePagesSitePayload(cname, httpsEnforced, buildType, source, isPublic);
    }
}
