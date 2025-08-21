package com.vungle.ads.internal.omsdk;

import android.util.Base64;
import android.view.View;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.internal.model.OmSdkData;
import com.vungle.ads.internal.util.Logger;
import java.net.URL;
import kotlin.Metadata;
import o.b47;
import o.cr3;
import o.dd8;
import o.gc;
import o.gl0;
import o.h8;
import o.ic;
import o.iv3;
import o.kc;
import o.ll8;
import o.lm5;
import o.nu3;
import o.qu3;
import o.uu0;
import o.ux3;
import o.ve5;
import o.ve6;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\b¢\u0006\u0004\b\r\u0010\fR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, d2 = {"Lcom/vungle/ads/internal/omsdk/NativeOMTracker;", "", "", "omSdkData", "<init>", "(Ljava/lang/String;)V", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lo/dd8;", "start", "(Landroid/view/View;)V", "stop", "()V", "impressionOccurred", "Lo/nu3;", "json", "Lo/nu3;", "Lo/gc;", "adSession", "Lo/gc;", "Lo/h8;", "adEvents", "Lo/h8;", "vungle-ads_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes4.dex */
public final class NativeOMTracker {
    @Nullable
    private h8 adEvents;
    @Nullable
    private gc adSession;
    @NotNull
    private final nu3 json;

    public NativeOMTracker(@NotNull String str) {
        OmSdkData omSdkData;
        String str2;
        String str3;
        String str4;
        cr3.f(str, "omSdkData");
        nu3 b = iv3.b(null, new vu2() { // from class: com.vungle.ads.internal.omsdk.NativeOMTracker$json$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((qu3) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull qu3 qu3Var) {
                cr3.f(qu3Var, "$this$Json");
                qu3Var.f(true);
                qu3Var.d(true);
                qu3Var.e(false);
            }
        }, 1, null);
        this.json = b;
        try {
            ic a = ic.a(CreativeType.NATIVE_DISPLAY, ImpressionType.BEGIN_TO_RENDER, Owner.NATIVE, Owner.NONE, false);
            lm5 a2 = lm5.a(BuildConfig.OMSDK_PARTNER_NAME, BuildConfig.VERSION_NAME);
            byte[] decode = Base64.decode(str, 0);
            if (decode != null) {
                String str5 = new String(decode, gl0.b);
                ux3 c = b47.c(b.a(), ve6.l(OmSdkData.class));
                cr3.d(c, "null cannot be cast to non-null type kotlinx.serialization.KSerializer<T of kotlinx.serialization.internal.Platform_commonKt.cast>");
                omSdkData = (OmSdkData) b.b(c, str5);
            } else {
                omSdkData = null;
            }
            if (omSdkData != null) {
                str2 = omSdkData.getVendorKey();
            } else {
                str2 = null;
            }
            if (omSdkData != null) {
                str3 = omSdkData.getVendorURL();
            } else {
                str3 = null;
            }
            URL url = new URL(str3);
            if (omSdkData != null) {
                str4 = omSdkData.getParams();
            } else {
                str4 = null;
            }
            ll8 a3 = ll8.a(str2, url, str4);
            cr3.e(a3, "verificationScriptResource");
            this.adSession = gc.a(a, kc.b(a2, Res.INSTANCE.getOM_JS$vungle_ads_release(), uu0.d(a3), null, null));
        } catch (Exception e) {
            Logger.Companion.e("NativeOMTracker", "error occured when create omsdk adSession:", e);
        }
    }

    public final void impressionOccurred() {
        h8 h8Var = this.adEvents;
        if (h8Var != null) {
            h8Var.b();
        }
    }

    public final void start(@NotNull View view) {
        gc gcVar;
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        if (ve5.b() && (gcVar = this.adSession) != null) {
            gcVar.c(view);
            gcVar.d();
            h8 a = h8.a(gcVar);
            this.adEvents = a;
            if (a != null) {
                a.c();
            }
        }
    }

    public final void stop() {
        gc gcVar = this.adSession;
        if (gcVar != null) {
            gcVar.b();
        }
        this.adSession = null;
    }
}
