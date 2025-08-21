package com.tencent.shadow.core.loader.exceptions;

import android.annotation.TargetApi;
/* compiled from: LoadPluginException.kt */
/* loaded from: classes.dex */
public final class LoadPluginException extends Exception {
    public LoadPluginException() {
    }

    public LoadPluginException(String str) {
        super(str);
    }

    public LoadPluginException(String str, Throwable th) {
        super(str, th);
    }

    public LoadPluginException(Throwable th) {
        super(th);
    }

    @TargetApi(24)
    public LoadPluginException(String str, Throwable th, boolean z5, boolean z6) {
        super(str, th, z5, z6);
    }
}
