package io.github.piotr_janczukowicz.github.api.securityadvisories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubSecurityAdvisoryEcosystemTest extends AbstractOpenStringEnumTest<GitHubSecurityAdvisoryEcosystem> {

    GitHubSecurityAdvisoryEcosystemTest() {
        super(
                GitHubSecurityAdvisoryEcosystem.class,
                GitHubSecurityAdvisoryEcosystem::of,
                GitHubSecurityAdvisoryEcosystem::value,
                "unknown-value",
                GitHubSecurityAdvisoryEcosystem.UNRECOGNIZED);
    }
}
