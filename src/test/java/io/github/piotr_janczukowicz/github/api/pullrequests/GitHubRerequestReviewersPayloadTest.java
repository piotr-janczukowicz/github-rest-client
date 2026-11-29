package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubRerequestReviewersPayloadTest {

    @Test
    void constructor_shouldCopyReviewers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRerequestReviewersPayload value = GitHubRerequestReviewersPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.rerequestReviewersPayload())
                .teamReviewers(null)
                .reviewers(source)
                .build();

        source.clear();

        assertThat(value.reviewers()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyTeamReviewers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRerequestReviewersPayload value = GitHubRerequestReviewersPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.rerequestReviewersPayload())
                .reviewers(null)
                .teamReviewers(source)
                .build();

        source.clear();

        assertThat(value.teamReviewers()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubRerequestReviewersPayloadBuilder builder = GitHubRerequestReviewersPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.rerequestReviewersPayload())
                .reviewers(null)
                .teamReviewers(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of reviewers or teamReviewers is required");
    }

    private static GitHubRerequestReviewersPayloadBuilder valid() {
        return GitHubRerequestReviewersPayloadBuilder.builder(PullrequestsCatalogFixtures.rerequestReviewersPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only reviewers is given",
                        valid().reviewers(List.of("item-0")).teamReviewers(null)),
                Arguments.of(
                        "only team reviewers is given", valid().reviewers(null).teamReviewers(List.of("item-0"))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubRerequestReviewersPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
