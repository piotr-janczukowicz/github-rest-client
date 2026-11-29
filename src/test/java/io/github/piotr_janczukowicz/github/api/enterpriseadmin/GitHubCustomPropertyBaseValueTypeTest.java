package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCustomPropertyBaseValueTypeTest extends AbstractOpenStringEnumTest<GitHubCustomPropertyBaseValueType> {

    GitHubCustomPropertyBaseValueTypeTest() {
        super(
                GitHubCustomPropertyBaseValueType.class,
                GitHubCustomPropertyBaseValueType::of,
                GitHubCustomPropertyBaseValueType::value,
                "unknown-value",
                GitHubCustomPropertyBaseValueType.UNRECOGNIZED);
    }
}
