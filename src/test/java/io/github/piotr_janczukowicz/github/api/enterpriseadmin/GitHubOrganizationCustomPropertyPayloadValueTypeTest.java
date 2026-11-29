package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubOrganizationCustomPropertyPayloadValueTypeTest
        extends AbstractClosedStringEnumTest<GitHubOrganizationCustomPropertyPayloadValueType> {

    GitHubOrganizationCustomPropertyPayloadValueTypeTest() {
        super(
                GitHubOrganizationCustomPropertyPayloadValueType.class,
                GitHubOrganizationCustomPropertyPayloadValueType::of,
                GitHubOrganizationCustomPropertyPayloadValueType::value,
                "unknown-value");
    }
}
