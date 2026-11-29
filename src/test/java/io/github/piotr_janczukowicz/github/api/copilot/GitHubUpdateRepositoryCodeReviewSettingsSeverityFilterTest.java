package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateRepositoryCodeReviewSettingsSeverityFilterTest
        extends AbstractClosedStringEnumTest<GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter> {

    GitHubUpdateRepositoryCodeReviewSettingsSeverityFilterTest() {
        super(
                GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter.class,
                GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter::of,
                GitHubUpdateRepositoryCodeReviewSettingsSeverityFilter::value,
                "unknown-value");
    }
}
