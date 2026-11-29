package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotSpaceResourceTypeTest extends AbstractOpenStringEnumTest<GitHubCopilotSpaceResourceType> {

    GitHubCopilotSpaceResourceTypeTest() {
        super(
                GitHubCopilotSpaceResourceType.class,
                GitHubCopilotSpaceResourceType::of,
                GitHubCopilotSpaceResourceType::value,
                "unknown-value",
                GitHubCopilotSpaceResourceType.UNRECOGNIZED);
    }
}
