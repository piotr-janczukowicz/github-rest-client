package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubScimEnterpriseGroupListTest {

    @Test
    void constructor_shouldRefuseNull_whenSchemasIsNull() {
        final GitHubScimEnterpriseGroupListBuilder builder = GitHubScimEnterpriseGroupListBuilder.builder(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseGroupList())
                .schemas(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("schemas");
    }

    @Test
    void constructor_shouldRefuseNull_whenResourcesIsNull() {
        final GitHubScimEnterpriseGroupListBuilder builder = GitHubScimEnterpriseGroupListBuilder.builder(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseGroupList())
                .resources(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("resources");
    }
}
