package io.github.piotr_janczukowicz.github.api.scim;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubScimUserListBuilder {

    private List<String> schemas;
    private int totalResults;
    private int itemsPerPage;
    private int startIndex;
    private List<GitHubScimUser> resources;

    private GitHubScimUserListBuilder() {}

    public static GitHubScimUserListBuilder builder() {
        return new GitHubScimUserListBuilder();
    }

    public static GitHubScimUserListBuilder builder(final GitHubScimUserList from) {
        return new GitHubScimUserListBuilder()
                .schemas(from.schemas())
                .totalResults(from.totalResults())
                .itemsPerPage(from.itemsPerPage())
                .startIndex(from.startIndex())
                .resources(from.resources());
    }

    public GitHubScimUserListBuilder schemas(final List<String> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubScimUserListBuilder totalResults(final int totalResults) {
        this.totalResults = totalResults;
        return this;
    }

    public GitHubScimUserListBuilder itemsPerPage(final int itemsPerPage) {
        this.itemsPerPage = itemsPerPage;
        return this;
    }

    public GitHubScimUserListBuilder startIndex(final int startIndex) {
        this.startIndex = startIndex;
        return this;
    }

    public GitHubScimUserListBuilder resources(final List<GitHubScimUser> resources) {
        this.resources = resources;
        return this;
    }

    public GitHubScimUserList build() {
        return new GitHubScimUserList(schemas, totalResults, itemsPerPage, startIndex, resources);
    }
}
