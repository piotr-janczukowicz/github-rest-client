package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubServerStatisticsPackagesEcosystemNameTest
        extends AbstractOpenStringEnumTest<GitHubServerStatisticsPackagesEcosystemName> {

    GitHubServerStatisticsPackagesEcosystemNameTest() {
        super(
                GitHubServerStatisticsPackagesEcosystemName.class,
                GitHubServerStatisticsPackagesEcosystemName::of,
                GitHubServerStatisticsPackagesEcosystemName::value,
                "unknown-value",
                GitHubServerStatisticsPackagesEcosystemName.UNRECOGNIZED);
    }
}
