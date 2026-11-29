package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDependencyRelationshipTest extends AbstractClosedStringEnumTest<GitHubDependencyRelationship> {

    GitHubDependencyRelationshipTest() {
        super(
                GitHubDependencyRelationship.class,
                GitHubDependencyRelationship::of,
                GitHubDependencyRelationship::value,
                "unknown-value");
    }
}
