package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubOrganizationRolesPage(
        @Nullable Integer totalCount, @Nullable List<GitHubOrganizationRole> roles) {}
