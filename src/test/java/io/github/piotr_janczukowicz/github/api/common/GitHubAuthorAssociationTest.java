package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAuthorAssociationTest extends AbstractOpenStringEnumTest<GitHubAuthorAssociation> {

    GitHubAuthorAssociationTest() {
        super(
                GitHubAuthorAssociation.class,
                GitHubAuthorAssociation::of,
                GitHubAuthorAssociation::value,
                "unknown-value",
                GitHubAuthorAssociation.UNRECOGNIZED);
    }
}
