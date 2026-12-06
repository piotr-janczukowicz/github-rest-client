package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.EnumUtils;

@Flavors(GitHubFlavor.GHES)
public enum GitHubManageClusterRole {
    BLANK("Blank"),
    ACTIONS_SERVER("ActionsServer"),
    CONSUL_SERVER("ConsulServer"),
    ELASTICSEARCH_SERVER("ElasticsearchServer"),
    GIT_SERVER("GitServer"),
    JOB_SERVER("JobServer"),
    LAUNCH_SERVER("LaunchServer"),
    MEMCACHE_SERVER("MemcacheServer"),
    METRICS_SERVER("MetricsServer"),
    MSSQL_SERVER("MssqlServer"),
    MYSQL_SERVER("MysqlServer"),
    PAGES_SERVER("PagesServer"),
    REDIS_SERVER("RedisServer"),
    STORAGE_SERVER("StorageServer"),
    WEB_SERVER("WebServer"),
    UNRECOGNIZED("unrecognized");

    private static final EnumUtils.ValueIndex<GitHubManageClusterRole> VALUE_INDEX =
            EnumUtils.index(GitHubManageClusterRole.class, GitHubManageClusterRole::value);

    private final String value;

    GitHubManageClusterRole(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant, or {@link #UNRECOGNIZED} if no constant has {@code value}
     * @throws NullPointerException if {@code value} is {@code null}
     */
    @JsonCreator
    public static GitHubManageClusterRole of(final String value) {
        return VALUE_INDEX.of(value, UNRECOGNIZED);
    }
}
