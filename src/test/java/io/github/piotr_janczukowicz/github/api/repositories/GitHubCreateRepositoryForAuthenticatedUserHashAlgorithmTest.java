package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateRepositoryForAuthenticatedUserHashAlgorithmTest
        extends AbstractClosedStringEnumTest<GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm> {

    GitHubCreateRepositoryForAuthenticatedUserHashAlgorithmTest() {
        super(
                GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm.class,
                GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm::of,
                GitHubCreateRepositoryForAuthenticatedUserHashAlgorithm::value,
                "unknown-value");
    }
}
