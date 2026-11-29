package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDiscussionUserTypeTest extends AbstractOpenStringEnumTest<GitHubDiscussionUserType> {

    GitHubDiscussionUserTypeTest() {
        super(
                GitHubDiscussionUserType.class,
                GitHubDiscussionUserType::of,
                GitHubDiscussionUserType::value,
                "unknown-value",
                GitHubDiscussionUserType.UNRECOGNIZED);
    }
}
