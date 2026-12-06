package io.github.piotr_janczukowicz.github.api.metrics;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubCodeOfConductSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubLicenseSimple;

@Generated
public final class GitHubCommunityProfileFilesBuilder {

    private GitHubCodeOfConductSimple codeOfConduct;
    private GitHubCommunityHealthFile codeOfConductFile;
    private GitHubLicenseSimple license;
    private GitHubCommunityHealthFile contributing;
    private GitHubCommunityHealthFile readme;
    private GitHubCommunityHealthFile issueTemplate;
    private GitHubCommunityHealthFile pullRequestTemplate;

    private GitHubCommunityProfileFilesBuilder() {}

    public static GitHubCommunityProfileFilesBuilder builder() {
        return new GitHubCommunityProfileFilesBuilder();
    }

    public static GitHubCommunityProfileFilesBuilder builder(final GitHubCommunityProfileFiles from) {
        return new GitHubCommunityProfileFilesBuilder()
                .codeOfConduct(from.codeOfConduct())
                .codeOfConductFile(from.codeOfConductFile())
                .license(from.license())
                .contributing(from.contributing())
                .readme(from.readme())
                .issueTemplate(from.issueTemplate())
                .pullRequestTemplate(from.pullRequestTemplate());
    }

    public GitHubCommunityProfileFilesBuilder codeOfConduct(final GitHubCodeOfConductSimple codeOfConduct) {
        this.codeOfConduct = codeOfConduct;
        return this;
    }

    public GitHubCommunityProfileFilesBuilder codeOfConductFile(final GitHubCommunityHealthFile codeOfConductFile) {
        this.codeOfConductFile = codeOfConductFile;
        return this;
    }

    public GitHubCommunityProfileFilesBuilder license(final GitHubLicenseSimple license) {
        this.license = license;
        return this;
    }

    public GitHubCommunityProfileFilesBuilder contributing(final GitHubCommunityHealthFile contributing) {
        this.contributing = contributing;
        return this;
    }

    public GitHubCommunityProfileFilesBuilder readme(final GitHubCommunityHealthFile readme) {
        this.readme = readme;
        return this;
    }

    public GitHubCommunityProfileFilesBuilder issueTemplate(final GitHubCommunityHealthFile issueTemplate) {
        this.issueTemplate = issueTemplate;
        return this;
    }

    public GitHubCommunityProfileFilesBuilder pullRequestTemplate(final GitHubCommunityHealthFile pullRequestTemplate) {
        this.pullRequestTemplate = pullRequestTemplate;
        return this;
    }

    public GitHubCommunityProfileFiles build() {
        return new GitHubCommunityProfileFiles(codeOfConduct, codeOfConductFile, license, contributing, readme, issueTemplate, pullRequestTemplate);
    }
}
