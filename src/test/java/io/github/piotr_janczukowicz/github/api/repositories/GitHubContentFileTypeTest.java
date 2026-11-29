package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubContentFileTypeTest extends AbstractOpenStringEnumTest<GitHubContentFileType> {

    GitHubContentFileTypeTest() {
        super(
                GitHubContentFileType.class,
                GitHubContentFileType::of,
                GitHubContentFileType::value,
                "unknown-value",
                GitHubContentFileType.UNRECOGNIZED);
    }
}
