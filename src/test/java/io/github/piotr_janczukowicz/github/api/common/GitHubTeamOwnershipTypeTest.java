package io.github.piotr_janczukowicz.github.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubTeamOwnershipTypeTest extends AbstractOpenStringEnumTest<GitHubTeamOwnershipType> {

    GitHubTeamOwnershipTypeTest() {
        super(
                GitHubTeamOwnershipType.class,
                GitHubTeamOwnershipType::of,
                GitHubTeamOwnershipType::value,
                "unknown-value",
                GitHubTeamOwnershipType.UNRECOGNIZED);
    }
}
