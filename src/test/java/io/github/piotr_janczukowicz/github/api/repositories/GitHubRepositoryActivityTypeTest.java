package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryActivityTypeTest extends AbstractOpenStringEnumTest<GitHubRepositoryActivityType> {

    GitHubRepositoryActivityTypeTest() {
        super(
                GitHubRepositoryActivityType.class,
                GitHubRepositoryActivityType::of,
                GitHubRepositoryActivityType::value,
                "unknown-value",
                GitHubRepositoryActivityType.UNRECOGNIZED);
    }
}
