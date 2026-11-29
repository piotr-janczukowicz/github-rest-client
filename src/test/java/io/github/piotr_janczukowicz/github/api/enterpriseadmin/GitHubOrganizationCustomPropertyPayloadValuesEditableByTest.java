package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationCustomPropertyPayloadValuesEditableByTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationCustomPropertyPayloadValuesEditableBy> {

    GitHubOrganizationCustomPropertyPayloadValuesEditableByTest() {
        super(
                GitHubOrganizationCustomPropertyPayloadValuesEditableBy.class,
                GitHubOrganizationCustomPropertyPayloadValuesEditableBy::of,
                GitHubOrganizationCustomPropertyPayloadValuesEditableBy::value,
                "unknown-value");
    }
}
