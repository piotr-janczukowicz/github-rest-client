package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateNetworkConfigurationForEnterpriseComputeServiceTest
        extends AbstractClosedStringEnumTest<GitHubCreateNetworkConfigurationForEnterpriseComputeService> {

    GitHubCreateNetworkConfigurationForEnterpriseComputeServiceTest() {
        super(
                GitHubCreateNetworkConfigurationForEnterpriseComputeService.class,
                GitHubCreateNetworkConfigurationForEnterpriseComputeService::of,
                GitHubCreateNetworkConfigurationForEnterpriseComputeService::value,
                "unknown-value");
    }
}
