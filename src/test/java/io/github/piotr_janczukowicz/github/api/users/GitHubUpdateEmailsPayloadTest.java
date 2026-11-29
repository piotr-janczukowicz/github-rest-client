package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateEmailsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenEmailsIsNull() {
        final GitHubUpdateEmailsPayloadBuilder builder = GitHubUpdateEmailsPayloadBuilder.builder(
                        UsersCatalogFixtures.updateEmailsPayload())
                .emails(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("emails");
    }

    @Test
    void constructor_shouldRefuse_whenEmailsHasTooFewItems() {
        final GitHubUpdateEmailsPayloadBuilder builder = GitHubUpdateEmailsPayloadBuilder.builder(
                        UsersCatalogFixtures.updateEmailsPayload())
                .emails(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyEmails_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateEmailsPayload value = GitHubUpdateEmailsPayloadBuilder.builder(
                        UsersCatalogFixtures.updateEmailsPayload())
                .emails(source)
                .build();

        source.clear();

        assertThat(value.emails()).isEqualTo(List.of("item-0"));
    }
}
