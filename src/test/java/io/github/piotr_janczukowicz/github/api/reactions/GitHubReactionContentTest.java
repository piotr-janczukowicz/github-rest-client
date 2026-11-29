package io.github.piotr_janczukowicz.github.api.reactions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubReactionContentTest extends AbstractOpenStringEnumTest<GitHubReactionContent> {

    GitHubReactionContentTest() {
        super(
                GitHubReactionContent.class,
                GitHubReactionContent::of,
                GitHubReactionContent::value,
                "unknown-value",
                GitHubReactionContent.UNRECOGNIZED);
    }
}
