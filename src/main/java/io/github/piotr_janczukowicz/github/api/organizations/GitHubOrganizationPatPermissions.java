package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubOrganizationPatPermissions(
        @Nullable Map<String, String> organization,
        @Nullable Map<String, String> repository,
        @Nullable Map<String, String> other) {}
