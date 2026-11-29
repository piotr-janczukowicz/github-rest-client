package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubLdapMappingTeam(
        @Nullable String ldapDn,
        @Nullable Long id,
        @Nullable String nodeId,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable String name,
        @Nullable String slug,
        @Nullable String description,
        @Nullable String privacy,
        @Nullable String notificationSetting,
        @Nullable String permission,
        @Nullable String membersUrl,
        @Nullable String repositoriesUrl,
        @Nullable String type,
        @Nullable Long organizationId,
        @Nullable Long enterpriseId) {}
