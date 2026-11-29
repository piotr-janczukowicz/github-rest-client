package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubChangeRepositoryAccessSelectionTest
        extends AbstractClosedStringEnumTest<GitHubChangeRepositoryAccessSelection> {

    GitHubChangeRepositoryAccessSelectionTest() {
        super(
                GitHubChangeRepositoryAccessSelection.class,
                GitHubChangeRepositoryAccessSelection::of,
                GitHubChangeRepositoryAccessSelection::value,
                "unknown-value");
    }
}
