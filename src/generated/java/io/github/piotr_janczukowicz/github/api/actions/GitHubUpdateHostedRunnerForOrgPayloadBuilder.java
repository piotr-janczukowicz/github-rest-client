package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateHostedRunnerForOrgPayloadBuilder {

    private String name;
    private Long runnerGroupId;
    private Integer maximumRunners;
    private Boolean enableStaticIp;
    private String size;
    private GitHubHostedRunnerImageSource imageSource;
    private String imageId;
    private OptionalNull<String> imageVersion;
    private Boolean imageGen;

    private GitHubUpdateHostedRunnerForOrgPayloadBuilder() {}

    public static GitHubUpdateHostedRunnerForOrgPayloadBuilder builder() {
        return new GitHubUpdateHostedRunnerForOrgPayloadBuilder();
    }

    public static GitHubUpdateHostedRunnerForOrgPayloadBuilder builder(final GitHubUpdateHostedRunnerForOrgPayload from) {
        return new GitHubUpdateHostedRunnerForOrgPayloadBuilder()
                .name(from.name())
                .runnerGroupId(from.runnerGroupId())
                .maximumRunners(from.maximumRunners())
                .enableStaticIp(from.enableStaticIp())
                .size(from.size())
                .imageSource(from.imageSource())
                .imageId(from.imageId())
                .imageVersion(from.imageVersion())
                .imageGen(from.imageGen());
    }

    public GitHubUpdateHostedRunnerForOrgPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateHostedRunnerForOrgPayloadBuilder runnerGroupId(final Long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubUpdateHostedRunnerForOrgPayloadBuilder maximumRunners(final Integer maximumRunners) {
        this.maximumRunners = maximumRunners;
        return this;
    }

    public GitHubUpdateHostedRunnerForOrgPayloadBuilder enableStaticIp(final Boolean enableStaticIp) {
        this.enableStaticIp = enableStaticIp;
        return this;
    }

    public GitHubUpdateHostedRunnerForOrgPayloadBuilder size(final String size) {
        this.size = size;
        return this;
    }

    public GitHubUpdateHostedRunnerForOrgPayloadBuilder imageSource(final GitHubHostedRunnerImageSource imageSource) {
        this.imageSource = imageSource;
        return this;
    }

    public GitHubUpdateHostedRunnerForOrgPayloadBuilder imageId(final String imageId) {
        this.imageId = imageId;
        return this;
    }

    public GitHubUpdateHostedRunnerForOrgPayloadBuilder imageVersion(final OptionalNull<String> imageVersion) {
        this.imageVersion = imageVersion;
        return this;
    }

    public GitHubUpdateHostedRunnerForOrgPayloadBuilder imageGen(final Boolean imageGen) {
        this.imageGen = imageGen;
        return this;
    }

    public GitHubUpdateHostedRunnerForOrgPayload build() {
        return new GitHubUpdateHostedRunnerForOrgPayload(name, runnerGroupId, maximumRunners, enableStaticIp, size, imageSource, imageId, imageVersion, imageGen);
    }
}
