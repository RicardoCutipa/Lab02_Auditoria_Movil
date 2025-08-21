package com.bytedance.sdk.component.oA.NP;

import com.bytedance.sdk.component.oA.bTk;
import com.bytedance.sdk.component.oA.oIF;
import java.util.Map;
/* loaded from: classes.dex */
public class Zd<T> implements bTk {
    Map<String, String> EW;
    private int NP;
    private String Zd;
    private T lc;
    private oIF oA;

    public Zd(int i, T t, String str) {
        this.NP = i;
        this.lc = t;
        this.Zd = str;
    }

    @Override // com.bytedance.sdk.component.oA.bTk
    public oIF EW() {
        return this.oA;
    }

    @Override // com.bytedance.sdk.component.oA.bTk
    public int NP() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.oA.bTk
    public String Zd() {
        return this.Zd;
    }

    @Override // com.bytedance.sdk.component.oA.bTk
    public T lc() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.component.oA.bTk
    public Map<String, String> oA() {
        return this.EW;
    }

    public void EW(oIF oif) {
        this.oA = oif;
    }

    public Zd(int i, T t, String str, Map<String, String> map) {
        this(i, t, str);
        this.EW = map;
    }
}
