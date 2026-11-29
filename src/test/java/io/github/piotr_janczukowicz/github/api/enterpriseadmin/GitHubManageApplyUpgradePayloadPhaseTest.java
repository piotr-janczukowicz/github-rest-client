package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubManageApplyUpgradePayloadPhaseTest
        extends AbstractClosedStringEnumTest<GitHubManageApplyUpgradePayloadPhase> {

    GitHubManageApplyUpgradePayloadPhaseTest() {
        super(
                GitHubManageApplyUpgradePayloadPhase.class,
                GitHubManageApplyUpgradePayloadPhase::of,
                GitHubManageApplyUpgradePayloadPhase::value,
                "unknown-value");
    }
}
