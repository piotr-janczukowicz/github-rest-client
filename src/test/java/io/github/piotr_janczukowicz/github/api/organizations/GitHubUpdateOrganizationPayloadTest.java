package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrganizationPayloadTest {

    @Test
    void constructor_shouldRefuse_whenDescriptionIsTooLong() {
        final GitHubUpdateOrganizationPayloadBuilder builder = GitHubUpdateOrganizationPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateOrganizationPayload())
                .description("x".repeat(161));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenDescriptionHasTheMaximumLength() {
        final GitHubUpdateOrganizationPayloadBuilder builder = GitHubUpdateOrganizationPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updateOrganizationPayload())
                .description("x".repeat(160));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
