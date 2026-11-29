package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreatePullRequestPayloadTest {

    @Test
    void constructor_shouldRefuseBlank_whenTitleIsBlank() {
        final GitHubCreatePullRequestPayloadBuilder builder = GitHubCreatePullRequestPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createPullRequestPayload())
                .issue(null)
                .title(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenHeadIsNull() {
        final GitHubCreatePullRequestPayloadBuilder builder = GitHubCreatePullRequestPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createPullRequestPayload())
                .head(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("head");
    }

    @Test
    void constructor_shouldRefuseBlank_whenHeadIsBlank() {
        final GitHubCreatePullRequestPayloadBuilder builder = GitHubCreatePullRequestPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createPullRequestPayload())
                .head(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("head");
    }

    @Test
    void constructor_shouldRefuseNull_whenBaseIsNull() {
        final GitHubCreatePullRequestPayloadBuilder builder = GitHubCreatePullRequestPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createPullRequestPayload())
                .base(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("base");
    }

    @Test
    void constructor_shouldRefuseBlank_whenBaseIsBlank() {
        final GitHubCreatePullRequestPayloadBuilder builder = GitHubCreatePullRequestPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createPullRequestPayload())
                .base(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("base");
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubCreatePullRequestPayloadBuilder builder = GitHubCreatePullRequestPayloadBuilder.builder(
                        PullrequestsCatalogFixtures.createPullRequestPayload())
                .title(null)
                .issue(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of title or issue is required");
    }

    private static GitHubCreatePullRequestPayloadBuilder valid() {
        return GitHubCreatePullRequestPayloadBuilder.builder(PullrequestsCatalogFixtures.createPullRequestPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only title is given", valid().title("item").issue(null)),
                Arguments.of("only issue is given", valid().title(null).issue(3_000_000_000L)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreatePullRequestPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
