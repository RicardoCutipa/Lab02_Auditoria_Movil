package com.bytedance.sdk.component.adexpress.bTk;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class fg extends du {
    private TextView EW;

    public fg(@NonNull Context context, View view, int i, int i2, int i3, JSONObject jSONObject) {
        super(context, view, i, i2, i3, jSONObject);
    }

    @Override // com.bytedance.sdk.component.adexpress.bTk.du
    public void EW(Context context, View view) {
        addView(view);
        this.EW = (TextView) findViewById(2097610747);
    }

    @Override // com.bytedance.sdk.component.adexpress.bTk.du
    public void setShakeText(String str) {
        if (this.EW == null) {
            return;
        }
        if (TextUtils.isEmpty(str)) {
            try {
                this.EW.setText(com.bytedance.sdk.component.utils.du.NP(this.EW.getContext(), "tt_splash_default_click_shake"));
                return;
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("shakeClickView", e.getMessage());
                return;
            }
        }
        this.EW.setText(str);
    }
}
