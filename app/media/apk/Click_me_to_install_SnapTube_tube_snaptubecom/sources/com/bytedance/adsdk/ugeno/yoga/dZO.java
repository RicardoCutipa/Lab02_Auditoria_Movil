package com.bytedance.adsdk.ugeno.yoga;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class dZO extends ViewGroup implements com.bytedance.adsdk.ugeno.EW.oA, com.bytedance.adsdk.ugeno.NP.NP {
    private final Map<View, ypP> EW;
    private final ypP NP;
    private com.bytedance.adsdk.ugeno.EW.bTk Zd;
    private com.bytedance.adsdk.ugeno.lc lc;

    public dZO(Context context) {
        this(context, null, 0);
    }

    public ypP EW(View view) {
        return this.EW.get(view);
    }

    @Override // com.bytedance.adsdk.ugeno.NP.NP
    public void NP(int i) {
        ypP ypp = this.NP;
        if (ypp != null) {
            NP(ypp, i);
            requestLayout();
        }
    }

    public void Zd(View view, int i) {
        int EW2;
        view.setVisibility(i);
        try {
            ypP ypp = this.EW.get(view);
            Object tag = view.getTag(151060224);
            if (i == 0) {
                if (tag != null && this.NP.EW(ypp) == -1) {
                    int intValue = ((Integer) tag).intValue();
                    if (intValue < this.NP.EW()) {
                        this.NP.EW(this.EW.get(view), intValue);
                    } else {
                        this.NP.EW(this.EW.get(view), this.NP.EW());
                    }
                    EW(this.NP);
                }
            } else if (i == 8 && (EW2 = this.NP.EW(ypp)) != -1) {
                this.NP.NP(EW2);
                view.setTag(151060224, Integer.valueOf(EW2));
                EW(this.NP);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        ypP EW2;
        this.NP.EW((seu) null);
        if (!(view instanceof com.bytedance.adsdk.ugeno.yoga.EW)) {
            super.addView(view, i, layoutParams);
            if (this.EW.containsKey(view)) {
                return;
            }
            if (view instanceof dZO) {
                EW2 = ((dZO) view).getYogaNode();
            } else {
                if (this.EW.containsKey(view)) {
                    EW2 = this.EW.get(view);
                } else {
                    EW2 = dms.EW();
                }
                EW2.EW(view);
                EW2.EW((seu) new NP());
            }
            EW((EW) view.getLayoutParams(), EW2, view);
            this.EW.put(view, EW2);
            if (view.getVisibility() == 8) {
                view.setTag(151060224, Integer.valueOf(this.NP.EW()));
                return;
            }
            ypP ypp = this.NP;
            ypp.EW(EW2, ypp.EW());
            return;
        }
        throw null;
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof EW;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new EW(-1, -1);
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new EW(layoutParams);
    }

    public float getBorderRadius() {
        return this.Zd.EW();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getRipple() {
        return this.Zd.getRipple();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getRubIn() {
        return this.Zd.getRubIn();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getShine() {
        return this.Zd.getShine();
    }

    @Override // com.bytedance.adsdk.ugeno.EW.oA
    public float getStretch() {
        return this.Zd.getStretch();
    }

    public ypP getYogaNode() {
        return this.NP;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.NP
    public void lc(View view, int i) {
        Zd(view, i);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.oIF();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.dZO();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.EW(canvas);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.bTk();
        }
        if (!(getParent() instanceof dZO)) {
            EW(View.MeasureSpec.makeMeasureSpec(i3 - i, 1073741824), View.MeasureSpec.makeMeasureSpec(i4 - i2, 1073741824));
        }
        EW(this.NP, 0.0f, 0.0f);
        com.bytedance.adsdk.ugeno.lc lcVar2 = this.lc;
        if (lcVar2 != null) {
            lcVar2.EW(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        if (!(getParent() instanceof dZO)) {
            EW(i, i2);
        }
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            int[] EW2 = lcVar.EW(i, i2);
            setMeasuredDimension(EW2[0], EW2[1]);
        } else {
            setMeasuredDimension(Math.round(this.NP.oIF()), Math.round(this.NP.dZO()));
        }
        com.bytedance.adsdk.ugeno.lc lcVar2 = this.lc;
        if (lcVar2 != null) {
            lcVar2.oA();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.lc lcVar = this.lc;
        if (lcVar != null) {
            lcVar.NP(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    @Override // android.view.ViewGroup
    public void removeAllViews() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            EW(getChildAt(i), false);
        }
        super.removeAllViews();
    }

    @Override // android.view.ViewGroup
    public void removeAllViewsInLayout() {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            EW(getChildAt(i), true);
        }
        super.removeAllViewsInLayout();
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        EW(view, false);
        super.removeView(view);
    }

    @Override // android.view.ViewGroup
    public void removeViewAt(int i) {
        EW(getChildAt(i), false);
        super.removeViewAt(i);
    }

    @Override // android.view.ViewGroup
    public void removeViewInLayout(View view) {
        EW(view, true);
        super.removeViewInLayout(view);
    }

    @Override // android.view.ViewGroup
    public void removeViews(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            EW(getChildAt(i3), false);
        }
        super.removeViews(i, i2);
    }

    @Override // android.view.ViewGroup
    public void removeViewsInLayout(int i, int i2) {
        for (int i3 = i; i3 < i + i2; i3++) {
            EW(getChildAt(i3), true);
        }
        super.removeViewsInLayout(i, i2);
    }

    @Override // android.view.View
    public void setBackgroundColor(int i) {
        this.Zd.EW(i);
    }

    public void setBorderRadius(float f) {
        this.Zd.EW(f);
    }

    public void setRipple(float f) {
        com.bytedance.adsdk.ugeno.EW.bTk btk = this.Zd;
        if (btk != null) {
            btk.NP(f);
        }
    }

    public void setRubIn(float f) {
        com.bytedance.adsdk.ugeno.EW.bTk btk = this.Zd;
        if (btk != null) {
            btk.oA(f);
        }
    }

    public void setShine(float f) {
        com.bytedance.adsdk.ugeno.EW.bTk btk = this.Zd;
        if (btk != null) {
            btk.lc(f);
        }
    }

    public void setStretch(float f) {
        com.bytedance.adsdk.ugeno.EW.bTk btk = this.Zd;
        if (btk != null) {
            btk.Zd(f);
        }
    }

    public dZO(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.Zd = new com.bytedance.adsdk.ugeno.EW.bTk(this);
        ypP EW2 = dms.EW();
        this.NP = EW2;
        this.EW = new HashMap();
        EW2.EW(this);
        EW2.EW((seu) new NP());
        EW((EW) generateDefaultLayoutParams(), EW2, this);
    }

    @Override // com.bytedance.adsdk.ugeno.NP.NP
    public void EW(int i) {
        ypP ypp = this.NP;
        if (ypp != null) {
            EW(ypp, i);
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.NP
    public void NP(View view, int i) {
        ypP EW2;
        if (view == null || (EW2 = EW(view)) == null) {
            return;
        }
        NP(EW2, i);
        view.requestLayout();
    }

    @Override // com.bytedance.adsdk.ugeno.NP.NP
    public void EW(View view, int i) {
        ypP EW2;
        if (view == null || (EW2 = EW(view)) == null) {
            return;
        }
        EW(EW2, i);
        view.requestLayout();
    }

    private void NP(ypP ypp, int i) {
        if (i == -1) {
            ypp.oIF(100.0f);
        } else if (i == -2) {
            ypp.Zd();
        } else {
            ypp.bTk(i);
        }
    }

    private void EW(ypP ypp, int i) {
        if (i == -1) {
            ypp.oA(100.0f);
        } else if (i == -2) {
            ypp.lc();
        } else {
            ypp.Zd(i);
        }
    }

    /* loaded from: classes.dex */
    public static class NP implements seu {
        @Override // com.bytedance.adsdk.ugeno.yoga.seu
        public long EW(ypP ypp, float f, AJB ajb, float f2, AJB ajb2) {
            View view = (View) ypp.seu();
            if (view != null && !(view instanceof dZO)) {
                view.measure(View.MeasureSpec.makeMeasureSpec((int) f, EW(ajb)), View.MeasureSpec.makeMeasureSpec((int) f2, EW(ajb2)));
                return YB.EW(view.getMeasuredWidth(), view.getMeasuredHeight());
            }
            return YB.EW(0, 0);
        }

        private int EW(AJB ajb) {
            if (ajb == AJB.AT_MOST) {
                return Integer.MIN_VALUE;
            }
            return ajb == AJB.EXACTLY ? 1073741824 : 0;
        }
    }

    /* loaded from: classes.dex */
    public static class EW extends ViewGroup.LayoutParams {
        private float AJB;
        SparseArray<Float> EW;
        private float Jjt;
        private float Mw;
        SparseArray<String> NP;
        private float PS;
        private float Wd;
        private float YB;
        private float Zd;
        private float bTk;
        private float dZO;
        private float dms;
        private float lc;
        private float oA;
        private float oIF;
        private float seu;
        private float ypP;

        public EW(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            if (layoutParams instanceof EW) {
                EW ew = (EW) layoutParams;
                this.EW = ew.EW.clone();
                this.NP = ew.NP.clone();
                return;
            }
            this.EW = new SparseArray<>();
            this.NP = new SparseArray<>();
            if (layoutParams.width >= 0) {
                this.EW.put(15, Float.valueOf(((ViewGroup.LayoutParams) this).width));
            }
            if (layoutParams.height >= 0) {
                this.EW.put(16, Float.valueOf(((ViewGroup.LayoutParams) this).height));
            }
        }

        public void AJB(float f) {
            this.Mw = f;
            this.EW.put(13, Float.valueOf(f));
        }

        public void EW(float f) {
            this.oIF = f;
            this.EW.put(5, Float.valueOf(f));
        }

        public void Jjt(float f) {
            this.PS = f;
            this.EW.put(25, Float.valueOf(f));
        }

        public void NP(float f) {
            this.dZO = f;
            this.EW.put(6, Float.valueOf(f));
        }

        public void Wd(float f) {
            this.bTk = f;
            this.EW.put(20, Float.valueOf(f));
        }

        public void YB(float f) {
            this.lc = f;
            this.EW.put(17, Float.valueOf(f));
        }

        public void Zd(float f) {
            this.AJB = f;
            this.EW.put(8, Float.valueOf(f));
        }

        public void bTk(float f) {
            this.ypP = f;
            this.EW.put(14, Float.valueOf(f));
        }

        public void dZO(float f) {
            this.Wd = f;
            this.EW.put(11, Float.valueOf(f));
        }

        public void dms(float f) {
            this.oA = f;
            this.EW.put(19, Float.valueOf(f));
        }

        public void lc(float f) {
            this.seu = f;
            this.EW.put(7, Float.valueOf(f));
        }

        public void oA(float f) {
            this.YB = f;
            this.EW.put(9, Float.valueOf(f));
        }

        public void oIF(float f) {
            this.dms = f;
            this.EW.put(10, Float.valueOf(f));
        }

        public void seu(float f) {
            this.Jjt = f;
            this.EW.put(12, Float.valueOf(f));
        }

        public void ypP(float f) {
            this.Zd = f;
            this.EW.put(18, Float.valueOf(f));
        }

        public EW(int i, int i2) {
            super(i, i2);
            this.EW = new SparseArray<>();
            this.NP = new SparseArray<>();
            if (i == -2 || i == -1 || i >= 0) {
                this.EW.put(15, Float.valueOf(i));
            }
            if (i2 == -2 || i2 == -1 || i2 >= 0) {
                this.EW.put(16, Float.valueOf(i2));
            }
        }
    }

    private void EW(ypP ypp) {
        if (ypp.NP() != null) {
            EW(ypp.NP());
        } else {
            ypp.EW(Float.NaN, Float.NaN);
        }
    }

    private void EW(View view, boolean z) {
        ypP ypp = this.EW.get(view);
        if (ypp == null) {
            return;
        }
        ypP NP2 = ypp.NP();
        int i = 0;
        while (true) {
            if (i >= NP2.EW()) {
                break;
            } else if (NP2.EW(i).equals(ypp)) {
                NP2.NP(i);
                break;
            } else {
                i++;
            }
        }
        ypp.EW((Object) null);
        this.EW.remove(view);
        if (z) {
            this.NP.EW(Float.NaN, Float.NaN);
        }
    }

    private void EW(ypP ypp, float f, float f2) {
        View view = (View) ypp.seu();
        if (view != null && view != this) {
            if (view.getVisibility() == 8) {
                return;
            }
            int round = Math.round(ypp.oA() + f);
            int round2 = Math.round(ypp.bTk() + f2);
            view.measure(View.MeasureSpec.makeMeasureSpec(Math.round(ypp.oIF()), 1073741824), View.MeasureSpec.makeMeasureSpec(Math.round(ypp.dZO()), 1073741824));
            view.layout(round, round2, view.getMeasuredWidth() + round, view.getMeasuredHeight() + round2);
        }
        int EW2 = ypp.EW();
        for (int i = 0; i < EW2; i++) {
            if (equals(view)) {
                EW(ypp.EW(i), f, f2);
            } else if (!(view instanceof dZO)) {
                EW(ypp.EW(i), ypp.oA() + f, ypp.bTk() + f2);
            }
        }
    }

    private void EW(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int mode = View.MeasureSpec.getMode(i);
        int mode2 = View.MeasureSpec.getMode(i2);
        if (mode2 == 1073741824) {
            this.NP.bTk(size2);
        }
        if (mode == 1073741824) {
            this.NP.Zd(size);
        }
        if (mode2 == Integer.MIN_VALUE) {
            this.NP.seu(size2);
        }
        if (mode == Integer.MIN_VALUE) {
            this.NP.dZO(size);
        }
        this.NP.EW(Float.NaN, Float.NaN);
    }

    public static void EW(EW ew, ypP ypp, View view) {
        if (view.getResources().getConfiguration().getLayoutDirection() == 1) {
            ypp.EW(Zd.RTL);
        }
        Drawable background = view.getBackground();
        if (background != null) {
            Rect rect = new Rect();
            if (background.getPadding(rect)) {
                ypp.NP(oA.LEFT, rect.left);
                ypp.NP(oA.TOP, rect.top);
                ypp.NP(oA.RIGHT, rect.right);
                ypp.NP(oA.BOTTOM, rect.bottom);
            }
        }
        for (int i = 0; i < ew.EW.size(); i++) {
            int keyAt = ew.EW.keyAt(i);
            float floatValue = ew.EW.valueAt(i).floatValue();
            if (keyAt == 4) {
                ypp.lc(com.bytedance.adsdk.ugeno.yoga.NP.EW(Math.round(floatValue)));
            } else if (keyAt == 0) {
                ypp.EW(com.bytedance.adsdk.ugeno.yoga.NP.EW(Math.round(floatValue)));
            } else if (keyAt == 9) {
                ypp.NP(com.bytedance.adsdk.ugeno.yoga.NP.EW(Math.round(floatValue)));
            } else if (keyAt == 25) {
                ypp.AJB(floatValue);
            } else if (keyAt == 8) {
                ypp.lc(floatValue);
            } else if (keyAt == 1) {
                ypp.EW(bTk.EW(Math.round(floatValue)));
            } else if (keyAt == 6) {
                ypp.EW(floatValue);
            } else if (keyAt == 7) {
                ypp.NP(floatValue);
            } else if (keyAt == 16) {
                if (floatValue == -1.0f) {
                    ypp.oIF(100.0f);
                } else if (floatValue == -2.0f) {
                    ypp.Zd();
                } else {
                    ypp.bTk(floatValue);
                }
            } else if (keyAt == 18) {
                ypp.EW(oA.LEFT, floatValue);
            } else if (keyAt == 3) {
                ypp.EW(oIF.EW(Math.round(floatValue)));
            } else if (keyAt == 17) {
                ypp.EW(oA.TOP, floatValue);
            } else if (keyAt == 20) {
                ypp.EW(oA.RIGHT, floatValue);
            } else if (keyAt == 19) {
                ypp.EW(oA.BOTTOM, floatValue);
            } else if (keyAt == 22) {
                ypp.NP(oA.LEFT, floatValue);
            } else if (keyAt == 21) {
                ypp.NP(oA.TOP, floatValue);
            } else if (keyAt == 24) {
                ypp.NP(oA.RIGHT, floatValue);
            } else if (keyAt == 23) {
                ypp.NP(oA.BOTTOM, floatValue);
            } else if (keyAt == 11) {
                ypp.lc(oA.LEFT, floatValue);
            } else if (keyAt == 10) {
                ypp.lc(oA.TOP, floatValue);
            } else if (keyAt == 13) {
                ypp.lc(oA.RIGHT, floatValue);
            } else if (keyAt == 12) {
                ypp.lc(oA.BOTTOM, floatValue);
            } else if (keyAt == 14) {
                ypp.EW(Jjt.EW(Math.round(floatValue)));
            } else if (keyAt == 15) {
                if (floatValue == -1.0f) {
                    ypp.oA(100.0f);
                } else if (floatValue == -2.0f) {
                    ypp.lc();
                } else {
                    ypp.Zd(floatValue);
                }
            } else if (keyAt == 2) {
                ypp.EW(Mw.EW(Math.round(floatValue)));
            }
        }
    }

    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        this.lc = lcVar;
    }
}
