package io.github.piotr_janczukowicz.github.api.campaigns;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateCampaignPayloadTest {

    @Test
    void constructor_shouldRefuse_whenNameIsTooShort() {
        final GitHubUpdateCampaignPayloadBuilder builder = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .name("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMinimumLength() {
        final GitHubUpdateCampaignPayloadBuilder builder = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .name("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenNameIsTooLong() {
        final GitHubUpdateCampaignPayloadBuilder builder = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .name("x".repeat(51));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenNameHasTheMaximumLength() {
        final GitHubUpdateCampaignPayloadBuilder builder = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .name("x".repeat(50));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooShort() {
        final GitHubUpdateCampaignPayloadBuilder builder = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .description("");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMinimumLength() {
        final GitHubUpdateCampaignPayloadBuilder builder = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .description("x".repeat(1));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubUpdateCampaignPayloadBuilder builder = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .description("x".repeat(256));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubUpdateCampaignPayloadBuilder builder = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .description("x".repeat(255));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenManagersHasTooManyItems() {
        final GitHubUpdateCampaignPayloadBuilder builder = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .managers(List.of(
                        "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7", "item-8",
                        "item-9", "item-10"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveManagersNull_whenManagersIsNull() {
        final GitHubUpdateCampaignPayload value = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .managers(null)
                .build();

        assertThat(value.managers()).isNull();
    }

    @Test
    void constructor_shouldCopyManagers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateCampaignPayload value = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .managers(source)
                .build();

        source.clear();

        assertThat(value.managers()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenTeamManagersHasTooManyItems() {
        final GitHubUpdateCampaignPayloadBuilder builder = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .teamManagers(List.of(
                        "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7", "item-8",
                        "item-9", "item-10"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveTeamManagersNull_whenTeamManagersIsNull() {
        final GitHubUpdateCampaignPayload value = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .teamManagers(null)
                .build();

        assertThat(value.teamManagers()).isNull();
    }

    @Test
    void constructor_shouldCopyTeamManagers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateCampaignPayload value = GitHubUpdateCampaignPayloadBuilder.builder(
                        CampaignsCatalogFixtures.updateCampaignPayload())
                .teamManagers(source)
                .build();

        source.clear();

        assertThat(value.teamManagers()).isEqualTo(List.of("item-0"));
    }
}
