package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitHubUpdateBudgetOrgExpiresAtIntegerValueTest
        extends AbstractClosedEnumTest<GitHubUpdateBudgetOrgExpiresAtIntegerValue, Integer> {

    GitHubUpdateBudgetOrgExpiresAtIntegerValueTest() {
        super(
                GitHubUpdateBudgetOrgExpiresAtIntegerValue.class,
                GitHubUpdateBudgetOrgExpiresAtIntegerValue::of,
                GitHubUpdateBudgetOrgExpiresAtIntegerValue::value,
                -12_345);
    }
}
