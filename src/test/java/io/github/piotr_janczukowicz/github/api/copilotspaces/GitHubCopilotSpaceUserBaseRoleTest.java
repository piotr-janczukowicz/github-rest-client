package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCopilotSpaceUserBaseRoleTest extends AbstractClosedStringEnumTest<GitHubCopilotSpaceUserBaseRole> {

    GitHubCopilotSpaceUserBaseRoleTest() {
        super(
                GitHubCopilotSpaceUserBaseRole.class,
                GitHubCopilotSpaceUserBaseRole::of,
                GitHubCopilotSpaceUserBaseRole::value,
                "unknown-value");
    }
}
