package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTokenInventoryItemEffectiveAccessStateTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTokenInventoryItemEffectiveAccessState> {

    GitHubEnterpriseTokenInventoryItemEffectiveAccessStateTest() {
        super(
                GitHubEnterpriseTokenInventoryItemEffectiveAccessState.class,
                GitHubEnterpriseTokenInventoryItemEffectiveAccessState::of,
                GitHubEnterpriseTokenInventoryItemEffectiveAccessState::value,
                "unknown-value",
                GitHubEnterpriseTokenInventoryItemEffectiveAccessState.UNRECOGNIZED);
    }
}
