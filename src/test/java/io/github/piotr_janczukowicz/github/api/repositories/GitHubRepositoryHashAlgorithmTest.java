package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryHashAlgorithmTest extends AbstractOpenStringEnumTest<GitHubRepositoryHashAlgorithm> {

    GitHubRepositoryHashAlgorithmTest() {
        super(
                GitHubRepositoryHashAlgorithm.class,
                GitHubRepositoryHashAlgorithm::of,
                GitHubRepositoryHashAlgorithm::value,
                "unknown-value",
                GitHubRepositoryHashAlgorithm.UNRECOGNIZED);
    }
}
