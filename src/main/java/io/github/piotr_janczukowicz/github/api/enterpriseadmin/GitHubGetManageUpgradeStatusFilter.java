package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.GhesVersions;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@GhesVersions(since = "3.22")
@RecordBuilder
public record GitHubGetManageUpgradeStatusFilter(
        @Nullable String uuid, @Nullable Boolean isVerbose) {
    public static GitHubGetManageUpgradeStatusFilter empty() {
        return GitHubGetManageUpgradeStatusFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("uuid", uuid)
                .value("is_verbose", isVerbose)
                .build();
    }
}
