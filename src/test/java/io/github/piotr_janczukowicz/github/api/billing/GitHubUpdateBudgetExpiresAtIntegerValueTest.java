package io.github.piotr_janczukowicz.github.api.billing;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitHubUpdateBudgetExpiresAtIntegerValueTest
        extends AbstractClosedEnumTest<GitHubUpdateBudgetExpiresAtIntegerValue, Integer> {

    GitHubUpdateBudgetExpiresAtIntegerValueTest() {
        super(
                GitHubUpdateBudgetExpiresAtIntegerValue.class,
                GitHubUpdateBudgetExpiresAtIntegerValue::of,
                GitHubUpdateBudgetExpiresAtIntegerValue::value,
                -12_345);
    }
}
