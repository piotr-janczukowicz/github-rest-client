package io.github.piotr_janczukowicz.github.api.teams;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload(
        @Nullable List<GitHubCreateOrUpdateIdpGroupConnectionsInOrgGroup> groups) {
    public GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload {
        groups = ListUtils.copy(groups);
    }
}
