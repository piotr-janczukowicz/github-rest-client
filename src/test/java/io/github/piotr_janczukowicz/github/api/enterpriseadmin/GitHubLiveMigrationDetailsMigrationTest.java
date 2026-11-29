package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubLiveMigrationDetailsMigrationTest {

    private static GitHubLiveMigrationDetailsMigrationBuilder valid() {
        return GitHubLiveMigrationDetailsMigrationBuilder.builder(
                EnterpriseAdminCatalogFixtures.liveMigrationDetailsMigration());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("migrationId", valid().migrationId(null)),
                Arguments.of("sourceOrganizationLogin", valid().sourceOrganizationLogin(null)),
                Arguments.of("targetOrganizationLogin", valid().targetOrganizationLogin(null)),
                Arguments.of("sourceRepositoryName", valid().sourceRepositoryName(null)),
                Arguments.of("targetRepositoryName", valid().targetRepositoryName(null)),
                Arguments.of("targetApiEndpoint", valid().targetApiEndpoint(null)),
                Arguments.of("repositories", valid().repositories(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubLiveMigrationDetailsMigrationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
