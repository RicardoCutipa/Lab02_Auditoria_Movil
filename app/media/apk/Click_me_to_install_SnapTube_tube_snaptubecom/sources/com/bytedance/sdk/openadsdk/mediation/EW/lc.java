package com.bytedance.sdk.openadsdk.mediation.EW;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.mediation.NP.Zd.bTk;
import com.bytedance.sdk.openadsdk.mediation.YB.Mw;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitConfiguration;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback;
/* loaded from: classes.dex */
public class lc {
    private Context EW;
    private Zd NP;
    private bTk Zd;
    private boolean lc;

    public lc(Context context) {
        this.EW = context;
    }

    public void EW(String str, Zd zd) {
        this.NP = zd;
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW lc = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().lc(str);
        if (this.lc || lc != null) {
            EW(str, lc);
        }
    }

    private void EW(final String str, @Nullable com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW ew) {
        PAGMAdapter EW;
        if (this.EW == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMInitAdn", "adn init context is null");
            Zd zd = this.NP;
            if (zd != null) {
                zd.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(1, "adn init context is null"));
                return;
            }
            return;
        }
        if (ew != null && ew.lc().lc()) {
            EW = EW.EW().NP(str);
        } else {
            EW = EW.EW().EW(str);
        }
        if (EW == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("PAGMInitAdn", "get adapter object fail");
            Zd zd2 = this.NP;
            if (zd2 != null) {
                zd2.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(2, "get adapter object fail"));
                return;
            }
            return;
        }
        Bundle bundle = new Bundle();
        if (ew != null) {
            bundle = EW.EW(ew.oIF());
            if (ew.oA()) {
                Zd zd3 = this.NP;
                if (zd3 != null) {
                    zd3.EW();
                }
                com.bytedance.sdk.openadsdk.mediation.seu.EW.EW(str, new Pair(Boolean.TRUE, "no initialize is 1"));
                return;
            }
            bundle.putString("app_id", ew.EW());
            bundle.putString("app_key", ew.NP());
        }
        Bundle bundle2 = bundle;
        if (this.lc && this.Zd != null) {
            throw null;
        }
        try {
            EW.initialize(new PAGMInitConfiguration(this.EW.getApplicationContext(), bundle2, com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().AJB(), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().ypP(), com.bytedance.sdk.openadsdk.mediation.oA.EW.EW().NP().YB(), com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP()), new PAGMInitializationCompleteCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.EW.lc.1
                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback
                public void onInitializationFailed(@NonNull PAGMErrorModel pAGMErrorModel) {
                    if (lc.this.NP != null) {
                        lc.this.NP.EW(new com.bytedance.sdk.openadsdk.mediation.NP.EW(pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage()));
                    }
                    if (pAGMErrorModel != null) {
                        String str2 = str;
                        Boolean bool = Boolean.FALSE;
                        com.bytedance.sdk.openadsdk.mediation.seu.EW.EW(str2, new Pair(bool, "errorCode = " + pAGMErrorModel.getErrorCode() + " errorMessage = " + pAGMErrorModel.getErrorMessage()));
                    }
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.PAGMInitializationCompleteCallback
                public void onInitializationSucceeded() {
                    if (lc.this.NP != null) {
                        lc.this.NP.EW();
                    }
                    if (TextUtils.equals(str, "pangle")) {
                        Mw.EW(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
                    }
                    com.bytedance.sdk.openadsdk.mediation.seu.EW.EW(str, new Pair(Boolean.TRUE, ""));
                }
            });
        } catch (Throwable unused) {
            Boolean bool = Boolean.FALSE;
            com.bytedance.sdk.openadsdk.mediation.seu.EW.EW(str, new Pair(bool, "errorCode = 1 errorMessage = " + str + " adn sdk not found"));
        }
    }
}
