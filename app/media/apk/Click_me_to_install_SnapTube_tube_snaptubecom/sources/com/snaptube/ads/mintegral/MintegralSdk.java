package com.snaptube.ads.mintegral;

import android.content.Context;
import com.mbridge.msdk.mbbid.out.BidManager;
import com.mbridge.msdk.out.MBConfiguration;
import com.mbridge.msdk.out.MBridgeSDKFactory;
import com.mbridge.msdk.out.SDKInitStatusListener;
import com.mbridge.msdk.system.MBridgeSDKImpl;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.b;
import net.pubnative.mediation.custom.AdSDKInitializer;
import net.pubnative.mediation.request.BiddingAdRequestManager;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.d61;
import o.i14;
import o.nn1;
import o.tu2;
import o.ut4;
import o.zd0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class MintegralSdk extends AdSDKInitializer {
    public static volatile boolean b;
    public static volatile boolean c;
    public static String e;
    public static final MintegralSdk a = new MintegralSdk();
    public static final i14 d = b.b(new tu2() { // from class: com.snaptube.ads.mintegral.MintegralSdk$sdkInitListenerList$2
        @Override // o.tu2
        @NotNull
        public final List<SDKInitStatusListener> invoke() {
            return new ArrayList();
        }
    });

    /* loaded from: classes3.dex */
    public static final class a implements SDKInitStatusListener {
        public final /* synthetic */ Context a;
        public final /* synthetic */ long b;

        public a(Context context, long j) {
            this.a = context;
            this.b = j;
        }

        @Override // com.mbridge.msdk.out.SDKInitStatusListener
        public void onInitFail(String str) {
            MintegralSdk mintegralSdk = MintegralSdk.a;
            mintegralSdk.l(false, str);
            mintegralSdk.o(false);
            com.snaptube.ads_log_v2.a.c(System.currentTimeMillis() - this.b, "mintegral", false);
        }

        @Override // com.mbridge.msdk.out.SDKInitStatusListener
        public void onInitSuccess() {
            MintegralSdk mintegralSdk = MintegralSdk.a;
            mintegralSdk.n(true);
            MintegralSdk.m(mintegralSdk, true, null, 2, null);
            MintegralSdk.e = BidManager.getBuyerUid(this.a);
            GlobalConfig.setMintegralBiddingToken(MintegralSdk.e);
            com.snaptube.ads_log_v2.a.c(System.currentTimeMillis() - this.b, "mintegral", true);
            BiddingAdRequestManager.INSTANCE.registerBiddingAdRequest("mintegral", new ut4());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public MintegralSdk() {
        /*
            r5 = this;
            android.content.Context r0 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            java.lang.String r1 = "pref.fan"
            r2 = 0
            android.content.SharedPreferences r0 = r0.getSharedPreferences(r1, r2)
            java.lang.String r3 = "/mintegral/app_id"
            java.lang.String r4 = "250897"
            java.lang.String r0 = r0.getString(r3, r4)
            java.lang.String r3 = ""
            if (r0 != 0) goto L18
            r0 = r3
        L18:
            android.content.Context r4 = com.wandoujia.base.config.GlobalConfig.getAppContext()
            android.content.SharedPreferences r1 = r4.getSharedPreferences(r1, r2)
            java.lang.String r2 = "/mintegral/app_key"
            java.lang.String r4 = "e6e0b472a22551040b1c32af40cf2456"
            java.lang.String r1 = r1.getString(r2, r4)
            if (r1 != 0) goto L2b
            goto L2c
        L2b:
            r3 = r1
        L2c:
            r5.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ads.mintegral.MintegralSdk.<init>():void");
    }

    public static /* synthetic */ void j(MintegralSdk mintegralSdk, Context context, SDKInitStatusListener sDKInitStatusListener, int i, Object obj) {
        if ((i & 2) != 0) {
            sDKInitStatusListener = null;
        }
        mintegralSdk.i(context, sDKInitStatusListener);
    }

    public static /* synthetic */ void m(MintegralSdk mintegralSdk, boolean z, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        mintegralSdk.l(z, str);
    }

    public final synchronized void d(SDKInitStatusListener sDKInitStatusListener) {
        f().add(sDKInitStatusListener);
    }

    public final String e() {
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        if (!k(appContext)) {
            return "";
        }
        String str = e;
        if (str != null) {
            return str;
        }
        String mintegralBiddingToken = GlobalConfig.getMintegralBiddingToken();
        MintegralSdk mintegralSdk = a;
        Context appContext2 = GlobalConfig.getAppContext();
        cr3.e(appContext2, "getAppContext()");
        j(mintegralSdk, appContext2, null, 2, null);
        cr3.e(mintegralBiddingToken, "getMintegralBiddingToken…Config.getAppContext()) }");
        return mintegralBiddingToken;
    }

    public final List f() {
        return (List) d.getValue();
    }

    public final String g() {
        return MBConfiguration.SDK_VERSION;
    }

    @Override // net.pubnative.mediation.test.TestableSDK
    public String getTestAppId() {
        return "144002";
    }

    @Override // net.pubnative.mediation.test.TestableSDK
    public String getTestAppKey() {
        return "7c22942b749fe6a6e361b675e96b3ee9";
    }

    public final void h(Context context) {
        cr3.f(context, "context");
        if (k(context)) {
            zd0.d(d61.a(nn1.b()), null, null, new MintegralSdk$initSdk$1(context, null), 3, null);
        }
    }

    public final void i(Context context, SDKInitStatusListener sDKInitStatusListener) {
        cr3.f(context, "context");
        if (!k(context)) {
            if (sDKInitStatusListener != null) {
                sDKInitStatusListener.onInitFail("Mintegral SDK is disabled.");
            }
        } else if (b) {
            if (sDKInitStatusListener != null) {
                sDKInitStatusListener.onInitSuccess();
            }
        } else {
            if (sDKInitStatusListener != null) {
                a.d(sDKInitStatusListener);
            }
            if (!c) {
                c = true;
                long currentTimeMillis = System.currentTimeMillis();
                MBridgeSDKImpl mBridgeSDK = MBridgeSDKFactory.getMBridgeSDK();
                MintegralSdk mintegralSdk = a;
                mBridgeSDK.init(mBridgeSDK.getMBConfigurationMap(mintegralSdk.getAppId(), mintegralSdk.getAppKey()), context.getApplicationContext(), new a(context, currentTimeMillis));
            }
        }
    }

    public final boolean k(Context context) {
        return context.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0).getBoolean("/mintegral/enable", true);
    }

    public final synchronized void l(boolean z, String str) {
        String str2;
        try {
            Iterator it2 = f().iterator();
            while (it2.hasNext()) {
                SDKInitStatusListener sDKInitStatusListener = (SDKInitStatusListener) it2.next();
                if (z) {
                    sDKInitStatusListener.onInitSuccess();
                } else {
                    if (str == null) {
                        str2 = "no valid msg.";
                    } else {
                        str2 = str;
                    }
                    sDKInitStatusListener.onInitFail(str2);
                }
                it2.remove();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void n(boolean z) {
        b = z;
    }

    public final void o(boolean z) {
        c = z;
    }
}
