package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubManageSetMaintenancePayloadBuilder {

    private boolean enabled;
    private String uuid;
    private Instant when;
    private List<String> ipExceptionList;
    private String maintenanceModeMessage;

    private GitHubManageSetMaintenancePayloadBuilder() {}

    public static GitHubManageSetMaintenancePayloadBuilder builder() {
        return new GitHubManageSetMaintenancePayloadBuilder();
    }

    public static GitHubManageSetMaintenancePayloadBuilder builder(final GitHubManageSetMaintenancePayload from) {
        return new GitHubManageSetMaintenancePayloadBuilder()
                .enabled(from.enabled())
                .uuid(from.uuid())
                .when(from.when())
                .ipExceptionList(from.ipExceptionList())
                .maintenanceModeMessage(from.maintenanceModeMessage());
    }

    public GitHubManageSetMaintenancePayloadBuilder enabled(final boolean enabled) {
        this.enabled = enabled;
        return this;
    }

    public GitHubManageSetMaintenancePayloadBuilder uuid(final String uuid) {
        this.uuid = uuid;
        return this;
    }

    public GitHubManageSetMaintenancePayloadBuilder when(final Instant when) {
        this.when = when;
        return this;
    }

    public GitHubManageSetMaintenancePayloadBuilder ipExceptionList(final List<String> ipExceptionList) {
        this.ipExceptionList = ipExceptionList;
        return this;
    }

    public GitHubManageSetMaintenancePayloadBuilder maintenanceModeMessage(final String maintenanceModeMessage) {
        this.maintenanceModeMessage = maintenanceModeMessage;
        return this;
    }

    public GitHubManageSetMaintenancePayload build() {
        return new GitHubManageSetMaintenancePayload(enabled, uuid, when, ipExceptionList, maintenanceModeMessage);
    }
}
