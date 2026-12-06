package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
public record GitHubManageSystemRequirementsNode(
        @Nullable String hostname,
        @Nullable GitHubManageChecksResultIndicator status,
        @Nullable List<GitHubManageSystemRequirementsNodeRolesStatus> rolesStatus) {}
