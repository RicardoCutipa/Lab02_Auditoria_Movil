package com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP;

import android.content.Context;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import java.util.List;
import java.util.Map;
@JProtect
/* loaded from: classes.dex */
public class Zd extends lc {
    private int XN;
    private int xW;

    public Zd(Context context, String str) {
        super(context, str);
        this.xW = 0;
        this.XN = -1;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.bTk, com.bytedance.sdk.openadsdk.mediation.Zd.oA.oA
    public void EW(int i, boolean z) {
        try {
            EW(i);
        } catch (Throwable unused) {
        }
        super.EW(i, z);
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.Zd.oA.lc
    public int l_() {
        return 2;
    }

    public int lc() {
        return this.xW;
    }

    private void EW(int i) {
        Integer num;
        Map<Integer, List<Jjt>> map;
        List<Jjt> list;
        if (i > this.XN) {
            this.XN = i;
            List<Integer> list2 = this.Jjt;
            if (list2 == null || i >= list2.size() || (num = this.Jjt.get(i)) == null || (map = this.oA) == null || !map.containsKey(num) || (list = this.oA.get(num)) == null) {
                return;
            }
            this.xW += list.size();
        }
    }
}
