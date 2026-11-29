package io.github.piotr_janczukowicz.github.api.reactions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubReleaseReactionContentTest extends AbstractClosedStringEnumTest<GitHubReleaseReactionContent> {

    GitHubReleaseReactionContentTest() {
        super(
                GitHubReleaseReactionContent.class,
                GitHubReleaseReactionContent::of,
                GitHubReleaseReactionContent::value,
                "unknown-value");
    }
}
