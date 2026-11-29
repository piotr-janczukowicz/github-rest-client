package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCopilotSpaceBaseRoleTest extends AbstractOpenStringEnumTest<GitHubCopilotSpaceBaseRole> {

    GitHubCopilotSpaceBaseRoleTest() {
        super(
                GitHubCopilotSpaceBaseRole.class,
                GitHubCopilotSpaceBaseRole::of,
                GitHubCopilotSpaceBaseRole::value,
                "unknown-value",
                GitHubCopilotSpaceBaseRole.UNRECOGNIZED);
    }
}
