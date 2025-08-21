package com.bytedance.sdk.openadsdk.seu;

import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.oA.Mw;
import com.bytedance.sdk.component.oA.YB;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP<T> implements Mw<T> {
    private final long EW = SystemClock.elapsedRealtime();
    private final String NP;
    private final UtC Zd;
    private final Mw<T> lc;

    public NP(UtC utC, String str, Mw<T> mw) {
        this.lc = mw;
        this.Zd = utC;
        this.NP = str;
    }

    @Override // com.bytedance.sdk.component.oA.Mw
    public void EW(YB<T> yb) {
        Mw<T> mw = this.lc;
        if (mw != null) {
            mw.EW(yb);
        }
        if (this.Zd != null) {
            final long elapsedRealtime = SystemClock.elapsedRealtime() - this.EW;
            final int oIF = yb.oIF() / 1024;
            final int i = yb.bTk() ? 1 : 0;
            com.bytedance.sdk.openadsdk.Wd.lc.EW("load_image_success", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.seu.NP.1
                @Override // com.bytedance.sdk.openadsdk.Wd.NP
                @Nullable
                public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put(IntentUtil.DURATION, elapsedRealtime);
                    jSONObject.put("url", NP.this.NP);
                    jSONObject.put("preload_size", oIF);
                    jSONObject.put("local_cache", i);
                    jSONObject.put("image_mode", NP.this.Zd.Gx());
                    return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("load_image_success").EW(NP.this.Zd.Jr()).NP(jSONObject.toString());
                }
            });
        }
    }

    @Override // com.bytedance.sdk.component.oA.Mw
    public void EW(final int i, final String str, @Nullable Throwable th) {
        Mw<T> mw = this.lc;
        if (mw != null) {
            mw.EW(i, str, th);
        }
        UtC utC = this.Zd;
        if (utC == null || TextUtils.isEmpty(WDI.EW(utC))) {
            return;
        }
        final long elapsedRealtime = SystemClock.elapsedRealtime() - this.EW;
        com.bytedance.sdk.openadsdk.Wd.lc.EW("load_image_error", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.seu.NP.2
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(IntentUtil.DURATION, elapsedRealtime);
                jSONObject.put("url", NP.this.NP);
                jSONObject.put("error_code", i);
                jSONObject.put("error_message", str);
                jSONObject.put("image_mode", NP.this.Zd.Gx());
                return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("load_image_error").EW(NP.this.Zd.Jr()).NP(jSONObject.toString());
            }
        });
    }
}
