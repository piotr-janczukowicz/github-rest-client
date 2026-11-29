package io.github.piotr_janczukowicz.github.api.billing;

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
class GitHubRemoveResourceFromCostCenterPayloadTest {

    @Test
    void constructor_shouldCopyUsers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRemoveResourceFromCostCenterPayload value =
                GitHubRemoveResourceFromCostCenterPayloadBuilder.builder(
                                BillingCatalogFixtures.removeResourceFromCostCenterPayload())
                        .organizations(null)
                        .repositories(null)
                        .enterpriseTeams(null)
                        .users(source)
                        .build();

        source.clear();

        assertThat(value.users()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyOrganizations_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRemoveResourceFromCostCenterPayload value =
                GitHubRemoveResourceFromCostCenterPayloadBuilder.builder(
                                BillingCatalogFixtures.removeResourceFromCostCenterPayload())
                        .users(null)
                        .repositories(null)
                        .enterpriseTeams(null)
                        .organizations(source)
                        .build();

        source.clear();

        assertThat(value.organizations()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRepositories_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRemoveResourceFromCostCenterPayload value =
                GitHubRemoveResourceFromCostCenterPayloadBuilder.builder(
                                BillingCatalogFixtures.removeResourceFromCostCenterPayload())
                        .users(null)
                        .organizations(null)
                        .enterpriseTeams(null)
                        .repositories(source)
                        .build();

        source.clear();

        assertThat(value.repositories()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyEnterpriseTeams_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRemoveResourceFromCostCenterPayload value =
                GitHubRemoveResourceFromCostCenterPayloadBuilder.builder(
                                BillingCatalogFixtures.removeResourceFromCostCenterPayload())
                        .users(null)
                        .organizations(null)
                        .repositories(null)
                        .enterpriseTeams(source)
                        .build();

        source.clear();

        assertThat(value.enterpriseTeams()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubRemoveResourceFromCostCenterPayloadBuilder builder =
                GitHubRemoveResourceFromCostCenterPayloadBuilder.builder(
                                BillingCatalogFixtures.removeResourceFromCostCenterPayload())
                        .users(null)
                        .organizations(null)
                        .repositories(null)
                        .enterpriseTeams(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of users, organizations, repositories or enterpriseTeams is required");
    }

    private static GitHubRemoveResourceFromCostCenterPayloadBuilder valid() {
        return GitHubRemoveResourceFromCostCenterPayloadBuilder.builder(
                BillingCatalogFixtures.removeResourceFromCostCenterPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only users is given",
                        valid().users(List.of("item-0"))
                                .organizations(null)
                                .repositories(null)
                                .enterpriseTeams(null)),
                Arguments.of(
                        "only organizations is given",
                        valid().users(null)
                                .organizations(List.of("item-0"))
                                .repositories(null)
                                .enterpriseTeams(null)),
                Arguments.of(
                        "only repositories is given",
                        valid().users(null)
                                .organizations(null)
                                .repositories(List.of("item-0"))
                                .enterpriseTeams(null)),
                Arguments.of(
                        "only enterprise teams is given",
                        valid().users(null)
                                .organizations(null)
                                .repositories(null)
                                .enterpriseTeams(List.of("item-0"))));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubRemoveResourceFromCostCenterPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
