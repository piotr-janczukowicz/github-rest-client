package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubNetworkConfigurationComputeServiceTest
        extends AbstractOpenStringEnumTest<GitHubNetworkConfigurationComputeService> {

    GitHubNetworkConfigurationComputeServiceTest() {
        super(
                GitHubNetworkConfigurationComputeService.class,
                GitHubNetworkConfigurationComputeService::of,
                GitHubNetworkConfigurationComputeService::value,
                "unknown-value",
                GitHubNetworkConfigurationComputeService.UNRECOGNIZED);
    }
}
