package com.bytedance.sdk.component.NP.EW;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public final class oA extends Wd {
    List<String> EW;
    List<String> NP;

    public oA(List<String> list, List<String> list2) {
        this.EW = list;
        this.NP = list2;
    }

    /* loaded from: classes.dex */
    public static final class EW {
        private final List<String> EW = new ArrayList();
        private final List<String> NP = new ArrayList();

        public EW EW(String str, String str2) {
            this.EW.add(str);
            this.NP.add(str2);
            return this;
        }

        public oA EW() {
            return new oA(this.EW, this.NP);
        }
    }
}
