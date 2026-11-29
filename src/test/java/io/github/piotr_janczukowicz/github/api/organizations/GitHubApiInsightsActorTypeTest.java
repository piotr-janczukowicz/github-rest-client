package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubApiInsightsActorTypeTest extends AbstractClosedStringEnumTest<GitHubApiInsightsActorType> {

    GitHubApiInsightsActorTypeTest() {
        super(
                GitHubApiInsightsActorType.class,
                GitHubApiInsightsActorType::of,
                GitHubApiInsightsActorType::value,
                "unknown-value");
    }
}
