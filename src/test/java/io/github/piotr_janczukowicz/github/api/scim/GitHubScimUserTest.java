package io.github.piotr_janczukowicz.github.api.scim;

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
class GitHubScimUserTest {

    private static GitHubScimUserBuilder valid() {
        return GitHubScimUserBuilder.builder(ScimCatalogFixtures.scimUser());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("schemas", valid().schemas(null)),
                Arguments.of("id", valid().id(null)),
                Arguments.of("emails", valid().emails(null)),
                Arguments.of("meta", valid().meta(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubScimUserBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenSchemasHasTooFewItems() {
        final GitHubScimUserBuilder builder =
                GitHubScimUserBuilder.builder(ScimCatalogFixtures.scimUser()).schemas(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenOperationsHasTooFewItems() {
        final GitHubScimUserBuilder builder =
                GitHubScimUserBuilder.builder(ScimCatalogFixtures.scimUser()).operations(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveOperationsNull_whenOperationsIsNull() {
        final GitHubScimUser value = GitHubScimUserBuilder.builder(ScimCatalogFixtures.scimUser())
                .operations(null)
                .build();

        assertThat(value.operations()).isNull();
    }
}
