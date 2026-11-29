package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubBypassReviewerTypeTest extends AbstractOpenStringEnumTest<GitHubBypassReviewerType> {

    GitHubBypassReviewerTypeTest() {
        super(
                GitHubBypassReviewerType.class,
                GitHubBypassReviewerType::of,
                GitHubBypassReviewerType::value,
                "unknown-value",
                GitHubBypassReviewerType.UNRECOGNIZED);
    }
}
