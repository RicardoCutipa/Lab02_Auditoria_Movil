package com.bytedance.sdk.openadsdk.core.ypP.NP;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.du;
/* loaded from: classes.dex */
public class EW extends com.bytedance.adsdk.ugeno.seu.bTk.NP {
    public EW(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.seu.bTk.NP
    public void oIF(String str) {
        super.oIF(str);
        if (TextUtils.isEmpty(str) || TextUtils.equals("null", str)) {
            return;
        }
        try {
            String format = String.format(du.EW(this.lc, "tt_comment_num"), Integer.valueOf(Integer.parseInt(str)));
            ((com.bytedance.adsdk.ugeno.seu.bTk.EW) this.bTk).setText("(" + format + ")");
        } catch (Exception unused) {
        }
    }
}
