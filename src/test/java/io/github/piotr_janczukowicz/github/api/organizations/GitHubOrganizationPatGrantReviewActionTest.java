package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationPatGrantReviewActionTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationPatGrantReviewAction> {

    GitHubOrganizationPatGrantReviewActionTest() {
        super(
                GitHubOrganizationPatGrantReviewAction.class,
                GitHubOrganizationPatGrantReviewAction::of,
                GitHubOrganizationPatGrantReviewAction::value,
                "unknown-value");
    }
}
