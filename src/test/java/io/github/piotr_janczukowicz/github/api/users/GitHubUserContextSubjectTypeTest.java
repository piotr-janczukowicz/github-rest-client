package io.github.piotr_janczukowicz.github.api.users;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUserContextSubjectTypeTest extends AbstractClosedStringEnumTest<GitHubUserContextSubjectType> {

    GitHubUserContextSubjectTypeTest() {
        super(
                GitHubUserContextSubjectType.class,
                GitHubUserContextSubjectType::of,
                GitHubUserContextSubjectType::value,
                "unknown-value");
    }
}
