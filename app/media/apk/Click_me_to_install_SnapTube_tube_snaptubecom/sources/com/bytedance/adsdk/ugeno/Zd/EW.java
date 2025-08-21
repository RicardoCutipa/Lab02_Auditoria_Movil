package com.bytedance.adsdk.ugeno.Zd;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class EW implements Zd {
    @Override // com.bytedance.adsdk.ugeno.Zd.Zd
    public List<lc> EW() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new lc("slide") { // from class: com.bytedance.adsdk.ugeno.Zd.EW.1
            @Override // com.bytedance.adsdk.ugeno.Zd.lc
            public com.bytedance.adsdk.ugeno.Zd.lc.EW EW(Context context) {
                return new com.bytedance.adsdk.ugeno.Zd.lc.lc(context);
            }
        });
        arrayList.add(new lc("tap") { // from class: com.bytedance.adsdk.ugeno.Zd.EW.2
            @Override // com.bytedance.adsdk.ugeno.Zd.lc
            public com.bytedance.adsdk.ugeno.Zd.lc.EW EW(Context context) {
                return new com.bytedance.adsdk.ugeno.Zd.lc.Zd(context);
            }
        });
        arrayList.add(new lc("timer") { // from class: com.bytedance.adsdk.ugeno.Zd.EW.3
            @Override // com.bytedance.adsdk.ugeno.Zd.lc
            public com.bytedance.adsdk.ugeno.Zd.lc.EW EW(Context context) {
                return new com.bytedance.adsdk.ugeno.Zd.lc.oA(context);
            }
        });
        return arrayList;
    }
}
