package com.bytedance.sdk.component.adexpress.bTk;

import android.content.Context;
import android.text.TextUtils;
import android.widget.RelativeLayout;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk extends rHn {
    private fg EW;

    public bTk(Context context, int i, int i2, int i3, JSONObject jSONObject) {
        super(context);
        EW(context, i, i2, i3, jSONObject);
    }

    private void EW(Context context, int i, int i2, int i3, JSONObject jSONObject) {
        fg fgVar = new fg(context, com.bytedance.sdk.component.adexpress.lc.EW.lc(context), i, i2, i3, jSONObject);
        this.EW = fgVar;
        addView(fgVar);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(14);
        layoutParams.addRule(12);
        this.EW.setLayoutParams(layoutParams);
    }

    public fg getShakeView() {
        return this.EW;
    }

    public void setShakeText(String str) {
        if (this.EW == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            this.EW.setShakeText("");
        } else {
            this.EW.setShakeText(str);
        }
    }
}
