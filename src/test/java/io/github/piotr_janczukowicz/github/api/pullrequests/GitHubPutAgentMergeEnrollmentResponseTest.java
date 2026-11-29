package io.github.piotr_janczukowicz.github.api.pullrequests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPutAgentMergeEnrollmentResponseTest {

    private static GitHubPutAgentMergeEnrollmentResponseBuilder valid() {
        return GitHubPutAgentMergeEnrollmentResponseBuilder.builder(
                PullrequestsCatalogFixtures.putAgentMergeEnrollmentResponse());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("allowedActions", valid().allowedActions(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("updatedAt", valid().updatedAt(null)),
                Arguments.of("user", valid().user(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPutAgentMergeEnrollmentResponseBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenAllowedActionsHasTooFewItems() {
        final GitHubPutAgentMergeEnrollmentResponseBuilder builder =
                GitHubPutAgentMergeEnrollmentResponseBuilder.builder(
                                PullrequestsCatalogFixtures.putAgentMergeEnrollmentResponse())
                        .allowedActions(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }
}
