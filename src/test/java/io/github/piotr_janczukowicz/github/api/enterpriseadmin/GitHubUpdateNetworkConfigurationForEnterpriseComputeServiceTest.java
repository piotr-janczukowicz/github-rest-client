package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubUpdateNetworkConfigurationForEnterpriseComputeServiceTest
        extends AbstractClosedStringEnumTest<GitHubUpdateNetworkConfigurationForEnterpriseComputeService> {

    GitHubUpdateNetworkConfigurationForEnterpriseComputeServiceTest() {
        super(
                GitHubUpdateNetworkConfigurationForEnterpriseComputeService.class,
                GitHubUpdateNetworkConfigurationForEnterpriseComputeService::of,
                GitHubUpdateNetworkConfigurationForEnterpriseComputeService::value,
                "unknown-value");
    }
}
