package com.bytedance.sdk.component.EW;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.sdk.component.EW.YB;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.util.LinkedHashSet;
import java.util.Set;
/* loaded from: classes.dex */
public class AJB {
    Wd AJB;
    WebView EW;
    boolean Jjt;
    YB.EW Mw;
    EW NP;
    boolean Wd;
    dZO Zd;
    boolean bTk;
    boolean dZO;
    Context oA;
    boolean oIF;
    dms seu;
    String lc = "IESJSBridge";
    String YB = SiteExtractLog.INFO_HOST;
    final Set<String> ypP = new LinkedHashSet();
    final Set<String> dms = new LinkedHashSet();

    public AJB(WebView webView) {
        this.EW = webView;
    }

    private void lc() {
        if ((this.EW != null || this.Wd || this.NP != null) && ((!TextUtils.isEmpty(this.lc) || this.EW == null) && this.Zd != null)) {
            return;
        }
        throw new IllegalArgumentException("Requested arguments aren't set properly when building JsBridge.");
    }

    public AJB EW(EW ew) {
        this.NP = ew;
        return this;
    }

    public AJB NP(boolean z) {
        this.oIF = z;
        return this;
    }

    public AJB EW(String str) {
        this.lc = str;
        return this;
    }

    public PS NP() {
        lc();
        return new PS(this);
    }

    public AJB EW(ypP ypp) {
        this.Zd = dZO.EW(ypp);
        return this;
    }

    public AJB EW(boolean z) {
        this.bTk = z;
        return this;
    }

    public AJB EW() {
        this.Jjt = true;
        return this;
    }

    public AJB() {
    }
}
