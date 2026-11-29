package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubMergedUpstreamMergeTypeTest extends AbstractOpenStringEnumTest<GitHubMergedUpstreamMergeType> {

    GitHubMergedUpstreamMergeTypeTest() {
        super(
                GitHubMergedUpstreamMergeType.class,
                GitHubMergedUpstreamMergeType::of,
                GitHubMergedUpstreamMergeType::value,
                "unknown-value",
                GitHubMergedUpstreamMergeType.UNRECOGNIZED);
    }
}
