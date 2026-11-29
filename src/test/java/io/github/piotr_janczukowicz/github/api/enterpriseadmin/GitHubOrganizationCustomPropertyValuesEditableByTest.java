package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubOrganizationCustomPropertyValuesEditableByTest
        extends AbstractOpenStringEnumTest<GitHubOrganizationCustomPropertyValuesEditableBy> {

    GitHubOrganizationCustomPropertyValuesEditableByTest() {
        super(
                GitHubOrganizationCustomPropertyValuesEditableBy.class,
                GitHubOrganizationCustomPropertyValuesEditableBy::of,
                GitHubOrganizationCustomPropertyValuesEditableBy::value,
                "unknown-value",
                GitHubOrganizationCustomPropertyValuesEditableBy.UNRECOGNIZED);
    }
}
