package io.github.piotr_janczukowicz.github.api.teams;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubTeamPrivacyTest extends AbstractOpenStringEnumTest<GitHubTeamPrivacy> {

    GitHubTeamPrivacyTest() {
        super(
                GitHubTeamPrivacy.class,
                GitHubTeamPrivacy::of,
                GitHubTeamPrivacy::value,
                "unknown-value",
                GitHubTeamPrivacy.UNRECOGNIZED);
    }
}
