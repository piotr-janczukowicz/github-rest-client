package io.github.piotr_janczukowicz.github.api.enterpriseteams;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubBulkRemoveEnterpriseTeamMembershipsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenUsernamesIsNull() {
        final GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder builder =
                GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder.builder(
                                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload())
                        .usernames(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("usernames");
    }

    @Test
    void constructor_shouldRefuse_whenUsernamesHasTooManyItems() {
        final GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder builder =
                GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder.builder(
                                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload())
                        .usernames(IntStream.rangeClosed(0, 1000)
                                .mapToObj(i -> "item-" + i)
                                .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyUsernames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubBulkRemoveEnterpriseTeamMembershipsPayload value =
                GitHubBulkRemoveEnterpriseTeamMembershipsPayloadBuilder.builder(
                                EnterpriseTeamsCatalogFixtures.bulkRemoveEnterpriseTeamMembershipsPayload())
                        .usernames(source)
                        .build();

        source.clear();

        assertThat(value.usernames()).isEqualTo(List.of("item-0"));
    }
}
