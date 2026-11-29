package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubServerStatisticsPackagesEcosystemEnabledTest
        extends AbstractOpenStringEnumTest<GitHubServerStatisticsPackagesEcosystemEnabled> {

    GitHubServerStatisticsPackagesEcosystemEnabledTest() {
        super(
                GitHubServerStatisticsPackagesEcosystemEnabled.class,
                GitHubServerStatisticsPackagesEcosystemEnabled::of,
                GitHubServerStatisticsPackagesEcosystemEnabled::value,
                "unknown-value",
                GitHubServerStatisticsPackagesEcosystemEnabled.UNRECOGNIZED);
    }
}
