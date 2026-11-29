package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListIssuesFilterKindTest extends AbstractClosedStringEnumTest<GitHubListIssuesFilterKind> {

    GitHubListIssuesFilterKindTest() {
        super(
                GitHubListIssuesFilterKind.class,
                GitHubListIssuesFilterKind::of,
                GitHubListIssuesFilterKind::value,
                "unknown-value");
    }
}
