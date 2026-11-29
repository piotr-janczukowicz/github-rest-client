package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubListPublicKeysSortTest extends AbstractClosedStringEnumTest<GitHubListPublicKeysSort> {

    GitHubListPublicKeysSortTest() {
        super(
                GitHubListPublicKeysSort.class,
                GitHubListPublicKeysSort::of,
                GitHubListPublicKeysSort::value,
                "unknown-value");
    }
}
