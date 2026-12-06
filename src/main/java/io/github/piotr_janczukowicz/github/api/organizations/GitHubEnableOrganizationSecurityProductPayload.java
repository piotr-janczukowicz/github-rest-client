package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitHubEnableOrganizationSecurityProductPayload(
        @Nullable GitHubOrganizationSecurityProductQuerySuite querySuite) {}
