package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.IntStream;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubOrgMembershipTest {

    private static GitHubOrgMembershipBuilder valid() {
        return GitHubOrgMembershipBuilder.builder(OrganizationsCatalogFixtures.orgMembership());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("url", valid().url(null)),
                Arguments.of("state", valid().state(null)),
                Arguments.of("role", valid().role(null)),
                Arguments.of("organizationUrl", valid().organizationUrl(null)),
                Arguments.of("organization", valid().organization(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubOrgMembershipBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenEnterpriseTeamsProvidingIndirectMembershipHasTooManyItems() {
        final GitHubOrgMembershipBuilder builder = GitHubOrgMembershipBuilder.builder(
                        OrganizationsCatalogFixtures.orgMembership())
                .enterpriseTeamsProvidingIndirectMembership(
                        IntStream.rangeClosed(0, 100).mapToObj(i -> "item-" + i).toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void
            constructor_shouldLeaveEnterpriseTeamsProvidingIndirectMembershipNull_whenEnterpriseTeamsProvidingIndirectMembershipIsNull() {
        final GitHubOrgMembership value = GitHubOrgMembershipBuilder.builder(
                        OrganizationsCatalogFixtures.orgMembership())
                .enterpriseTeamsProvidingIndirectMembership(null)
                .build();

        assertThat(value.enterpriseTeamsProvidingIndirectMembership()).isNull();
    }
}
