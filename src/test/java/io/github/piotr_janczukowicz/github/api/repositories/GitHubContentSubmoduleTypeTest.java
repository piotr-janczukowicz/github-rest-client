package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubContentSubmoduleTypeTest extends AbstractOpenStringEnumTest<GitHubContentSubmoduleType> {

    GitHubContentSubmoduleTypeTest() {
        super(
                GitHubContentSubmoduleType.class,
                GitHubContentSubmoduleType::of,
                GitHubContentSubmoduleType::value,
                "unknown-value",
                GitHubContentSubmoduleType.UNRECOGNIZED);
    }
}
