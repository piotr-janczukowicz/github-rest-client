package io.github.piotr_janczukowicz.github.rest.json;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.github.api.activity.GitHubEvent;
import io.github.piotr_janczukowicz.github.api.activity.GitHubEventPayloadUnknown;
import io.github.piotr_janczukowicz.github.api.common.GitHubProjectItemContentUnknown;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubAmazonS3OidcConfig;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubCreateAuditLogStreamPayload;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubCreateAuditLogStreamVendorSpecific;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubUpdateAuditLogStreamEmptyVendorSpecific;
import io.github.piotr_janczukowicz.github.api.enterpriseadmin.GitHubUpdateAuditLogStreamPayload;
import io.github.piotr_janczukowicz.github.api.projects.GitHubProjectItemContentType;
import io.github.piotr_janczukowicz.github.api.projects.GitHubProjectItemSimple;
import io.github.piotr_janczukowicz.github.api.secretscanning.GitHubSecretScanningLocation;
import io.github.piotr_janczukowicz.github.api.secretscanning.GitHubSecretScanningLocationDetailsUnknown;
import io.github.piotr_janczukowicz.github.api.secretscanning.GitHubSecretScanningLocationType;
import io.github.piotr_janczukowicz.json.JsonDecodeException;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import java.nio.charset.StandardCharsets;
import java.util.LinkedHashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.node.ObjectNode;

class GitHubSiblingUnionsMappingTest extends GitHubMappingTest {

    private static final String ACTIVITY = "/io/github/piotr_janczukowicz/github/api/activity/";
    private static final String PROJECTS = "/io/github/piotr_janczukowicz/github/api/projects/";
    private static final String SECRET_SCANNING = "/io/github/piotr_janczukowicz/github/api/secretscanning/";
    private static final String ENTERPRISE_ADMIN = "/io/github/piotr_janczukowicz/github/api/enterpriseadmin/";

    private ObjectNode fixture(final String name) {
        return ((ObjectNode) tree(name)).deepCopy();
    }

    private <T> T read(final JsonNode json, final Class<T> type) {
        return codec().decode(json.toString().getBytes(StandardCharsets.UTF_8), type);
    }

    private static Map<String, Object> body() {
        final Map<String, Object> body = new LinkedHashMap<>();
        body.put("future_property", "sample");
        body.put("nothing", null);
        return body;
    }

    private static ObjectNode unknownBody(final ObjectNode holder, final String component) {
        final ObjectNode unknown = holder.objectNode();
        unknown.put("future_property", "sample");
        unknown.putNull("nothing");
        holder.set(component, unknown);
        return holder;
    }

    @Test
    void decode_shouldKeepTheTypeAndTheBody_whenAnEventTypeIsNew() {
        final ObjectNode json =
                unknownBody(fixture(ACTIVITY + "event.json").put("type", "SponsorshipEvent"), "payload");

        final GitHubEvent event = read(json, GitHubEvent.class);

        assertSoftly(softly -> {
            softly.assertThat(event.payload()).isEqualTo(new GitHubEventPayloadUnknown(body()));
            softly.assertThat(event.type()).isEqualTo("SponsorshipEvent");
            softly.assertThat(treeOf(event)).isEqualTo(json);
        });
    }

    @Test
    void decode_shouldGiveTheUnknownTheUnrecognizedType_whenAnEventTypeIsNullOrMissing() {
        final ObjectNode nullType = unknownBody(fixture(ACTIVITY + "event.json"), "payload");
        nullType.putNull("type");
        final ObjectNode noType = unknownBody(fixture(ACTIVITY + "event.json"), "payload");
        noType.remove("type");

        for (final ObjectNode json : new ObjectNode[] {nullType, noType}) {
            final GitHubEvent event = read(json, GitHubEvent.class);

            assertThat(event.payload()).as(json.toString()).isEqualTo(new GitHubEventPayloadUnknown(body()));
            assertThat(event.type()).as(json.toString()).isEqualTo("unrecognized");
        }
    }

    @Test
    void decode_shouldRefuse_whenAnEventHasNoPayload() {
        final ObjectNode json = fixture(ACTIVITY + "event.json");
        json.remove("payload");

        final Throwable thrown = catchThrowable(() -> read(json, GitHubEvent.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class);
    }

    @Test
    void decode_shouldKeepTheUnrecognizedContent_whenAProjectItemContentTypeIsNew() {
        final ObjectNode json = unknownBody(
                fixture(PROJECTS + "project-item-simple.json").put("content_type", "Discussion"), "content");

        final GitHubProjectItemSimple item = read(json, GitHubProjectItemSimple.class);

        assertSoftly(softly -> {
            softly.assertThat(item.content()).isEqualTo(new GitHubProjectItemContentUnknown(body()));
            softly.assertThat(item.contentType()).isEqualTo(GitHubProjectItemContentType.UNRECOGNIZED);
        });
    }

    @Test
    void decode_shouldGiveTheUnknownAndUnrecognized_whenAProjectItemContentTypeIsMissing() {
        final ObjectNode json = unknownBody(fixture(PROJECTS + "project-item-simple.json"), "content");
        json.remove("content_type");

        final GitHubProjectItemSimple item = read(json, GitHubProjectItemSimple.class);

        assertSoftly(softly -> {
            softly.assertThat(item.content()).isEqualTo(new GitHubProjectItemContentUnknown(body()));
            softly.assertThat(item.contentType()).isEqualTo(GitHubProjectItemContentType.UNRECOGNIZED);
        });
    }

    @Test
    void decode_shouldGiveNullContent_whenAProjectItemHasNoContentOrNullContent() {
        final ObjectNode missing = fixture(PROJECTS + "project-item-simple.json");
        missing.remove("content");
        final ObjectNode nulled = fixture(PROJECTS + "project-item-simple.json");
        nulled.putNull("content");

        assertSoftly(softly -> {
            softly.assertThat(read(missing, GitHubProjectItemSimple.class).content())
                    .isNull();
            softly.assertThat(read(nulled, GitHubProjectItemSimple.class).content())
                    .isNull();
        });
    }

    @Test
    void decode_shouldKeepTheDetailsRaw_whenALocationTypeIsNew() {
        final ObjectNode json = unknownBody(
                fixture(SECRET_SCANNING + "secret-scanning-location.json").put("type", "gist"), "details");

        final GitHubSecretScanningLocation location = read(json, GitHubSecretScanningLocation.class);

        assertSoftly(softly -> {
            softly.assertThat(location.details()).isEqualTo(new GitHubSecretScanningLocationDetailsUnknown(body()));
            softly.assertThat(location.type()).isEqualTo(GitHubSecretScanningLocationType.UNRECOGNIZED);
        });
    }

    @Test
    void decode_shouldGiveNullDetails_whenALocationHasNoDetails() {
        final ObjectNode json = fixture(SECRET_SCANNING + "secret-scanning-location.json");
        json.remove("details");

        final GitHubSecretScanningLocation location = read(json, GitHubSecretScanningLocation.class);

        assertSoftly(softly -> {
            softly.assertThat(location.details()).isNull();
            softly.assertThat(location.type()).isEqualTo(GitHubSecretScanningLocationType.COMMIT);
        });
    }

    @Test
    void decode_shouldGiveTheUnknownAndUnrecognized_whenALocationHasNoType() {
        final ObjectNode json = unknownBody(fixture(SECRET_SCANNING + "secret-scanning-location.json"), "details");
        json.remove("type");

        final GitHubSecretScanningLocation location = read(json, GitHubSecretScanningLocation.class);

        assertSoftly(softly -> {
            softly.assertThat(location.details()).isEqualTo(new GitHubSecretScanningLocationDetailsUnknown(body()));
            softly.assertThat(location.type()).isEqualTo(GitHubSecretScanningLocationType.UNRECOGNIZED);
        });
    }

    @Test
    void decode_shouldWrapTheAmazonS3Config_whenTheStreamTypeIsAmazonS3() {
        final ObjectNode json = fixture(ENTERPRISE_ADMIN + "create-audit-log-stream-payload-as-amazon-s3.json");

        final GitHubCreateAuditLogStreamPayload payload = read(json, GitHubCreateAuditLogStreamPayload.class);

        assertSoftly(softly -> {
            softly.assertThat(payload.vendorSpecific())
                    .isInstanceOf(GitHubCreateAuditLogStreamVendorSpecific.AmazonS3.class);
            softly.assertThat(((GitHubCreateAuditLogStreamVendorSpecific.AmazonS3) payload.vendorSpecific()).value())
                    .isInstanceOf(GitHubAmazonS3OidcConfig.class);
            softly.assertThat(treeOf(payload)).isEqualTo(json);
        });
    }

    @Test
    void decode_shouldRefuse_whenTheAmazonS3AuthenticationTypeIsNew() {
        final ObjectNode json = fixture(ENTERPRISE_ADMIN + "create-audit-log-stream-payload-as-amazon-s3.json");
        ((ObjectNode) json.get("vendor_specific")).put("authentication_type", "kerberos");

        final Throwable thrown = catchThrowable(() -> read(json, GitHubCreateAuditLogStreamPayload.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class);
    }

    @Test
    void decode_shouldRefuse_whenAStreamTypeIsNewOrMissing() {
        final ObjectNode unknown = fixture(ENTERPRISE_ADMIN + "create-audit-log-stream-payload.json")
                .put("stream_type", "Kafka");
        final ObjectNode missing = fixture(ENTERPRISE_ADMIN + "create-audit-log-stream-payload.json");
        missing.remove("stream_type");

        assertSoftly(softly -> {
            softly.assertThat(catchThrowable(() -> read(unknown, GitHubCreateAuditLogStreamPayload.class)))
                    .isInstanceOf(JsonDecodeException.class);
            softly.assertThat(catchThrowable(() -> read(missing, GitHubCreateAuditLogStreamPayload.class)))
                    .isInstanceOf(JsonDecodeException.class);
        });
    }

    @Test
    void decode_shouldIgnoreTheProperties_whenAnAgent365VendorSpecificIsNotEmpty() {
        final ObjectNode json =
                fixture(ENTERPRISE_ADMIN + "update-audit-log-stream-payload-as-microsoft-agent-365.json");
        ((ObjectNode) json.get("vendor_specific")).put("anything", 1);

        final GitHubUpdateAuditLogStreamPayload payload = read(json, GitHubUpdateAuditLogStreamPayload.class);

        assertThat(payload.vendorSpecific()).isEqualTo(new GitHubUpdateAuditLogStreamEmptyVendorSpecific());
    }
}
