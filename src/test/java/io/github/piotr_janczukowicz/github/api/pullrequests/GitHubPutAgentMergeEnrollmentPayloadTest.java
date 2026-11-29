package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubPutAgentMergeEnrollmentPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAllowedActionsIsNull() {
        final GitHubPutAgentMergeEnrollmentPayloadBuilder builder = GitHubPutAgentMergeEnrollmentPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.putAgentMergeEnrollmentPayload())
                .allowedActions(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("allowedActions");
    }

    @Test
    void constructor_shouldRefuse_whenAllowedActionsHasTooFewItems() {
        final GitHubPutAgentMergeEnrollmentPayloadBuilder builder = GitHubPutAgentMergeEnrollmentPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.putAgentMergeEnrollmentPayload())
                .allowedActions(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyAllowedActions_whenSourceChanges() {
        final List<GitHubPutAgentMergeEnrollmentAllowedAction> source =
                new ArrayList<>(List.of(GitHubPutAgentMergeEnrollmentAllowedAction.FIX_CI));
        final GitHubPutAgentMergeEnrollmentPayload value = GitHubPutAgentMergeEnrollmentPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.putAgentMergeEnrollmentPayload())
                .allowedActions(source)
                .build();

        source.clear();

        assertThat(value.allowedActions()).isEqualTo(List.of(GitHubPutAgentMergeEnrollmentAllowedAction.FIX_CI));
    }
}
