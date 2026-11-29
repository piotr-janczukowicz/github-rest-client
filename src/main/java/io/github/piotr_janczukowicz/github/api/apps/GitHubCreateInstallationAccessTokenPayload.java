package io.github.piotr_janczukowicz.github.api.apps;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.common.GitHubAppPermissions;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubCreateInstallationAccessTokenPayload(
        @Nullable List<String> repositories,
        @Nullable List<Long> repositoryIds,
        @Nullable GitHubAppPermissions permissions) {
    public GitHubCreateInstallationAccessTokenPayload {
        repositories = ListUtils.copy(repositories);
        repositoryIds = ListUtils.copy(repositoryIds);
    }
}
