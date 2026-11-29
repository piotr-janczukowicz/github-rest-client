package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubProjectItemContentTypeTest extends AbstractOpenStringEnumTest<GitHubProjectItemContentType> {

    GitHubProjectItemContentTypeTest() {
        super(
                GitHubProjectItemContentType.class,
                GitHubProjectItemContentType::of,
                GitHubProjectItemContentType::value,
                "unknown-value",
                GitHubProjectItemContentType.UNRECOGNIZED);
    }
}
