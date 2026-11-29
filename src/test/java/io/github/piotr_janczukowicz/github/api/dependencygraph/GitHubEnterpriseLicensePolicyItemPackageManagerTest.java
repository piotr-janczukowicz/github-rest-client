package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseLicensePolicyItemPackageManagerTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseLicensePolicyItemPackageManager> {

    GitHubEnterpriseLicensePolicyItemPackageManagerTest() {
        super(
                GitHubEnterpriseLicensePolicyItemPackageManager.class,
                GitHubEnterpriseLicensePolicyItemPackageManager::of,
                GitHubEnterpriseLicensePolicyItemPackageManager::value,
                "unknown-value",
                GitHubEnterpriseLicensePolicyItemPackageManager.UNRECOGNIZED);
    }
}
