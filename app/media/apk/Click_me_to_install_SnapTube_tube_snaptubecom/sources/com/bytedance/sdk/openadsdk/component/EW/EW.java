package com.bytedance.sdk.openadsdk.component.EW;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.rHn.EW.oA;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.HashMap;
/* loaded from: classes.dex */
public class EW extends com.bytedance.sdk.openadsdk.core.NP.EW {
    private final com.bytedance.sdk.openadsdk.component.dZO.EW EW;

    public EW(@NonNull Context context, @NonNull UtC utC, @NonNull String str, int i, com.bytedance.sdk.openadsdk.component.dZO.EW ew) {
        super(context, utC, str, i);
        this.EW = ew;
    }

    @Override // com.bytedance.sdk.openadsdk.core.NP.EW, com.bytedance.sdk.openadsdk.core.NP.NP, com.bytedance.sdk.openadsdk.core.NP.lc
    public void EW(View view, float f, float f2, float f3, float f4, SparseArray<lc.EW> sparseArray, boolean z) {
        if (view.getTag() == "open_ad_click_button_tag") {
            EW("click_bar");
        } else {
            EW("click_material");
        }
        HashMap hashMap = new HashMap();
        hashMap.put(IntentUtil.DURATION, Long.valueOf(this.EW.NP()));
        EW(hashMap);
        super.EW(view, f, f2, f3, f4, sparseArray, z);
        oA.EW(((com.bytedance.sdk.openadsdk.core.NP.NP) this).bTk, 9);
    }
}
