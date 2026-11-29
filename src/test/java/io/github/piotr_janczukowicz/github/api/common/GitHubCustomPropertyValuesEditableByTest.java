package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCustomPropertyValuesEditableByTest
        extends AbstractOpenStringEnumTest<GitHubCustomPropertyValuesEditableBy> {

    GitHubCustomPropertyValuesEditableByTest() {
        super(
                GitHubCustomPropertyValuesEditableBy.class,
                GitHubCustomPropertyValuesEditableBy::of,
                GitHubCustomPropertyValuesEditableBy::value,
                "unknown-value",
                GitHubCustomPropertyValuesEditableBy.UNRECOGNIZED);
    }
}
