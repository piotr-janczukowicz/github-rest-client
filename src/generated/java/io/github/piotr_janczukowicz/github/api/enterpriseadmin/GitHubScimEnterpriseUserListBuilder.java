package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubScimEnterpriseUserListBuilder {

    private List<GitHubScimEnterpriseUserListSchemaUrn> schemas;
    private int totalResults;
    private List<GitHubScimEnterpriseUserResponse> resources;
    private int startIndex;
    private int itemsPerPage;

    private GitHubScimEnterpriseUserListBuilder() {}

    public static GitHubScimEnterpriseUserListBuilder builder() {
        return new GitHubScimEnterpriseUserListBuilder();
    }

    public static GitHubScimEnterpriseUserListBuilder builder(final GitHubScimEnterpriseUserList from) {
        return new GitHubScimEnterpriseUserListBuilder()
                .schemas(from.schemas())
                .totalResults(from.totalResults())
                .resources(from.resources())
                .startIndex(from.startIndex())
                .itemsPerPage(from.itemsPerPage());
    }

    public GitHubScimEnterpriseUserListBuilder schemas(final List<GitHubScimEnterpriseUserListSchemaUrn> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubScimEnterpriseUserListBuilder totalResults(final int totalResults) {
        this.totalResults = totalResults;
        return this;
    }

    public GitHubScimEnterpriseUserListBuilder resources(final List<GitHubScimEnterpriseUserResponse> resources) {
        this.resources = resources;
        return this;
    }

    public GitHubScimEnterpriseUserListBuilder startIndex(final int startIndex) {
        this.startIndex = startIndex;
        return this;
    }

    public GitHubScimEnterpriseUserListBuilder itemsPerPage(final int itemsPerPage) {
        this.itemsPerPage = itemsPerPage;
        return this;
    }

    public GitHubScimEnterpriseUserList build() {
        return new GitHubScimEnterpriseUserList(schemas, totalResults, resources, startIndex, itemsPerPage);
    }
}
