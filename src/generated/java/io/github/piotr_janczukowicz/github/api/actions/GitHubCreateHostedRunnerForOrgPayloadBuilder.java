package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateHostedRunnerForOrgPayloadBuilder {

    private String name;
    private GitHubCreateHostedRunnerImage image;
    private String size;
    private long runnerGroupId;
    private Integer maximumRunners;
    private Boolean enableStaticIp;
    private Boolean imageGen;

    private GitHubCreateHostedRunnerForOrgPayloadBuilder() {}

    public static GitHubCreateHostedRunnerForOrgPayloadBuilder builder() {
        return new GitHubCreateHostedRunnerForOrgPayloadBuilder();
    }

    public static GitHubCreateHostedRunnerForOrgPayloadBuilder builder(final GitHubCreateHostedRunnerForOrgPayload from) {
        return new GitHubCreateHostedRunnerForOrgPayloadBuilder()
                .name(from.name())
                .image(from.image())
                .size(from.size())
                .runnerGroupId(from.runnerGroupId())
                .maximumRunners(from.maximumRunners())
                .enableStaticIp(from.enableStaticIp())
                .imageGen(from.imageGen());
    }

    public GitHubCreateHostedRunnerForOrgPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateHostedRunnerForOrgPayloadBuilder image(final GitHubCreateHostedRunnerImage image) {
        this.image = image;
        return this;
    }

    public GitHubCreateHostedRunnerForOrgPayloadBuilder size(final String size) {
        this.size = size;
        return this;
    }

    public GitHubCreateHostedRunnerForOrgPayloadBuilder runnerGroupId(final long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubCreateHostedRunnerForOrgPayloadBuilder maximumRunners(final Integer maximumRunners) {
        this.maximumRunners = maximumRunners;
        return this;
    }

    public GitHubCreateHostedRunnerForOrgPayloadBuilder enableStaticIp(final Boolean enableStaticIp) {
        this.enableStaticIp = enableStaticIp;
        return this;
    }

    public GitHubCreateHostedRunnerForOrgPayloadBuilder imageGen(final Boolean imageGen) {
        this.imageGen = imageGen;
        return this;
    }

    public GitHubCreateHostedRunnerForOrgPayload build() {
        return new GitHubCreateHostedRunnerForOrgPayload(name, image, size, runnerGroupId, maximumRunners, enableStaticIp, imageGen);
    }
}
