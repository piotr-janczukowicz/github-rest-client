package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAutoMergeMethodTest extends AbstractOpenStringEnumTest<GitHubAutoMergeMethod> {

    GitHubAutoMergeMethodTest() {
        super(
                GitHubAutoMergeMethod.class,
                GitHubAutoMergeMethod::of,
                GitHubAutoMergeMethod::value,
                "unknown-value",
                GitHubAutoMergeMethod.UNRECOGNIZED);
    }
}
