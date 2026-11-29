package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubRepositoryRuleRequiredSignaturesTypeTest
        extends AbstractOpenStringEnumTest<GitHubRepositoryRuleRequiredSignaturesType> {

    GitHubRepositoryRuleRequiredSignaturesTypeTest() {
        super(
                GitHubRepositoryRuleRequiredSignaturesType.class,
                GitHubRepositoryRuleRequiredSignaturesType::of,
                GitHubRepositoryRuleRequiredSignaturesType::value,
                "unknown-value",
                GitHubRepositoryRuleRequiredSignaturesType.UNRECOGNIZED);
    }
}
