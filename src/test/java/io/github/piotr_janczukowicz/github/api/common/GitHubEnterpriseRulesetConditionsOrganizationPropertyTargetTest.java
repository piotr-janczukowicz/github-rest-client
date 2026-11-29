package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationPropertyIsNull() {
        final GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder builder =
                GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetBuilder.builder(
                                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertyTarget())
                        .organizationProperty(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationProperty");
    }
}
