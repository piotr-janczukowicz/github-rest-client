package io.github.piotr_janczukowicz.github.api.organizations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubCreateNetworkConfigurationComputeServiceTest
        extends AbstractClosedStringEnumTest<GitHubCreateNetworkConfigurationComputeService> {

    GitHubCreateNetworkConfigurationComputeServiceTest() {
        super(
                GitHubCreateNetworkConfigurationComputeService.class,
                GitHubCreateNetworkConfigurationComputeService::of,
                GitHubCreateNetworkConfigurationComputeService::value,
                "unknown-value");
    }
}
