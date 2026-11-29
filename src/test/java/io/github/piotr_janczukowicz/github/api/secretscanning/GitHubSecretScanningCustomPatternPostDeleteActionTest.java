package io.github.piotr_janczukowicz.github.api.secretscanning;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubSecretScanningCustomPatternPostDeleteActionTest
        extends AbstractClosedStringEnumTest<GitHubSecretScanningCustomPatternPostDeleteAction> {

    GitHubSecretScanningCustomPatternPostDeleteActionTest() {
        super(
                GitHubSecretScanningCustomPatternPostDeleteAction.class,
                GitHubSecretScanningCustomPatternPostDeleteAction::of,
                GitHubSecretScanningCustomPatternPostDeleteAction::value,
                "unknown-value");
    }
}
