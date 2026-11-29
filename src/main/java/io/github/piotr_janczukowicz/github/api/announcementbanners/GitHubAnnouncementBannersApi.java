package io.github.piotr_janczukowicz.github.api.announcementbanners;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubAnnouncementBannersApi {

    private final LazyValue<GitHubAnnouncementBannersEnterprisesApi> enterprises;
    private final LazyValue<GitHubAnnouncementBannersOrganizationsApi> organizations;

    public GitHubAnnouncementBannersApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.enterprises = new LazyValue<>(() -> new GitHubAnnouncementBannersEnterprisesApi(caller));
        this.organizations = new LazyValue<>(() -> new GitHubAnnouncementBannersOrganizationsApi(caller));
    }

    public GitHubAnnouncementBannersEnterprisesApi enterprises() {
        return enterprises.get();
    }

    public GitHubAnnouncementBannersOrganizationsApi organizations() {
        return organizations.get();
    }
}
