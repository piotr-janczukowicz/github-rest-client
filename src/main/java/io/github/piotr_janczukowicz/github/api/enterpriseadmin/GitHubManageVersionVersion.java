package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GitHubSchemaPatterns;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubManageVersionVersion(
        @Nullable String version,
        @Nullable GitHubManageVersionVersionPlatform platform,
        @Nullable String buildId,
        @Nullable LocalDate buildDate) {
    public GitHubManageVersionVersion {
        requireMatches(version, GitHubSchemaPatterns.GHES_VERSION, "version");
        requireMatches(buildId, GitHubSchemaPatterns.GHES_BUILD_ID, "buildId");
    }
}
