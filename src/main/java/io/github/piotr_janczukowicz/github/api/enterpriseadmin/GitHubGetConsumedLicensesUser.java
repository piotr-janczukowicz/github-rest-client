package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubGetConsumedLicensesUser(
        @Nullable String githubComLogin,
        @Nullable String githubComName,
        @Nullable List<String> enterpriseServerUserIds,
        @Nullable Boolean githubComUser,
        @Nullable Boolean enterpriseServerUser,
        @Nullable Boolean visualStudioSubscriptionUser,
        @Nullable String licenseType,
        @Nullable String githubComProfile,
        @Nullable List<String> githubComMemberRoles,
        @Nullable List<String> githubComEnterpriseRoles,
        @Nullable List<String> githubComVerifiedDomainEmails,
        @Nullable String githubComSamlNameId,
        @Nullable List<String> githubComOrgsWithPendingInvites,
        @Nullable Boolean githubComTwoFactorAuth,
        @Nullable List<String> enterpriseServerEmails,
        @Nullable String visualStudioLicenseStatus,
        @Nullable String visualStudioSubscriptionEmail,
        @Nullable Integer totalUserAccounts) {}
