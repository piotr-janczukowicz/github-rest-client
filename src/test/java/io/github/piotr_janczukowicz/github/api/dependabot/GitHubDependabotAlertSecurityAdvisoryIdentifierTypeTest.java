package io.github.piotr_janczukowicz.github.api.dependabot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubDependabotAlertSecurityAdvisoryIdentifierTypeTest
        extends AbstractOpenStringEnumTest<GitHubDependabotAlertSecurityAdvisoryIdentifierType> {

    GitHubDependabotAlertSecurityAdvisoryIdentifierTypeTest() {
        super(
                GitHubDependabotAlertSecurityAdvisoryIdentifierType.class,
                GitHubDependabotAlertSecurityAdvisoryIdentifierType::of,
                GitHubDependabotAlertSecurityAdvisoryIdentifierType::value,
                "unknown-value",
                GitHubDependabotAlertSecurityAdvisoryIdentifierType.UNRECOGNIZED);
    }
}
