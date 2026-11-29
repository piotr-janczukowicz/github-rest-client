package io.github.piotr_janczukowicz.github.api.repositories;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubListCacheInfoItemGitSyncStatusTest
        extends AbstractOpenStringEnumTest<GitHubListCacheInfoItemGitSyncStatus> {

    GitHubListCacheInfoItemGitSyncStatusTest() {
        super(
                GitHubListCacheInfoItemGitSyncStatus.class,
                GitHubListCacheInfoItemGitSyncStatus::of,
                GitHubListCacheInfoItemGitSyncStatus::value,
                "unknown-value",
                GitHubListCacheInfoItemGitSyncStatus.UNRECOGNIZED);
    }
}
