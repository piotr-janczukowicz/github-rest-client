package io.github.piotr_janczukowicz.github.api.campaigns;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateCampaignPayloadTest {

    private static GitHubCreateCampaignPayloadBuilder valid() {
        return GitHubCreateCampaignPayloadBuilder.builder(CampaignsCatalogFixtures.createCampaignPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("endsAt", valid().endsAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateCampaignPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .name("x".repeat(51));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .name("x".repeat(50));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooShort() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .description("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMinimumLength() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .description("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .description("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .description("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenManagersHasTooManyItems() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .managers(List.of(
                        "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7", "item-8",
                        "item-9", "item-10"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveManagersNull_whenManagersIsNull() {
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .managers(null)
                .build();

        assertThat(value.managers()).isNull();
    }

    @Test
    void constructor_shouldCopyManagers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .managers(source)
                .build();

        source.clear();

        assertThat(value.managers()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenTeamManagersHasTooManyItems() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .teamManagers(List.of(
                        "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7", "item-8",
                        "item-9", "item-10"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveTeamManagersNull_whenTeamManagersIsNull() {
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .teamManagers(null)
                .build();

        assertThat(value.teamManagers()).isNull();
    }

    @Test
    void constructor_shouldCopyTeamManagers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .teamManagers(source)
                .build();

        source.clear();

        assertThat(value.teamManagers()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenCodeScanningAlertsHasTooFewItems() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .secretScanningAlerts(null)
                .codeScanningAlerts(OptionalNull.of(List.of()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyCodeScanningAlerts_whenSourceChanges() {
        final List<GitHubCreateCampaignCodeScanningAlert> source =
                new ArrayList<>(List.of(CampaignsCatalogFixtures.createCampaignCodeScanningAlert()));
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .secretScanningAlerts(null)
                .codeScanningAlerts(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.codeScanningAlerts())
                .isEqualTo(OptionalNull.of(List.of(CampaignsCatalogFixtures.createCampaignCodeScanningAlert())));
    }

    @Test
    void constructor_shouldKeepCodeScanningAlertsCleared_whenCodeScanningAlertsIsOfNull() {
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .secretScanningAlerts(null)
                .codeScanningAlerts(OptionalNull.ofNull())
                .build();

        assertThat(value.codeScanningAlerts()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveCodeScanningAlertsNull_whenCodeScanningAlertsIsNull() {
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .secretScanningAlerts(
                        OptionalNull.of(List.of(CampaignsCatalogFixtures.createCampaignSecretScanningAlert())))
                .codeScanningAlerts(null)
                .build();

        assertThat(value.codeScanningAlerts()).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenSecretScanningAlertsHasTooFewItems() {
        final GitHubCreateCampaignPayloadBuilder builder = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .codeScanningAlerts(null)
                .secretScanningAlerts(OptionalNull.of(List.of()));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopySecretScanningAlerts_whenSourceChanges() {
        final List<GitHubCreateCampaignSecretScanningAlert> source =
                new ArrayList<>(List.of(CampaignsCatalogFixtures.createCampaignSecretScanningAlert()));
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .codeScanningAlerts(null)
                .secretScanningAlerts(OptionalNull.of(source))
                .build();

        source.clear();

        assertThat(value.secretScanningAlerts())
                .isEqualTo(OptionalNull.of(List.of(CampaignsCatalogFixtures.createCampaignSecretScanningAlert())));
    }

    @Test
    void constructor_shouldKeepSecretScanningAlertsCleared_whenSecretScanningAlertsIsOfNull() {
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .codeScanningAlerts(null)
                .secretScanningAlerts(OptionalNull.ofNull())
                .build();

        assertThat(value.secretScanningAlerts()).isEqualTo(OptionalNull.ofNull());
    }

    @Test
    void constructor_shouldLeaveSecretScanningAlertsNull_whenSecretScanningAlertsIsNull() {
        final GitHubCreateCampaignPayload value = GitHubCreateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignPayload())
                .codeScanningAlerts(
                        OptionalNull.of(List.of(CampaignsCatalogFixtures.createCampaignCodeScanningAlert())))
                .secretScanningAlerts(null)
                .build();

        assertThat(value.secretScanningAlerts()).isNull();
    }

    private static Stream<Arguments> unmetRequirements() {
        return Stream.of(
                Arguments.of(
                        "no required set is given",
                        valid().codeScanningAlerts(null).secretScanningAlerts(null),
                        "exactly one of codeScanningAlerts or secretScanningAlerts is required"),
                Arguments.of(
                        "code scanning alerts and secret scanning alerts are given",
                        valid().codeScanningAlerts(OptionalNull.of(
                                        List.of(CampaignsCatalogFixtures.createCampaignCodeScanningAlert())))
                                .secretScanningAlerts(OptionalNull.of(
                                        List.of(CampaignsCatalogFixtures.createCampaignSecretScanningAlert()))),
                        "exactly one of codeScanningAlerts or secretScanningAlerts is required"));
    }

    @MethodSource("unmetRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuse_whenARequirementIsNotMet(
            final String name, final GitHubCreateCampaignPayloadBuilder builder, final String message) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessage(message);
    }

    private static Stream<Arguments> metRequirements() {
        return Stream.of(
                Arguments.of(
                        "only code scanning alerts is given",
                        valid().codeScanningAlerts(OptionalNull.of(
                                        List.of(CampaignsCatalogFixtures.createCampaignCodeScanningAlert())))
                                .secretScanningAlerts(null)),
                Arguments.of(
                        "only secret scanning alerts is given",
                        valid().codeScanningAlerts(null)
                                .secretScanningAlerts(OptionalNull.of(
                                        List.of(CampaignsCatalogFixtures.createCampaignSecretScanningAlert())))),
                Arguments.of(
                        "code scanning alerts is explicitly null",
                        valid().codeScanningAlerts(OptionalNull.ofNull()).secretScanningAlerts(null)),
                Arguments.of(
                        "secret scanning alerts is explicitly null",
                        valid().codeScanningAlerts(null).secretScanningAlerts(OptionalNull.ofNull())));
    }

    @MethodSource("metRequirements")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldAccept_whenRequirementsAreMet(
            final String name, final GitHubCreateCampaignPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
