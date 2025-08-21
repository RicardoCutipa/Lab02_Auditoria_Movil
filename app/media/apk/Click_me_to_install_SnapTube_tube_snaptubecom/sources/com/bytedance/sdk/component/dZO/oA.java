package com.bytedance.sdk.component.dZO;
/* loaded from: classes.dex */
public class oA {
    private static AJB EW = new AJB() { // from class: com.bytedance.sdk.component.dZO.oA.1
        @Override // com.bytedance.sdk.component.dZO.AJB
        public seu createThreadFactory(int i, String str) {
            return new seu(i, str);
        }
    };

    public static void EW(AJB ajb) {
        EW = ajb;
    }

    public static AJB EW() {
        return EW;
    }
}
