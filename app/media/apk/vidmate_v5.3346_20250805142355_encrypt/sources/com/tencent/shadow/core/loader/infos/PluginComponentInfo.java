package com.tencent.shadow.core.loader.infos;

import android.os.Parcelable;
/* compiled from: PluginComponentInfo.kt */
/* loaded from: classes.dex */
public abstract class PluginComponentInfo implements Parcelable {
    private final String className;

    public PluginComponentInfo(String str) {
        this.className = str;
    }

    public final String getClassName() {
        return this.className;
    }
}
