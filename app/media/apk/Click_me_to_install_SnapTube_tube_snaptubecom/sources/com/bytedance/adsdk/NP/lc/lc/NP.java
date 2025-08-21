package com.bytedance.adsdk.NP.lc.lc;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.util.LongSparseArray;
import com.bytedance.adsdk.NP.lc.lc.oA;
import com.bytedance.component.sdk.annotation.FloatRange;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class NP extends EW {
    private final RectF AJB;
    private final Paint YB;
    private final List<EW> dZO;
    private com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> oIF;
    private final RectF seu;
    private boolean ypP;

    /* renamed from: com.bytedance.adsdk.NP.lc.lc.NP$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[oA.NP.values().length];
            EW = iArr;
            try {
                iArr[oA.NP.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[oA.NP.INVERT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public NP(com.bytedance.adsdk.NP.seu seuVar, oA oAVar, List<oA> list, com.bytedance.adsdk.NP.oIF oif, Context context) {
        super(seuVar, oAVar);
        int i;
        EW ew;
        oA.NP ypP;
        int i2;
        this.dZO = new ArrayList();
        this.seu = new RectF();
        this.AJB = new RectF();
        this.YB = new Paint();
        this.ypP = true;
        com.bytedance.adsdk.NP.lc.EW.NP phC = oAVar.phC();
        if (phC != null) {
            com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW = phC.EW();
            this.oIF = EW;
            EW(EW);
            this.oIF.EW(this);
        } else {
            this.oIF = null;
        }
        LongSparseArray longSparseArray = new LongSparseArray(oif.dms().size());
        int size = list.size() - 1;
        EW ew2 = null;
        while (true) {
            if (size < 0) {
                break;
            }
            oA oAVar2 = list.get(size);
            EW EW2 = EW.EW(this, oAVar2, seuVar, oif, context);
            if (EW2 != null) {
                longSparseArray.put(EW2.NP().oA(), EW2);
                if (ew2 != null) {
                    ew2.EW(EW2);
                    ew2 = null;
                } else {
                    this.dZO.add(0, EW2);
                    if (oAVar2 != null && (ypP = oAVar2.ypP()) != null && ((i2 = AnonymousClass1.EW[ypP.ordinal()]) == 1 || i2 == 2)) {
                        ew2 = EW2;
                    }
                }
            }
            size--;
        }
        for (i = 0; i < longSparseArray.size(); i++) {
            EW ew3 = (EW) longSparseArray.get(longSparseArray.keyAt(i));
            if (ew3 != null && (ew = (EW) longSparseArray.get(ew3.NP().dms())) != null) {
                ew3.NP(ew);
            }
        }
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW
    public void EW(boolean z) {
        super.EW(z);
        for (EW ew : this.dZO) {
            ew.EW(z);
        }
    }

    public void NP(boolean z) {
        this.ypP = z;
    }

    public List<EW> ypP() {
        return this.dZO;
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW
    public void NP(Canvas canvas, Matrix matrix, int i) {
        super.NP(canvas, matrix, i);
        com.bytedance.adsdk.NP.oA.EW("CompositionLayer#draw");
        this.AJB.set(0.0f, 0.0f, this.lc.dZO(), this.lc.seu());
        matrix.mapRect(this.AJB);
        boolean z = this.NP.oIF() && this.dZO.size() > 1 && i != 255;
        if (z) {
            this.YB.setAlpha(i);
            com.bytedance.adsdk.NP.bTk.bTk.EW(canvas, this.AJB, this.YB);
        } else {
            canvas.save();
        }
        if (z) {
            i = 255;
        }
        for (int size = this.dZO.size() - 1; size >= 0; size--) {
            if (((this.ypP || !"__container".equals(this.lc.bTk())) && !this.AJB.isEmpty()) ? canvas.clipRect(this.AJB) : true) {
                this.dZO.get(size).EW(canvas, matrix, i);
            }
        }
        canvas.restore();
        com.bytedance.adsdk.NP.oA.NP("CompositionLayer#draw");
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW, com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        super.EW(rectF, matrix, z);
        for (int size = this.dZO.size() - 1; size >= 0; size--) {
            this.seu.set(0.0f, 0.0f, 0.0f, 0.0f);
            this.dZO.get(size).EW(this.seu, this.EW, true);
            rectF.union(this.seu);
        }
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW
    public void EW(@FloatRange(from = 0.0d, to = 1.0d) float f) {
        super.EW(f);
        if (this.oIF != null) {
            f = ((this.oIF.oIF().floatValue() * this.lc.EW().ypP()) - this.lc.EW().bTk()) / (this.NP.fH().PS() + 0.01f);
        }
        if (this.oIF == null) {
            f -= this.lc.lc();
        }
        if (this.lc.NP() != 0.0f && !"__container".equals(this.lc.bTk())) {
            f /= this.lc.NP();
        }
        for (int size = this.dZO.size() - 1; size >= 0; size--) {
            this.dZO.get(size).EW(f);
        }
    }
}
