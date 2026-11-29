package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubManageClusterTopologyTest extends AbstractOpenStringEnumTest<GitHubManageClusterTopology> {

    GitHubManageClusterTopologyTest() {
        super(
                GitHubManageClusterTopology.class,
                GitHubManageClusterTopology::of,
                GitHubManageClusterTopology::value,
                "unknown-value",
                GitHubManageClusterTopology.UNRECOGNIZED);
    }
}
