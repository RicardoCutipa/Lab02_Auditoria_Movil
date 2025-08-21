package com.snaptube.premium.ads;

import com.mbridge.msdk.MBridgeConstans;
import dagger.Lazy;
import dagger.internal.InjectedFieldSignature;
import javax.inject.Named;
import o.ee5;
import o.yp4;
/* loaded from: classes3.dex */
public abstract class c implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.ads.AdsManager.okHttpClient")
    @Named(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    public static void a(b bVar, Lazy<ee5> lazy) {
        bVar.c = lazy;
    }
}
