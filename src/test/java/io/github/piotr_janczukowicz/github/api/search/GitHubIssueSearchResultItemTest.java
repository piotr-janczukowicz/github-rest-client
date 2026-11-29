package io.github.piotr_janczukowicz.github.api.search;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubIssueSearchResultItemTest {

    private static GitHubIssueSearchResultItemBuilder valid() {
        return GitHubIssueSearchResultItemBuilder.builder(SearchCatalogFixtures.issueSearchResultItem());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("repositoryUrl", valid().repositoryUrl(null)),
                Arguments.of("labelsUrl", valid().labelsUrl(null)),
                Arguments.of("commentsUrl", valid().commentsUrl(null)),
                Arguments.of("eventsUrl", valid().eventsUrl(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("title", valid().title(null)),
                Arguments.of("labels", valid().labels(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("authorAssociation", valid().authorAssociation(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubIssueSearchResultItemBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
