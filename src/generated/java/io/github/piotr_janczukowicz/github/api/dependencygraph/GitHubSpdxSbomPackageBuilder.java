package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSpdxSbomPackageBuilder {

    private String spdxId;
    private String name;
    private String versionInfo;
    private String downloadLocation;
    private boolean filesAnalyzed;
    private String licenseConcluded;
    private String licenseDeclared;
    private String supplier;
    private String copyrightText;
    private List<GitHubSpdxSbomExternalRef> externalRefs;

    private GitHubSpdxSbomPackageBuilder() {}

    public static GitHubSpdxSbomPackageBuilder builder() {
        return new GitHubSpdxSbomPackageBuilder();
    }

    public static GitHubSpdxSbomPackageBuilder builder(final GitHubSpdxSbomPackage from) {
        return new GitHubSpdxSbomPackageBuilder()
                .spdxId(from.spdxId())
                .name(from.name())
                .versionInfo(from.versionInfo())
                .downloadLocation(from.downloadLocation())
                .filesAnalyzed(from.filesAnalyzed())
                .licenseConcluded(from.licenseConcluded())
                .licenseDeclared(from.licenseDeclared())
                .supplier(from.supplier())
                .copyrightText(from.copyrightText())
                .externalRefs(from.externalRefs());
    }

    public GitHubSpdxSbomPackageBuilder spdxId(final String spdxId) {
        this.spdxId = spdxId;
        return this;
    }

    public GitHubSpdxSbomPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubSpdxSbomPackageBuilder versionInfo(final String versionInfo) {
        this.versionInfo = versionInfo;
        return this;
    }

    public GitHubSpdxSbomPackageBuilder downloadLocation(final String downloadLocation) {
        this.downloadLocation = downloadLocation;
        return this;
    }

    public GitHubSpdxSbomPackageBuilder filesAnalyzed(final boolean filesAnalyzed) {
        this.filesAnalyzed = filesAnalyzed;
        return this;
    }

    public GitHubSpdxSbomPackageBuilder licenseConcluded(final String licenseConcluded) {
        this.licenseConcluded = licenseConcluded;
        return this;
    }

    public GitHubSpdxSbomPackageBuilder licenseDeclared(final String licenseDeclared) {
        this.licenseDeclared = licenseDeclared;
        return this;
    }

    public GitHubSpdxSbomPackageBuilder supplier(final String supplier) {
        this.supplier = supplier;
        return this;
    }

    public GitHubSpdxSbomPackageBuilder copyrightText(final String copyrightText) {
        this.copyrightText = copyrightText;
        return this;
    }

    public GitHubSpdxSbomPackageBuilder externalRefs(final List<GitHubSpdxSbomExternalRef> externalRefs) {
        this.externalRefs = externalRefs;
        return this;
    }

    public GitHubSpdxSbomPackage build() {
        return new GitHubSpdxSbomPackage(spdxId, name, versionInfo, downloadLocation, filesAnalyzed, licenseConcluded, licenseDeclared, supplier, copyrightText, externalRefs);
    }
}
