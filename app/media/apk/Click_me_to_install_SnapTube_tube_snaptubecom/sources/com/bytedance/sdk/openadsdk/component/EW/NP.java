package com.bytedance.sdk.openadsdk.component.EW;

import android.app.Activity;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import com.bytedance.sdk.openadsdk.UtC.EW.EW.oIF;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.seu.dZO;
import com.bytedance.sdk.openadsdk.core.seu.seu;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.HashMap;
/* loaded from: classes.dex */
public class NP {
    public static EW EW(UtC utC, Activity activity, com.bytedance.sdk.openadsdk.component.dZO.EW ew) {
        EW ew2 = new EW(activity.getApplicationContext(), utC, "open_ad", 4, ew);
        ew2.EW(activity.findViewById(16908290));
        ew2.NP(activity.findViewById(520093713));
        EW(activity.getApplicationContext(), utC, ew2);
        EW(ew2, utC);
        return ew2;
    }

    public static dZO NP(UtC utC, Activity activity, final com.bytedance.sdk.openadsdk.component.dZO.EW ew, com.bytedance.sdk.openadsdk.component.seu.NP np) {
        dZO dzo = new dZO(activity.getApplicationContext(), utC, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.EW.NP.2
            @Override // com.bytedance.sdk.openadsdk.core.NP.EW, com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
            public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put(IntentUtil.DURATION, Long.valueOf(ew.NP()));
                EW(hashMap);
                super.EW(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        dzo.EW((View) np);
        EW(activity.getApplicationContext(), utC, dzo);
        EW(dzo, utC);
        return dzo;
    }

    public static seu EW(UtC utC, Activity activity, final com.bytedance.sdk.openadsdk.component.dZO.EW ew, com.bytedance.sdk.openadsdk.component.seu.NP np) {
        seu seuVar = new seu(activity, utC, "open_ad", 4) { // from class: com.bytedance.sdk.openadsdk.component.EW.NP.1
            @Override // com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
            public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
                HashMap hashMap = new HashMap();
                hashMap.put(IntentUtil.DURATION, Long.valueOf(ew.NP()));
                EW(hashMap);
                super.EW(view, f, f2, f3, f4, sparseArray, z);
            }
        };
        seuVar.EW(np);
        EW(activity.getApplicationContext(), utC, seuVar);
        EW(seuVar, utC);
        return seuVar;
    }

    public static void EW(com.bytedance.sdk.openadsdk.core.NP.NP np, UtC utC) {
        HashMap hashMap = new HashMap();
        hashMap.put("click_area", Integer.valueOf(utC.ypP()));
        hashMap.put("openad_creative_type", UtC.oA(utC) ? "video_normal_ad" : "image_normal_ad");
        hashMap.put("click_scence", Integer.valueOf(rHn.lc(utC) ? 3 : 1));
        np.EW(hashMap);
    }

    private static void EW(Context context, UtC utC, com.bytedance.sdk.openadsdk.core.NP.NP np) {
        if (utC == null || utC.ktR() != 4) {
            return;
        }
        np.EW(oIF.EW(context, utC, "open_ad"));
    }
}
