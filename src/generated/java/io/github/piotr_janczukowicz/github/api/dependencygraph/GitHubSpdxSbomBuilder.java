package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSpdxSbomBuilder {

    private String spdxId;
    private String spdxVersion;
    private String comment;
    private GitHubSpdxSbomCreationInfo creationInfo;
    private String name;
    private String dataLicense;
    private String documentNamespace;
    private List<GitHubSpdxSbomPackage> packages;
    private List<GitHubSpdxSbomRelationship> relationships;

    private GitHubSpdxSbomBuilder() {}

    public static GitHubSpdxSbomBuilder builder() {
        return new GitHubSpdxSbomBuilder();
    }

    public static GitHubSpdxSbomBuilder builder(final GitHubSpdxSbom from) {
        return new GitHubSpdxSbomBuilder()
                .spdxId(from.spdxId())
                .spdxVersion(from.spdxVersion())
                .comment(from.comment())
                .creationInfo(from.creationInfo())
                .name(from.name())
                .dataLicense(from.dataLicense())
                .documentNamespace(from.documentNamespace())
                .packages(from.packages())
                .relationships(from.relationships());
    }

    public GitHubSpdxSbomBuilder spdxId(final String spdxId) {
        this.spdxId = spdxId;
        return this;
    }

    public GitHubSpdxSbomBuilder spdxVersion(final String spdxVersion) {
        this.spdxVersion = spdxVersion;
        return this;
    }

    public GitHubSpdxSbomBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitHubSpdxSbomBuilder creationInfo(final GitHubSpdxSbomCreationInfo creationInfo) {
        this.creationInfo = creationInfo;
        return this;
    }

    public GitHubSpdxSbomBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSpdxSbomBuilder dataLicense(final String dataLicense) {
        this.dataLicense = dataLicense;
        return this;
    }

    public GitHubSpdxSbomBuilder documentNamespace(final String documentNamespace) {
        this.documentNamespace = documentNamespace;
        return this;
    }

    public GitHubSpdxSbomBuilder packages(final List<GitHubSpdxSbomPackage> packages) {
        this.packages = packages;
        return this;
    }

    public GitHubSpdxSbomBuilder relationships(final List<GitHubSpdxSbomRelationship> relationships) {
        this.relationships = relationships;
        return this;
    }

    public GitHubSpdxSbom build() {
        return new GitHubSpdxSbom(spdxId, spdxVersion, comment, creationInfo, name, dataLicense, documentNamespace, packages, relationships);
    }
}
