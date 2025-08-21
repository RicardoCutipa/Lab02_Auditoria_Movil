package com.mbridge.msdk.videocommon.b;

import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class b {
    private int a;
    private int b;
    private a c;

    public b(int i, int i2, a aVar) {
        this.a = i;
        this.b = i2;
        this.c = aVar;
    }

    public final int a() {
        return this.a;
    }

    public final int b() {
        return this.b;
    }

    public static List<b> a(JSONArray jSONArray) {
        if (jSONArray != null && jSONArray.length() > 0) {
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    JSONObject optJSONObject = jSONArray.optJSONObject(i);
                    int optInt = optJSONObject.optInt("id");
                    int optInt2 = optJSONObject.optInt(PubnativeInsightCrashModel.ERROR_TIMEOUT);
                    JSONObject optJSONObject2 = optJSONObject.optJSONObject(SnapAdConstants.KEY_PARAMS);
                    arrayList.add(new b(optInt, optInt2, optJSONObject2 != null ? a.a(optJSONObject2) : null));
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return arrayList;
        }
        return null;
    }
}
