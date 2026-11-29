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
class GitHubCreateOrgVariablePayloadTest {

    private static GitHubCreateOrgVariablePayloadBuilder valid() {
        return GitHubCreateOrgVariablePayloadBuilder.builder(ActionsCatalogFixtures.createOrgVariablePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("value", valid().value(null)),
                Arguments.of("visibility", valid().visibility(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateOrgVariablePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateOrgVariablePayload value = GitHubCreateOrgVariablePayloadBuilder.builder(
                        ActionsCatalogFixtures.createOrgVariablePayload())
                .selectedRepositoryIds(source)
                .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of(1L));
    }
}
