package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateReviewPayloadTest {

    @Test
    void constructor_shouldCopyComments_whenSourceChanges() {
        final List<GitHubCreateReviewCommentItemPayload> source =
                new ArrayList<>(List.of(PullrequestsCatalogFixtures.createReviewCommentItemPayload()));
        final GitHubCreateReviewPayload value = GitHubCreateReviewPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createReviewPayload())
                .comments(source)
                .build();

        source.clear();

        assertThat(value.comments()).isEqualTo(List.of(PullrequestsCatalogFixtures.createReviewCommentItemPayload()));
    }
}
