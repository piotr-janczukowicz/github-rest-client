package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubRepositoryAdvisoriesSortTest extends AbstractClosedStringEnumTest<GitHubRepositoryAdvisoriesSort> {

    GitHubRepositoryAdvisoriesSortTest() {
        super(
                GitHubRepositoryAdvisoriesSort.class,
                GitHubRepositoryAdvisoriesSort::of,
                GitHubRepositoryAdvisoriesSort::value,
                "unknown-value");
    }
}
