package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateResourceTypeTest extends AbstractClosedStringEnumTest<GitHubCreateResourceType> {

    GitHubCreateResourceTypeTest() {
        super(
                GitHubCreateResourceType.class,
                GitHubCreateResourceType::of,
                GitHubCreateResourceType::value,
                "unknown-value");
    }
}
