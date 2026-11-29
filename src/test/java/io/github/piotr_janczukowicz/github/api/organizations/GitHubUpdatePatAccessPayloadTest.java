package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdatePatAccessPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitHubUpdatePatAccessPayloadBuilder builder = GitHubUpdatePatAccessPayloadBuilder.builder(
                        OrganizationsCatalogFixtures.updatePatAccessPayload())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }
}
