package com.bytedance.sdk.openadsdk.Zd;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class dZO {
    private final UtC EW;
    private int bTk;
    private int oA;
    private final WebView oIF;
    private long seu;
    private String dZO = "landingpage";
    private final Map<Integer, Long> NP = new HashMap();
    private final List<Integer> lc = new ArrayList();
    private final Map<Integer, String> Zd = new HashMap();

    public dZO(UtC utC, WebView webView) {
        this.EW = utC;
        this.oIF = webView;
    }

    public void EW(String str, int i) {
        if (EW(true)) {
            lc.EW(this.EW, this.dZO, this.oA, str, i);
            this.Zd.put(Integer.valueOf(this.oA), str);
            this.seu = SystemClock.elapsedRealtime();
        }
    }

    public void NP(String str) {
        String str2 = this.Zd.get(Integer.valueOf(this.oA));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        String str3 = str2;
        int i = this.oA;
        if (i > 0) {
            lc.EW(this.EW, this.dZO, i, str3, str, 1);
        }
    }

    public void lc(String str) {
        this.dZO = str;
    }

    public void EW(String str) {
        if (EW(false)) {
            lc.EW(this.EW, this.dZO, this.oA, str, (float) (SystemClock.elapsedRealtime() - this.seu));
        }
    }

    private void NP(boolean z) {
        try {
            WebBackForwardList copyBackForwardList = this.oIF.copyBackForwardList();
            if (copyBackForwardList != null) {
                if (z) {
                    this.oA = copyBackForwardList.getCurrentIndex() + 1;
                } else {
                    this.bTk = copyBackForwardList.getCurrentIndex() + 1;
                }
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("ArbitrageLandingLog", th.toString());
        }
    }

    public void EW(WebView webView, String str) {
        UtC utC = this.EW;
        if (utC == null || !com.bytedance.sdk.component.seu.NP.EW(utC.AJB().lc(), str)) {
            return;
        }
        String str2 = this.Zd.get(Integer.valueOf(this.oA));
        if (TextUtils.isEmpty(str2)) {
            str2 = "";
        }
        lc.EW(this.EW, this.dZO, this.oA, str2, str, 2);
    }

    private boolean EW(boolean z) {
        int i = z ? this.oA : this.bTk;
        NP(z);
        int i2 = z ? this.oA : this.bTk;
        return i2 > 0 && i2 != i;
    }
}
