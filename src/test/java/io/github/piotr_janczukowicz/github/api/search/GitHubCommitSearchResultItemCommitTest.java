package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCommitSearchResultItemCommitTest {

    private static GitHubCommitSearchResultItemCommitBuilder valid() {
        return GitHubCommitSearchResultItemCommitBuilder.builder(SearchCatalogFixtures.commitSearchResultItemCommit());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("author", valid().author(null)),
                Arguments.of("message", valid().message(null)),
                Arguments.of("tree", valid().tree(null)),
                Arguments.of("url", valid().url(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCommitSearchResultItemCommitBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
