package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubEnterpriseTokenInventoryExportBuilder {

    private String exportId;
    private GitHubEnterpriseTokenInventoryExportStatus status;
    private String asOf;

    private GitHubEnterpriseTokenInventoryExportBuilder() {}

    public static GitHubEnterpriseTokenInventoryExportBuilder builder() {
        return new GitHubEnterpriseTokenInventoryExportBuilder();
    }

    public static GitHubEnterpriseTokenInventoryExportBuilder builder(final GitHubEnterpriseTokenInventoryExport from) {
        return new GitHubEnterpriseTokenInventoryExportBuilder()
                .exportId(from.exportId())
                .status(from.status())
                .asOf(from.asOf());
    }

    public GitHubEnterpriseTokenInventoryExportBuilder exportId(final String exportId) {
        this.exportId = exportId;
        return this;
    }

    public GitHubEnterpriseTokenInventoryExportBuilder status(final GitHubEnterpriseTokenInventoryExportStatus status) {
        this.status = status;
        return this;
    }

    public GitHubEnterpriseTokenInventoryExportBuilder asOf(final String asOf) {
        this.asOf = asOf;
        return this;
    }

    public GitHubEnterpriseTokenInventoryExport build() {
        return new GitHubEnterpriseTokenInventoryExport(exportId, status, asOf);
    }
}
