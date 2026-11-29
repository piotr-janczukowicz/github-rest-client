package io.github.piotr_janczukowicz.github.api.codesecurity;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCodeScanningRunnerTypeTest extends AbstractOpenStringEnumTest<GitHubCodeScanningRunnerType> {

    GitHubCodeScanningRunnerTypeTest() {
        super(
                GitHubCodeScanningRunnerType.class,
                GitHubCodeScanningRunnerType::of,
                GitHubCodeScanningRunnerType::value,
                "unknown-value",
                GitHubCodeScanningRunnerType.UNRECOGNIZED);
    }
}
