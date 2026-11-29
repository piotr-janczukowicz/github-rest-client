package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubBranchRestrictionPolicyTest {

    private static GitHubBranchRestrictionPolicyBuilder valid() {
        return GitHubBranchRestrictionPolicyBuilder.builder(BranchesCatalogFixtures.branchRestrictionPolicy());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("usersUrl", valid().usersUrl(null)),
                Arguments.of("teamsUrl", valid().teamsUrl(null)),
                Arguments.of("appsUrl", valid().appsUrl(null)),
                Arguments.of("users", valid().users(null)),
                Arguments.of("teams", valid().teams(null)),
                Arguments.of("apps", valid().apps(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubBranchRestrictionPolicyBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
