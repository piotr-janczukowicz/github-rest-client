package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationPersonalAccessTokenSortTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationPersonalAccessTokenSort> {

    GitHubOrganizationPersonalAccessTokenSortTest() {
        super(
                GitHubOrganizationPersonalAccessTokenSort.class,
                GitHubOrganizationPersonalAccessTokenSort::of,
                GitHubOrganizationPersonalAccessTokenSort::value,
                "unknown-value");
    }
}
