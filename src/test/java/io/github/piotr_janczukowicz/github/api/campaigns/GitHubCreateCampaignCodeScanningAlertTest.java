package io.github.piotr_janczukowicz.github.api.campaigns;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateCampaignCodeScanningAlertTest {

    @Test
    void constructor_shouldRefuseNull_whenAlertNumbersIsNull() {
        final GitHubCreateCampaignCodeScanningAlertBuilder builder =
                GitHubCreateCampaignCodeScanningAlertBuilder.builder(
                                CampaignsCatalogFixtures.createCampaignCodeScanningAlert())
                        .alertNumbers(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("alertNumbers");
    }

    @Test
    void constructor_shouldRefuse_whenAlertNumbersHasTooFewItems() {
        final GitHubCreateCampaignCodeScanningAlertBuilder builder =
                GitHubCreateCampaignCodeScanningAlertBuilder.builder(
                                CampaignsCatalogFixtures.createCampaignCodeScanningAlert())
                        .alertNumbers(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyAlertNumbers_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1));
        final GitHubCreateCampaignCodeScanningAlert value = GitHubCreateCampaignCodeScanningAlertBuilder.builder(
                        CampaignsCatalogFixtures.createCampaignCodeScanningAlert())
                .alertNumbers(source)
                .build();

        source.clear();

        assertThat(value.alertNumbers()).isEqualTo(List.of(1));
    }
}
