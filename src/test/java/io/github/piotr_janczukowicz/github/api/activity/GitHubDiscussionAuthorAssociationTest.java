package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDiscussionAuthorAssociationTest extends AbstractOpenStringEnumTest<GitHubDiscussionAuthorAssociation> {

    GitHubDiscussionAuthorAssociationTest() {
        super(
                GitHubDiscussionAuthorAssociation.class,
                GitHubDiscussionAuthorAssociation::of,
                GitHubDiscussionAuthorAssociation::value,
                "unknown-value",
                GitHubDiscussionAuthorAssociation.UNRECOGNIZED);
    }
}
