package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyTest {

    @Test
    void constructor_shouldCopyInclude_whenSourceChanges() {
        final List<GitHubEnterpriseRulesetConditionsOrganizationPropertySpec> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertySpec()));
        final GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty value =
                GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder.builder(
                                CommonCatalogFixtures
                                        .enterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty())
                        .include(source)
                        .build();

        source.clear();

        assertThat(value.include())
                .isEqualTo(List.of(CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertySpec()));
    }

    @Test
    void constructor_shouldCopyExclude_whenSourceChanges() {
        final List<GitHubEnterpriseRulesetConditionsOrganizationPropertySpec> source =
                new ArrayList<>(List.of(CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertySpec()));
        final GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty value =
                GitHubEnterpriseRulesetConditionsOrganizationPropertyTargetOrganizationPropertyBuilder.builder(
                                CommonCatalogFixtures
                                        .enterpriseRulesetConditionsOrganizationPropertyTargetOrganizationProperty())
                        .exclude(source)
                        .build();

        source.clear();

        assertThat(value.exclude())
                .isEqualTo(List.of(CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationPropertySpec()));
    }
}
