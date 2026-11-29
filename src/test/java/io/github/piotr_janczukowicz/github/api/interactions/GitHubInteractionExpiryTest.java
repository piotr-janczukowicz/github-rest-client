package io.github.piotr_janczukowicz.github.api.interactions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubInteractionExpiryTest extends AbstractClosedStringEnumTest<GitHubInteractionExpiry> {

    GitHubInteractionExpiryTest() {
        super(
                GitHubInteractionExpiry.class,
                GitHubInteractionExpiry::of,
                GitHubInteractionExpiry::value,
                "unknown-value");
    }
}
