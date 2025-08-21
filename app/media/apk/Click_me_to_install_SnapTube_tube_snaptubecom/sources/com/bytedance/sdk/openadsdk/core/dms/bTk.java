package com.bytedance.sdk.openadsdk.core.dms;

import android.os.Handler;
import android.util.Pair;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.iab.omid.library.bytedance2.adsession.FriendlyObstructionPurpose;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import o.c02;
/* loaded from: classes.dex */
public class bTk {
    final Set<Pair<View, FriendlyObstructionPurpose>> EW = new HashSet();
    private oIF NP;

    private bTk() {
        oA.EW(PS.EW());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void bTk() {
        if (this.NP != null) {
            try {
                EW((View) null, (FriendlyObstructionPurpose) null);
                this.NP.NP();
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void dZO() {
        oIF oif = this.NP;
        if (oif != null) {
            try {
                oif.lc();
            } catch (Throwable unused) {
            }
        }
    }

    private Handler oA() {
        return com.bytedance.sdk.component.utils.oIF.NP();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oIF() {
        oIF oif = this.NP;
        if (oif != null) {
            try {
                oif.Zd();
            } catch (Throwable unused) {
            }
        }
    }

    @UiThread
    public void Zd() {
        if (c02.w()) {
            dZO();
        } else {
            oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.bTk.8
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.dZO();
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(WebView webView) {
        try {
            if (this.NP == null) {
                this.NP = dZO.EW(webView);
            }
        } catch (Throwable th) {
            ypP.NP("createWebViewSession failed : ".concat(String.valueOf(th)));
            HashMap hashMap = new HashMap();
            hashMap.put("scene", "createWebViewSession");
            hashMap.put("message", th.getMessage());
            oA.EW(hashMap);
        }
    }

    @UiThread
    public void lc() {
        if (c02.w()) {
            oIF();
        } else {
            oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.bTk.7
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.oIF();
                }
            });
        }
    }

    public static bTk EW() {
        return new bTk();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(View view, Set<AJB> set) {
        try {
            if (this.NP == null) {
                this.NP = dZO.EW(view, set);
            }
        } catch (Throwable th) {
            ypP.NP("createVideoSession failed : ".concat(String.valueOf(th)));
            HashMap hashMap = new HashMap();
            hashMap.put("scene", "createVideoSession");
            hashMap.put("message", th.getMessage());
            oA.EW(hashMap);
        }
    }

    @UiThread
    public void EW(final WebView webView) {
        if (webView == null || this.NP != null) {
            return;
        }
        if (c02.w()) {
            NP(webView);
        } else {
            oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.bTk.1
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.NP(webView);
                }
            });
        }
    }

    public void EW(final View view, final Set<AJB> set) {
        if (this.NP != null || view == null || set == null) {
            return;
        }
        if (c02.w()) {
            NP(view, set);
        } else {
            oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.bTk.4
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.NP(view, set);
                }
            });
        }
    }

    @UiThread
    public void NP() {
        if (c02.w()) {
            bTk();
        } else {
            oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.bTk.5
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.bTk();
                }
            });
        }
    }

    @UiThread
    public void EW(final boolean z, final float f) {
        if (c02.w()) {
            NP(z, f);
        } else {
            oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.bTk.6
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.NP(z, f);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(boolean z, float f) {
        if (this.NP != null) {
            try {
                EW((View) null, (FriendlyObstructionPurpose) null);
                this.NP.EW(z, f);
            } catch (Throwable unused) {
            }
        }
    }

    @UiThread
    public void EW(@Nullable final View view, @Nullable final FriendlyObstructionPurpose friendlyObstructionPurpose) {
        if (c02.w()) {
            NP(view, friendlyObstructionPurpose);
        } else {
            oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.bTk.9
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.NP(view, friendlyObstructionPurpose);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(@Nullable View view, @Nullable FriendlyObstructionPurpose friendlyObstructionPurpose) {
        oIF oif = this.NP;
        try {
            if (oif == null) {
                if (view == null || friendlyObstructionPurpose == null) {
                    return;
                }
                this.EW.add(new Pair<>(view, friendlyObstructionPurpose));
                return;
            }
            if (view != null && friendlyObstructionPurpose != null) {
                oif.EW(view, friendlyObstructionPurpose);
            }
            if (this.EW.size() > 0) {
                oif.EW(this.EW);
                this.EW.clear();
            }
        } catch (Throwable unused) {
        }
    }

    @UiThread
    public void EW(final long j, final boolean z) {
        if (c02.w()) {
            NP(j, z);
        } else {
            oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.bTk.10
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.NP(j, z);
                }
            });
        }
    }

    @UiThread
    public void EW(final boolean z) {
        if (c02.w()) {
            NP(z);
        } else {
            oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.bTk.2
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.NP(z);
                }
            });
        }
    }

    public void NP(long j, boolean z) {
        oIF oif = this.NP;
        if (oif != null) {
            try {
                oif.EW(((float) j) / 1000.0f, z);
            } catch (Throwable unused) {
            }
        }
    }

    @UiThread
    public void EW(final int i) {
        if (c02.w()) {
            NP(i);
        } else {
            oA().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dms.bTk.3
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.NP(i);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(boolean z) {
        oIF oif = this.NP;
        if (oif != null) {
            try {
                oif.EW(z);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(int i) {
        oIF oif = this.NP;
        if (oif != null) {
            try {
                oif.NP(i);
            } catch (Throwable unused) {
            }
        }
    }
}
