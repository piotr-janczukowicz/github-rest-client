package io.github.piotr_janczukowicz.github.api.codespaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodespaceMachinePrebuildAvailabilityTest
        extends AbstractOpenStringEnumTest<GitHubCodespaceMachinePrebuildAvailability> {

    GitHubCodespaceMachinePrebuildAvailabilityTest() {
        super(
                GitHubCodespaceMachinePrebuildAvailability.class,
                GitHubCodespaceMachinePrebuildAvailability::of,
                GitHubCodespaceMachinePrebuildAvailability::value,
                "unknown-value",
                GitHubCodespaceMachinePrebuildAvailability.UNRECOGNIZED);
    }
}
