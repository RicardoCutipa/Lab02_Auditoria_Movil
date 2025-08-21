package com.bytedance.sdk.openadsdk.core.NP;

import android.graphics.Point;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.settings.seu;
/* loaded from: classes.dex */
public abstract class lc implements View.OnClickListener, View.OnTouchListener {
    private static float EW = 0.0f;
    private static float NP = 0.0f;
    private static float Zd = 0.0f;
    private static float lc = 0.0f;
    protected static int nY = 8;
    private static long oA;
    protected View MP;
    protected float phC = -1.0f;
    protected float Ps = -1.0f;
    protected float rHn = -1.0f;
    protected float fH = -1.0f;
    protected long rkJ = -1;
    protected long XiW = -1;
    protected int PVN = -1;
    protected int MsH = -1024;
    protected int KW = -1;
    protected boolean DF = true;
    public SparseArray<EW> xW = new SparseArray<>();
    private int bTk = 0;
    private int oIF = 0;

    /* loaded from: classes.dex */
    public static class EW {
        public int EW;
        public double NP;
        public long Zd;
        public double lc;

        public EW(int i, double d, double d2, long j) {
            this.EW = i;
            this.NP = d;
            this.lc = d2;
            this.Zd = j;
        }
    }

    static {
        if (PS.EW() != null) {
            nY = PS.NP();
        }
        EW = 0.0f;
        NP = 0.0f;
        lc = 0.0f;
        Zd = 0.0f;
        oA = 0L;
    }

    private boolean EW(View view, Point point) {
        int i;
        int i2;
        int i3;
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i5 = 0; i5 < viewGroup.getChildCount(); i5++) {
                View childAt = viewGroup.getChildAt(i5);
                if (NP.lc(childAt)) {
                    int[] iArr = new int[2];
                    childAt.getLocationOnScreen(iArr);
                    return view.isShown() && (i = point.x) >= (i2 = iArr[0]) && i <= i2 + childAt.getWidth() && (i3 = point.y) >= (i4 = iArr[1]) && i3 <= i4 + childAt.getHeight();
                } else if (EW(childAt, point)) {
                    return true;
                }
            }
        }
        return false;
    }

    public abstract void EW(View view, float f, float f2, float f3, float f4, SparseArray<EW> sparseArray, boolean z);

    public boolean oIF() {
        return this.DF;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (!seu.EW()) {
            return;
        }
        EW(view, this.phC, this.Ps, this.rHn, this.fH, this.xW, this.DF);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0071, code lost:
        if (com.bytedance.sdk.openadsdk.core.NP.lc.Zd <= r3) goto L25;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouch(android.view.View r14, android.view.MotionEvent r15) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.NP.lc.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
