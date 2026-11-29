package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubGlobalAdvisoryTypeTest extends AbstractOpenStringEnumTest<GitHubGlobalAdvisoryType> {

    GitHubGlobalAdvisoryTypeTest() {
        super(
                GitHubGlobalAdvisoryType.class,
                GitHubGlobalAdvisoryType::of,
                GitHubGlobalAdvisoryType::value,
                "unknown-value",
                GitHubGlobalAdvisoryType.UNRECOGNIZED);
    }
}
