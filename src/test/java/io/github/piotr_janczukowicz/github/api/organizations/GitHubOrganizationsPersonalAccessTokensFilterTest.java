package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.GitHubDirection;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationsPersonalAccessTokensFilterTest {

    @Test
    void constructor_shouldRefuse_whenOwnerHasTooManyItems() {
        final GitHubOrganizationsPersonalAccessTokensFilterBuilder builder =
                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder(
                                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder()
                                        .sort(GitHubOrganizationPersonalAccessTokenSort.CREATED_AT)
                                        .direction(GitHubDirection.ASC)
                                        .owner(List.of("owner"))
                                        .repository("Hello-World")
                                        .permission("issues_read")
                                        .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                        .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                        .tokenId(List.of("token_id"))
                                        .build())
                        .owner(List.of(
                                "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7",
                                "item-8", "item-9", "item-10"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveOwnerNull_whenOwnerIsNull() {
        final GitHubOrganizationsPersonalAccessTokensFilter value =
                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder(
                                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder()
                                        .sort(GitHubOrganizationPersonalAccessTokenSort.CREATED_AT)
                                        .direction(GitHubDirection.ASC)
                                        .owner(List.of("owner"))
                                        .repository("Hello-World")
                                        .permission("issues_read")
                                        .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                        .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                        .tokenId(List.of("token_id"))
                                        .build())
                        .owner(null)
                        .build();

        assertThat(value.owner()).isNull();
    }

    @Test
    void constructor_shouldCopyOwner_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubOrganizationsPersonalAccessTokensFilter value =
                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder(
                                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder()
                                        .sort(GitHubOrganizationPersonalAccessTokenSort.CREATED_AT)
                                        .direction(GitHubDirection.ASC)
                                        .owner(List.of("owner"))
                                        .repository("Hello-World")
                                        .permission("issues_read")
                                        .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                        .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                        .tokenId(List.of("token_id"))
                                        .build())
                        .owner(source)
                        .build();

        source.clear();

        assertThat(value.owner()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldRefuse_whenTokenIdHasTooManyItems() {
        final GitHubOrganizationsPersonalAccessTokensFilterBuilder builder =
                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder(
                                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder()
                                        .sort(GitHubOrganizationPersonalAccessTokenSort.CREATED_AT)
                                        .direction(GitHubDirection.ASC)
                                        .owner(List.of("owner"))
                                        .repository("Hello-World")
                                        .permission("issues_read")
                                        .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                        .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                        .tokenId(List.of("token_id"))
                                        .build())
                        .tokenId(List.of(
                                "item-0", "item-1", "item-2", "item-3", "item-4", "item-5", "item-6", "item-7",
                                "item-8", "item-9", "item-10", "item-11", "item-12", "item-13", "item-14", "item-15",
                                "item-16", "item-17", "item-18", "item-19", "item-20", "item-21", "item-22", "item-23",
                                "item-24", "item-25", "item-26", "item-27", "item-28", "item-29", "item-30", "item-31",
                                "item-32", "item-33", "item-34", "item-35", "item-36", "item-37", "item-38", "item-39",
                                "item-40", "item-41", "item-42", "item-43", "item-44", "item-45", "item-46", "item-47",
                                "item-48", "item-49", "item-50"));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldLeaveTokenIdNull_whenTokenIdIsNull() {
        final GitHubOrganizationsPersonalAccessTokensFilter value =
                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder(
                                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder()
                                        .sort(GitHubOrganizationPersonalAccessTokenSort.CREATED_AT)
                                        .direction(GitHubDirection.ASC)
                                        .owner(List.of("owner"))
                                        .repository("Hello-World")
                                        .permission("issues_read")
                                        .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                        .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                        .tokenId(List.of("token_id"))
                                        .build())
                        .tokenId(null)
                        .build();

        assertThat(value.tokenId()).isNull();
    }

    @Test
    void constructor_shouldCopyTokenId_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubOrganizationsPersonalAccessTokensFilter value =
                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder(
                                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder()
                                        .sort(GitHubOrganizationPersonalAccessTokenSort.CREATED_AT)
                                        .direction(GitHubDirection.ASC)
                                        .owner(List.of("owner"))
                                        .repository("Hello-World")
                                        .permission("issues_read")
                                        .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                        .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                        .tokenId(List.of("token_id"))
                                        .build())
                        .tokenId(source)
                        .build();

        source.clear();

        assertThat(value.tokenId()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubOrganizationsPersonalAccessTokensFilter filter =
                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder()
                        .sort(GitHubOrganizationPersonalAccessTokenSort.CREATED_AT)
                        .direction(GitHubDirection.ASC)
                        .owner(List.of("owner"))
                        .repository("Hello-World")
                        .permission("issues_read")
                        .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                        .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                        .tokenId(List.of("token_id"))
                        .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("sort", List.of("created_at")),
                        Map.entry("direction", List.of("asc")),
                        Map.entry("owner[]", List.of("owner")),
                        Map.entry("repository", List.of("Hello-World")),
                        Map.entry("permission", List.of("issues_read")),
                        Map.entry("last_used_before", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("last_used_after", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("token_id[]", List.of("token_id")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubOrganizationsPersonalAccessTokensFilter filter =
                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder()
                        .sort(GitHubOrganizationPersonalAccessTokenSort.CREATED_AT)
                        .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("sort", List.of("created_at")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubOrganizationsPersonalAccessTokensFilter filter =
                GitHubOrganizationsPersonalAccessTokensFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenOwnerHasTwo() {
        final GitHubOrganizationsPersonalAccessTokensFilter filter =
                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder(
                                GitHubOrganizationsPersonalAccessTokensFilter.empty())
                        .owner(List.of("a", "b"))
                        .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("owner[]", List.of("a", "b"));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenTokenIdHasTwo() {
        final GitHubOrganizationsPersonalAccessTokensFilter filter =
                GitHubOrganizationsPersonalAccessTokensFilterBuilder.builder(
                                GitHubOrganizationsPersonalAccessTokensFilter.empty())
                        .tokenId(List.of("a", "b"))
                        .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("token_id[]", List.of("a", "b"));
    }
}
