package com.phoenix.launch;

import android.content.Context;
import android.content.pm.ProviderInfo;
import com.wandoujia.base.config.GlobalConfig;
import o.di7;
import o.h11;
/* loaded from: classes3.dex */
public class FirebasePerfProvider extends com.google.firebase.perf.provider.FirebasePerfProvider {
    @Override // com.google.firebase.perf.provider.FirebasePerfProvider, android.content.ContentProvider
    public void attachInfo(Context context, ProviderInfo providerInfo) {
        GlobalConfig.setAppContext(context);
        if (di7.a().e()) {
            super.attachInfo(context, providerInfo);
        } else {
            h11.g().P(context);
        }
    }
}
