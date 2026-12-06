package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubBranchRestrictionPolicyAppPermissions(
        @Nullable String metadata,
        @Nullable String contents,
        @Nullable String issues,
        @Nullable String singleFile) {}
