package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubBypassResponseStatusTest extends AbstractOpenStringEnumTest<GitHubBypassResponseStatus> {

    GitHubBypassResponseStatusTest() {
        super(
                GitHubBypassResponseStatus.class,
                GitHubBypassResponseStatus::of,
                GitHubBypassResponseStatus::value,
                "unknown-value",
                GitHubBypassResponseStatus.UNRECOGNIZED);
    }
}
