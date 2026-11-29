package io.github.piotr_janczukowicz.github.api.collaborators;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCollaboratorAffiliationTest extends AbstractClosedStringEnumTest<GitHubCollaboratorAffiliation> {

    GitHubCollaboratorAffiliationTest() {
        super(
                GitHubCollaboratorAffiliation.class,
                GitHubCollaboratorAffiliation::of,
                GitHubCollaboratorAffiliation::value,
                "unknown-value");
    }
}
