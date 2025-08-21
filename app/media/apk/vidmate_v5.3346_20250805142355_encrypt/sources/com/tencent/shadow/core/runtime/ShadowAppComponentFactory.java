package com.tencent.shadow.core.runtime;

import android.content.BroadcastReceiver;
import android.content.ContentProvider;
import android.content.Intent;
/* loaded from: classes.dex */
public class ShadowAppComponentFactory {
    public ShadowActivity instantiateActivity(ClassLoader classLoader, String str, Intent intent) {
        return (ShadowActivity) classLoader.loadClass(str).newInstance();
    }

    public ShadowApplication instantiateApplication(ClassLoader classLoader, String str) {
        return (ShadowApplication) classLoader.loadClass(str).newInstance();
    }

    public ContentProvider instantiateProvider(ClassLoader classLoader, String str) {
        return (ContentProvider) classLoader.loadClass(str).newInstance();
    }

    public BroadcastReceiver instantiateReceiver(ClassLoader classLoader, String str, Intent intent) {
        return (BroadcastReceiver) classLoader.loadClass(str).newInstance();
    }

    public ShadowService instantiateService(ClassLoader classLoader, String str, Intent intent) {
        return (ShadowService) classLoader.loadClass(str).newInstance();
    }
}
