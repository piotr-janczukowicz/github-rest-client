package io.github.piotr_janczukowicz.github.api.organizations;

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
class GitHubCreateOrganizationInvitationPayloadTest {

    @Test
    void constructor_shouldCopyTeamIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateOrganizationInvitationPayload value =
                GitHubCreateOrganizationInvitationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createOrganizationInvitationPayload())
                        .teamIds(source)
                        .build();

        source.clear();

        assertThat(value.teamIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldRefuse_whenNoRequiredSetIsGiven() {
        final GitHubCreateOrganizationInvitationPayloadBuilder builder =
                GitHubCreateOrganizationInvitationPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.createOrganizationInvitationPayload())
                        .inviteeId(null)
                        .email(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("at least one of inviteeId or email is required");
    }

    private static GitHubCreateOrganizationInvitationPayloadBuilder valid() {
        return GitHubCreateOrganizationInvitationPayloadBuilder.builder(
                OrganizationsCatalogFixtures.createOrganizationInvitationPayload());
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only invitee id is given",
                        valid().inviteeId(3_000_000_000L).email(null)),
                Arguments.of("only email is given", valid().inviteeId(null).email("item")));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateOrganizationInvitationPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
