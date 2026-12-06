package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubScimEnterpriseGroupListBuilder {

    private List<GitHubScimEnterpriseGroupListSchemaUrn> schemas;
    private int totalResults;
    private List<GitHubScimEnterpriseGroupResponse> resources;
    private int startIndex;
    private int itemsPerPage;

    private GitHubScimEnterpriseGroupListBuilder() {}

    public static GitHubScimEnterpriseGroupListBuilder builder() {
        return new GitHubScimEnterpriseGroupListBuilder();
    }

    public static GitHubScimEnterpriseGroupListBuilder builder(final GitHubScimEnterpriseGroupList from) {
        return new GitHubScimEnterpriseGroupListBuilder()
                .schemas(from.schemas())
                .totalResults(from.totalResults())
                .resources(from.resources())
                .startIndex(from.startIndex())
                .itemsPerPage(from.itemsPerPage());
    }

    public GitHubScimEnterpriseGroupListBuilder schemas(final List<GitHubScimEnterpriseGroupListSchemaUrn> schemas) {
        this.schemas = schemas;
        return this;
    }

    public GitHubScimEnterpriseGroupListBuilder totalResults(final int totalResults) {
        this.totalResults = totalResults;
        return this;
    }

    public GitHubScimEnterpriseGroupListBuilder resources(final List<GitHubScimEnterpriseGroupResponse> resources) {
        this.resources = resources;
        return this;
    }

    public GitHubScimEnterpriseGroupListBuilder startIndex(final int startIndex) {
        this.startIndex = startIndex;
        return this;
    }

    public GitHubScimEnterpriseGroupListBuilder itemsPerPage(final int itemsPerPage) {
        this.itemsPerPage = itemsPerPage;
        return this;
    }

    public GitHubScimEnterpriseGroupList build() {
        return new GitHubScimEnterpriseGroupList(schemas, totalResults, resources, startIndex, itemsPerPage);
    }
}
