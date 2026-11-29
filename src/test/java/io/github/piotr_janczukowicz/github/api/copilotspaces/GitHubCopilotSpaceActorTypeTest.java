package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCopilotSpaceActorTypeTest extends AbstractClosedStringEnumTest<GitHubCopilotSpaceActorType> {

    GitHubCopilotSpaceActorTypeTest() {
        super(
                GitHubCopilotSpaceActorType.class,
                GitHubCopilotSpaceActorType::of,
                GitHubCopilotSpaceActorType::value,
                "unknown-value");
    }
}
