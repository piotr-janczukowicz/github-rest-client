package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCommitSearchResultItemTest {

    private static GitHubCommitSearchResultItemBuilder valid() {
        return GitHubCommitSearchResultItemBuilder.builder(SearchCatalogFixtures.commitSearchResultItem());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("sha", valid().sha(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("commentsUrl", valid().commentsUrl(null)),
                Arguments.of("commit", valid().commit(null)),
                Arguments.of("parents", valid().parents(null)),
                Arguments.of("repository", valid().repository(null)),
                Arguments.of("nodeId", valid().nodeId(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCommitSearchResultItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
