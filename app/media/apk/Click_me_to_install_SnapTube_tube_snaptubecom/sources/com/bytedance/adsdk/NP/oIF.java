package com.bytedance.adsdk.NP;

import android.graphics.Rect;
import android.util.LongSparseArray;
import android.util.SparseArray;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class oIF {
    private Rect AJB;
    private lc Mw;
    private EW UtC;
    private boolean Wd;
    private float YB;
    private Map<String, AJB> Zd;
    private List<com.bytedance.adsdk.NP.lc.bTk> bTk;
    private LongSparseArray<com.bytedance.adsdk.NP.lc.lc.oA> dZO;
    private float dms;
    private NP du;
    private Map<String, List<com.bytedance.adsdk.NP.lc.lc.oA>> lc;
    private Map<String, com.bytedance.adsdk.NP.lc.lc> oA;
    private SparseArray<com.bytedance.adsdk.NP.lc.Zd> oIF;
    private List<com.bytedance.adsdk.NP.lc.lc.oA> seu;
    private float ypP;
    private final UtC EW = new UtC();
    private final HashSet<String> NP = new HashSet<>();
    private int Jjt = 0;
    private String PS = "";

    /* loaded from: classes.dex */
    public static class EW {
        public int EW;
        public Map<String, Object> NP;
        public Map<String, Object> lc;
    }

    /* loaded from: classes.dex */
    public static class NP {
        public String EW;
        public int[][] NP;
    }

    /* loaded from: classes.dex */
    public static class lc {
        public int EW;
        public String NP;
        public String Zd;
        public String bTk;
        public String lc;
        public int[] oA;
    }

    public NP AJB() {
        return this.du;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void EW(Rect rect, float f, float f2, float f3, List<com.bytedance.adsdk.NP.lc.lc.oA> list, LongSparseArray<com.bytedance.adsdk.NP.lc.lc.oA> longSparseArray, Map<String, List<com.bytedance.adsdk.NP.lc.lc.oA>> map, Map<String, AJB> map2, SparseArray<com.bytedance.adsdk.NP.lc.Zd> sparseArray, Map<String, com.bytedance.adsdk.NP.lc.lc> map3, List<com.bytedance.adsdk.NP.lc.bTk> list2, lc lcVar, String str, EW ew, NP np) {
        this.AJB = rect;
        this.YB = f;
        this.ypP = f2;
        this.dms = f3;
        this.seu = list;
        this.dZO = longSparseArray;
        this.lc = map;
        this.Zd = map2;
        this.oIF = sparseArray;
        this.oA = map3;
        this.bTk = list2;
        this.Mw = lcVar;
        this.PS = str;
        this.UtC = ew;
        this.du = np;
    }

    public Map<String, com.bytedance.adsdk.NP.lc.lc> Jjt() {
        return this.oA;
    }

    public Map<String, AJB> Mw() {
        return this.Zd;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public int NP() {
        return this.Jjt;
    }

    public float PS() {
        return this.ypP - this.YB;
    }

    public SparseArray<com.bytedance.adsdk.NP.lc.Zd> Wd() {
        return this.oIF;
    }

    public EW YB() {
        return this.UtC;
    }

    public Rect Zd() {
        return this.AJB;
    }

    public float bTk() {
        return this.YB;
    }

    public lc dZO() {
        return this.Mw;
    }

    public List<com.bytedance.adsdk.NP.lc.lc.oA> dms() {
        return this.seu;
    }

    public UtC lc() {
        return this.EW;
    }

    public float oA() {
        return (PS() / this.dms) * 1000.0f;
    }

    public float oIF() {
        return this.ypP;
    }

    public String seu() {
        return this.PS;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("LottieComposition:\n");
        for (com.bytedance.adsdk.NP.lc.lc.oA oAVar : this.seu) {
            sb.append(oAVar.EW("\t"));
        }
        return sb.toString();
    }

    public float ypP() {
        return this.dms;
    }

    public void NP(boolean z) {
        this.EW.EW(z);
    }

    public com.bytedance.adsdk.NP.lc.bTk lc(String str) {
        int size = this.bTk.size();
        for (int i = 0; i < size; i++) {
            com.bytedance.adsdk.NP.lc.bTk btk = this.bTk.get(i);
            if (btk.EW(str)) {
                return btk;
            }
        }
        return null;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public List<com.bytedance.adsdk.NP.lc.lc.oA> NP(String str) {
        return this.lc.get(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void EW(String str) {
        this.NP.add(str);
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void EW(boolean z) {
        this.Wd = z;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public void EW(int i) {
        this.Jjt += i;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public boolean EW() {
        return this.Wd;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public com.bytedance.adsdk.NP.lc.lc.oA EW(long j) {
        return this.dZO.get(j);
    }

    public float EW(float f) {
        return com.bytedance.adsdk.NP.bTk.oA.EW(this.YB, this.ypP, f);
    }
}
