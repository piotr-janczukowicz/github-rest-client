package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAuthenticatedUserReposTypeTest extends AbstractClosedStringEnumTest<GitHubAuthenticatedUserReposType> {

    GitHubAuthenticatedUserReposTypeTest() {
        super(
                GitHubAuthenticatedUserReposType.class,
                GitHubAuthenticatedUserReposType::of,
                GitHubAuthenticatedUserReposType::value,
                "unknown-value");
    }
}
