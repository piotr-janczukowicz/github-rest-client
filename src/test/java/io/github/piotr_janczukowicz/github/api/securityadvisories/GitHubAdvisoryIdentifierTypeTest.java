package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubAdvisoryIdentifierTypeTest extends AbstractOpenStringEnumTest<GitHubAdvisoryIdentifierType> {

    GitHubAdvisoryIdentifierTypeTest() {
        super(
                GitHubAdvisoryIdentifierType.class,
                GitHubAdvisoryIdentifierType::of,
                GitHubAdvisoryIdentifierType::value,
                "unknown-value",
                GitHubAdvisoryIdentifierType.UNRECOGNIZED);
    }
}
