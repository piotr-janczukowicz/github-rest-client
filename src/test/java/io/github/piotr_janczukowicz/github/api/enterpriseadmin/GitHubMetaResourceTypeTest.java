package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubMetaResourceTypeTest extends AbstractOpenStringEnumTest<GitHubMetaResourceType> {

    GitHubMetaResourceTypeTest() {
        super(
                GitHubMetaResourceType.class,
                GitHubMetaResourceType::of,
                GitHubMetaResourceType::value,
                "unknown-value",
                GitHubMetaResourceType.UNRECOGNIZED);
    }
}
