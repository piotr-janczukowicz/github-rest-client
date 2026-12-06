package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGetConsumedLicensesUserBuilder {

    private String githubComLogin;
    private String githubComName;
    private List<String> enterpriseServerUserIds;
    private Boolean githubComUser;
    private Boolean enterpriseServerUser;
    private Boolean visualStudioSubscriptionUser;
    private String licenseType;
    private String githubComProfile;
    private List<String> githubComMemberRoles;
    private List<String> githubComEnterpriseRoles;
    private List<String> githubComVerifiedDomainEmails;
    private String githubComSamlNameId;
    private List<String> githubComOrgsWithPendingInvites;
    private Boolean githubComTwoFactorAuth;
    private List<String> enterpriseServerEmails;
    private String visualStudioLicenseStatus;
    private String visualStudioSubscriptionEmail;
    private Integer totalUserAccounts;

    private GitHubGetConsumedLicensesUserBuilder() {}

    public static GitHubGetConsumedLicensesUserBuilder builder() {
        return new GitHubGetConsumedLicensesUserBuilder();
    }

    public static GitHubGetConsumedLicensesUserBuilder builder(final GitHubGetConsumedLicensesUser from) {
        return new GitHubGetConsumedLicensesUserBuilder()
                .githubComLogin(from.githubComLogin())
                .githubComName(from.githubComName())
                .enterpriseServerUserIds(from.enterpriseServerUserIds())
                .githubComUser(from.githubComUser())
                .enterpriseServerUser(from.enterpriseServerUser())
                .visualStudioSubscriptionUser(from.visualStudioSubscriptionUser())
                .licenseType(from.licenseType())
                .githubComProfile(from.githubComProfile())
                .githubComMemberRoles(from.githubComMemberRoles())
                .githubComEnterpriseRoles(from.githubComEnterpriseRoles())
                .githubComVerifiedDomainEmails(from.githubComVerifiedDomainEmails())
                .githubComSamlNameId(from.githubComSamlNameId())
                .githubComOrgsWithPendingInvites(from.githubComOrgsWithPendingInvites())
                .githubComTwoFactorAuth(from.githubComTwoFactorAuth())
                .enterpriseServerEmails(from.enterpriseServerEmails())
                .visualStudioLicenseStatus(from.visualStudioLicenseStatus())
                .visualStudioSubscriptionEmail(from.visualStudioSubscriptionEmail())
                .totalUserAccounts(from.totalUserAccounts());
    }

    public GitHubGetConsumedLicensesUserBuilder githubComLogin(final String githubComLogin) {
        this.githubComLogin = githubComLogin;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder githubComName(final String githubComName) {
        this.githubComName = githubComName;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder enterpriseServerUserIds(final List<String> enterpriseServerUserIds) {
        this.enterpriseServerUserIds = enterpriseServerUserIds;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder githubComUser(final Boolean githubComUser) {
        this.githubComUser = githubComUser;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder enterpriseServerUser(final Boolean enterpriseServerUser) {
        this.enterpriseServerUser = enterpriseServerUser;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder visualStudioSubscriptionUser(final Boolean visualStudioSubscriptionUser) {
        this.visualStudioSubscriptionUser = visualStudioSubscriptionUser;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder licenseType(final String licenseType) {
        this.licenseType = licenseType;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder githubComProfile(final String githubComProfile) {
        this.githubComProfile = githubComProfile;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder githubComMemberRoles(final List<String> githubComMemberRoles) {
        this.githubComMemberRoles = githubComMemberRoles;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder githubComEnterpriseRoles(final List<String> githubComEnterpriseRoles) {
        this.githubComEnterpriseRoles = githubComEnterpriseRoles;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder githubComVerifiedDomainEmails(final List<String> githubComVerifiedDomainEmails) {
        this.githubComVerifiedDomainEmails = githubComVerifiedDomainEmails;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder githubComSamlNameId(final String githubComSamlNameId) {
        this.githubComSamlNameId = githubComSamlNameId;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder githubComOrgsWithPendingInvites(final List<String> githubComOrgsWithPendingInvites) {
        this.githubComOrgsWithPendingInvites = githubComOrgsWithPendingInvites;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder githubComTwoFactorAuth(final Boolean githubComTwoFactorAuth) {
        this.githubComTwoFactorAuth = githubComTwoFactorAuth;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder enterpriseServerEmails(final List<String> enterpriseServerEmails) {
        this.enterpriseServerEmails = enterpriseServerEmails;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder visualStudioLicenseStatus(final String visualStudioLicenseStatus) {
        this.visualStudioLicenseStatus = visualStudioLicenseStatus;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder visualStudioSubscriptionEmail(final String visualStudioSubscriptionEmail) {
        this.visualStudioSubscriptionEmail = visualStudioSubscriptionEmail;
        return this;
    }

    public GitHubGetConsumedLicensesUserBuilder totalUserAccounts(final Integer totalUserAccounts) {
        this.totalUserAccounts = totalUserAccounts;
        return this;
    }

    public GitHubGetConsumedLicensesUser build() {
        return new GitHubGetConsumedLicensesUser(githubComLogin, githubComName, enterpriseServerUserIds, githubComUser, enterpriseServerUser, visualStudioSubscriptionUser, licenseType, githubComProfile, githubComMemberRoles, githubComEnterpriseRoles, githubComVerifiedDomainEmails, githubComSamlNameId, githubComOrgsWithPendingInvites, githubComTwoFactorAuth, enterpriseServerEmails, visualStudioLicenseStatus, visualStudioSubscriptionEmail, totalUserAccounts);
    }
}
