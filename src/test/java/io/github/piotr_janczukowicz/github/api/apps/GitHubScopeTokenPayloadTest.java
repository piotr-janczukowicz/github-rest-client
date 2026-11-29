package io.github.piotr_janczukowicz.github.api.apps;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubScopeTokenPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAccessTokenIsNull() {
        final GitHubScopeTokenPayloadBuilder builder = GitHubScopeTokenPayloadBuilder.builder(
                        AppsCatalogFixtures.scopeTokenPayload())
                .accessToken(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("accessToken");
    }

    @Test
    void constructor_shouldCopyRepositories_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubScopeTokenPayload value = GitHubScopeTokenPayloadBuilder.builder(
                        AppsCatalogFixtures.scopeTokenPayload())
                .repositories(source)
                .build();

        source.clear();

        assertThat(value.repositories()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubScopeTokenPayload value = GitHubScopeTokenPayloadBuilder.builder(
                        AppsCatalogFixtures.scopeTokenPayload())
                .repositoryIds(source)
                .build();

        source.clear();

        assertThat(value.repositoryIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubScopeTokenPayloadBuilder builder = GitHubScopeTokenPayloadBuilder.builder(
                        AppsCatalogFixtures.scopeTokenPayload())
                .target(null)
                .targetId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of target or targetId is required");
    }

    private static GitHubScopeTokenPayloadBuilder valid() {
        return GitHubScopeTokenPayloadBuilder.builder(AppsCatalogFixtures.scopeTokenPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of("only target is given", valid().target("item").targetId(null)),
                Arguments.of("only target id is given", valid().target(null).targetId(3_000_000_000L)));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubScopeTokenPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenAccessTokenIsACredential() {
        final GitHubScopeTokenPayload value = GitHubScopeTokenPayloadBuilder.builder(
                        AppsCatalogFixtures.scopeTokenPayload())
                .accessToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("accessToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.accessToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
