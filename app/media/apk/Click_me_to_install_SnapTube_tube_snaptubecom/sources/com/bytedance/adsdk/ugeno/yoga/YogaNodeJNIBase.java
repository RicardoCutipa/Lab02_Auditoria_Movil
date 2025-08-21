package com.bytedance.adsdk.ugeno.yoga;

import java.util.ArrayList;
import java.util.List;
@com.bytedance.adsdk.ugeno.yoga.EW.EW
/* loaded from: classes.dex */
public abstract class YogaNodeJNIBase extends ypP implements Cloneable {
    protected long EW;
    private YogaNodeJNIBase NP;
    private seu Zd;
    @com.bytedance.adsdk.ugeno.yoga.EW.EW
    private float[] arr;
    private Object bTk;
    private List<YogaNodeJNIBase> lc;
    @com.bytedance.adsdk.ugeno.yoga.EW.EW
    private int mLayoutDirection;
    private lc oA;
    private boolean oIF;

    private YogaNodeJNIBase(long j) {
        this.arr = null;
        this.mLayoutDirection = 0;
        this.oIF = true;
        if (j != 0) {
            this.EW = j;
            return;
        }
        throw new IllegalStateException("Failed to allocate native memory");
    }

    @com.bytedance.adsdk.ugeno.yoga.EW.EW
    private final long replaceChild(YogaNodeJNIBase yogaNodeJNIBase, int i) {
        List<YogaNodeJNIBase> list = this.lc;
        if (list != null) {
            list.remove(i);
            this.lc.add(i, yogaNodeJNIBase);
            yogaNodeJNIBase.NP = this;
            return yogaNodeJNIBase.EW;
        }
        throw new IllegalStateException("Cannot replace child. YogaNode does not have children");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    /* renamed from: AJB */
    public YogaNodeJNIBase NP() {
        return this.NP;
    }

    public boolean YB() {
        if (this.Zd != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    /* renamed from: Zd */
    public YogaNodeJNIBase NP(int i) {
        List<YogaNodeJNIBase> list = this.lc;
        if (list != null) {
            YogaNodeJNIBase remove = list.remove(i);
            remove.NP = null;
            YogaNative.jni_YGNodeRemoveChildJNI(this.EW, remove.EW);
            return remove;
        }
        throw new IllegalStateException("Trying to remove a child of a YogaNode that does not have children");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void bTk(float f) {
        YogaNative.jni_YGNodeStyleSetHeightJNI(this.EW, f);
    }

    @com.bytedance.adsdk.ugeno.yoga.EW.EW
    public final float baseline(float f, float f2) {
        return this.oA.EW(this, f, f2);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void dZO(float f) {
        YogaNative.jni_YGNodeStyleSetMaxWidthJNI(this.EW, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    /* renamed from: lc */
    public YogaNodeJNIBase EW(int i) {
        List<YogaNodeJNIBase> list = this.lc;
        if (list != null) {
            return list.get(i);
        }
        throw new IllegalStateException("YogaNode does not have children");
    }

    @com.bytedance.adsdk.ugeno.yoga.EW.EW
    public final long measure(float f, int i, float f2, int i2) {
        if (YB()) {
            return this.Zd.EW(this, f, AJB.EW(i), f2, AJB.EW(i2));
        }
        throw new RuntimeException("Measure function isn't defined!");
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void oA(float f) {
        YogaNative.jni_YGNodeStyleSetWidthPercentJNI(this.EW, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void oIF(float f) {
        YogaNative.jni_YGNodeStyleSetHeightPercentJNI(this.EW, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void seu(float f) {
        YogaNative.jni_YGNodeStyleSetMaxHeightJNI(this.EW, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void AJB(float f) {
        YogaNative.jni_YGNodeStyleSetAspectRatioJNI(this.EW, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public int EW() {
        List<YogaNodeJNIBase> list = this.lc;
        if (list == null) {
            return 0;
        }
        return list.size();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public float bTk() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[4];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public float dZO() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[2];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public float oA() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[3];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public float oIF() {
        float[] fArr = this.arr;
        if (fArr != null) {
            return fArr[1];
        }
        return 0.0f;
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public Object seu() {
        return this.bTk;
    }

    private void NP(ypP ypp) {
        seu();
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(ypP ypp, int i) {
        if (ypp instanceof YogaNodeJNIBase) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) ypp;
            if (yogaNodeJNIBase.NP == null) {
                if (this.lc == null) {
                    this.lc = new ArrayList(4);
                }
                this.lc.add(i, yogaNodeJNIBase);
                yogaNodeJNIBase.NP = this;
                YogaNative.jni_YGNodeInsertChildJNI(this.EW, yogaNodeJNIBase.EW, i);
                return;
            }
            throw new IllegalStateException("Child already has a parent, it must be removed first.");
        }
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void NP(NP np) {
        YogaNative.jni_YGNodeStyleSetAlignSelfJNI(this.EW, np.EW());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void lc(NP np) {
        YogaNative.jni_YGNodeStyleSetAlignContentJNI(this.EW, np.EW());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void NP(float f) {
        YogaNative.jni_YGNodeStyleSetFlexShrinkJNI(this.EW, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void lc(float f) {
        YogaNative.jni_YGNodeStyleSetFlexBasisJNI(this.EW, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void NP(oA oAVar, float f) {
        YogaNative.jni_YGNodeStyleSetPaddingJNI(this.EW, oAVar.EW(), f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void Zd(float f) {
        YogaNative.jni_YGNodeStyleSetWidthJNI(this.EW, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void lc(oA oAVar, float f) {
        YogaNative.jni_YGNodeStyleSetPositionJNI(this.EW, oAVar.EW(), f);
    }

    public YogaNodeJNIBase() {
        this(YogaNative.jni_YGNodeNewJNI());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void Zd() {
        YogaNative.jni_YGNodeStyleSetHeightAutoJNI(this.EW);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void lc() {
        YogaNative.jni_YGNodeStyleSetWidthAutoJNI(this.EW);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public int EW(ypP ypp) {
        List<YogaNodeJNIBase> list = this.lc;
        if (list == null) {
            return -1;
        }
        return list.indexOf(ypp);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(float f, float f2) {
        NP((ypP) null);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this);
        for (int i = 0; i < arrayList.size(); i++) {
            YogaNodeJNIBase yogaNodeJNIBase = (YogaNodeJNIBase) arrayList.get(i);
            List<YogaNodeJNIBase> list = yogaNodeJNIBase.lc;
            if (list != null) {
                for (YogaNodeJNIBase yogaNodeJNIBase2 : list) {
                    yogaNodeJNIBase2.NP(yogaNodeJNIBase);
                    arrayList.add(yogaNodeJNIBase2);
                }
            }
        }
        YogaNodeJNIBase[] yogaNodeJNIBaseArr = (YogaNodeJNIBase[]) arrayList.toArray(new YogaNodeJNIBase[arrayList.size()]);
        long[] jArr = new long[yogaNodeJNIBaseArr.length];
        for (int i2 = 0; i2 < yogaNodeJNIBaseArr.length; i2++) {
            jArr[i2] = yogaNodeJNIBaseArr[i2].EW;
        }
        YogaNative.jni_YGNodeCalculateLayoutJNI(this.EW, f, f2, jArr, yogaNodeJNIBaseArr);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(Zd zd) {
        YogaNative.jni_YGNodeStyleSetDirectionJNI(this.EW, zd.EW());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(bTk btk) {
        YogaNative.jni_YGNodeStyleSetFlexDirectionJNI(this.EW, btk.EW());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(oIF oif) {
        YogaNative.jni_YGNodeStyleSetJustifyContentJNI(this.EW, oif.EW());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(NP np) {
        YogaNative.jni_YGNodeStyleSetAlignItemsJNI(this.EW, np.EW());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(Jjt jjt) {
        YogaNative.jni_YGNodeStyleSetPositionTypeJNI(this.EW, jjt.EW());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(Mw mw) {
        YogaNative.jni_YGNodeStyleSetFlexWrapJNI(this.EW, mw.EW());
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(float f) {
        YogaNative.jni_YGNodeStyleSetFlexGrowJNI(this.EW, f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(oA oAVar, float f) {
        YogaNative.jni_YGNodeStyleSetMarginJNI(this.EW, oAVar.EW(), f);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(seu seuVar) {
        this.Zd = seuVar;
        YogaNative.jni_YGNodeSetHasMeasureFuncJNI(this.EW, seuVar != null);
    }

    @Override // com.bytedance.adsdk.ugeno.yoga.ypP
    public void EW(Object obj) {
        this.bTk = obj;
    }
}
