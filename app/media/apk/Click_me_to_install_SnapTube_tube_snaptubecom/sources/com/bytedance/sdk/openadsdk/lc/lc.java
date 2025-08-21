package com.bytedance.sdk.openadsdk.lc;

import android.app.Activity;
import android.content.Context;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.PVN;
import com.bytedance.sdk.openadsdk.lc.Zd;
import com.bytedance.sdk.openadsdk.lc.ypP;
import java.util.List;
/* loaded from: classes.dex */
public class lc implements PVN {
    public ypP EW;
    private final Context NP;
    private boolean Zd;
    private Zd lc;
    private PVN.EW oA;

    public lc(Context context, String str, List<FilterWord> list, String str2, String str3) {
        if (!(context instanceof Activity)) {
            com.bytedance.sdk.component.utils.ypP.NP("Dislike Initialization must use activity, please pass in TTAdManager.createAdNative(activity)");
        }
        this.NP = context;
        EW(str, list, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zd() {
        Context context = this.NP;
        if ((context instanceof Activity) && (!((Activity) context).isFinishing()) && !this.EW.isShowing()) {
            this.EW.show();
        }
    }

    private void EW(String str, List<FilterWord> list, String str2, String str3) {
        this.lc = new Zd(this.NP, str, list, str3);
        ypP ypp = new ypP(this.NP, this.lc.getDislikeManager());
        this.EW = ypp;
        ypp.EW(str, str2);
        this.EW.EW(str3);
        this.EW.EW(new ypP.EW() { // from class: com.bytedance.sdk.openadsdk.lc.lc.1
            @Override // com.bytedance.sdk.openadsdk.lc.ypP.EW
            public void EW() {
            }

            @Override // com.bytedance.sdk.openadsdk.lc.ypP.EW
            public void NP() {
                lc.this.EW();
            }

            @Override // com.bytedance.sdk.openadsdk.lc.ypP.EW
            public void lc() {
                lc.this.EW();
            }

            @Override // com.bytedance.sdk.openadsdk.lc.ypP.EW
            public void EW(int i, FilterWord filterWord, String str4) {
                lc.this.lc.onSuggestionSubmit(str4);
                lc.this.EW();
            }
        });
        this.lc.EW(new Zd.EW() { // from class: com.bytedance.sdk.openadsdk.lc.lc.2
            @Override // com.bytedance.sdk.openadsdk.lc.Zd.EW
            public void EW() {
                lc.this.EW(true);
                if (lc.this.lc != null && lc.this.lc.isShowing()) {
                    lc.this.lc.hide();
                }
                lc.this.Zd();
            }

            @Override // com.bytedance.sdk.openadsdk.lc.Zd.EW
            public void NP() {
                com.bytedance.sdk.component.utils.ypP.EW("TTAdDislikeImpl", "onDislikeDismiss: ");
                try {
                    if (lc.this.oA != null) {
                        lc.this.oA.EW();
                    }
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.EW("TTAdDislikeImpl", "dislike callback cancel error: ", th);
                }
            }

            @Override // com.bytedance.sdk.openadsdk.lc.Zd.EW
            public void EW(int i, FilterWord filterWord) {
                try {
                    if (!filterWord.hasSecondOptions() && lc.this.oA != null) {
                        lc.this.oA.EW(i, filterWord.getName());
                    }
                    com.bytedance.sdk.component.utils.ypP.EW("TTAdDislikeImpl", "onDislikeSelected: " + i + ", " + filterWord.getName());
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.EW("TTAdDislikeImpl", "dislike callback selected error: ", th);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.PVN
    public void NP() {
        Zd zd = this.lc;
        if (zd != null) {
            zd.destroy();
        }
    }

    public boolean lc() {
        return this.Zd;
    }

    @Override // com.bytedance.sdk.openadsdk.core.PVN
    public void EW() {
        Context context = this.NP;
        if (!(context instanceof Activity) || ((Activity) context).isFinishing() || this.lc.isShowing()) {
            return;
        }
        this.lc.show();
    }

    @Override // com.bytedance.sdk.openadsdk.core.PVN
    public void EW(PVN.EW ew) {
        this.oA = ew;
    }

    public void EW(String str) {
        Zd zd = this.lc;
        if (zd != null) {
            zd.EW(str);
        }
    }

    public void EW(boolean z) {
        this.Zd = z;
    }
}
