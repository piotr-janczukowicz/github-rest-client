package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubCustomPropertyBaseSourceTypeTest extends AbstractOpenStringEnumTest<GitHubCustomPropertyBaseSourceType> {

    GitHubCustomPropertyBaseSourceTypeTest() {
        super(
                GitHubCustomPropertyBaseSourceType.class,
                GitHubCustomPropertyBaseSourceType::of,
                GitHubCustomPropertyBaseSourceType::value,
                "unknown-value",
                GitHubCustomPropertyBaseSourceType.UNRECOGNIZED);
    }
}
