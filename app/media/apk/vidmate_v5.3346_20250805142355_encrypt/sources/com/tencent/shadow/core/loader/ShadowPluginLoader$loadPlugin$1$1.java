package com.tencent.shadow.core.loader;

import c5.d;
import com.tencent.shadow.core.loader.managers.PluginServiceManager;
import y4.h;
import y4.n;
/* compiled from: ShadowPluginLoader.kt */
/* loaded from: classes.dex */
final /* synthetic */ class ShadowPluginLoader$loadPlugin$1$1 extends h {
    public ShadowPluginLoader$loadPlugin$1$1(ShadowPluginLoader shadowPluginLoader) {
        super(shadowPluginLoader);
    }

    @Override // c5.h
    public Object get() {
        return ShadowPluginLoader.access$getMPluginServiceManager$p((ShadowPluginLoader) this.receiver);
    }

    @Override // y4.b
    public String getName() {
        return "mPluginServiceManager";
    }

    @Override // y4.b
    public d getOwner() {
        n.f4803a.getClass();
        return new y4.d(ShadowPluginLoader.class);
    }

    @Override // y4.b
    public String getSignature() {
        return "getMPluginServiceManager()Lcom/tencent/shadow/core/loader/managers/PluginServiceManager;";
    }

    public void set(Object obj) {
        ((ShadowPluginLoader) this.receiver).mPluginServiceManager = (PluginServiceManager) obj;
    }
}
