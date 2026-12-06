package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsSamlBuilder {

    private String ssoUrl;
    private String certificate;
    private String certificatePath;
    private String issuer;
    private Boolean idpInitiatedSso;
    private Boolean disableAdminDemote;

    private GitHubManageSettingsSamlBuilder() {}

    public static GitHubManageSettingsSamlBuilder builder() {
        return new GitHubManageSettingsSamlBuilder();
    }

    public static GitHubManageSettingsSamlBuilder builder(final GitHubManageSettingsSaml from) {
        return new GitHubManageSettingsSamlBuilder()
                .ssoUrl(from.ssoUrl())
                .certificate(from.certificate())
                .certificatePath(from.certificatePath())
                .issuer(from.issuer())
                .idpInitiatedSso(from.idpInitiatedSso())
                .disableAdminDemote(from.disableAdminDemote());
    }

    public GitHubManageSettingsSamlBuilder ssoUrl(final String ssoUrl) {
        this.ssoUrl = ssoUrl;
        return this;
    }

    public GitHubManageSettingsSamlBuilder certificate(final String certificate) {
        this.certificate = certificate;
        return this;
    }

    public GitHubManageSettingsSamlBuilder certificatePath(final String certificatePath) {
        this.certificatePath = certificatePath;
        return this;
    }

    public GitHubManageSettingsSamlBuilder issuer(final String issuer) {
        this.issuer = issuer;
        return this;
    }

    public GitHubManageSettingsSamlBuilder idpInitiatedSso(final Boolean idpInitiatedSso) {
        this.idpInitiatedSso = idpInitiatedSso;
        return this;
    }

    public GitHubManageSettingsSamlBuilder disableAdminDemote(final Boolean disableAdminDemote) {
        this.disableAdminDemote = disableAdminDemote;
        return this;
    }

    public GitHubManageSettingsSaml build() {
        return new GitHubManageSettingsSaml(ssoUrl, certificate, certificatePath, issuer, idpInitiatedSso, disableAdminDemote);
    }
}
