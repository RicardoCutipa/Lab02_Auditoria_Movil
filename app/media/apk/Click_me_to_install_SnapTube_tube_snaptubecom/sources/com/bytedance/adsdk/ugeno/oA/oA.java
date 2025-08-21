package com.bytedance.adsdk.ugeno.oA;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.oA.Zd;
import com.bytedance.adsdk.ugeno.oIF.oIF;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class oA extends ViewGroup implements com.bytedance.adsdk.ugeno.oA.EW {
    private int AJB;
    private int EW;
    private Zd Jjt;
    private List<lc> Mw;
    private int NP;
    private com.bytedance.adsdk.ugeno.lc PS;
    private Zd.EW UtC;
    private SparseIntArray Wd;
    private int YB;
    private int Zd;
    private int bTk;
    private Drawable dZO;
    private int[] dms;
    private int lc;
    private int oA;
    private Drawable oIF;
    private int seu;
    private int ypP;

    /* loaded from: classes.dex */
    public static class EW extends ViewGroup.MarginLayoutParams implements NP {
        public static final Parcelable.Creator<EW> CREATOR = new Parcelable.Creator<EW>() { // from class: com.bytedance.adsdk.ugeno.oA.oA.EW.1
            @Override // android.os.Parcelable.Creator
            /* renamed from: EW */
            public EW createFromParcel(Parcel parcel) {
                return new EW(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: EW */
            public EW[] newArray(int i) {
                return new EW[i];
            }
        };
        private boolean AJB;
        private int EW;
        private float NP;
        private int Zd;
        private int bTk;
        private int dZO;
        private float lc;
        private float oA;
        private int oIF;
        private int seu;

        public EW(EW ew) {
            super((ViewGroup.MarginLayoutParams) ew);
            this.EW = 1;
            this.NP = 0.0f;
            this.lc = 0.0f;
            this.Zd = -1;
            this.oA = -1.0f;
            this.bTk = -1;
            this.oIF = -1;
            this.dZO = ViewCompat.MEASURED_SIZE_MASK;
            this.seu = ViewCompat.MEASURED_SIZE_MASK;
            this.EW = ew.EW;
            this.NP = ew.NP;
            this.lc = ew.lc;
            this.Zd = ew.Zd;
            this.oA = ew.oA;
            this.bTk = ew.bTk;
            this.oIF = ew.oIF;
            this.dZO = ew.dZO;
            this.seu = ew.seu;
            this.AJB = ew.AJB;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int AJB() {
            return this.seu;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int EW() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int Jjt() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int Mw() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int NP() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int Wd() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public boolean YB() {
            return this.AJB;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public float Zd() {
            return this.NP;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int bTk() {
            return this.Zd;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int dZO() {
            return this.oIF;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int dms() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int lc() {
            return this.EW;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public float oA() {
            return this.lc;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int oIF() {
            return this.bTk;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public int seu() {
            return this.dZO;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.EW);
            parcel.writeFloat(this.NP);
            parcel.writeFloat(this.lc);
            parcel.writeInt(this.Zd);
            parcel.writeFloat(this.oA);
            parcel.writeInt(this.bTk);
            parcel.writeInt(this.oIF);
            parcel.writeInt(this.dZO);
            parcel.writeInt(this.seu);
            parcel.writeByte(this.AJB ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public float ypP() {
            return this.oA;
        }

        public void EW(float f) {
            this.NP = f;
        }

        public void NP(float f) {
            this.lc = f;
        }

        public void Zd(int i) {
            this.Zd = i;
        }

        public void lc(int i) {
            this.EW = i;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public void EW(int i) {
            this.bTk = i;
        }

        @Override // com.bytedance.adsdk.ugeno.oA.NP
        public void NP(int i) {
            this.oIF = i;
        }

        public void lc(float f) {
            this.oA = f;
        }

        public EW(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.EW = 1;
            this.NP = 0.0f;
            this.lc = 0.0f;
            this.Zd = -1;
            this.oA = -1.0f;
            this.bTk = -1;
            this.oIF = -1;
            this.dZO = ViewCompat.MEASURED_SIZE_MASK;
            this.seu = ViewCompat.MEASURED_SIZE_MASK;
        }

        public EW(int i, int i2) {
            super(new ViewGroup.LayoutParams(i, i2));
            this.EW = 1;
            this.NP = 0.0f;
            this.lc = 0.0f;
            this.Zd = -1;
            this.oA = -1.0f;
            this.bTk = -1;
            this.oIF = -1;
            this.dZO = ViewCompat.MEASURED_SIZE_MASK;
            this.seu = ViewCompat.MEASURED_SIZE_MASK;
        }

        public EW(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.EW = 1;
            this.NP = 0.0f;
            this.lc = 0.0f;
            this.Zd = -1;
            this.oA = -1.0f;
            this.bTk = -1;
            this.oIF = -1;
            this.dZO = ViewCompat.MEASURED_SIZE_MASK;
            this.seu = ViewCompat.MEASURED_SIZE_MASK;
        }

        public EW(Parcel parcel) {
            super(0, 0);
            this.EW = 1;
            this.NP = 0.0f;
            this.lc = 0.0f;
            this.Zd = -1;
            this.oA = -1.0f;
            this.bTk = -1;
            this.oIF = -1;
            this.dZO = ViewCompat.MEASURED_SIZE_MASK;
            this.seu = ViewCompat.MEASURED_SIZE_MASK;
            this.EW = parcel.readInt();
            this.NP = parcel.readFloat();
            this.lc = parcel.readFloat();
            this.Zd = parcel.readInt();
            this.oA = parcel.readFloat();
            this.bTk = parcel.readInt();
            this.oIF = parcel.readInt();
            this.dZO = parcel.readInt();
            this.seu = parcel.readInt();
            this.AJB = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }

    public oA(Context context) {
        super(context, null);
        this.bTk = -1;
        this.Jjt = new Zd(this);
        this.Mw = new ArrayList();
        this.UtC = new Zd.EW();
    }

    private boolean Zd(int i, int i2) {
        return oA(i, i2) ? EW() ? (this.AJB & 1) != 0 : (this.seu & 1) != 0 : EW() ? (this.AJB & 2) != 0 : (this.seu & 2) != 0;
    }

    private boolean bTk(int i) {
        if (i >= 0 && i < this.Mw.size()) {
            for (int i2 = i + 1; i2 < this.Mw.size(); i2++) {
                if (this.Mw.get(i2).NP() > 0) {
                    return false;
                }
            }
            if (EW()) {
                if ((this.seu & 4) == 0) {
                    return false;
                }
                return true;
            } else if ((this.AJB & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    private boolean oA(int i, int i2) {
        for (int i3 = 1; i3 <= i2; i3++) {
            View lc = lc(i - i3);
            if (lc != null && lc.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int EW(View view) {
        return 0;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public View NP(int i) {
        return lc(i);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (this.Wd == null) {
            this.Wd = new SparseIntArray(getChildCount());
        }
        this.dms = this.Jjt.EW(view, i, layoutParams, this.Wd);
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof EW;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams instanceof EW) {
            return new EW((EW) layoutParams);
        }
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            return new EW((ViewGroup.MarginLayoutParams) layoutParams);
        }
        return new EW(layoutParams);
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int getAlignContent() {
        return this.oA;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int getAlignItems() {
        return this.Zd;
    }

    public Drawable getDividerDrawableHorizontal() {
        return this.oIF;
    }

    public Drawable getDividerDrawableVertical() {
        return this.dZO;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int getFlexDirection() {
        return this.EW;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<lc> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.Mw.size());
        for (lc lcVar : this.Mw) {
            if (lcVar.NP() != 0) {
                arrayList.add(lcVar);
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public List<lc> getFlexLinesInternal() {
        return this.Mw;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int getFlexWrap() {
        return this.NP;
    }

    public int getJustifyContent() {
        return this.lc;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int getLargestMainSize() {
        int i = Integer.MIN_VALUE;
        for (lc lcVar : this.Mw) {
            i = Math.max(i, lcVar.oA);
        }
        return i;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int getMaxLine() {
        return this.bTk;
    }

    public int getShowDividerHorizontal() {
        return this.seu;
    }

    public int getShowDividerVertical() {
        return this.AJB;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int getSumOfCrossSize() {
        int i;
        int i2;
        int size = this.Mw.size();
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            lc lcVar = this.Mw.get(i4);
            if (Zd(i4)) {
                if (EW()) {
                    i2 = this.YB;
                } else {
                    i2 = this.ypP;
                }
                i3 += i2;
            }
            if (bTk(i4)) {
                if (EW()) {
                    i = this.YB;
                } else {
                    i = this.ypP;
                }
                i3 += i;
            }
            i3 += lcVar.oIF;
        }
        return i3;
    }

    public View lc(int i) {
        if (i >= 0) {
            int[] iArr = this.dms;
            if (i >= iArr.length) {
                return null;
            }
            return getChildAt(iArr[i]);
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        com.bytedance.adsdk.ugeno.lc lcVar = this.PS;
        if (lcVar != null) {
            lcVar.oIF();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        com.bytedance.adsdk.ugeno.lc lcVar = this.PS;
        if (lcVar != null) {
            lcVar.dZO();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        boolean z;
        boolean z2;
        if (this.dZO == null && this.oIF == null) {
            return;
        }
        if (this.seu == 0 && this.AJB == 0) {
            return;
        }
        int EW2 = oIF.EW(this);
        int i = this.EW;
        boolean z3 = false;
        boolean z4 = true;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (EW2 == 1) {
                            z3 = true;
                        }
                        if (this.NP == 2) {
                            z3 = !z3;
                        }
                        NP(canvas, z3, true);
                        return;
                    }
                    return;
                }
                if (EW2 != 1) {
                    z4 = false;
                }
                if (this.NP == 2) {
                    z4 = !z4;
                }
                NP(canvas, z4, false);
                return;
            }
            if (EW2 != 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (this.NP == 2) {
                z3 = true;
            }
            EW(canvas, z2, z3);
            return;
        }
        if (EW2 == 1) {
            z = true;
        } else {
            z = false;
        }
        if (this.NP == 2) {
            z3 = true;
        }
        EW(canvas, z, z3);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        com.bytedance.adsdk.ugeno.lc lcVar = this.PS;
        if (lcVar != null) {
            lcVar.bTk();
        }
        int EW2 = oIF.EW(this);
        int i5 = this.EW;
        boolean z6 = false;
        if (i5 != 0) {
            if (i5 != 1) {
                if (i5 != 2) {
                    if (i5 == 3) {
                        if (EW2 == 1) {
                            z6 = true;
                        }
                        if (this.NP == 2) {
                            z5 = !z6;
                        } else {
                            z5 = z6;
                        }
                        EW(z5, true, i, i2, i3, i4);
                    } else {
                        throw new IllegalStateException("Invalid flex direction is set: " + this.EW);
                    }
                } else {
                    if (EW2 == 1) {
                        z6 = true;
                    }
                    if (this.NP == 2) {
                        z4 = !z6;
                    } else {
                        z4 = z6;
                    }
                    EW(z4, false, i, i2, i3, i4);
                }
            } else {
                if (EW2 != 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                EW(z3, i, i2, i3, i4);
            }
        } else {
            if (EW2 == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            EW(z2, i, i2, i3, i4);
        }
        com.bytedance.adsdk.ugeno.lc lcVar2 = this.PS;
        if (lcVar2 != null) {
            lcVar2.EW(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        com.bytedance.adsdk.ugeno.lc lcVar = this.PS;
        if (lcVar != null) {
            int[] EW2 = lcVar.EW(i, i2);
            EW(EW2[0], EW2[1]);
        } else {
            EW(i, i2);
        }
        com.bytedance.adsdk.ugeno.lc lcVar2 = this.PS;
        if (lcVar2 != null) {
            lcVar2.oA();
        }
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.adsdk.ugeno.lc lcVar = this.PS;
        if (lcVar != null) {
            lcVar.NP(i, i2, i3, i4);
        }
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
    }

    public void setAlignContent(int i) {
        if (this.oA != i) {
            this.oA = i;
            requestLayout();
        }
    }

    public void setAlignItems(int i) {
        if (this.Zd != i) {
            this.Zd = i;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(Drawable drawable) {
        if (drawable == this.oIF) {
            return;
        }
        this.oIF = drawable;
        if (drawable != null) {
            this.YB = drawable.getIntrinsicHeight();
        } else {
            this.YB = 0;
        }
        NP();
        requestLayout();
    }

    public void setDividerDrawableVertical(Drawable drawable) {
        if (drawable == this.dZO) {
            return;
        }
        this.dZO = drawable;
        if (drawable != null) {
            this.ypP = drawable.getIntrinsicWidth();
        } else {
            this.ypP = 0;
        }
        NP();
        requestLayout();
    }

    public void setFlexDirection(int i) {
        if (this.EW != i) {
            this.EW = i;
            requestLayout();
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public void setFlexLines(List<lc> list) {
        this.Mw = list;
    }

    public void setFlexWrap(int i) {
        if (this.NP != i) {
            this.NP = i;
            requestLayout();
        }
    }

    public void setJustifyContent(int i) {
        if (this.lc != i) {
            this.lc = i;
            requestLayout();
        }
    }

    public void setMaxLine(int i) {
        if (this.bTk != i) {
            this.bTk = i;
            requestLayout();
        }
    }

    public void setShowDivider(int i) {
        setShowDividerVertical(i);
        setShowDividerHorizontal(i);
    }

    public void setShowDividerHorizontal(int i) {
        if (i != this.seu) {
            this.seu = i;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i) {
        if (i != this.AJB) {
            this.AJB = i;
            requestLayout();
        }
    }

    private void EW(int i, int i2) {
        if (this.Wd == null) {
            this.Wd = new SparseIntArray(getChildCount());
        }
        if (this.Jjt.NP(this.Wd)) {
            this.dms = this.Jjt.EW(this.Wd);
        }
        int i3 = this.EW;
        if (i3 == 0 || i3 == 1) {
            NP(i, i2);
        } else if (i3 != 2 && i3 != 3) {
            throw new IllegalStateException("Invalid value for the flex direction is set: " + this.EW);
        } else {
            lc(i, i2);
        }
    }

    private void NP(int i, int i2) {
        this.Mw.clear();
        this.UtC.EW();
        this.Jjt.EW(this.UtC, i, i2);
        this.Mw = this.UtC.EW;
        this.Jjt.EW(i, i2);
        if (this.Zd == 3) {
            for (lc lcVar : this.Mw) {
                int i3 = Integer.MIN_VALUE;
                for (int i4 = 0; i4 < lcVar.dZO; i4++) {
                    View lc = lc(lcVar.Jjt + i4);
                    if (lc != null && lc.getVisibility() != 8) {
                        EW ew = (EW) lc.getLayoutParams();
                        if (this.NP != 2) {
                            i3 = Math.max(i3, lc.getMeasuredHeight() + Math.max(lcVar.ypP - lc.getBaseline(), ((ViewGroup.MarginLayoutParams) ew).topMargin) + ((ViewGroup.MarginLayoutParams) ew).bottomMargin);
                        } else {
                            i3 = Math.max(i3, lc.getMeasuredHeight() + ((ViewGroup.MarginLayoutParams) ew).topMargin + Math.max((lcVar.ypP - lc.getMeasuredHeight()) + lc.getBaseline(), ((ViewGroup.MarginLayoutParams) ew).bottomMargin));
                        }
                    }
                }
                lcVar.oIF = i3;
            }
        }
        this.Jjt.NP(i, i2, getPaddingTop() + getPaddingBottom());
        this.Jjt.EW();
        EW(this.EW, i, i2, this.UtC.NP);
    }

    private void lc(int i, int i2) {
        this.Mw.clear();
        this.UtC.EW();
        this.Jjt.NP(this.UtC, i, i2);
        this.Mw = this.UtC.EW;
        this.Jjt.EW(i, i2);
        this.Jjt.NP(i, i2, getPaddingLeft() + getPaddingRight());
        this.Jjt.EW();
        EW(this.EW, i, i2, this.UtC.NP);
    }

    private boolean oA(int i) {
        for (int i2 = 0; i2 < i; i2++) {
            if (this.Mw.get(i2).NP() > 0) {
                return false;
            }
        }
        return true;
    }

    private boolean Zd(int i) {
        if (i >= 0 && i < this.Mw.size()) {
            if (oA(i)) {
                return EW() ? (this.seu & 1) != 0 : (this.AJB & 1) != 0;
            } else if (EW()) {
                return (this.seu & 2) != 0;
            } else if ((this.AJB & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public View EW(int i) {
        return getChildAt(i);
    }

    private void EW(int i, int i2, int i3, int i4) {
        int sumOfCrossSize;
        int largestMainSize;
        int resolveSizeAndState;
        int resolveSizeAndState2;
        int mode = View.MeasureSpec.getMode(i2);
        int size = View.MeasureSpec.getSize(i2);
        int mode2 = View.MeasureSpec.getMode(i3);
        int size2 = View.MeasureSpec.getSize(i3);
        if (i == 0 || i == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else if (i != 2 && i != 3) {
            throw new IllegalArgumentException("Invalid flex direction: ".concat(String.valueOf(i)));
        } else {
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            } else {
                size = largestMainSize;
            }
            resolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else if (mode == 0) {
            resolveSizeAndState = View.resolveSizeAndState(largestMainSize, i2, i4);
        } else if (mode == 1073741824) {
            if (size < largestMainSize) {
                i4 = View.combineMeasuredStates(i4, 16777216);
            }
            resolveSizeAndState = View.resolveSizeAndState(size, i2, i4);
        } else {
            throw new IllegalStateException("Unknown width mode is set: ".concat(String.valueOf(mode)));
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            resolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else if (mode2 == 0) {
            resolveSizeAndState2 = View.resolveSizeAndState(sumOfCrossSize, i3, i4);
        } else if (mode2 == 1073741824) {
            if (size2 < sumOfCrossSize) {
                i4 = View.combineMeasuredStates(i4, 256);
            }
            resolveSizeAndState2 = View.resolveSizeAndState(size2, i3, i4);
        } else {
            throw new IllegalStateException("Unknown height mode is set: ".concat(String.valueOf(mode2)));
        }
        setMeasuredDimension(resolveSizeAndState, resolveSizeAndState2);
    }

    private void NP(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int bottom;
        int top;
        int paddingTop = getPaddingTop();
        int max = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.Mw.size();
        for (int i3 = 0; i3 < size; i3++) {
            lc lcVar = this.Mw.get(i3);
            for (int i4 = 0; i4 < lcVar.dZO; i4++) {
                int i5 = lcVar.Jjt + i4;
                View lc = lc(i5);
                if (lc != null && lc.getVisibility() != 8) {
                    EW ew = (EW) lc.getLayoutParams();
                    if (Zd(i5, i4)) {
                        if (z2) {
                            top = lc.getBottom() + ((ViewGroup.MarginLayoutParams) ew).bottomMargin;
                        } else {
                            top = (lc.getTop() - ((ViewGroup.MarginLayoutParams) ew).topMargin) - this.YB;
                        }
                        NP(canvas, lcVar.EW, top, lcVar.oIF);
                    }
                    if (i4 == lcVar.dZO - 1 && (this.seu & 4) > 0) {
                        if (z2) {
                            bottom = (lc.getTop() - ((ViewGroup.MarginLayoutParams) ew).topMargin) - this.YB;
                        } else {
                            bottom = lc.getBottom() + ((ViewGroup.MarginLayoutParams) ew).bottomMargin;
                        }
                        NP(canvas, lcVar.EW, bottom, lcVar.oIF);
                    }
                }
            }
            if (Zd(i3)) {
                if (z) {
                    i2 = lcVar.lc;
                } else {
                    i2 = lcVar.EW - this.ypP;
                }
                EW(canvas, i2, paddingTop, max);
            }
            if (bTk(i3) && (this.AJB & 4) > 0) {
                if (z) {
                    i = lcVar.EW - this.ypP;
                } else {
                    i = lcVar.lc;
                }
                EW(canvas, i, paddingTop, max);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public boolean EW() {
        int i = this.EW;
        return i == 0 || i == 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(boolean r29, int r30, int r31, int r32, int r33) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.oA.oA.EW(boolean, int, int, int, int):void");
    }

    private void NP(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.oIF;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, i3 + i, this.YB + i2);
        this.oIF.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int NP(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    private void NP() {
        if (this.oIF == null && this.dZO == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(boolean r30, boolean r31, int r32, int r33, int r34, int r35) {
        /*
            Method dump skipped, instructions count: 528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.oA.oA.EW(boolean, boolean, int, int, int, int):void");
    }

    private void EW(Canvas canvas, boolean z, boolean z2) {
        int i;
        int i2;
        int right;
        int left;
        int paddingLeft = getPaddingLeft();
        int max = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.Mw.size();
        for (int i3 = 0; i3 < size; i3++) {
            lc lcVar = this.Mw.get(i3);
            for (int i4 = 0; i4 < lcVar.dZO; i4++) {
                int i5 = lcVar.Jjt + i4;
                View lc = lc(i5);
                if (lc != null && lc.getVisibility() != 8) {
                    EW ew = (EW) lc.getLayoutParams();
                    if (Zd(i5, i4)) {
                        if (z) {
                            left = lc.getRight() + ((ViewGroup.MarginLayoutParams) ew).rightMargin;
                        } else {
                            left = (lc.getLeft() - ((ViewGroup.MarginLayoutParams) ew).leftMargin) - this.ypP;
                        }
                        EW(canvas, left, lcVar.NP, lcVar.oIF);
                    }
                    if (i4 == lcVar.dZO - 1 && (this.AJB & 4) > 0) {
                        if (z) {
                            right = (lc.getLeft() - ((ViewGroup.MarginLayoutParams) ew).leftMargin) - this.ypP;
                        } else {
                            right = lc.getRight() + ((ViewGroup.MarginLayoutParams) ew).rightMargin;
                        }
                        EW(canvas, right, lcVar.NP, lcVar.oIF);
                    }
                }
            }
            if (Zd(i3)) {
                if (z2) {
                    i2 = lcVar.Zd;
                } else {
                    i2 = lcVar.NP - this.YB;
                }
                NP(canvas, paddingLeft, i2, max);
            }
            if (bTk(i3) && (this.seu & 4) > 0) {
                if (z2) {
                    i = lcVar.NP - this.YB;
                } else {
                    i = lcVar.Zd;
                }
                NP(canvas, paddingLeft, i, max);
            }
        }
    }

    private void EW(Canvas canvas, int i, int i2, int i3) {
        Drawable drawable = this.dZO;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i, i2, this.ypP + i, i3 + i2);
        this.dZO.draw(canvas);
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int EW(View view, int i, int i2) {
        int i3;
        int i4;
        if (EW()) {
            i3 = Zd(i, i2) ? this.ypP : 0;
            if ((this.AJB & 4) <= 0) {
                return i3;
            }
            i4 = this.ypP;
        } else {
            i3 = Zd(i, i2) ? this.YB : 0;
            if ((this.seu & 4) <= 0) {
                return i3;
            }
            i4 = this.YB;
        }
        return i3 + i4;
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public void EW(lc lcVar) {
        if (EW()) {
            if ((this.AJB & 4) > 0) {
                int i = lcVar.oA;
                int i2 = this.ypP;
                lcVar.oA = i + i2;
                lcVar.bTk += i2;
            }
        } else if ((this.seu & 4) > 0) {
            int i3 = lcVar.oA;
            int i4 = this.YB;
            lcVar.oA = i3 + i4;
            lcVar.bTk += i4;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public int EW(int i, int i2, int i3) {
        return ViewGroup.getChildMeasureSpec(i, i2, i3);
    }

    @Override // com.bytedance.adsdk.ugeno.oA.EW
    public void EW(View view, int i, int i2, lc lcVar) {
        if (Zd(i, i2)) {
            if (EW()) {
                int i3 = lcVar.oA;
                int i4 = this.ypP;
                lcVar.oA = i3 + i4;
                lcVar.bTk += i4;
                return;
            }
            int i5 = lcVar.oA;
            int i6 = this.YB;
            lcVar.oA = i5 + i6;
            lcVar.bTk += i6;
        }
    }

    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        this.PS = lcVar;
    }
}
