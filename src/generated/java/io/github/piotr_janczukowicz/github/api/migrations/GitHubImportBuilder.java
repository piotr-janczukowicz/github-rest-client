package io.github.piotr_janczukowicz.github.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubImportBuilder {

    private String vcs;
    private GitHubImportLfsPreference useLfs;
    private String vcsUrl;
    private String svcRoot;
    private String tfvcProject;
    private GitHubImportStatus status;
    private String statusText;
    private String failedStep;
    private String errorMessage;
    private Integer importPercent;
    private Integer commitCount;
    private Integer pushPercent;
    private Boolean hasLargeFiles;
    private Long largeFilesSize;
    private Integer largeFilesCount;
    private List<GitHubImportProjectChoice> projectChoices;
    private String message;
    private Integer authorsCount;
    private String url;
    private String htmlUrl;
    private String authorsUrl;
    private String repositoryUrl;
    private String svnRoot;

    private GitHubImportBuilder() {}

    public static GitHubImportBuilder builder() {
        return new GitHubImportBuilder();
    }

    public static GitHubImportBuilder builder(final GitHubImport from) {
        return new GitHubImportBuilder()
                .vcs(from.vcs())
                .useLfs(from.useLfs())
                .vcsUrl(from.vcsUrl())
                .svcRoot(from.svcRoot())
                .tfvcProject(from.tfvcProject())
                .status(from.status())
                .statusText(from.statusText())
                .failedStep(from.failedStep())
                .errorMessage(from.errorMessage())
                .importPercent(from.importPercent())
                .commitCount(from.commitCount())
                .pushPercent(from.pushPercent())
                .hasLargeFiles(from.hasLargeFiles())
                .largeFilesSize(from.largeFilesSize())
                .largeFilesCount(from.largeFilesCount())
                .projectChoices(from.projectChoices())
                .message(from.message())
                .authorsCount(from.authorsCount())
                .url(from.url())
                .htmlUrl(from.htmlUrl())
                .authorsUrl(from.authorsUrl())
                .repositoryUrl(from.repositoryUrl())
                .svnRoot(from.svnRoot());
    }

    public GitHubImportBuilder vcs(final String vcs) {
        this.vcs = vcs;
        return this;
    }

    public GitHubImportBuilder useLfs(final GitHubImportLfsPreference useLfs) {
        this.useLfs = useLfs;
        return this;
    }

    public GitHubImportBuilder vcsUrl(final String vcsUrl) {
        this.vcsUrl = vcsUrl;
        return this;
    }

    public GitHubImportBuilder svcRoot(final String svcRoot) {
        this.svcRoot = svcRoot;
        return this;
    }

    public GitHubImportBuilder tfvcProject(final String tfvcProject) {
        this.tfvcProject = tfvcProject;
        return this;
    }

    public GitHubImportBuilder status(final GitHubImportStatus status) {
        this.status = status;
        return this;
    }

    public GitHubImportBuilder statusText(final String statusText) {
        this.statusText = statusText;
        return this;
    }

    public GitHubImportBuilder failedStep(final String failedStep) {
        this.failedStep = failedStep;
        return this;
    }

    public GitHubImportBuilder errorMessage(final String errorMessage) {
        this.errorMessage = errorMessage;
        return this;
    }

    public GitHubImportBuilder importPercent(final Integer importPercent) {
        this.importPercent = importPercent;
        return this;
    }

    public GitHubImportBuilder commitCount(final Integer commitCount) {
        this.commitCount = commitCount;
        return this;
    }

    public GitHubImportBuilder pushPercent(final Integer pushPercent) {
        this.pushPercent = pushPercent;
        return this;
    }

    public GitHubImportBuilder hasLargeFiles(final Boolean hasLargeFiles) {
        this.hasLargeFiles = hasLargeFiles;
        return this;
    }

    public GitHubImportBuilder largeFilesSize(final Long largeFilesSize) {
        this.largeFilesSize = largeFilesSize;
        return this;
    }

    public GitHubImportBuilder largeFilesCount(final Integer largeFilesCount) {
        this.largeFilesCount = largeFilesCount;
        return this;
    }

    public GitHubImportBuilder projectChoices(final List<GitHubImportProjectChoice> projectChoices) {
        this.projectChoices = projectChoices;
        return this;
    }

    public GitHubImportBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitHubImportBuilder authorsCount(final Integer authorsCount) {
        this.authorsCount = authorsCount;
        return this;
    }

    public GitHubImportBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubImportBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubImportBuilder authorsUrl(final String authorsUrl) {
        this.authorsUrl = authorsUrl;
        return this;
    }

    public GitHubImportBuilder repositoryUrl(final String repositoryUrl) {
        this.repositoryUrl = repositoryUrl;
        return this;
    }

    public GitHubImportBuilder svnRoot(final String svnRoot) {
        this.svnRoot = svnRoot;
        return this;
    }

    public GitHubImport build() {
        return new GitHubImport(vcs, useLfs, vcsUrl, svcRoot, tfvcProject, status, statusText, failedStep, errorMessage, importPercent, commitCount, pushPercent, hasLargeFiles, largeFilesSize, largeFilesCount, projectChoices, message, authorsCount, url, htmlUrl, authorsUrl, repositoryUrl, svnRoot);
    }
}
