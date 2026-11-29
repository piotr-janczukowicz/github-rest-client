package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubDatadogConfigSiteTest extends AbstractClosedStringEnumTest<GitHubDatadogConfigSite> {

    GitHubDatadogConfigSiteTest() {
        super(
                GitHubDatadogConfigSite.class,
                GitHubDatadogConfigSite::of,
                GitHubDatadogConfigSite::value,
                "unknown-value");
    }
}
