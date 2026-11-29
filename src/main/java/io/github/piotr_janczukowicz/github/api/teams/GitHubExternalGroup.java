package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubExternalGroup(
        long groupId,
        String groupName,

        @Nullable Instant updatedAt,

        List<GitHubExternalGroupTeam> teams,
        List<GitHubExternalGroupMember> members) {
    public GitHubExternalGroup {
        requireNonNull(groupName, "groupName");
        requireNonNull(teams, "teams");
        requireNonNull(members, "members");
    }
}
