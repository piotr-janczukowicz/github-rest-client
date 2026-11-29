package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubManageSettingsLdap(
        @Nullable String host,
        @Nullable Integer port,
        @Nullable List<String> base,
        @Nullable String uid,
        @Nullable String bindDn,
        @Nullable String password,
        @Nullable String method,
        @Nullable String searchStrategy,
        @Nullable List<String> userGroups,
        @Nullable String adminGroup,
        @Nullable Boolean virtualAttributeEnabled,
        @Nullable Boolean recursiveGroupSearch,
        @Nullable Boolean posixSupport,
        @Nullable Boolean userSyncEmails,
        @Nullable Boolean userSyncKeys,
        @Nullable Integer userSyncInterval,
        @Nullable Integer teamSyncInterval,
        @Nullable Boolean syncEnabled,
        @Nullable GitHubManageSettingsLdapReconciliation reconciliation,
        @Nullable GitHubManageSettingsLdapProfile profile) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitHubManageSettingsLdap[host=" + host + ", port=" + port + ", base=" + base + ", uid=" + uid
                + ", bindDn=" + bindDn + ", password=<redacted>, method=" + method + ", searchStrategy="
                + searchStrategy + ", userGroups=" + userGroups + ", adminGroup=" + adminGroup
                + ", virtualAttributeEnabled=" + virtualAttributeEnabled + ", recursiveGroupSearch="
                + recursiveGroupSearch + ", posixSupport=" + posixSupport + ", userSyncEmails=" + userSyncEmails
                + ", userSyncKeys=" + userSyncKeys + ", userSyncInterval=" + userSyncInterval + ", teamSyncInterval="
                + teamSyncInterval + ", syncEnabled=" + syncEnabled + ", reconciliation=" + reconciliation
                + ", profile=" + profile + "]";
    }
}
