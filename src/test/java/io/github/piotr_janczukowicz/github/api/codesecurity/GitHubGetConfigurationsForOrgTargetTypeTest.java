package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubGetConfigurationsForOrgTargetTypeTest
        extends AbstractClosedStringEnumTest<GitHubGetConfigurationsForOrgTargetType> {

    GitHubGetConfigurationsForOrgTargetTypeTest() {
        super(
                GitHubGetConfigurationsForOrgTargetType.class,
                GitHubGetConfigurationsForOrgTargetType::of,
                GitHubGetConfigurationsForOrgTargetType::value,
                "unknown-value");
    }
}
