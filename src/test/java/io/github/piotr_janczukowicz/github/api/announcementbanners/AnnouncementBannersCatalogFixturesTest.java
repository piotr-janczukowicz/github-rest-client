package io.github.piotr_janczukowicz.github.api.announcementbanners;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AnnouncementBannersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenAnnouncementBannerIsCopied() {
        final GitHubAnnouncementBanner fixture = AnnouncementBannersCatalogFixtures.announcementBanner();

        assertThat(GitHubAnnouncementBannerBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
