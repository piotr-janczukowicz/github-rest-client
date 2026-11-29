package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubOrganizationInvitationTest {

    private static GitHubOrganizationInvitationBuilder valid() {
        return GitHubOrganizationInvitationBuilder.builder(CommonCatalogFixtures.organizationInvitation());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("role", valid().role(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("inviter", valid().inviter(null)),
                Arguments.of("nodeId", valid().nodeId(null)),
                Arguments.of("invitationTeamsUrl", valid().invitationTeamsUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubOrganizationInvitationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
