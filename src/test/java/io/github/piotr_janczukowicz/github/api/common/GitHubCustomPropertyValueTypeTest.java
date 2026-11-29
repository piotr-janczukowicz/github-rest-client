package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCustomPropertyValueTypeTest extends AbstractOpenStringEnumTest<GitHubCustomPropertyValueType> {

    GitHubCustomPropertyValueTypeTest() {
        super(
                GitHubCustomPropertyValueType.class,
                GitHubCustomPropertyValueType::of,
                GitHubCustomPropertyValueType::value,
                "unknown-value",
                GitHubCustomPropertyValueType.UNRECOGNIZED);
    }
}
