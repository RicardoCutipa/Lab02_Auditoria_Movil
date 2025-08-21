package com.tencent.shadow.core.runtime.container;
/* loaded from: classes.dex */
public interface HostActivityDelegate extends GeneratedHostActivityDelegate {
    String getLoaderVersion();

    Object getPluginActivity();

    void setDelegator(HostActivityDelegator hostActivityDelegator);

    void setPartKey(String str);
}
