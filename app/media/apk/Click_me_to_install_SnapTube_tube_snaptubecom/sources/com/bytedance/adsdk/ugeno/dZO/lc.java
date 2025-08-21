package com.bytedance.adsdk.ugeno.dZO;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.DataSetObserver;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.Scroller;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.annotation.ElementType;
import java.lang.annotation.Inherited;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
/* loaded from: classes.dex */
public class lc extends ViewGroup {
    private int AJB;
    private int AVU;
    private int DF;
    private int EW;
    private int FEW;
    private List<Zd> Jd;
    private bTk Jjt;
    private boolean KW;
    private int MP;
    private boolean MsH;
    private int Mw;
    private oA OfG;
    private Drawable PS;
    private int PVN;
    private int Ps;
    private ArrayList<View> QK;
    private float Uo;
    private int UtC;
    private float WDI;
    private boolean Wd;
    private EdgeEffect XDO;
    private final Runnable XN;
    private int XS;
    private boolean XiW;
    private Parcelable YB;
    private boolean Yx;
    int Zd;
    private boolean Zw;
    private final NP dZO;
    private Scroller dms;
    private int du;
    private List<Object> eUA;
    private boolean eZ;
    private boolean fH;
    private float fg;
    private float jio;
    private int kso;
    private int ktR;
    com.bytedance.adsdk.ugeno.dZO.NP lc;
    private Zd ltG;
    private int nY;
    private final ArrayList<NP> oIF;
    private EdgeEffect oKp;
    private Zd ob;
    private float phC;
    private int pi;
    private int qcH;
    private int rHn;
    private boolean rkJ;
    private final Rect seu;
    private int sq;
    private VelocityTracker uZU;
    private int vWG;
    private boolean vx;
    private float xW;
    private ClassLoader ypP;
    static final int[] NP = {16842931};
    private static final Comparator<NP> oA = new Comparator<NP>() { // from class: com.bytedance.adsdk.ugeno.dZO.lc.1
        @Override // java.util.Comparator
        /* renamed from: EW */
        public int compare(NP np, NP np2) {
            return np.NP - np2.NP;
        }
    };
    private static final Interpolator bTk = new Interpolator() { // from class: com.bytedance.adsdk.ugeno.dZO.lc.2
        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    private static final dZO gJT = new dZO();

    @Target({ElementType.TYPE})
    @Inherited
    @Retention(RetentionPolicy.RUNTIME)
    /* loaded from: classes.dex */
    public @interface EW {
    }

    /* loaded from: classes.dex */
    public static class NP {
        Object EW;
        int NP;
        float Zd;
        boolean lc;
        float oA;
    }

    /* loaded from: classes.dex */
    public interface Zd {
        void EW(int i, float f, int i2);

        void dZO(int i);
    }

    /* loaded from: classes.dex */
    public class bTk extends DataSetObserver {
        public bTk() {
        }

        @Override // android.database.DataSetObserver
        public void onChanged() {
            lc.this.NP();
        }

        @Override // android.database.DataSetObserver
        public void onInvalidated() {
            lc.this.NP();
        }
    }

    /* loaded from: classes.dex */
    public static class dZO implements Comparator<View> {
        @Override // java.util.Comparator
        /* renamed from: EW */
        public int compare(View view, View view2) {
            C0094lc c0094lc = (C0094lc) view.getLayoutParams();
            C0094lc c0094lc2 = (C0094lc) view2.getLayoutParams();
            boolean z = c0094lc.EW;
            if (z != c0094lc2.EW) {
                if (z) {
                    return 1;
                }
                return -1;
            }
            return c0094lc.oA - c0094lc2.oA;
        }
    }

    /* loaded from: classes.dex */
    public interface oA {
        void EW(View view, float f);
    }

    /* loaded from: classes.dex */
    public static class oIF extends com.bytedance.adsdk.ugeno.dZO.EW {
        public static final Parcelable.Creator<oIF> CREATOR = new Parcelable.ClassLoaderCreator<oIF>() { // from class: com.bytedance.adsdk.ugeno.dZO.lc.oIF.1
            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: EW */
            public oIF createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new oIF(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: EW */
            public oIF createFromParcel(Parcel parcel) {
                return new oIF(parcel, null);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: EW */
            public oIF[] newArray(int i) {
                return new oIF[i];
            }
        };
        int NP;
        ClassLoader Zd;
        Parcelable lc;

        public oIF(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "FragmentPager.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " position=" + this.NP + "}";
        }

        @Override // com.bytedance.adsdk.ugeno.dZO.EW, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.NP);
            parcel.writeParcelable(this.lc, i);
        }

        public oIF(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            classLoader = classLoader == null ? getClass().getClassLoader() : classLoader;
            this.NP = parcel.readInt();
            this.lc = parcel.readParcelable(classLoader);
            this.Zd = classLoader;
        }
    }

    public lc(Context context) {
        super(context);
        this.oIF = new ArrayList<>();
        this.dZO = new NP();
        this.seu = new Rect();
        this.AJB = -1;
        this.YB = null;
        this.ypP = null;
        this.fg = -3.4028235E38f;
        this.phC = Float.MAX_VALUE;
        this.PVN = 1;
        this.vWG = -1;
        this.vx = true;
        this.Zw = false;
        this.XN = new Runnable() { // from class: com.bytedance.adsdk.ugeno.dZO.lc.3
            @Override // java.lang.Runnable
            public void run() {
                lc.this.setScrollState(0);
                lc.this.lc();
            }
        };
        this.XS = 0;
        EW();
    }

    private void AJB() {
        this.MsH = false;
        this.KW = false;
        VelocityTracker velocityTracker = this.uZU;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.uZU = null;
        }
    }

    private boolean Zd(int i) {
        if (this.oIF.size() == 0) {
            if (this.vx) {
                return false;
            }
            this.eZ = false;
            EW(0, 0.0f, 0);
            if (this.eZ) {
                return false;
            }
            throw new IllegalStateException("onPageScrolled did not call superclass implementation");
        }
        NP seu = seu();
        int clientWidth = getClientWidth();
        int i2 = this.Mw;
        int i3 = clientWidth + i2;
        float f = clientWidth;
        int i4 = seu.NP;
        float f2 = ((i / f) - seu.oA) / (seu.Zd + (i2 / f));
        this.eZ = false;
        EW(i4, f2, (int) (i3 * f2));
        if (this.eZ) {
            return true;
        }
        throw new IllegalStateException("onPageScrolled did not call superclass implementation");
    }

    private void bTk() {
        int i = 0;
        while (i < getChildCount()) {
            if (!((C0094lc) getChildAt(i).getLayoutParams()).EW) {
                removeViewAt(i);
                i--;
            }
            i++;
        }
    }

    private boolean dZO() {
        this.vWG = -1;
        AJB();
        this.oKp.onRelease();
        this.XDO.onRelease();
        if (!this.oKp.isFinished() && !this.XDO.isFinished()) {
            return false;
        }
        return true;
    }

    private int getClientWidth() {
        return (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight();
    }

    private void oA(int i) {
        Zd zd = this.ltG;
        if (zd != null) {
            zd.dZO(i);
        }
        List<Zd> list = this.Jd;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                Zd zd2 = this.Jd.get(i2);
                if (zd2 != null) {
                    zd2.dZO(i);
                }
            }
        }
        Zd zd3 = this.ob;
        if (zd3 != null) {
            zd3.dZO(i);
        }
    }

    private void oIF() {
        if (this.sq != 0) {
            ArrayList<View> arrayList = this.QK;
            if (arrayList == null) {
                this.QK = new ArrayList<>();
            } else {
                arrayList.clear();
            }
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                this.QK.add(getChildAt(i));
            }
            Collections.sort(this.QK, gJT);
        }
    }

    private void setScrollingCacheEnabled(boolean z) {
        if (this.rkJ != z) {
            this.rkJ = z;
        }
    }

    private NP seu() {
        float f;
        float f2;
        int i;
        int clientWidth = getClientWidth();
        float f3 = 0.0f;
        if (clientWidth > 0) {
            f = getScrollX() / clientWidth;
        } else {
            f = 0.0f;
        }
        if (clientWidth > 0) {
            f2 = this.Mw / clientWidth;
        } else {
            f2 = 0.0f;
        }
        NP np = null;
        float f4 = 0.0f;
        int i2 = -1;
        int i3 = 0;
        boolean z = true;
        while (i3 < this.oIF.size()) {
            NP np2 = this.oIF.get(i3);
            if (!z && np2.NP != (i = i2 + 1)) {
                np2 = this.dZO;
                np2.oA = f3 + f4 + f2;
                np2.NP = i;
                np2.Zd = this.lc.EW(i);
                i3--;
            }
            NP np3 = np2;
            f3 = np3.oA;
            float f5 = np3.Zd + f3 + f2;
            if (!z && f < f3) {
                return np;
            }
            if (f >= f5 && i3 != this.oIF.size() - 1) {
                int i4 = np3.NP;
                float f6 = np3.Zd;
                i3++;
                z = false;
                i2 = i4;
                f4 = f6;
                np = np3;
            } else {
                return np3;
            }
        }
        return np;
    }

    public void EW() {
        setWillNotDraw(false);
        setDescendantFocusability(262144);
        setFocusable(true);
        Context context = getContext();
        this.dms = new Scroller(context, bTk);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.MP = viewConfiguration.getScaledPagingTouchSlop();
        this.qcH = (int) (400.0f * f);
        this.kso = viewConfiguration.getScaledMaximumFlingVelocity();
        this.oKp = new EdgeEffect(context);
        this.XDO = new EdgeEffect(context);
        this.pi = (int) (25.0f * f);
        this.ktR = (int) (2.0f * f);
        this.nY = (int) (f * 16.0f);
    }

    public void NP() {
        int EW2 = this.lc.EW();
        this.EW = EW2;
        boolean z = this.oIF.size() < (this.PVN * 2) + 1 && this.oIF.size() < EW2;
        int i = this.Zd;
        int i2 = 0;
        while (i2 < this.oIF.size()) {
            NP np = this.oIF.get(i2);
            int EW3 = this.lc.EW(np.EW);
            if (EW3 != -1) {
                if (EW3 == -2) {
                    this.oIF.remove(i2);
                    i2--;
                    this.lc.EW((ViewGroup) this, np.NP, np.EW);
                    int i3 = this.Zd;
                    if (i3 == np.NP) {
                        i = Math.max(0, Math.min(i3, EW2 - 1));
                    }
                } else {
                    int i4 = np.NP;
                    if (i4 != EW3) {
                        if (i4 == this.Zd) {
                            i = EW3;
                        }
                        np.NP = EW3;
                    }
                }
                z = true;
            }
            i2++;
        }
        Collections.sort(this.oIF, oA);
        if (z) {
            int childCount = getChildCount();
            for (int i5 = 0; i5 < childCount; i5++) {
                C0094lc c0094lc = (C0094lc) getChildAt(i5).getLayoutParams();
                if (!c0094lc.EW) {
                    c0094lc.lc = 0.0f;
                }
            }
            EW(i, false, true);
            requestLayout();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList<View> arrayList, int i, int i2) {
        NP EW2;
        int size = arrayList.size();
        int descendantFocusability = getDescendantFocusability();
        if (descendantFocusability != 393216) {
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt = getChildAt(i3);
                if (childAt.getVisibility() == 0 && (EW2 = EW(childAt)) != null && EW2.NP == this.Zd) {
                    childAt.addFocusables(arrayList, i, i2);
                }
            }
        }
        if ((descendantFocusability == 262144 && size != arrayList.size()) || !isFocusable()) {
            return;
        }
        if ((i2 & 1) == 1 && isInTouchMode() && !isFocusableInTouchMode()) {
            return;
        }
        arrayList.add(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addTouchables(ArrayList<View> arrayList) {
        NP EW2;
        for (int i = 0; i < getChildCount(); i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (EW2 = EW(childAt)) != null && EW2.NP == this.Zd) {
                childAt.addTouchables(arrayList);
            }
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (!checkLayoutParams(layoutParams)) {
            layoutParams = generateLayoutParams(layoutParams);
        }
        C0094lc c0094lc = (C0094lc) layoutParams;
        boolean lc = c0094lc.EW | lc(view);
        c0094lc.EW = lc;
        if (this.fH) {
            if (!lc) {
                c0094lc.Zd = true;
                addViewInLayout(view, i, layoutParams);
                return;
            }
            throw new IllegalStateException("Cannot add pager decor view during layout");
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.View
    public boolean canScrollHorizontally(int i) {
        if (this.lc == null) {
            return false;
        }
        int clientWidth = getClientWidth();
        int scrollX = getScrollX();
        if (i < 0) {
            if (scrollX <= ((int) (clientWidth * this.fg))) {
                return false;
            }
            return true;
        } else if (i <= 0 || scrollX >= ((int) (clientWidth * this.phC))) {
            return false;
        } else {
            return true;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if ((layoutParams instanceof C0094lc) && super.checkLayoutParams(layoutParams)) {
            return true;
        }
        return false;
    }

    @Override // android.view.View
    public void computeScroll() {
        this.Wd = true;
        if (!this.dms.isFinished() && this.dms.computeScrollOffset()) {
            int scrollX = getScrollX();
            int scrollY = getScrollY();
            int currX = this.dms.getCurrX();
            int currY = this.dms.getCurrY();
            if (scrollX != currX || scrollY != currY) {
                scrollTo(currX, currY);
                if (!Zd(currX)) {
                    this.dms.abortAnimation();
                    scrollTo(0, currY);
                }
            }
            postInvalidateOnAnimation();
            return;
        }
        EW(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (!super.dispatchKeyEvent(keyEvent) && !EW(keyEvent)) {
            return false;
        }
        return true;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        NP EW2;
        if (accessibilityEvent.getEventType() == 4096) {
            return super.dispatchPopulateAccessibilityEvent(accessibilityEvent);
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (EW2 = EW(childAt)) != null && EW2.NP == this.Zd && childAt.dispatchPopulateAccessibilityEvent(accessibilityEvent)) {
                return true;
            }
        }
        return false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        com.bytedance.adsdk.ugeno.dZO.NP np;
        super.draw(canvas);
        int overScrollMode = getOverScrollMode();
        boolean z = false;
        if (overScrollMode != 0 && (overScrollMode != 1 || (np = this.lc) == null || np.EW() <= 1)) {
            this.oKp.finish();
            this.XDO.finish();
        } else {
            if (!this.oKp.isFinished()) {
                int save = canvas.save();
                int height = (getHeight() - getPaddingTop()) - getPaddingBottom();
                int width = getWidth();
                canvas.rotate(270.0f);
                canvas.translate((-height) + getPaddingTop(), this.fg * width);
                this.oKp.setSize(height, width);
                z = this.oKp.draw(canvas);
                canvas.restoreToCount(save);
            }
            if (!this.XDO.isFinished()) {
                int save2 = canvas.save();
                int width2 = getWidth();
                int height2 = (getHeight() - getPaddingTop()) - getPaddingBottom();
                canvas.rotate(90.0f);
                canvas.translate(-getPaddingTop(), (-(this.phC + 1.0f)) * width2);
                this.XDO.setSize(height2, width2);
                z |= this.XDO.draw(canvas);
                canvas.restoreToCount(save2);
            }
        }
        if (z) {
            postInvalidateOnAnimation();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        Drawable drawable = this.PS;
        if (drawable != null && drawable.isStateful()) {
            drawable.setState(getDrawableState());
        }
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateDefaultLayoutParams() {
        return new C0094lc();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return generateDefaultLayoutParams();
    }

    public com.bytedance.adsdk.ugeno.dZO.NP getAdapter() {
        return this.lc;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        if (this.sq == 2) {
            i2 = (i - 1) - i2;
        }
        return ((C0094lc) this.QK.get(i2).getLayoutParams()).bTk;
    }

    public int getCurrentItem() {
        return this.Zd;
    }

    public int getOffscreenPageLimit() {
        return this.PVN;
    }

    public int getPageMargin() {
        return this.Mw;
    }

    public void lc() {
        EW(this.Zd);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.vx = true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.XN);
        Scroller scroller = this.dms;
        if (scroller != null && !scroller.isFinished()) {
            this.dms.abortAnimation();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int width;
        int i;
        float f;
        float f2;
        super.onDraw(canvas);
        if (this.Mw > 0 && this.PS != null && this.oIF.size() > 0 && this.lc != null) {
            int scrollX = getScrollX();
            float width2 = getWidth();
            float f3 = this.Mw / width2;
            int i2 = 0;
            NP np = this.oIF.get(0);
            float f4 = np.oA;
            int size = this.oIF.size();
            int i3 = np.NP;
            int i4 = this.oIF.get(size - 1).NP;
            while (i3 < i4) {
                while (true) {
                    i = np.NP;
                    if (i3 <= i || i2 >= size) {
                        break;
                    }
                    i2++;
                    np = this.oIF.get(i2);
                }
                if (i3 == i) {
                    float f5 = np.oA;
                    float f6 = np.Zd;
                    f = (f5 + f6) * width2;
                    f4 = f5 + f6 + f3;
                } else {
                    float EW2 = this.lc.EW(i3);
                    f = (f4 + EW2) * width2;
                    f4 += EW2 + f3;
                }
                if (this.Mw + f > scrollX) {
                    f2 = f3;
                    this.PS.setBounds(Math.round(f), this.UtC, Math.round(this.Mw + f), this.du);
                    this.PS.draw(canvas);
                } else {
                    f2 = f3;
                }
                if (f <= scrollX + width) {
                    i3++;
                    f3 = f2;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        int findPointerIndex;
        float f;
        int action = motionEvent.getAction() & 255;
        if (action != 3 && action != 1) {
            if (action != 0) {
                if (this.MsH) {
                    return true;
                }
                if (this.KW) {
                    return false;
                }
            }
            if (action != 0) {
                if (action != 2) {
                    if (action == 6) {
                        EW(motionEvent);
                    }
                } else {
                    int i = this.vWG;
                    if (i != -1 && (findPointerIndex = motionEvent.findPointerIndex(i)) != -1) {
                        float x = motionEvent.getX(findPointerIndex);
                        float f2 = x - this.xW;
                        float abs = Math.abs(f2);
                        float y = motionEvent.getY(findPointerIndex);
                        float abs2 = Math.abs(y - this.Uo);
                        int i2 = (f2 > 0.0f ? 1 : (f2 == 0.0f ? 0 : -1));
                        if (i2 != 0 && !EW(this.xW, f2) && EW(this, false, (int) f2, (int) x, (int) y)) {
                            this.xW = x;
                            this.WDI = y;
                            this.KW = true;
                            return false;
                        }
                        int i3 = this.MP;
                        if (abs > i3 && abs * 0.5f > abs2) {
                            this.MsH = true;
                            lc(true);
                            setScrollState(1);
                            float f3 = this.jio;
                            float f4 = this.MP;
                            if (i2 > 0) {
                                f = f3 + f4;
                            } else {
                                f = f3 - f4;
                            }
                            this.xW = f;
                            this.WDI = y;
                            setScrollingCacheEnabled(true);
                        } else if (abs2 > i3) {
                            this.KW = true;
                        }
                        if (this.MsH && NP(x)) {
                            postInvalidateOnAnimation();
                        }
                    }
                }
            } else {
                float x2 = motionEvent.getX();
                this.jio = x2;
                this.xW = x2;
                float y2 = motionEvent.getY();
                this.Uo = y2;
                this.WDI = y2;
                this.vWG = motionEvent.getPointerId(0);
                this.KW = false;
                this.Wd = true;
                this.dms.computeScrollOffset();
                if (this.XS == 2 && Math.abs(this.dms.getFinalX() - this.dms.getCurrX()) > this.ktR) {
                    this.dms.abortAnimation();
                    this.XiW = false;
                    lc();
                    this.MsH = true;
                    lc(true);
                    setScrollState(1);
                } else {
                    EW(false);
                    this.MsH = false;
                }
            }
            if (this.uZU == null) {
                this.uZU = VelocityTracker.obtain();
            }
            this.uZU.addMovement(motionEvent);
            return this.MsH;
        }
        dZO();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0094  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onLayout(boolean r19, int r20, int r21, int r22, int r23) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.dZO.lc.onLayout(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00a7  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onMeasure(int r14, int r15) {
        /*
            Method dump skipped, instructions count: 243
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.dZO.lc.onMeasure(int, int):void");
    }

    @Override // android.view.ViewGroup
    public boolean onRequestFocusInDescendants(int i, Rect rect) {
        int i2;
        int i3;
        int i4;
        NP EW2;
        int childCount = getChildCount();
        if ((i & 2) != 0) {
            i3 = childCount;
            i2 = 0;
            i4 = 1;
        } else {
            i2 = childCount - 1;
            i3 = -1;
            i4 = -1;
        }
        while (i2 != i3) {
            View childAt = getChildAt(i2);
            if (childAt.getVisibility() == 0 && (EW2 = EW(childAt)) != null && EW2.NP == this.Zd && childAt.requestFocus(i, rect)) {
                return true;
            }
            i2 += i4;
        }
        return false;
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof oIF)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        oIF oif = (oIF) parcelable;
        super.onRestoreInstanceState(oif.EW());
        if (this.lc != null) {
            EW(oif.NP, false, true);
            return;
        }
        this.AJB = oif.NP;
        this.YB = oif.lc;
        this.ypP = oif.Zd;
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        oIF oif = new oIF(super.onSaveInstanceState());
        oif.NP = this.Zd;
        com.bytedance.adsdk.ugeno.dZO.NP np = this.lc;
        if (np != null) {
            oif.lc = np.NP();
        }
        return oif;
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i != i3) {
            int i5 = this.Mw;
            EW(i, i3, i5, i5);
        }
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        com.bytedance.adsdk.ugeno.dZO.NP np;
        int findPointerIndex;
        float f;
        if (this.Yx) {
            return true;
        }
        boolean z = false;
        if ((motionEvent.getAction() == 0 && motionEvent.getEdgeFlags() != 0) || (np = this.lc) == null || np.EW() == 0) {
            return false;
        }
        if (this.uZU == null) {
            this.uZU = VelocityTracker.obtain();
        }
        this.uZU.addMovement(motionEvent);
        int action = motionEvent.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action != 5) {
                            if (action == 6) {
                                EW(motionEvent);
                                int findPointerIndex2 = motionEvent.findPointerIndex(this.vWG);
                                if (findPointerIndex2 != -1) {
                                    this.xW = motionEvent.getX(findPointerIndex2);
                                }
                            }
                        } else {
                            int actionIndex = motionEvent.getActionIndex();
                            if (actionIndex != -1) {
                                this.xW = motionEvent.getX(actionIndex);
                                this.vWG = motionEvent.getPointerId(actionIndex);
                            }
                        }
                    } else if (this.MsH) {
                        EW(this.Zd, true, 0, false);
                        z = dZO();
                    }
                } else {
                    if (!this.MsH) {
                        int findPointerIndex3 = motionEvent.findPointerIndex(this.vWG);
                        if (findPointerIndex3 == -1) {
                            z = dZO();
                        } else {
                            float x = motionEvent.getX(findPointerIndex3);
                            float abs = Math.abs(x - this.xW);
                            float y = motionEvent.getY(findPointerIndex3);
                            float abs2 = Math.abs(y - this.WDI);
                            if (abs > this.MP && abs > abs2) {
                                this.MsH = true;
                                lc(true);
                                float f2 = this.jio;
                                if (x - f2 > 0.0f) {
                                    f = f2 + this.MP;
                                } else {
                                    f = f2 - this.MP;
                                }
                                this.xW = f;
                                this.WDI = y;
                                setScrollState(1);
                                setScrollingCacheEnabled(true);
                                ViewParent parent = getParent();
                                if (parent != null) {
                                    parent.requestDisallowInterceptTouchEvent(true);
                                }
                            }
                        }
                    }
                    if (this.MsH && (findPointerIndex = motionEvent.findPointerIndex(this.vWG)) != -1) {
                        z = NP(motionEvent.getX(findPointerIndex));
                    }
                }
            } else if (this.MsH) {
                VelocityTracker velocityTracker = this.uZU;
                velocityTracker.computeCurrentVelocity(1000, this.kso);
                int xVelocity = (int) velocityTracker.getXVelocity(this.vWG);
                this.XiW = true;
                int clientWidth = getClientWidth();
                int scrollX = getScrollX();
                NP seu = seu();
                float f3 = clientWidth;
                int i = seu.NP;
                float f4 = ((scrollX / f3) - seu.oA) / (seu.Zd + (this.Mw / f3));
                int findPointerIndex4 = motionEvent.findPointerIndex(this.vWG);
                if (findPointerIndex4 != -1) {
                    EW(EW(i, f4, xVelocity, (int) (motionEvent.getX(findPointerIndex4) - this.jio)), true, true, xVelocity);
                    z = dZO();
                }
            }
        } else {
            this.dms.abortAnimation();
            this.XiW = false;
            lc();
            float x2 = motionEvent.getX();
            this.jio = x2;
            this.xW = x2;
            float y2 = motionEvent.getY();
            this.Uo = y2;
            this.WDI = y2;
            this.vWG = motionEvent.getPointerId(0);
        }
        if (z) {
            postInvalidateOnAnimation();
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.ViewManager
    public void removeView(View view) {
        if (this.fH) {
            removeViewInLayout(view);
        } else {
            super.removeView(view);
        }
    }

    public void setAdapter(com.bytedance.adsdk.ugeno.dZO.NP np) {
        com.bytedance.adsdk.ugeno.dZO.NP np2 = this.lc;
        if (np2 != null) {
            np2.EW((DataSetObserver) null);
            for (int i = 0; i < this.oIF.size(); i++) {
                NP np3 = this.oIF.get(i);
                this.lc.EW((ViewGroup) this, np3.NP, np3.EW);
            }
            this.oIF.clear();
            bTk();
            this.Zd = 0;
            scrollTo(0, 0);
        }
        this.lc = np;
        this.EW = 0;
        if (np != null) {
            if (this.Jjt == null) {
                this.Jjt = new bTk();
            }
            this.lc.EW((DataSetObserver) this.Jjt);
            this.XiW = false;
            boolean z = this.vx;
            this.vx = true;
            this.EW = this.lc.EW();
            int i2 = this.AJB;
            if (i2 >= 0) {
                EW(i2, false, true);
                this.AJB = -1;
                this.YB = null;
                this.ypP = null;
            } else if (!z) {
                lc();
            } else {
                requestLayout();
            }
        }
        List<Object> list = this.eUA;
        if (list != null && !list.isEmpty()) {
            int size = this.eUA.size();
            for (int i3 = 0; i3 < size; i3++) {
                this.eUA.get(i3);
            }
        }
    }

    public void setCurrentItem(int i) {
        this.XiW = false;
        EW(i, !this.vx, false);
    }

    public void setOffscreenPageLimit(int i) {
        if (i <= 0) {
            Log.w("ViewPager", "Requested offscreen page limit " + i + " too small; defaulting to 1");
            i = 1;
        }
        if (i != this.PVN) {
            this.PVN = i;
            lc();
        }
    }

    @Deprecated
    public void setOnPageChangeListener(Zd zd) {
        this.ltG = zd;
    }

    public void setPageMargin(int i) {
        int i2 = this.Mw;
        this.Mw = i;
        int width = getWidth();
        EW(width, width, i, i2);
        requestLayout();
    }

    public void setPageMarginDrawable(Drawable drawable) {
        this.PS = drawable;
        if (drawable != null) {
            refreshDrawableState();
        }
        setWillNotDraw(drawable == null);
        invalidate();
    }

    public void setScrollState(int i) {
        boolean z;
        if (this.XS == i) {
            return;
        }
        this.XS = i;
        if (this.OfG != null) {
            if (i != 0) {
                z = true;
            } else {
                z = false;
            }
            NP(z);
        }
        bTk(i);
    }

    public void setScroller(Scroller scroller) {
        this.dms = scroller;
    }

    @Override // android.view.View
    public boolean verifyDrawable(Drawable drawable) {
        if (!super.verifyDrawable(drawable) && drawable != this.PS) {
            return false;
        }
        return true;
    }

    /* renamed from: com.bytedance.adsdk.ugeno.dZO.lc$lc  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0094lc extends ViewGroup.LayoutParams {
        public boolean EW;
        public int NP;
        boolean Zd;
        int bTk;
        float lc;
        int oA;

        public C0094lc() {
            super(-1, -1);
            this.lc = 0.0f;
        }

        public C0094lc(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.lc = 0.0f;
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, lc.NP);
            this.NP = obtainStyledAttributes.getInteger(0, 48);
            obtainStyledAttributes.recycle();
        }
    }

    private static boolean lc(View view) {
        return view.getClass().getAnnotation(EW.class) != null;
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new C0094lc(getContext(), attributeSet);
    }

    private void lc(boolean z) {
        ViewParent parent = getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public void setPageMarginDrawable(int i) {
        setPageMarginDrawable(getContext().getResources().getDrawable(i));
    }

    private void bTk(int i) {
        List<Zd> list = this.Jd;
        if (list != null) {
            int size = list.size();
            for (int i2 = 0; i2 < size; i2++) {
                this.Jd.get(i2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00b4, code lost:
        if (r5 != 2) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean lc(int r5) {
        /*
            r4 = this;
            android.view.View r0 = r4.findFocus()
            r1 = 0
            if (r0 != r4) goto L9
        L7:
            r0 = r1
            goto L60
        L9:
            if (r0 == 0) goto L60
            android.view.ViewParent r2 = r0.getParent()
        Lf:
            boolean r3 = r2 instanceof android.view.ViewGroup
            if (r3 == 0) goto L1b
            if (r2 != r4) goto L16
            goto L60
        L16:
            android.view.ViewParent r2 = r2.getParent()
            goto Lf
        L1b:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
        L2f:
            boolean r3 = r0 instanceof android.view.ViewGroup
            if (r3 == 0) goto L48
            java.lang.String r3 = " => "
            r2.append(r3)
            java.lang.Class r3 = r0.getClass()
            java.lang.String r3 = r3.getSimpleName()
            r2.append(r3)
            android.view.ViewParent r0 = r0.getParent()
            goto L2f
        L48:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r3 = "arrowScroll tried to find focus based on non-child current focused view "
            r0.<init>(r3)
            java.lang.String r2 = r2.toString()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "ViewPager"
            android.util.Log.e(r2, r0)
            goto L7
        L60:
            android.view.FocusFinder r1 = android.view.FocusFinder.getInstance()
            android.view.View r1 = r1.findNextFocus(r4, r0, r5)
            r2 = 66
            r3 = 17
            if (r1 == 0) goto Lab
            if (r1 == r0) goto Lab
            if (r5 != r3) goto L90
            android.graphics.Rect r2 = r4.seu
            android.graphics.Rect r2 = r4.EW(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.seu
            android.graphics.Rect r3 = r4.EW(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto L8b
            if (r2 < r3) goto L8b
            boolean r0 = r4.Zd()
            goto Lc2
        L8b:
            boolean r0 = r1.requestFocus()
            goto Lc2
        L90:
            if (r5 != r2) goto Lb7
            android.graphics.Rect r2 = r4.seu
            android.graphics.Rect r2 = r4.EW(r2, r1)
            int r2 = r2.left
            android.graphics.Rect r3 = r4.seu
            android.graphics.Rect r3 = r4.EW(r3, r0)
            int r3 = r3.left
            if (r0 == 0) goto La6
            if (r2 <= r3) goto Lb9
        La6:
            boolean r0 = r1.requestFocus()
            goto Lc2
        Lab:
            if (r5 == r3) goto Lbe
            r0 = 1
            if (r5 != r0) goto Lb1
            goto Lbe
        Lb1:
            if (r5 == r2) goto Lb9
            r0 = 2
            if (r5 != r0) goto Lb7
            goto Lb9
        Lb7:
            r0 = 0
            goto Lc2
        Lb9:
            boolean r0 = r4.oA()
            goto Lc2
        Lbe:
            boolean r0 = r4.Zd()
        Lc2:
            if (r0 == 0) goto Lcb
            int r5 = android.view.SoundEffectConstants.getContantForFocusDirection(r5)
            r4.playSoundEffect(r5)
        Lcb:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.dZO.lc.lc(int):boolean");
    }

    public boolean oA() {
        com.bytedance.adsdk.ugeno.dZO.NP np = this.lc;
        if (np == null || this.Zd >= np.EW() - 1) {
            return false;
        }
        EW(this.Zd + 1, true);
        return true;
    }

    public void EW(int i, boolean z) {
        this.XiW = false;
        EW(i, z, false);
    }

    public boolean Zd() {
        int i = this.Zd;
        if (i > 0) {
            EW(i - 1, true);
            return true;
        }
        return false;
    }

    public void EW(int i, boolean z, boolean z2) {
        EW(i, z, z2, 0);
    }

    public void EW(int i, boolean z, boolean z2, int i2) {
        com.bytedance.adsdk.ugeno.dZO.NP np = this.lc;
        if (np != null && np.EW() > 0) {
            if (!z2 && this.Zd == i && this.oIF.size() != 0) {
                setScrollingCacheEnabled(false);
                return;
            }
            if (i < 0) {
                i = 0;
            } else if (i >= this.lc.EW()) {
                i = this.lc.EW() - 1;
            }
            int i3 = this.PVN;
            int i4 = this.Zd;
            if (i > i4 + i3 || i < i4 - i3) {
                for (int i5 = 0; i5 < this.oIF.size(); i5++) {
                    this.oIF.get(i5).lc = true;
                }
            }
            boolean z3 = this.Zd != i;
            if (this.vx) {
                this.Zd = i;
                if (z3) {
                    oA(i);
                }
                requestLayout();
                return;
            }
            EW(i);
            EW(i, z, i2, z3);
            return;
        }
        setScrollingCacheEnabled(false);
    }

    public NP NP(View view) {
        while (true) {
            ViewParent parent = view.getParent();
            if (parent != this) {
                if (parent == null || !(parent instanceof View)) {
                    return null;
                }
                view = (View) parent;
            } else {
                return EW(view);
            }
        }
    }

    public NP NP(int i) {
        for (int i2 = 0; i2 < this.oIF.size(); i2++) {
            NP np = this.oIF.get(i2);
            if (np.NP == i) {
                return np;
            }
        }
        return null;
    }

    private void NP(int i, float f, int i2) {
        Zd zd = this.ltG;
        if (zd != null) {
            zd.EW(i, f, i2);
        }
        List<Zd> list = this.Jd;
        if (list != null) {
            int size = list.size();
            for (int i3 = 0; i3 < size; i3++) {
                Zd zd2 = this.Jd.get(i3);
                if (zd2 != null) {
                    zd2.EW(i, f, i2);
                }
            }
        }
        Zd zd3 = this.ob;
        if (zd3 != null) {
            zd3.EW(i, f, i2);
        }
    }

    private void EW(int i, boolean z, int i2, boolean z2) {
        NP NP2 = NP(i);
        int clientWidth = NP2 != null ? (int) (getClientWidth() * Math.max(this.fg, Math.min(NP2.oA, this.phC))) : 0;
        if (z) {
            EW(clientWidth, 0, i2);
            if (z2) {
                oA(i);
                return;
            }
            return;
        }
        if (z2) {
            oA(i);
        }
        EW(false);
        scrollTo(clientWidth, 0);
        Zd(clientWidth);
    }

    private void NP(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            getChildAt(i).setLayerType(z ? this.AVU : 0, null);
        }
    }

    private boolean NP(float f) {
        boolean z;
        boolean z2;
        float f2 = this.xW - f;
        this.xW = f;
        float scrollX = getScrollX() + f2;
        float clientWidth = getClientWidth();
        float f3 = this.fg * clientWidth;
        float f4 = this.phC * clientWidth;
        boolean z3 = false;
        NP np = this.oIF.get(0);
        ArrayList<NP> arrayList = this.oIF;
        NP np2 = arrayList.get(arrayList.size() - 1);
        if (np.NP != 0) {
            f3 = np.oA * clientWidth;
            z = false;
        } else {
            z = true;
        }
        if (np2.NP != this.lc.EW() - 1) {
            f4 = np2.oA * clientWidth;
            z2 = false;
        } else {
            z2 = true;
        }
        if (scrollX < f3) {
            if (z) {
                this.oKp.onPull(Math.abs(f3 - scrollX) / clientWidth);
                z3 = true;
            }
            scrollX = f3;
        } else if (scrollX > f4) {
            if (z2) {
                this.XDO.onPull(Math.abs(scrollX - f4) / clientWidth);
                z3 = true;
            }
            scrollX = f4;
        }
        int i = (int) scrollX;
        this.xW += scrollX - i;
        scrollTo(i, getScrollY());
        Zd(i);
        return z3;
    }

    public void EW(Zd zd) {
        if (this.Jd == null) {
            this.Jd = new ArrayList();
        }
        this.Jd.add(zd);
    }

    public void EW(boolean z, oA oAVar) {
        EW(z, oAVar, 2);
    }

    public void EW(boolean z, oA oAVar, int i) {
        boolean z2 = oAVar != null;
        boolean z3 = z2 != (this.OfG != null);
        this.OfG = oAVar;
        setChildrenDrawingOrderEnabled(z2);
        if (z2) {
            this.sq = z ? 2 : 1;
            this.AVU = i;
        } else {
            this.sq = 0;
        }
        if (z3) {
            lc();
        }
    }

    public float EW(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    public void EW(int i, int i2, int i3) {
        int scrollX;
        int abs;
        if (getChildCount() == 0) {
            setScrollingCacheEnabled(false);
            return;
        }
        Scroller scroller = this.dms;
        if (scroller != null && !scroller.isFinished()) {
            scrollX = this.Wd ? this.dms.getCurrX() : this.dms.getStartX();
            this.dms.abortAnimation();
            setScrollingCacheEnabled(false);
        } else {
            scrollX = getScrollX();
        }
        int i4 = scrollX;
        int scrollY = getScrollY();
        int i5 = i - i4;
        int i6 = i2 - scrollY;
        if (i5 == 0 && i6 == 0) {
            EW(false);
            lc();
            setScrollState(0);
            return;
        }
        setScrollingCacheEnabled(true);
        setScrollState(2);
        int clientWidth = getClientWidth();
        int i7 = clientWidth / 2;
        float f = clientWidth;
        float f2 = i7;
        float EW2 = f2 + (EW(Math.min(1.0f, (Math.abs(i5) * 1.0f) / f)) * f2);
        int abs2 = Math.abs(i3);
        if (abs2 > 0) {
            abs = Math.round(Math.abs(EW2 / abs2) * 1000.0f) * 4;
        } else {
            abs = (int) (((Math.abs(i5) / ((f * this.lc.EW(this.Zd)) + this.Mw)) + 1.0f) * 100.0f);
        }
        int min = Math.min(abs, (int) Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE);
        this.Wd = false;
        this.dms.startScroll(i4, scrollY, i5, i6, min);
        postInvalidateOnAnimation();
    }

    public NP EW(int i, int i2) {
        NP np = new NP();
        np.NP = i;
        np.EW = this.lc.EW((ViewGroup) this, i);
        np.Zd = this.lc.EW(i);
        if (i2 >= 0 && i2 < this.oIF.size()) {
            this.oIF.add(i2, np);
        } else {
            this.oIF.add(np);
        }
        return np;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x005b, code lost:
        if (r9 == r10) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(int r18) {
        /*
            Method dump skipped, instructions count: 590
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.dZO.lc.EW(int):void");
    }

    private void EW(NP np, int i, NP np2) {
        int i2;
        int i3;
        NP np3;
        NP np4;
        int EW2 = this.lc.EW();
        int clientWidth = getClientWidth();
        float f = clientWidth > 0 ? this.Mw / clientWidth : 0.0f;
        if (np2 != null) {
            int i4 = np2.NP;
            int i5 = np.NP;
            if (i4 < i5) {
                float f2 = np2.oA + np2.Zd + f;
                int i6 = i4 + 1;
                int i7 = 0;
                while (i6 <= np.NP && i7 < this.oIF.size()) {
                    NP np5 = this.oIF.get(i7);
                    while (true) {
                        np4 = np5;
                        if (i6 <= np4.NP || i7 >= this.oIF.size() - 1) {
                            break;
                        }
                        i7++;
                        np5 = this.oIF.get(i7);
                    }
                    while (i6 < np4.NP) {
                        f2 += this.lc.EW(i6) + f;
                        i6++;
                    }
                    np4.oA = f2;
                    f2 += np4.Zd + f;
                    i6++;
                }
            } else if (i4 > i5) {
                int size = this.oIF.size() - 1;
                float f3 = np2.oA;
                while (true) {
                    i4--;
                    if (i4 < np.NP || size < 0) {
                        break;
                    }
                    NP np6 = this.oIF.get(size);
                    while (true) {
                        np3 = np6;
                        if (i4 >= np3.NP || size <= 0) {
                            break;
                        }
                        size--;
                        np6 = this.oIF.get(size);
                    }
                    while (i4 > np3.NP) {
                        f3 -= this.lc.EW(i4) + f;
                        i4--;
                    }
                    f3 -= np3.Zd + f;
                    np3.oA = f3;
                }
            }
        }
        int size2 = this.oIF.size();
        float f4 = np.oA;
        int i8 = np.NP;
        int i9 = i8 - 1;
        this.fg = i8 == 0 ? f4 : -3.4028235E38f;
        int i10 = EW2 - 1;
        this.phC = i8 == i10 ? (np.Zd + f4) - 1.0f : Float.MAX_VALUE;
        int i11 = i - 1;
        while (i11 >= 0) {
            NP np7 = this.oIF.get(i11);
            while (true) {
                i3 = np7.NP;
                if (i9 <= i3) {
                    break;
                }
                f4 -= this.lc.EW(i9) + f;
                i9--;
            }
            f4 -= np7.Zd + f;
            np7.oA = f4;
            if (i3 == 0) {
                this.fg = f4;
            }
            i11--;
            i9--;
        }
        float f5 = np.oA + np.Zd + f;
        int i12 = np.NP + 1;
        int i13 = i + 1;
        while (i13 < size2) {
            NP np8 = this.oIF.get(i13);
            while (true) {
                i2 = np8.NP;
                if (i12 >= i2) {
                    break;
                }
                f5 += this.lc.EW(i12) + f;
                i12++;
            }
            if (i2 == i10) {
                this.phC = (np8.Zd + f5) - 1.0f;
            }
            np8.oA = f5;
            f5 += np8.Zd + f;
            i13++;
            i12++;
        }
        this.Zw = false;
    }

    public NP EW(View view) {
        for (int i = 0; i < this.oIF.size(); i++) {
            NP np = this.oIF.get(i);
            if (this.lc.EW(view, np.EW)) {
                return np;
            }
        }
        return null;
    }

    private void EW(int i, int i2, int i3, int i4) {
        if (i2 > 0 && !this.oIF.isEmpty()) {
            if (!this.dms.isFinished()) {
                this.dms.setFinalX(getCurrentItem() * getClientWidth());
                return;
            } else {
                scrollTo((int) ((getScrollX() / (((i2 - getPaddingLeft()) - getPaddingRight()) + i4)) * (((i - getPaddingLeft()) - getPaddingRight()) + i3)), getScrollY());
                return;
            }
        }
        NP NP2 = NP(this.Zd);
        int min = (int) ((NP2 != null ? Math.min(NP2.oA, this.phC) : 0.0f) * ((i - getPaddingLeft()) - getPaddingRight()));
        if (min != getScrollX()) {
            EW(false);
            scrollTo(min, getScrollY());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(int r13, float r14, int r15) {
        /*
            r12 = this;
            int r0 = r12.FEW
            r1 = 0
            r2 = 1
            if (r0 <= 0) goto L6b
            int r0 = r12.getScrollX()
            int r3 = r12.getPaddingLeft()
            int r4 = r12.getPaddingRight()
            int r5 = r12.getWidth()
            int r6 = r12.getChildCount()
            r7 = 0
        L1b:
            if (r7 >= r6) goto L6b
            android.view.View r8 = r12.getChildAt(r7)
            android.view.ViewGroup$LayoutParams r9 = r8.getLayoutParams()
            com.bytedance.adsdk.ugeno.dZO.lc$lc r9 = (com.bytedance.adsdk.ugeno.dZO.lc.C0094lc) r9
            boolean r10 = r9.EW
            if (r10 == 0) goto L68
            int r9 = r9.NP
            r9 = r9 & 7
            if (r9 == r2) goto L4f
            r10 = 3
            if (r9 == r10) goto L49
            r10 = 5
            if (r9 == r10) goto L39
            r9 = r3
            goto L5c
        L39:
            int r9 = r5 - r4
            int r10 = r8.getMeasuredWidth()
            int r9 = r9 - r10
            int r10 = r8.getMeasuredWidth()
            int r4 = r4 + r10
        L45:
            r11 = r9
            r9 = r3
            r3 = r11
            goto L5c
        L49:
            int r9 = r8.getWidth()
            int r9 = r9 + r3
            goto L5c
        L4f:
            int r9 = r8.getMeasuredWidth()
            int r9 = r5 - r9
            int r9 = r9 / 2
            int r9 = java.lang.Math.max(r9, r3)
            goto L45
        L5c:
            int r3 = r3 + r0
            int r10 = r8.getLeft()
            int r3 = r3 - r10
            if (r3 == 0) goto L67
            r8.offsetLeftAndRight(r3)
        L67:
            r3 = r9
        L68:
            int r7 = r7 + 1
            goto L1b
        L6b:
            r12.NP(r13, r14, r15)
            com.bytedance.adsdk.ugeno.dZO.lc$oA r13 = r12.OfG
            if (r13 == 0) goto L9e
            int r13 = r12.getScrollX()
            int r14 = r12.getChildCount()
        L7a:
            if (r1 >= r14) goto L9e
            android.view.View r15 = r12.getChildAt(r1)
            android.view.ViewGroup$LayoutParams r0 = r15.getLayoutParams()
            com.bytedance.adsdk.ugeno.dZO.lc$lc r0 = (com.bytedance.adsdk.ugeno.dZO.lc.C0094lc) r0
            boolean r0 = r0.EW
            if (r0 != 0) goto L9b
            int r0 = r15.getLeft()
            int r0 = r0 - r13
            float r0 = (float) r0
            int r3 = r12.getClientWidth()
            float r3 = (float) r3
            float r0 = r0 / r3
            com.bytedance.adsdk.ugeno.dZO.lc$oA r3 = r12.OfG
            r3.EW(r15, r0)
        L9b:
            int r1 = r1 + 1
            goto L7a
        L9e:
            r12.eZ = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.dZO.lc.EW(int, float, int):void");
    }

    private void EW(boolean z) {
        boolean z2 = this.XS == 2;
        if (z2) {
            setScrollingCacheEnabled(false);
            if (!this.dms.isFinished()) {
                this.dms.abortAnimation();
                int scrollX = getScrollX();
                int scrollY = getScrollY();
                int currX = this.dms.getCurrX();
                int currY = this.dms.getCurrY();
                if (scrollX != currX || scrollY != currY) {
                    scrollTo(currX, currY);
                    if (currX != scrollX) {
                        Zd(currX);
                    }
                }
            }
        }
        this.XiW = false;
        for (int i = 0; i < this.oIF.size(); i++) {
            NP np = this.oIF.get(i);
            if (np.lc) {
                np.lc = false;
                z2 = true;
            }
        }
        if (z2) {
            if (z) {
                postOnAnimation(this.XN);
            } else {
                this.XN.run();
            }
        }
    }

    private boolean EW(float f, float f2) {
        if (f >= this.DF || f2 <= 0.0f) {
            return f > ((float) (getWidth() - this.DF)) && f2 < 0.0f;
        }
        return true;
    }

    private int EW(int i, float f, int i2, int i3) {
        if (Math.abs(i3) <= this.pi || Math.abs(i2) <= this.qcH) {
            i += (int) (f + (i >= this.Zd ? 0.4f : 0.6f));
        } else if (i2 <= 0) {
            i++;
        }
        if (this.oIF.size() > 0) {
            ArrayList<NP> arrayList = this.oIF;
            return Math.max(this.oIF.get(0).NP, Math.min(i, arrayList.get(arrayList.size() - 1).NP));
        }
        return i;
    }

    private void EW(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.vWG) {
            int i = actionIndex == 0 ? 1 : 0;
            this.xW = motionEvent.getX(i);
            this.vWG = motionEvent.getPointerId(i);
            VelocityTracker velocityTracker = this.uZU;
            if (velocityTracker != null) {
                velocityTracker.clear();
            }
        }
    }

    public boolean EW(View view, boolean z, int i, int i2, int i3) {
        int i4;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int scrollY = view.getScrollY();
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                int i5 = i2 + scrollX;
                if (i5 >= childAt.getLeft() && i5 < childAt.getRight() && (i4 = i3 + scrollY) >= childAt.getTop() && i4 < childAt.getBottom() && EW(childAt, true, i, i5 - childAt.getLeft(), i4 - childAt.getTop())) {
                    return true;
                }
            }
        }
        return z && view.canScrollHorizontally(-i);
    }

    public boolean EW(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0) {
            int keyCode = keyEvent.getKeyCode();
            if (keyCode == 21) {
                if (keyEvent.hasModifiers(2)) {
                    return Zd();
                }
                return lc(17);
            } else if (keyCode == 22) {
                if (keyEvent.hasModifiers(2)) {
                    return oA();
                }
                return lc(66);
            } else if (keyCode == 61) {
                if (keyEvent.hasNoModifiers()) {
                    return lc(2);
                }
                if (keyEvent.hasModifiers(1)) {
                    return lc(1);
                }
            }
        }
        return false;
    }

    private Rect EW(Rect rect, View view) {
        if (rect == null) {
            rect = new Rect();
        }
        if (view == null) {
            rect.set(0, 0, 0, 0);
            return rect;
        }
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.top = view.getTop();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        while ((parent instanceof ViewGroup) && parent != this) {
            ViewGroup viewGroup = (ViewGroup) parent;
            rect.left += viewGroup.getLeft();
            rect.right += viewGroup.getRight();
            rect.top += viewGroup.getTop();
            rect.bottom += viewGroup.getBottom();
            parent = viewGroup.getParent();
        }
        return rect;
    }
}
