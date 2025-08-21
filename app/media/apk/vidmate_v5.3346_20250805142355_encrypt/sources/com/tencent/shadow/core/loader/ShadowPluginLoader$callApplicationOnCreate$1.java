package com.tencent.shadow.core.loader;

import android.content.Context;
import com.tencent.shadow.core.loader.infos.PluginParts;
import com.tencent.shadow.core.loader.managers.PluginContentProviderManager;
import com.tencent.shadow.core.runtime.ShadowApplication;
import q4.h;
import x4.a;
import y4.g;
/* compiled from: ShadowPluginLoader.kt */
/* loaded from: classes.dex */
public final class ShadowPluginLoader$callApplicationOnCreate$1 extends g implements a<h> {
    public final /* synthetic */ String $partKey;
    public final /* synthetic */ ShadowPluginLoader this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShadowPluginLoader$callApplicationOnCreate$1(ShadowPluginLoader shadowPluginLoader, String str) {
        super(0);
        this.this$0 = shadowPluginLoader;
        this.$partKey = str;
    }

    @Override // x4.a
    public /* bridge */ /* synthetic */ h invoke() {
        invoke2();
        return h.f4128a;
    }

    /* renamed from: invoke  reason: avoid collision after fix types in other method */
    public final void invoke2() {
        Context context;
        PluginContentProviderManager pluginContentProviderManager;
        PluginParts pluginParts = this.this$0.getPluginParts(this.$partKey);
        if (pluginParts != null) {
            ShadowApplication application = pluginParts.getApplication();
            Thread.currentThread().setContextClassLoader(this.this$0.getMClassLoader());
            application.getResources();
            context = this.this$0.mHostAppContext;
            application.attachBaseContext(context);
            pluginContentProviderManager = this.this$0.mPluginContentProviderManager;
            pluginContentProviderManager.createContentProviderAndCallOnCreate(application, this.$partKey, pluginParts);
            application.onCreate();
            ShadowApplication.instance = application;
        }
    }
}
