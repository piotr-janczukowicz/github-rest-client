package io.github.piotr_janczukowicz.github.api.meta;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubApiOverviewBuilder {

    private boolean verifiablePasswordAuthentication;
    private GitHubSshKeyFingerprints sshKeyFingerprints;
    private List<String> sshKeys;
    private List<String> hooks;
    private List<String> githubEnterpriseImporter;
    private List<String> web;
    private List<String> sharedIngress;
    private List<String> api;
    private List<String> git;
    private List<String> packages;
    private List<String> pages;
    private List<String> importer;
    private List<String> actions;
    private List<String> actionsMacos;
    private List<String> codespaces;
    private List<String> dependabot;
    private List<String> copilot;
    private List<String> commitSigningKeys;
    private GitHubApiOverviewDomains domains;
    private String installedVersion;

    private GitHubApiOverviewBuilder() {}

    public static GitHubApiOverviewBuilder builder() {
        return new GitHubApiOverviewBuilder();
    }

    public static GitHubApiOverviewBuilder builder(final GitHubApiOverview from) {
        return new GitHubApiOverviewBuilder()
                .verifiablePasswordAuthentication(from.verifiablePasswordAuthentication())
                .sshKeyFingerprints(from.sshKeyFingerprints())
                .sshKeys(from.sshKeys())
                .hooks(from.hooks())
                .githubEnterpriseImporter(from.githubEnterpriseImporter())
                .web(from.web())
                .sharedIngress(from.sharedIngress())
                .api(from.api())
                .git(from.git())
                .packages(from.packages())
                .pages(from.pages())
                .importer(from.importer())
                .actions(from.actions())
                .actionsMacos(from.actionsMacos())
                .codespaces(from.codespaces())
                .dependabot(from.dependabot())
                .copilot(from.copilot())
                .commitSigningKeys(from.commitSigningKeys())
                .domains(from.domains())
                .installedVersion(from.installedVersion());
    }

    public GitHubApiOverviewBuilder verifiablePasswordAuthentication(final boolean verifiablePasswordAuthentication) {
        this.verifiablePasswordAuthentication = verifiablePasswordAuthentication;
        return this;
    }

    public GitHubApiOverviewBuilder sshKeyFingerprints(final GitHubSshKeyFingerprints sshKeyFingerprints) {
        this.sshKeyFingerprints = sshKeyFingerprints;
        return this;
    }

    public GitHubApiOverviewBuilder sshKeys(final List<String> sshKeys) {
        this.sshKeys = sshKeys;
        return this;
    }

    public GitHubApiOverviewBuilder hooks(final List<String> hooks) {
        this.hooks = hooks;
        return this;
    }

    public GitHubApiOverviewBuilder githubEnterpriseImporter(final List<String> githubEnterpriseImporter) {
        this.githubEnterpriseImporter = githubEnterpriseImporter;
        return this;
    }

    public GitHubApiOverviewBuilder web(final List<String> web) {
        this.web = web;
        return this;
    }

    public GitHubApiOverviewBuilder sharedIngress(final List<String> sharedIngress) {
        this.sharedIngress = sharedIngress;
        return this;
    }

    public GitHubApiOverviewBuilder api(final List<String> api) {
        this.api = api;
        return this;
    }

    public GitHubApiOverviewBuilder git(final List<String> git) {
        this.git = git;
        return this;
    }

    public GitHubApiOverviewBuilder packages(final List<String> packages) {
        this.packages = packages;
        return this;
    }

    public GitHubApiOverviewBuilder pages(final List<String> pages) {
        this.pages = pages;
        return this;
    }

    public GitHubApiOverviewBuilder importer(final List<String> importer) {
        this.importer = importer;
        return this;
    }

    public GitHubApiOverviewBuilder actions(final List<String> actions) {
        this.actions = actions;
        return this;
    }

    public GitHubApiOverviewBuilder actionsMacos(final List<String> actionsMacos) {
        this.actionsMacos = actionsMacos;
        return this;
    }

    public GitHubApiOverviewBuilder codespaces(final List<String> codespaces) {
        this.codespaces = codespaces;
        return this;
    }

    public GitHubApiOverviewBuilder dependabot(final List<String> dependabot) {
        this.dependabot = dependabot;
        return this;
    }

    public GitHubApiOverviewBuilder copilot(final List<String> copilot) {
        this.copilot = copilot;
        return this;
    }

    public GitHubApiOverviewBuilder commitSigningKeys(final List<String> commitSigningKeys) {
        this.commitSigningKeys = commitSigningKeys;
        return this;
    }

    public GitHubApiOverviewBuilder domains(final GitHubApiOverviewDomains domains) {
        this.domains = domains;
        return this;
    }

    public GitHubApiOverviewBuilder installedVersion(final String installedVersion) {
        this.installedVersion = installedVersion;
        return this;
    }

    public GitHubApiOverview build() {
        return new GitHubApiOverview(verifiablePasswordAuthentication, sshKeyFingerprints, sshKeys, hooks, githubEnterpriseImporter, web, sharedIngress, api, git, packages, pages, importer, actions, actionsMacos, codespaces, dependabot, copilot, commitSigningKeys, domains, installedVersion);
    }
}
