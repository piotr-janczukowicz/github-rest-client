package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeSecurityTargetTypeTest extends AbstractOpenStringEnumTest<GitHubCodeSecurityTargetType> {

    GitHubCodeSecurityTargetTypeTest() {
        super(
                GitHubCodeSecurityTargetType.class,
                GitHubCodeSecurityTargetType::of,
                GitHubCodeSecurityTargetType::value,
                "unknown-value",
                GitHubCodeSecurityTargetType.UNRECOGNIZED);
    }
}
