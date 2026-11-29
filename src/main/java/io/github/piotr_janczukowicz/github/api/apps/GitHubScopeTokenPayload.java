package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubAppPermissions;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubScopeTokenPayload(
        String accessToken,
        @Nullable String target,
        @Nullable Long targetId,
        @Nullable List<String> repositories,
        @Nullable List<Long> repositoryIds,
        @Nullable GitHubAppPermissions permissions) {
    public GitHubScopeTokenPayload {
        requireNonNull(accessToken, "accessToken");
        repositories = ListUtils.copy(repositories);
        repositoryIds = ListUtils.copy(repositoryIds);
        if (target == null && targetId == null) {
            throw new IllegalArgumentException("at least one of target or targetId is required");
        }
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code accessToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubScopeTokenPayload[accessToken=<redacted>, target=" + target + ", targetId=" + targetId
                + ", repositories=" + repositories + ", repositoryIds=" + repositoryIds + ", permissions=" + permissions
                + "]";
    }
}
