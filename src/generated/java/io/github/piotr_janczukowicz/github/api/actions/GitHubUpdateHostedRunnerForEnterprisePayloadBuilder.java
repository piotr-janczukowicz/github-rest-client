package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubUpdateHostedRunnerForEnterprisePayloadBuilder {

    private String name;
    private Long runnerGroupId;
    private Integer maximumRunners;
    private Boolean enableStaticIp;
    private String size;
    private GitHubUpdateHostedRunnerEnterpriseImageSource imageSource;
    private String imageId;
    private OptionalNull<String> imageVersion;
    private Boolean imageGen;

    private GitHubUpdateHostedRunnerForEnterprisePayloadBuilder() {}

    public static GitHubUpdateHostedRunnerForEnterprisePayloadBuilder builder() {
        return new GitHubUpdateHostedRunnerForEnterprisePayloadBuilder();
    }

    public static GitHubUpdateHostedRunnerForEnterprisePayloadBuilder builder(final GitHubUpdateHostedRunnerForEnterprisePayload from) {
        return new GitHubUpdateHostedRunnerForEnterprisePayloadBuilder()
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

    public GitHubUpdateHostedRunnerForEnterprisePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubUpdateHostedRunnerForEnterprisePayloadBuilder runnerGroupId(final Long runnerGroupId) {
        this.runnerGroupId = runnerGroupId;
        return this;
    }

    public GitHubUpdateHostedRunnerForEnterprisePayloadBuilder maximumRunners(final Integer maximumRunners) {
        this.maximumRunners = maximumRunners;
        return this;
    }

    public GitHubUpdateHostedRunnerForEnterprisePayloadBuilder enableStaticIp(final Boolean enableStaticIp) {
        this.enableStaticIp = enableStaticIp;
        return this;
    }

    public GitHubUpdateHostedRunnerForEnterprisePayloadBuilder size(final String size) {
        this.size = size;
        return this;
    }

    public GitHubUpdateHostedRunnerForEnterprisePayloadBuilder imageSource(final GitHubUpdateHostedRunnerEnterpriseImageSource imageSource) {
        this.imageSource = imageSource;
        return this;
    }

    public GitHubUpdateHostedRunnerForEnterprisePayloadBuilder imageId(final String imageId) {
        this.imageId = imageId;
        return this;
    }

    public GitHubUpdateHostedRunnerForEnterprisePayloadBuilder imageVersion(final OptionalNull<String> imageVersion) {
        this.imageVersion = imageVersion;
        return this;
    }

    public GitHubUpdateHostedRunnerForEnterprisePayloadBuilder imageGen(final Boolean imageGen) {
        this.imageGen = imageGen;
        return this;
    }

    public GitHubUpdateHostedRunnerForEnterprisePayload build() {
        return new GitHubUpdateHostedRunnerForEnterprisePayload(name, runnerGroupId, maximumRunners, enableStaticIp, size, imageSource, imageId, imageVersion, imageGen);
    }
}
