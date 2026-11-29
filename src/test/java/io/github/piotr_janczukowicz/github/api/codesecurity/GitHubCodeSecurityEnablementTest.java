package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeSecurityEnablementTest extends AbstractOpenStringEnumTest<GitHubCodeSecurityEnablement> {

    GitHubCodeSecurityEnablementTest() {
        super(
                GitHubCodeSecurityEnablement.class,
                GitHubCodeSecurityEnablement::of,
                GitHubCodeSecurityEnablement::value,
                "unknown-value",
                GitHubCodeSecurityEnablement.UNRECOGNIZED);
    }
}
