package com.bytedance.sdk.component.oA.lc;

import com.bytedance.sdk.component.oA.YB;
import java.util.Map;
/* loaded from: classes.dex */
public class Zd<T> implements YB {
    private com.bytedance.sdk.component.oA.oIF AJB;
    private String EW;
    private String NP;
    private int YB;
    private T Zd;
    private int bTk;
    private boolean dZO;
    private T lc;
    private int oA;
    private Map<String, String> oIF;
    private boolean seu;

    public Zd EW(lc lcVar, T t) {
        this.lc = t;
        this.EW = lcVar.oA();
        this.NP = lcVar.EW();
        this.oA = lcVar.NP();
        this.bTk = lcVar.lc();
        this.seu = lcVar.Jjt();
        this.AJB = lcVar.Mw();
        this.YB = lcVar.PS();
        return this;
    }

    @Override // com.bytedance.sdk.component.oA.YB
    public T NP() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.component.oA.YB
    public Map<String, String> Zd() {
        return this.oIF;
    }

    @Override // com.bytedance.sdk.component.oA.YB
    public boolean bTk() {
        return this.seu;
    }

    @Override // com.bytedance.sdk.component.oA.YB
    public T lc() {
        return this.Zd;
    }

    @Override // com.bytedance.sdk.component.oA.YB
    public boolean oA() {
        return this.dZO;
    }

    @Override // com.bytedance.sdk.component.oA.YB
    public int oIF() {
        return this.YB;
    }

    public Zd EW(lc lcVar, T t, Map<String, String> map, boolean z) {
        this.oIF = map;
        this.dZO = z;
        return EW(lcVar, t);
    }

    @Override // com.bytedance.sdk.component.oA.YB
    public String EW() {
        return this.NP;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.sdk.component.oA.YB
    public void EW(Object obj) {
        this.Zd = this.lc;
        this.lc = obj;
    }
}
