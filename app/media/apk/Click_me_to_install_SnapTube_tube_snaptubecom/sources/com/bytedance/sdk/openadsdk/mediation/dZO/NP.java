package com.bytedance.sdk.openadsdk.mediation.dZO;

import android.content.Context;
import android.util.Log;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicLong;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private static volatile boolean EW = false;
    private static final AtomicLong NP = new AtomicLong(0);
    private static volatile int lc = 1;
    private static volatile boolean Zd = false;
    private static volatile boolean oA = true;

    public static void EW(int i) {
        lc = i;
        if (i == 1 || lc == 0) {
            return;
        }
        lc = 0;
    }

    public static void EW() {
        EW = true;
    }

    public static void EW(final Context context, final lc lcVar, Map<String, Object> map) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().PS()) {
            if (!EW) {
                Log.d(PAGUserInfoForSegment.TAG, "--==-- event The sdk has not been initialized yet");
                return;
            }
            if (context == null) {
                context = com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW();
            }
            final JSONObject jSONObject = new JSONObject();
            if (map != null) {
                try {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                } catch (JSONException unused) {
                }
            }
            jSONObject.put("eventIndex", NP.getAndIncrement());
            jSONObject.put("if_use_new_loglib", true);
            if (lcVar != null) {
                lcVar.EW("event_id", UUID.randomUUID().toString());
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.seu().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.dZO.NP.1
                @Override // java.lang.Runnable
                public void run() {
                    EW EW2 = EW.EW(context, lcVar, EW.lc(context, lcVar, jSONObject));
                    com.bytedance.sdk.openadsdk.mediation.oA.EW.lc lcVar2 = new com.bytedance.sdk.openadsdk.mediation.oA.EW.lc(EW2.EW, EW2);
                    lcVar2.EW((byte) 3);
                    lcVar2.NP((byte) 2);
                    com.bytedance.sdk.openadsdk.mediation.dZO.NP.NP.EW(lcVar2);
                }
            });
        }
    }
}
