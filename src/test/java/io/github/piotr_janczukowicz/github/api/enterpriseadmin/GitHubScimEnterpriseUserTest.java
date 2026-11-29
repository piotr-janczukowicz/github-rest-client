package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
class GitHubScimEnterpriseUserTest {

    private static GitHubScimEnterpriseUserBuilder valid() {
        return GitHubScimEnterpriseUserBuilder.builder(EnterpriseAdminCatalogFixtures.scimEnterpriseUser());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("schemas", valid().schemas(null)),
                Arguments.of("externalId", valid().externalId(null)),
                Arguments.of("userName", valid().userName(null)),
                Arguments.of("displayName", valid().displayName(null)),
                Arguments.of("emails", valid().emails(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubScimEnterpriseUserBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldCopySchemas_whenSourceChanges() {
        final List<GitHubScimEnterpriseUserSchemaUrn> source =
                new ArrayList<>(List.of(GitHubScimEnterpriseUserSchemaUrn.USER));
        final GitHubScimEnterpriseUser value = GitHubScimEnterpriseUserBuilder.builder(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseUser())
                .schemas(source)
                .build();

        source.clear();

        assertThat(value.schemas()).isEqualTo(List.of(GitHubScimEnterpriseUserSchemaUrn.USER));
    }

    @Test
    void constructor_shouldCopyEmails_whenSourceChanges() {
        final List<GitHubUserEmail> source = new ArrayList<>(List.of(EnterpriseAdminCatalogFixtures.userEmail()));
        final GitHubScimEnterpriseUser value = GitHubScimEnterpriseUserBuilder.builder(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseUser())
                .emails(source)
                .build();

        source.clear();

        assertThat(value.emails()).isEqualTo(List.of(EnterpriseAdminCatalogFixtures.userEmail()));
    }

    @Test
    void constructor_shouldCopyRoles_whenSourceChanges() {
        final List<GitHubUserRole> source = new ArrayList<>(List.of(EnterpriseAdminCatalogFixtures.userRole()));
        final GitHubScimEnterpriseUser value = GitHubScimEnterpriseUserBuilder.builder(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseUser())
                .roles(source)
                .build();

        source.clear();

        assertThat(value.roles()).isEqualTo(List.of(EnterpriseAdminCatalogFixtures.userRole()));
    }
}
