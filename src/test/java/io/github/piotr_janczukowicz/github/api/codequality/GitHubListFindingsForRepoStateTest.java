package io.github.piotr_janczukowicz.github.api.codequality;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListFindingsForRepoStateTest extends AbstractClosedStringEnumTest<GitHubListFindingsForRepoState> {

    GitHubListFindingsForRepoStateTest() {
        super(
                GitHubListFindingsForRepoState.class,
                GitHubListFindingsForRepoState::of,
                GitHubListFindingsForRepoState::value,
                "unknown-value");
    }
}
