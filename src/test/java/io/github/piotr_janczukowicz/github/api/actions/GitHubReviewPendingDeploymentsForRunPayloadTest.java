package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubReviewPendingDeploymentsForRunPayloadTest {

    private static GitHubReviewPendingDeploymentsForRunPayloadBuilder valid() {
        return GitHubReviewPendingDeploymentsForRunPayloadBuilder.builder(
                ActionsCatalogFixtures.reviewPendingDeploymentsForRunPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("environmentIds", valid().environmentIds(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("comment", valid().comment(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubReviewPendingDeploymentsForRunPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldCopyEnvironmentIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubReviewPendingDeploymentsForRunPayload value =
                GitHubReviewPendingDeploymentsForRunPayloadBuilder.builder(
                                ActionsCatalogFixtures.reviewPendingDeploymentsForRunPayload())
                        .environmentIds(source)
                        .build();

        source.clear();

        assertThat(value.environmentIds()).isEqualTo(List.of(1L));
    }
}
