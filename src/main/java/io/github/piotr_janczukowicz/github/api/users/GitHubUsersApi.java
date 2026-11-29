package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubUsersApi {

    private final LazyValue<GitHubUserApi> user;
    private final LazyValue<GitHubUsersBlockingApi> blocking;
    private final LazyValue<GitHubUsersEmailsApi> emails;
    private final LazyValue<GitHubUsersFollowersApi> followers;
    private final LazyValue<GitHubUsersGpgKeysApi> gpgKeys;
    private final LazyValue<GitHubUsersIssueFieldsApi> issueFields;
    private final LazyValue<GitHubUsersIssueTypesApi> issueTypes;
    private final LazyValue<GitHubUsersKeysApi> keys;
    private final LazyValue<GitHubUsersSocialAccountsApi> socialAccounts;
    private final LazyValue<GitHubUsersSshSigningKeysApi> sshSigningKeys;
    private final LazyValue<GitHubUsersAttestationsApi> attestations;

    public GitHubUsersApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.user = new LazyValue<>(() -> new GitHubUserApi(caller));
        this.blocking = new LazyValue<>(() -> new GitHubUsersBlockingApi(caller));
        this.emails = new LazyValue<>(() -> new GitHubUsersEmailsApi(caller));
        this.followers = new LazyValue<>(() -> new GitHubUsersFollowersApi(caller));
        this.gpgKeys = new LazyValue<>(() -> new GitHubUsersGpgKeysApi(caller));
        this.issueFields = new LazyValue<>(() -> new GitHubUsersIssueFieldsApi(caller));
        this.issueTypes = new LazyValue<>(() -> new GitHubUsersIssueTypesApi(caller));
        this.keys = new LazyValue<>(() -> new GitHubUsersKeysApi(caller));
        this.socialAccounts = new LazyValue<>(() -> new GitHubUsersSocialAccountsApi(caller));
        this.sshSigningKeys = new LazyValue<>(() -> new GitHubUsersSshSigningKeysApi(caller));
        this.attestations = new LazyValue<>(() -> new GitHubUsersAttestationsApi(caller));
    }

    public GitHubUserApi user() {
        return user.get();
    }

    public GitHubUsersBlockingApi blocking() {
        return blocking.get();
    }

    public GitHubUsersEmailsApi emails() {
        return emails.get();
    }

    public GitHubUsersFollowersApi followers() {
        return followers.get();
    }

    public GitHubUsersGpgKeysApi gpgKeys() {
        return gpgKeys.get();
    }

    public GitHubUsersIssueFieldsApi issueFields() {
        return issueFields.get();
    }

    public GitHubUsersIssueTypesApi issueTypes() {
        return issueTypes.get();
    }

    public GitHubUsersKeysApi keys() {
        return keys.get();
    }

    public GitHubUsersSocialAccountsApi socialAccounts() {
        return socialAccounts.get();
    }

    public GitHubUsersSshSigningKeysApi sshSigningKeys() {
        return sshSigningKeys.get();
    }

    public GitHubUsersAttestationsApi attestations() {
        return attestations.get();
    }
}
