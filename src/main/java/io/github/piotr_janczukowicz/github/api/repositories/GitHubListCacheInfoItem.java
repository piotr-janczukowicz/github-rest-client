package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubListCacheInfoItem(String host, String location, GitHubListCacheInfoItemGit git) {
    public GitHubListCacheInfoItem {
        requireNonNull(host, "host");
        requireNonNull(location, "location");
        requireNonNull(git, "git");
    }
}
