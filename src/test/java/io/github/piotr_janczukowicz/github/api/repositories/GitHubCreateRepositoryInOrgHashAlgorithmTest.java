package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateRepositoryInOrgHashAlgorithmTest
        extends AbstractClosedStringEnumTest<GitHubCreateRepositoryInOrgHashAlgorithm> {

    GitHubCreateRepositoryInOrgHashAlgorithmTest() {
        super(
                GitHubCreateRepositoryInOrgHashAlgorithm.class,
                GitHubCreateRepositoryInOrgHashAlgorithm::of,
                GitHubCreateRepositoryInOrgHashAlgorithm::value,
                "unknown-value");
    }
}
