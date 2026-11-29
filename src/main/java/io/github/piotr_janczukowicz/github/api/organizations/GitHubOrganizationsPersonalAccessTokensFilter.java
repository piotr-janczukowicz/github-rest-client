package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOrganizationsPersonalAccessTokensFilter(
        @Nullable GitHubOrganizationPersonalAccessTokenSort sort,
        @Nullable GitHubDirection direction,
        @Nullable List<String> owner,
        @Nullable String repository,
        @Nullable String permission,
        @Nullable Instant lastUsedBefore,
        @Nullable Instant lastUsedAfter,
        @Nullable List<String> tokenId) {
    public GitHubOrganizationsPersonalAccessTokensFilter {
        owner = ListUtils.copy(requireSizeAtMost(owner, 10, "owner"));
        tokenId = ListUtils.copy(requireSizeAtMost(tokenId, 50, "tokenId"));
    }

    public static GitHubOrganizationsPersonalAccessTokensFilter empty() {
        return GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("sort", sort, GitHubOrganizationPersonalAccessTokenSort::value)
                .value("direction", direction, GitHubDirection::value)
                .repeated("owner[]", owner)
                .text("repository", repository)
                .text("permission", permission)
                .value("last_used_before", lastUsedBefore)
                .value("last_used_after", lastUsedAfter)
                .repeated("token_id[]", tokenId)
                .buildValues();
    }
}
