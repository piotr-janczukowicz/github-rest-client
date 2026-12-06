package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCreateHostedRunnerForEnterprisePayloadBuilder {

    private String name;
    private GitHubCreateHostedRunnerEnterpriseImage image;
    private String size;
    private long runnerGroupId;
    private Integer maximumRunners;
    private Boolean enableStaticIp;
    private Boolean imageGen;

    private GitHubCreateHostedRunnerForEnterprisePayloadBuilder() {}

    public static GitHubCreateHostedRunnerForEnterprisePayloadBuilder builder() {
        return new GitHubCreateHostedRunnerForEnterprisePayloadBuilder();
    }

    public static GitHubCreateHostedRunnerForEnterprisePayloadBuilder builder(final GitHubCreateHostedRunnerForEnterprisePayload from) {
        return new GitHubCreateHostedRunnerForEnterprisePayloadBuilder()
                .name(from.name())
                .image(from.image())
                .size(from.size())
                .runnerGroupId(from.runnerGroupId())
                .maximumRunners(from.maximumRunners())
                .enableStaticIp(from.enableStaticIp())
                .imageGen(from.imageGen());
    }

    public GitHubCreateHostedRunnerForEnterprisePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateHostedRunnerForEnterprisePayloadBuilder image(final GitHubCreateHostedRunnerEnterpriseImage image) {
        this.image = image;
        return this;
    }

    public GitHubCreateHostedRunnerForEnterprisePayloadBuilder size(final String size) {
        this.size = size;
        return this;
    }

    public GitHubCreateHostedRunnerForEnterprisePayloadBuilder runnerGroupId(final long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubCreateHostedRunnerForEnterprisePayloadBuilder maximumRunners(final Integer maximumRunners) {
        this.maximumRunners = maximumRunners;
        return this;
    }

    public GitHubCreateHostedRunnerForEnterprisePayloadBuilder enableStaticIp(final Boolean enableStaticIp) {
        this.enableStaticIp = enableStaticIp;
        return this;
    }

    public GitHubCreateHostedRunnerForEnterprisePayloadBuilder imageGen(final Boolean imageGen) {
        this.imageGen = imageGen;
        return this;
    }

    public GitHubCreateHostedRunnerForEnterprisePayload build() {
        return new GitHubCreateHostedRunnerForEnterprisePayload(name, image, size, runnerGroupId, maximumRunners, enableStaticIp, imageGen);
    }
}
