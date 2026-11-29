package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertDependencyRelationshipTest
        extends AbstractOpenStringEnumTest<GitHubDependabotAlertDependencyRelationship> {

    GitHubDependabotAlertDependencyRelationshipTest() {
        super(
                GitHubDependabotAlertDependencyRelationship.class,
                GitHubDependabotAlertDependencyRelationship::of,
                GitHubDependabotAlertDependencyRelationship::value,
                "unknown-value",
                GitHubDependabotAlertDependencyRelationship.UNRECOGNIZED);
    }
}
