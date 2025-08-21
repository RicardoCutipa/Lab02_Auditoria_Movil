package com.snaptube.ads.pangle;

import android.content.Context;
import com.bytedance.sdk.openadsdk.api.init.PAGConfig;
import com.bytedance.sdk.openadsdk.api.init.PAGSdk;
import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import net.pubnative.mediation.custom.AdSDKInitializer;
import net.pubnative.mediation.exception.AdSingleExceptionMessage;
import net.pubnative.mediation.exception.AdSingleRequestException;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.be1;
import o.cr3;
import o.d61;
import o.d62;
import o.dr3;
import o.i14;
import o.jh0;
import o.kh0;
import o.nc0;
import o.nf1;
import o.nn1;
import o.zd0;
/* loaded from: classes3.dex */
public final class PangleSDK extends AdSDKInitializer {
    public static final Companion c = new Companion(null);
    public static PangleSDK d;
    public final Context a;
    public final i14 b;

    /* loaded from: classes3.dex */
    public static final class Companion {
        public Companion() {
        }

        public final PangleSDK a() {
            PangleSDK pangleSDK = PangleSDK.d;
            if (pangleSDK != null) {
                return pangleSDK;
            }
            cr3.w("pangleSDK");
            return null;
        }

        public final synchronized PangleSDK b(Context context) {
            PangleSDK a;
            try {
                cr3.f(context, "context");
                if (PangleSDK.d != null) {
                    a = a();
                } else {
                    Context applicationContext = context.getApplicationContext();
                    cr3.e(applicationContext, "context.applicationContext");
                    d(new PangleSDK(applicationContext, null));
                    a = a();
                }
            } catch (Throwable th) {
                throw th;
            }
            return a;
        }

        public final void c(Context context) {
            cr3.f(context, "context");
            if (!PAGSdk.isInitSuccess()) {
                zd0.d(d61.a(nn1.b()), null, null, new PangleSDK$Companion$iniSdk$1(context, null), 3, null);
            }
        }

        public final void d(PangleSDK pangleSDK) {
            cr3.f(pangleSDK, "<set-?>");
            PangleSDK.d = pangleSDK;
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class a implements PAGSdk.PAGInitCallback {
        public final /* synthetic */ long a;
        public final /* synthetic */ jh0 b;

        public a(long j, jh0 jh0Var) {
            this.a = j;
            this.b = jh0Var;
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
        public void fail(int i, String str) {
            com.snaptube.ads_log_v2.a.c(System.currentTimeMillis() - this.a, "pangle", false);
            this.b.j(d62.a("", new AdSingleRequestException(AdSingleExceptionMessage.SDK_INITIALIZE_ERROR, 14)));
        }

        @Override // com.bytedance.sdk.openadsdk.api.init.PAGSdk.PAGInitCallback
        public void success() {
            com.snaptube.ads_log_v2.a.c(System.currentTimeMillis() - this.a, "pangle", true);
            jh0 jh0Var = this.b;
            Result.a aVar = Result.Companion;
            jh0Var.resumeWith(Result.m508constructorimpl(Boolean.TRUE));
        }
    }

    public /* synthetic */ PangleSDK(Context context, nf1 nf1Var) {
        this(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean e(Context context) {
        return context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0).getBoolean("/pangle/enable", false);
    }

    public final PAGConfig d() {
        return (PAGConfig) this.b.getValue();
    }

    public final Object f(Continuation continuation) {
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        if (!e(this.a)) {
            kh0Var.j(d62.a("", new AdSingleRequestException(AdSingleExceptionMessage.SDK_INITIALIZE_ERROR, 4)));
        }
        if (!PAGSdk.isInitSuccess()) {
            long currentTimeMillis = System.currentTimeMillis();
            PAGSdk.closeMultiWebViewFileLock();
            PAGSdk.init(this.a, d(), new a(currentTimeMillis, kh0Var));
        } else {
            Result.a aVar = Result.Companion;
            kh0Var.resumeWith(Result.m508constructorimpl(nc0.a(true)));
        }
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        return u;
    }

    @Override // net.pubnative.mediation.test.TestableSDK
    public String getTestAppId() {
        return "8025677";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public PangleSDK(android.content.Context r4) {
        /*
            r3 = this;
            java.lang.String r0 = "pref.fan"
            r1 = 0
            android.content.SharedPreferences r0 = r4.getSharedPreferences(r0, r1)
            java.lang.String r1 = "/pangle/app_id"
            java.lang.String r2 = "8041183"
            java.lang.String r0 = r0.getString(r1, r2)
            if (r0 != 0) goto L13
            java.lang.String r0 = ""
        L13:
            r1 = 2
            r2 = 0
            r3.<init>(r0, r2, r1, r2)
            r3.a = r4
            com.snaptube.ads.pangle.PangleSDK$config$2 r4 = new com.snaptube.ads.pangle.PangleSDK$config$2
            r4.<init>()
            o.i14 r4 = kotlin.b.b(r4)
            r3.b = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ads.pangle.PangleSDK.<init>(android.content.Context):void");
    }
}
