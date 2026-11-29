package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseRulesetConditionsOrganizationNameTargetTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationNameIsNull() {
        final GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder builder =
                GitHubEnterpriseRulesetConditionsOrganizationNameTargetBuilder.builder(
                                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationNameTarget())
                        .organizationName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationName");
    }
}
