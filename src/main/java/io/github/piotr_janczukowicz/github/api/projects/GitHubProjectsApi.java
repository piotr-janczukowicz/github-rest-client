package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitHubProjectsApi {

    private final LazyValue<GitHubProjectApi> project;
    private final LazyValue<GitHubProjectsDraftsApi> drafts;
    private final LazyValue<GitHubProjectsFieldsApi> fields;
    private final LazyValue<GitHubProjectsItemsApi> items;
    private final LazyValue<GitHubProjectsViewsApi> views;

    public GitHubProjectsApi(final GitHubCaller caller) {
        requireNonNull(caller, "caller");
        this.project = new LazyValue<>(() -> new GitHubProjectApi(caller));
        this.drafts = new LazyValue<>(() -> new GitHubProjectsDraftsApi(caller));
        this.fields = new LazyValue<>(() -> new GitHubProjectsFieldsApi(caller));
        this.items = new LazyValue<>(() -> new GitHubProjectsItemsApi(caller));
        this.views = new LazyValue<>(() -> new GitHubProjectsViewsApi(caller));
    }

    public GitHubProjectApi project() {
        return project.get();
    }

    public GitHubProjectsDraftsApi drafts() {
        return drafts.get();
    }

    public GitHubProjectsFieldsApi fields() {
        return fields.get();
    }

    public GitHubProjectsItemsApi items() {
        return items.get();
    }

    public GitHubProjectsViewsApi views() {
        return views.get();
    }
}
