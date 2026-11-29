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
class GitHubScimEnterpriseGroupTest {

    private static GitHubScimEnterpriseGroupBuilder valid() {
        return GitHubScimEnterpriseGroupBuilder.builder(EnterpriseAdminCatalogFixtures.scimEnterpriseGroup());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("schemas", valid().schemas(null)),
                Arguments.of("externalId", valid().externalId(null)),
                Arguments.of("displayName", valid().displayName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubScimEnterpriseGroupBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldCopySchemas_whenSourceChanges() {
        final List<GitHubScimEnterpriseGroupSchemaUrn> source =
                new ArrayList<>(List.of(GitHubScimEnterpriseGroupSchemaUrn.GROUP));
        final GitHubScimEnterpriseGroup value = GitHubScimEnterpriseGroupBuilder.builder(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseGroup())
                .schemas(source)
                .build();

        source.clear();

        assertThat(value.schemas()).isEqualTo(List.of(GitHubScimEnterpriseGroupSchemaUrn.GROUP));
    }

    @Test
    void constructor_shouldCopyMembers_whenSourceChanges() {
        final List<GitHubScimEnterpriseGroupMember> source =
                new ArrayList<>(List.of(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupMember()));
        final GitHubScimEnterpriseGroup value = GitHubScimEnterpriseGroupBuilder.builder(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseGroup())
                .members(source)
                .build();

        source.clear();

        assertThat(value.members()).isEqualTo(List.of(EnterpriseAdminCatalogFixtures.scimEnterpriseGroupMember()));
    }
}
