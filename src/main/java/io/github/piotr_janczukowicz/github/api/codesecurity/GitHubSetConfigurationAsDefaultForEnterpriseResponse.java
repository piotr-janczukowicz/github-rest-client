package io.github.piotr_janczukowicz.github.api.codesecurity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSetConfigurationAsDefaultForEnterpriseResponse(
        @Nullable GitHubDefaultForNewRepos defaultForNewRepos,
        @Nullable GitHubCodeSecurityConfiguration configuration) {}
