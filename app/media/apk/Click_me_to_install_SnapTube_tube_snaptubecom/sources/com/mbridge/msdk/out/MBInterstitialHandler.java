package com.mbridge.msdk.out;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.interstitial.c.a;
import java.util.Map;
/* loaded from: classes3.dex */
public class MBInterstitialHandler {
    private a mController;
    private String unitId;

    public MBInterstitialHandler(Context context, Map<String, Object> map) {
        if (this.mController == null) {
            this.mController = new a();
        }
        if (map != null && map.containsKey("unit_id")) {
            String str = (String) map.get("unit_id");
            this.unitId = str;
            if (!TextUtils.isEmpty(str)) {
                String e = ai.e(str);
                if (!TextUtils.isEmpty(e)) {
                    ai.b(str, e);
                }
            }
        }
        this.mController.a(context, map);
        if (c.m().c() == null && context != null) {
            c.m().b(context);
        }
    }

    public String getCreativeIdWithUnitId() {
        a aVar = this.mController;
        if (aVar != null) {
            return aVar.c();
        }
        return "";
    }

    public String getRequestId() {
        a aVar = this.mController;
        if (aVar != null) {
            return aVar.b();
        }
        return "";
    }

    public void preload() {
        try {
            a aVar = this.mController;
            if (aVar != null) {
                aVar.a();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void setInterstitialListener(InterstitialListener interstitialListener) {
        try {
            a aVar = this.mController;
            if (aVar != null) {
                aVar.a(interstitialListener);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void show() {
        try {
            this.mController.d();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
