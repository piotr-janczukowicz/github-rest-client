package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeSecurityAdvancedSecurityTest extends AbstractOpenStringEnumTest<GitHubCodeSecurityAdvancedSecurity> {

    GitHubCodeSecurityAdvancedSecurityTest() {
        super(
                GitHubCodeSecurityAdvancedSecurity.class,
                GitHubCodeSecurityAdvancedSecurity::of,
                GitHubCodeSecurityAdvancedSecurity::value,
                "unknown-value",
                GitHubCodeSecurityAdvancedSecurity.UNRECOGNIZED);
    }
}
