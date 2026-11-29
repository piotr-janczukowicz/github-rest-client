package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateSocialAccountsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenAccountUrlsIsNull() {
        final GitHubUpdateSocialAccountsPayloadBuilder builder = GitHubUpdateSocialAccountsPayloadBuilder.builder(
                        UsersCatalogFixtures.updateSocialAccountsPayload())
                .accountUrls(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("accountUrls");
    }

    @Test
    void constructor_shouldCopyAccountUrls_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubUpdateSocialAccountsPayload value = GitHubUpdateSocialAccountsPayloadBuilder.builder(
                        UsersCatalogFixtures.updateSocialAccountsPayload())
                .accountUrls(source)
                .build();

        source.clear();

        assertThat(value.accountUrls()).isEqualTo(List.of("item-0"));
    }
}
