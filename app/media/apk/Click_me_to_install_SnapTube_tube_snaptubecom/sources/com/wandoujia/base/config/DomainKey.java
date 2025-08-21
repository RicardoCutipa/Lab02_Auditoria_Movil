package com.wandoujia.base.config;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/wandoujia/base/config/DomainKey;", "", "defaultHost", "", "remoteKey", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;)V", "getDefaultHost", "()Ljava/lang/String;", "getRemoteKey", "UPGRADE", "PLUGINS_LATEST", "AD_API", "AD_CALLBACK", "AD_APPS", "AD_CONFIG", "AD_REPORT", "PUSH", "SNAPTUBE_API", "base-config_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public enum DomainKey {
    UPGRADE("upgrade.thejeu.com", "key.upgrade"),
    PLUGINS_LATEST("plugins.thejeu.com", "key.plugins"),
    AD_API("api.ad.snaptube.app", "key.ad_api"),
    AD_CALLBACK("callback.ad.snaptube.app", "key.ad_callback"),
    AD_APPS("api-event.falconnet.app", "key.ad_apps"),
    AD_CONFIG("config.ad.falconnet.app", "key.ad_config"),
    AD_REPORT("report.ad.snaptube.app", "key.ad_report"),
    PUSH("push.thejeu.com", "key.push"),
    SNAPTUBE_API("api.thejeu.com", "key.snaptube_api");
    
    @NotNull
    private final String defaultHost;
    @NotNull
    private final String remoteKey;

    DomainKey(String str, String str2) {
        this.defaultHost = str;
        this.remoteKey = str2;
    }

    @NotNull
    public final String getDefaultHost() {
        return this.defaultHost;
    }

    @NotNull
    public final String getRemoteKey() {
        return this.remoteKey;
    }
}
