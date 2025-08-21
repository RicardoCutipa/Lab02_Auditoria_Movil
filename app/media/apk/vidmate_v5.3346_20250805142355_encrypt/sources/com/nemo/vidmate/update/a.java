package com.nemo.vidmate.update;

import android.app.Activity;
import com.tencent.shadow.core.common.InstalledApk;
import com.tencent.shadow.core.manager.installplugin.PluginConfig;
import com.tencent.shadow.dynamic.host.EnterCallback;
/* compiled from: InitWorkflow.kt */
/* loaded from: classes.dex */
public interface a {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f1060a = 0;

    /* compiled from: InitWorkflow.kt */
    /* renamed from: com.nemo.vidmate.update.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0015a {

        /* renamed from: a  reason: collision with root package name */
        public static a f1061a;
    }

    void a();

    PluginConfig b(boolean z5);

    void c(Activity activity, String str, EnterCallback enterCallback);

    void d();

    InstalledApk e();
}
