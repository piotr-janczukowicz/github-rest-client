package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;

@Generated
public final class GitHubRepositoryAdvisoryPackagePayloadBuilder {

    private GitHubSecurityAdvisoryEcosystem ecosystem;
    private OptionalNull<String> name;

    private GitHubRepositoryAdvisoryPackagePayloadBuilder() {}

    public static GitHubRepositoryAdvisoryPackagePayloadBuilder builder() {
        return new GitHubRepositoryAdvisoryPackagePayloadBuilder();
    }

    public static GitHubRepositoryAdvisoryPackagePayloadBuilder builder(final GitHubRepositoryAdvisoryPackagePayload from) {
        return new GitHubRepositoryAdvisoryPackagePayloadBuilder()
                .ecosystem(from.ecosystem())
                .name(from.name());
    }

    public GitHubRepositoryAdvisoryPackagePayloadBuilder ecosystem(final GitHubSecurityAdvisoryEcosystem ecosystem) {
        this.ecosystem = ecosystem;
        return this;
    }

    public GitHubRepositoryAdvisoryPackagePayloadBuilder name(final OptionalNull<String> name) {
        this.name = name;
        return this;
    }

    public GitHubRepositoryAdvisoryPackagePayload build() {
        return new GitHubRepositoryAdvisoryPackagePayload(ecosystem, name);
    }
}
