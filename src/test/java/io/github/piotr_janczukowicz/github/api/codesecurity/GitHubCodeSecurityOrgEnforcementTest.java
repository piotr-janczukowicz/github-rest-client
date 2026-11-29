package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCodeSecurityOrgEnforcementTest extends AbstractClosedStringEnumTest<GitHubCodeSecurityOrgEnforcement> {

    GitHubCodeSecurityOrgEnforcementTest() {
        super(
                GitHubCodeSecurityOrgEnforcement.class,
                GitHubCodeSecurityOrgEnforcement::of,
                GitHubCodeSecurityOrgEnforcement::value,
                "unknown-value");
    }
}
