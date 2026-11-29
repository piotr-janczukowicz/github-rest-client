package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageVersionVersionPlatformTest extends AbstractOpenStringEnumTest<GitHubManageVersionVersionPlatform> {

    GitHubManageVersionVersionPlatformTest() {
        super(
                GitHubManageVersionVersionPlatform.class,
                GitHubManageVersionVersionPlatform::of,
                GitHubManageVersionVersionPlatform::value,
                "unknown-value",
                GitHubManageVersionVersionPlatform.UNRECOGNIZED);
    }
}
