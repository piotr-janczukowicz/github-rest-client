package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubEnterpriseTeamWithMemberCountTest {

    private static GitHubEnterpriseTeamWithMemberCountBuilder valid() {
        return GitHubEnterpriseTeamWithMemberCountBuilder.builder(
                EnterpriseTeamsCatalogFixtures.enterpriseTeamWithMemberCount());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("slug", valid().slug(null)),
                Arguments.of("url", valid().url(null)),
                Arguments.of("htmlUrl", valid().htmlUrl(null)),
                Arguments.of("membersUrl", valid().membersUrl(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubEnterpriseTeamWithMemberCountBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
