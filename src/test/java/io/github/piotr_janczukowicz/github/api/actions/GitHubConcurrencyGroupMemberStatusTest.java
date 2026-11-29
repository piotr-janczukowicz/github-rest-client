package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubConcurrencyGroupMemberStatusTest extends AbstractOpenStringEnumTest<GitHubConcurrencyGroupMemberStatus> {

    GitHubConcurrencyGroupMemberStatusTest() {
        super(
                GitHubConcurrencyGroupMemberStatus.class,
                GitHubConcurrencyGroupMemberStatus::of,
                GitHubConcurrencyGroupMemberStatus::value,
                "unknown-value",
                GitHubConcurrencyGroupMemberStatus.UNRECOGNIZED);
    }
}
