package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubUserRoleValueTest extends AbstractOpenStringEnumTest<GitHubUserRoleValue> {

    GitHubUserRoleValueTest() {
        super(
                GitHubUserRoleValue.class,
                GitHubUserRoleValue::of,
                GitHubUserRoleValue::value,
                "unknown-value",
                GitHubUserRoleValue.UNRECOGNIZED);
    }
}
