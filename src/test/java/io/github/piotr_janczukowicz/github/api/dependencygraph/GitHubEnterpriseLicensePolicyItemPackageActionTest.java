package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseLicensePolicyItemPackageActionTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseLicensePolicyItemPackageAction> {

    GitHubEnterpriseLicensePolicyItemPackageActionTest() {
        super(
                GitHubEnterpriseLicensePolicyItemPackageAction.class,
                GitHubEnterpriseLicensePolicyItemPackageAction::of,
                GitHubEnterpriseLicensePolicyItemPackageAction::value,
                "unknown-value",
                GitHubEnterpriseLicensePolicyItemPackageAction.UNRECOGNIZED);
    }
}
