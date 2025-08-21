package com.bytedance.sdk.openadsdk.mediation.Zd.oA;

import com.bytedance.JProtect;
import java.util.List;
/* loaded from: classes.dex */
public class NP {
    @JProtect
    public static void EW(List<Integer> list) {
        if (list != null) {
            if (list.size() > 1) {
                int size = list.size();
                int[] iArr = new int[size];
                for (int i = 0; i < size; i++) {
                    iArr[i] = list.get(i).intValue();
                }
                for (int i2 = 1; i2 < size; i2++) {
                    int i3 = iArr[i2];
                    int i4 = i2;
                    while (i4 > 0) {
                        int i5 = iArr[i4 - 1];
                        if (i5 > i3) {
                            iArr[i4] = i5;
                            i4--;
                        }
                    }
                    iArr[i4] = i3;
                }
                list.clear();
                for (int i6 = 0; i6 < size; i6++) {
                    list.add(Integer.valueOf(iArr[i6]));
                }
            }
        }
    }
}
