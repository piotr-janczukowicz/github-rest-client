package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubUpdateBranchProtectionPayloadTest {

    private static GitHubUpdateBranchProtectionPayloadBuilder valid() {
        return GitHubUpdateBranchProtectionPayloadBuilder.builder(
                BranchesCatalogFixtures.updateBranchProtectionPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("requiredStatusChecks", valid().requiredStatusChecks(null)),
                Arguments.of("enforceAdmins", valid().enforceAdmins(null)),
                Arguments.of("requiredPullRequestReviews", valid().requiredPullRequestReviews(null)),
                Arguments.of("restrictions", valid().restrictions(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubUpdateBranchProtectionPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
