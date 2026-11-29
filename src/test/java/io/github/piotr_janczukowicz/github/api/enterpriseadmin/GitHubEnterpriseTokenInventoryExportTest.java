package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseTokenInventoryExportTest {

    @Test
    void constructor_shouldRefuseNull_whenExportIdIsNull() {
        final GitHubEnterpriseTokenInventoryExportBuilder builder = GitHubEnterpriseTokenInventoryExportBuilder.builder(
                        EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryExport())
                .exportId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("exportId");
    }

    @Test
    void constructor_shouldRefuseNull_whenStatusIsNull() {
        final GitHubEnterpriseTokenInventoryExportBuilder builder = GitHubEnterpriseTokenInventoryExportBuilder.builder(
                        EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryExport())
                .status(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("status");
    }
}
