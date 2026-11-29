package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdTest {

    @Test
    void constructor_shouldCopyOrganizationIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationId value =
                GitHubEnterpriseRulesetConditionsOrganizationIdTargetOrganizationIdBuilder.builder(
                                CommonCatalogFixtures.enterpriseRulesetConditionsOrganizationIdTargetOrganizationId())
                        .organizationIds(source)
                        .build();

        source.clear();

        assertThat(value.organizationIds()).isEqualTo(List.of(1L));
    }
}
