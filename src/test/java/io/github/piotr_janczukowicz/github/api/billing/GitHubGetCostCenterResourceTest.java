package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetCostCenterResourceTest {

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubGetCostCenterResourceBuilder builder = GitHubGetCostCenterResourceBuilder.builder(
                        BillingCatalogFixtures.getCostCenterResource())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubGetCostCenterResourceBuilder builder = GitHubGetCostCenterResourceBuilder.builder(
                        BillingCatalogFixtures.getCostCenterResource())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
