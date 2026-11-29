package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdatePreReceiveHookEnforcementForRepoEnforcementTest
        extends AbstractClosedStringEnumTest<GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement> {

    GitHubUpdatePreReceiveHookEnforcementForRepoEnforcementTest() {
        super(
                GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement.class,
                GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement::of,
                GitHubUpdatePreReceiveHookEnforcementForRepoEnforcement::value,
                "unknown-value");
    }
}
