package io.github.piotr_janczukowicz.github.api.copilot;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryCopilotCodeReviewSettingsSeverityFilterTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryCopilotCodeReviewSettingsSeverityFilter> {

    GitHubRepositoryCopilotCodeReviewSettingsSeverityFilterTest() {
        super(
                GitHubRepositoryCopilotCodeReviewSettingsSeverityFilter.class,
                GitHubRepositoryCopilotCodeReviewSettingsSeverityFilter::of,
                GitHubRepositoryCopilotCodeReviewSettingsSeverityFilter::value,
                "unknown-value",
                GitHubRepositoryCopilotCodeReviewSettingsSeverityFilter.UNRECOGNIZED);
    }
}
