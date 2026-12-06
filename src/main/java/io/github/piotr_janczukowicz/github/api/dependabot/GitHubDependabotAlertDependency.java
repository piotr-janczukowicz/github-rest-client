package io.github.piotr_janczukowicz.github.api.dependabot;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubDependabotAlertDependency(
        @JsonProperty("package") @Nullable GitHubDependabotAlertPackage packageValue,
        @Nullable String manifestPath,
        @Nullable String versionRequirement,
        @Nullable GitHubDependabotAlertDependencyScope scope,
        @Nullable GitHubDependabotAlertDependencyRelationship relationship) {}
