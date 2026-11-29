package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeSecurityEnforcementTest extends AbstractOpenStringEnumTest<GitHubCodeSecurityEnforcement> {

    GitHubCodeSecurityEnforcementTest() {
        super(
                GitHubCodeSecurityEnforcement.class,
                GitHubCodeSecurityEnforcement::of,
                GitHubCodeSecurityEnforcement::value,
                "unknown-value",
                GitHubCodeSecurityEnforcement.UNRECOGNIZED);
    }
}
