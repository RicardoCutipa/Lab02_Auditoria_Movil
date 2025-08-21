package com.tencent.shadow.sample.plugin.runtime;

import android.annotation.SuppressLint;
import android.os.Bundle;
import r3.a;
@SuppressLint({"Registered"})
/* loaded from: classes.dex */
public class BlackPluginDefaultProxyActivity extends a {
    @Override // com.tencent.shadow.core.runtime.container.PluginContainerActivity, com.tencent.shadow.core.runtime.container.GeneratedPluginContainerActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        try {
            setRequestedOrientation(1);
        } catch (Exception unused) {
        }
        super.onCreate(bundle);
    }
}
