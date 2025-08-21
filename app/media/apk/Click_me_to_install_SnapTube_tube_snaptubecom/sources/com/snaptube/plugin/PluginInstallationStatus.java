package com.snaptube.plugin;
/* loaded from: classes3.dex */
public final class PluginInstallationStatus {
    public final PluginId a;
    public final Status b;
    public final int c;
    public final long d;
    public String e;

    /* loaded from: classes3.dex */
    public enum Status {
        UNKNOWN,
        SUCCESS,
        FAILED,
        CANCELED,
        PENDING,
        PAUSED,
        INSTALLING
    }

    public PluginInstallationStatus(PluginId pluginId, Status status, int i, long j, String str) {
        this.a = pluginId;
        this.b = status;
        this.c = i;
        this.d = j;
        this.e = str;
    }

    public String a() {
        return this.e;
    }

    public PluginId b() {
        return this.a;
    }

    public Status c() {
        return this.b;
    }

    public void d(String str) {
        this.e = str;
    }
}
