package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubTeamsApi {

    private final LazyValue<GitHubTeamApi> team;
    private final LazyValue<GitHubTeamsExternalGroupsApi> externalGroups;
    private final LazyValue<GitHubTeamsMembersApi> members;
    private final LazyValue<GitHubTeamSyncApi> teamSync;

    public GitHubTeamsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.team = new LazyValue<>(() -> new GitHubTeamApi(caller));
        this.externalGroups = new LazyValue<>(() -> new GitHubTeamsExternalGroupsApi(caller));
        this.members = new LazyValue<>(() -> new GitHubTeamsMembersApi(caller));
        this.teamSync = new LazyValue<>(() -> new GitHubTeamSyncApi(caller));
    }

    public GitHubTeamApi team() {
        return team.get();
    }

    public GitHubTeamsExternalGroupsApi externalGroups() {
        return externalGroups.get();
    }

    public GitHubTeamsMembersApi members() {
        return members.get();
    }

    public GitHubTeamSyncApi teamSync() {
        return teamSync.get();
    }
}
