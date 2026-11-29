package io.github.piotr_janczukowicz.github.api.meta;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubApiRootTest {

    private static GitHubApiRootBuilder valid() {
        return GitHubApiRootBuilder.builder(MetaCatalogFixtures.apiRoot());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("currentUserUrl", valid().currentUserUrl(null)),
                Arguments.of("currentUserAuthorizationsHtmlUrl", valid().currentUserAuthorizationsHtmlUrl(null)),
                Arguments.of("codeSearchUrl", valid().codeSearchUrl(null)),
                Arguments.of("commitSearchUrl", valid().commitSearchUrl(null)),
                Arguments.of("emailsUrl", valid().emailsUrl(null)),
                Arguments.of("emojisUrl", valid().emojisUrl(null)),
                Arguments.of("eventsUrl", valid().eventsUrl(null)),
                Arguments.of("feedsUrl", valid().feedsUrl(null)),
                Arguments.of("followersUrl", valid().followersUrl(null)),
                Arguments.of("followingUrl", valid().followingUrl(null)),
                Arguments.of("gistsUrl", valid().gistsUrl(null)),
                Arguments.of("issueSearchUrl", valid().issueSearchUrl(null)),
                Arguments.of("issuesUrl", valid().issuesUrl(null)),
                Arguments.of("keysUrl", valid().keysUrl(null)),
                Arguments.of("labelSearchUrl", valid().labelSearchUrl(null)),
                Arguments.of("notificationsUrl", valid().notificationsUrl(null)),
                Arguments.of("organizationUrl", valid().organizationUrl(null)),
                Arguments.of("organizationRepositoriesUrl", valid().organizationRepositoriesUrl(null)),
                Arguments.of("organizationTeamsUrl", valid().organizationTeamsUrl(null)),
                Arguments.of("publicGistsUrl", valid().publicGistsUrl(null)),
                Arguments.of("rateLimitUrl", valid().rateLimitUrl(null)),
                Arguments.of("repositoryUrl", valid().repositoryUrl(null)),
                Arguments.of("repositorySearchUrl", valid().repositorySearchUrl(null)),
                Arguments.of("currentUserRepositoriesUrl", valid().currentUserRepositoriesUrl(null)),
                Arguments.of("starredUrl", valid().starredUrl(null)),
                Arguments.of("starredGistsUrl", valid().starredGistsUrl(null)),
                Arguments.of("userUrl", valid().userUrl(null)),
                Arguments.of("userOrganizationsUrl", valid().userOrganizationsUrl(null)),
                Arguments.of("userRepositoriesUrl", valid().userRepositoriesUrl(null)),
                Arguments.of("userSearchUrl", valid().userSearchUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubApiRootBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
