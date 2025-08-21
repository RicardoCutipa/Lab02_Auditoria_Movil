package com.tencent.shadow.core.loader.infos;
/* compiled from: ContainerProviderInfo.kt */
/* loaded from: classes.dex */
public class ContainerProviderInfo {
    private String authority;
    private String className;

    public ContainerProviderInfo(String str, String str2) {
        this.className = str;
        this.authority = str2;
    }

    public final String getAuthority() {
        return this.authority;
    }

    public final String getClassName() {
        return this.className;
    }

    public final void setAuthority(String str) {
        this.authority = str;
    }

    public final void setClassName(String str) {
        this.className = str;
    }
}
