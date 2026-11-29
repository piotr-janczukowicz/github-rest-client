package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageChecksResultIndicatorTest extends AbstractOpenStringEnumTest<GitHubManageChecksResultIndicator> {

    GitHubManageChecksResultIndicatorTest() {
        super(
                GitHubManageChecksResultIndicator.class,
                GitHubManageChecksResultIndicator::of,
                GitHubManageChecksResultIndicator::value,
                "unknown-value",
                GitHubManageChecksResultIndicator.UNRECOGNIZED);
    }
}
