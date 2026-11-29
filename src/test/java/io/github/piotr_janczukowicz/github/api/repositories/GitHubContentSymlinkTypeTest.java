package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubContentSymlinkTypeTest extends AbstractOpenStringEnumTest<GitHubContentSymlinkType> {

    GitHubContentSymlinkTypeTest() {
        super(
                GitHubContentSymlinkType.class,
                GitHubContentSymlinkType::of,
                GitHubContentSymlinkType::value,
                "unknown-value",
                GitHubContentSymlinkType.UNRECOGNIZED);
    }
}
