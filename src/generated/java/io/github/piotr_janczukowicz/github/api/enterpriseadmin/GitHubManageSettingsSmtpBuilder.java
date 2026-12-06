package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubManageSettingsSmtpBuilder {

    private Boolean enabled;
    private String address;
    private String authentication;
    private String port;
    private String domain;
    private String username;
    private String userName;
    private Boolean enableStarttlsAuto;
    private String password;
    private Boolean discardToNoreplyAddress;
    private String supportAddress;
    private String supportAddressType;
    private String noreplyAddress;

    private GitHubManageSettingsSmtpBuilder() {}

    public static GitHubManageSettingsSmtpBuilder builder() {
        return new GitHubManageSettingsSmtpBuilder();
    }

    public static GitHubManageSettingsSmtpBuilder builder(final GitHubManageSettingsSmtp from) {
        return new GitHubManageSettingsSmtpBuilder()
                .enabled(from.enabled())
                .address(from.address())
                .authentication(from.authentication())
                .port(from.port())
                .domain(from.domain())
                .username(from.username())
                .userName(from.userName())
                .enableStarttlsAuto(from.enableStarttlsAuto())
                .password(from.password())
                .discardToNoreplyAddress(from.discardToNoreplyAddress())
                .supportAddress(from.supportAddress())
                .supportAddressType(from.supportAddressType())
                .noreplyAddress(from.noreplyAddress());
    }

    public GitHubManageSettingsSmtpBuilder enabled(final Boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder address(final String address) {
        this.address = address;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder authentication(final String authentication) {
        this.authentication = authentication;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder port(final String port) {
        this.port = port;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder domain(final String domain) {
        this.domain = domain;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder enableStarttlsAuto(final Boolean enableStarttlsAuto) {
        this.enableStarttlsAuto = enableStarttlsAuto;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder password(final String password) {
        this.password = password;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder discardToNoreplyAddress(final Boolean discardToNoreplyAddress) {
        this.discardToNoreplyAddress = discardToNoreplyAddress;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder supportAddress(final String supportAddress) {
        this.supportAddress = supportAddress;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder supportAddressType(final String supportAddressType) {
        this.supportAddressType = supportAddressType;
        return this;
    }

    public GitHubManageSettingsSmtpBuilder noreplyAddress(final String noreplyAddress) {
        this.noreplyAddress = noreplyAddress;
        return this;
    }

    public GitHubManageSettingsSmtp build() {
        return new GitHubManageSettingsSmtp(enabled, address, authentication, port, domain, username, userName, enableStarttlsAuto, password, discardToNoreplyAddress, supportAddress, supportAddressType, noreplyAddress);
    }
}
