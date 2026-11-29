package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCostCenterPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateCostCenterPayloadBuilder builder = GitHubCreateCostCenterPayloadBuilder.builder(
                        BillingCatalogFixtures.createCostCenterPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubCreateCostCenterPayloadBuilder builder = GitHubCreateCostCenterPayloadBuilder.builder(
                        BillingCatalogFixtures.createCostCenterPayload())
                .name("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubCreateCostCenterPayloadBuilder builder = GitHubCreateCostCenterPayloadBuilder.builder(
                        BillingCatalogFixtures.createCostCenterPayload())
                .name("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
