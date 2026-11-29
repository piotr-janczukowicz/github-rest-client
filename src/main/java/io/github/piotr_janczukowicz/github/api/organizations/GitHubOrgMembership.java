package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrgMembership(
        String url,
        GitHubOrgMembershipState state,
        GitHubOrgMembershipRole role,
        @Nullable Boolean directMembership,
        @Nullable List<String> enterpriseTeamsProvidingIndirectMembership,
        String organizationUrl,
        GitHubOrganizationSimple organization,
        @JsonInclude(JsonInclude.Include.ALWAYS) @Nullable GitHubSimpleUser user,
        @Nullable GitHubOrgMembershipPermissions permissions) {
    public GitHubOrgMembership {
        requireNonNull(url, "url");
        requireNonNull(state, "state");
        requireNonNull(role, "role");
        requireSizeAtMost(
                enterpriseTeamsProvidingIndirectMembership, 100, "enterpriseTeamsProvidingIndirectMembership");
        requireNonNull(organizationUrl, "organizationUrl");
        requireNonNull(organization, "organization");
    }
}
