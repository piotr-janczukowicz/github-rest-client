package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubTeamsApi {

    private final LazyValue<GitHubTeamApi> team;
    private final LazyValue<GitHubTeamsMembersApi> members;
    private final LazyValue<GitHubTeamsExternalGroupsApi> externalGroups;
    private final LazyValue<GitHubTeamsTeamSyncApi> teamSync;

    public GitHubTeamsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.team = new LazyValue<>(() -> new GitHubTeamApi(caller));
        this.members = new LazyValue<>(() -> new GitHubTeamsMembersApi(caller));
        this.externalGroups = new LazyValue<>(() -> new GitHubTeamsExternalGroupsApi(caller));
        this.teamSync = new LazyValue<>(() -> new GitHubTeamsTeamSyncApi(caller));
    }

    public GitHubTeamApi team() {
        return team.get();
    }

    public GitHubTeamsMembersApi members() {
        return members.get();
    }

    public GitHubTeamsExternalGroupsApi externalGroups() {
        return externalGroups.get();
    }

    public GitHubTeamsTeamSyncApi teamSync() {
        return teamSync.get();
    }
}
