package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetAgentMergeEnrollmentResponseUserTest {

    @Test
    void constructor_shouldRefuse_whenIdIsBelowTheMinimum() {
        final GitHubGetAgentMergeEnrollmentResponseUserBuilder builder =
                GitHubGetAgentMergeEnrollmentResponseUserBuilder.builder(
                                PullrequestsCatalogFixtures.getAgentMergeEnrollmentResponseUser())
                        .id(0L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenIdIsTheMinimum() {
        final GitHubGetAgentMergeEnrollmentResponseUserBuilder builder =
                GitHubGetAgentMergeEnrollmentResponseUserBuilder.builder(
                                PullrequestsCatalogFixtures.getAgentMergeEnrollmentResponseUser())
                        .id(1L);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
