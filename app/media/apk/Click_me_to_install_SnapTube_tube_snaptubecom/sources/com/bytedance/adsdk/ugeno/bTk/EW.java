package com.bytedance.adsdk.ugeno.bTk;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.dZO.lc;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes.dex */
public abstract class EW<T> extends FrameLayout implements lc.Zd {
    private boolean AJB;
    protected List<T> EW;
    private int Jjt;
    private int Mw;
    protected com.bytedance.adsdk.ugeno.dZO.lc NP;
    private com.bytedance.adsdk.ugeno.bTk.EW.EW PS;
    private C0091EW UtC;
    private int Wd;
    private boolean YB;
    private int Zd;
    private int bTk;
    private String dZO;
    private boolean dms;
    private lc du;
    private final Runnable fg;
    private int lc;
    private int oA;
    private int oIF;
    private final Runnable phC;
    private float seu;
    private boolean ypP;

    /* renamed from: com.bytedance.adsdk.ugeno.bTk.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0091EW extends com.bytedance.adsdk.ugeno.dZO.NP {
        public C0091EW() {
        }

        @Override // com.bytedance.adsdk.ugeno.dZO.NP
        public int EW(Object obj) {
            return -2;
        }

        @Override // com.bytedance.adsdk.ugeno.dZO.NP
        public boolean EW(View view, Object obj) {
            return view == obj;
        }

        @Override // com.bytedance.adsdk.ugeno.dZO.NP
        public int EW() {
            if (EW.this.ypP) {
                return Integer.MAX_VALUE;
            }
            return EW.this.EW.size();
        }

        @Override // com.bytedance.adsdk.ugeno.dZO.NP
        public Object EW(ViewGroup viewGroup, int i) {
            View EW = EW.this.EW(i, Zd.EW(EW.this.ypP, i, EW.this.EW.size()));
            viewGroup.addView(EW);
            return EW;
        }

        @Override // com.bytedance.adsdk.ugeno.dZO.NP
        public void EW(ViewGroup viewGroup, int i, Object obj) {
            viewGroup.removeView((View) obj);
        }

        @Override // com.bytedance.adsdk.ugeno.dZO.NP
        public float EW(int i) {
            if (EW.this.seu <= 0.0f) {
                return 1.0f;
            }
            return 1.0f / EW.this.seu;
        }
    }

    /* loaded from: classes.dex */
    public class NP extends com.bytedance.adsdk.ugeno.dZO.lc {
        public NP(Context context) {
            super(context);
        }

        @Override // com.bytedance.adsdk.ugeno.dZO.lc, android.view.ViewGroup
        public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
            if (EW.this.dms) {
                try {
                    return super.onInterceptTouchEvent(motionEvent);
                } catch (IllegalArgumentException unused) {
                    return false;
                }
            }
            return false;
        }

        @Override // com.bytedance.adsdk.ugeno.dZO.lc, android.view.View
        public boolean onTouchEvent(MotionEvent motionEvent) {
            if (EW.this.dms) {
                try {
                    return super.onTouchEvent(motionEvent);
                } catch (IllegalArgumentException unused) {
                    return false;
                }
            }
            return false;
        }
    }

    public EW(Context context) {
        super(context);
        this.EW = new CopyOnWriteArrayList();
        this.lc = 2000;
        this.Zd = 500;
        this.oA = 10;
        this.bTk = -1;
        this.oIF = -1;
        this.dZO = "normal";
        this.seu = 1.0f;
        this.AJB = true;
        this.YB = true;
        this.ypP = true;
        this.dms = true;
        this.Wd = 0;
        this.Jjt = 0;
        this.Mw = 0;
        this.fg = new Runnable() { // from class: com.bytedance.adsdk.ugeno.bTk.EW.1
            @Override // java.lang.Runnable
            public void run() {
                int currentItem = EW.this.NP.getCurrentItem() + 1;
                if (EW.this.ypP) {
                    if (currentItem >= Integer.MAX_VALUE) {
                        EW.this.NP.EW(1073741823, false);
                    } else {
                        EW.this.NP.EW(currentItem, true);
                    }
                } else if (currentItem >= EW.this.NP.getAdapter().EW()) {
                    EW.this.NP.EW(0, false);
                } else {
                    EW.this.NP.EW(currentItem, true);
                }
            }
        };
        this.phC = new Runnable() { // from class: com.bytedance.adsdk.ugeno.bTk.EW.2
            @Override // java.lang.Runnable
            public void run() {
                if (EW.this.YB) {
                    int currentItem = EW.this.NP.getCurrentItem() + 1;
                    if (EW.this.ypP) {
                        if (currentItem >= Integer.MAX_VALUE) {
                            EW.this.NP.EW(1073741823, false);
                        } else {
                            EW.this.NP.EW(currentItem, true);
                        }
                        EW ew = EW.this;
                        ew.postDelayed(ew.phC, EW.this.lc);
                    } else if (currentItem >= EW.this.NP.getAdapter().EW()) {
                        EW.this.NP.EW(0, false);
                        EW ew2 = EW.this;
                        ew2.postDelayed(ew2.phC, EW.this.lc);
                    } else {
                        EW.this.NP.EW(currentItem, true);
                        EW ew3 = EW.this;
                        ew3.postDelayed(ew3.phC, EW.this.lc);
                    }
                }
            }
        };
        this.NP = new NP(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.NP, layoutParams);
        com.bytedance.adsdk.ugeno.bTk.EW.EW ew = new com.bytedance.adsdk.ugeno.bTk.EW.EW(context);
        this.PS = ew;
        addView(ew);
    }

    @Override // com.bytedance.adsdk.ugeno.dZO.lc.Zd
    public void dZO(int i) {
        boolean z;
        boolean z2;
        if (this.du != null) {
            int EW = Zd.EW(this.ypP, i, this.EW.size());
            lc lcVar = this.du;
            boolean z3 = this.ypP;
            if (EW == 0) {
                z = true;
            } else {
                z = false;
            }
            if (EW == this.EW.size() - 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            lcVar.EW(z3, EW, i, z, z2);
        }
        if (this.AJB) {
            this.PS.EW(i);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        if (this.YB) {
            int action = motionEvent.getAction();
            if (action != 1 && action != 3 && action != 4) {
                if (action == 0) {
                    lc();
                }
            } else {
                NP();
            }
        }
        return super.dispatchTouchEvent(motionEvent);
    }

    public com.bytedance.adsdk.ugeno.dZO.NP getAdapter() {
        return this.NP.getAdapter();
    }

    public int getCurrentItem() {
        return this.NP.getCurrentItem();
    }

    public com.bytedance.adsdk.ugeno.dZO.lc getViewPager() {
        return this.NP;
    }

    public abstract View oIF(int i);

    public void setOnPageChangeListener(lc lcVar) {
        this.du = lcVar;
    }

    public void seu(int i) {
        EW(this.dZO, this.oA, this.bTk, this.oIF, true);
        if (this.UtC == null) {
            this.UtC = new C0091EW();
            this.NP.EW((lc.Zd) this);
            this.NP.setAdapter(this.UtC);
        }
        if (this.ypP) {
            if (i >= Integer.MAX_VALUE) {
                this.NP.EW(1073741823, false);
            } else {
                this.NP.EW(i, true);
            }
        } else if (i >= 0 && i < this.EW.size()) {
            this.NP.EW(i, true);
        }
    }

    public EW EW(boolean z) {
        this.YB = z;
        NP();
        return this;
    }

    public EW NP(boolean z) {
        this.AJB = z;
        return this;
    }

    public EW Zd(int i) {
        this.oA = i;
        EW(this.dZO, i, this.bTk, this.oIF, true);
        return this;
    }

    public EW bTk(int i) {
        this.oIF = i;
        EW(this.dZO, this.oA, this.bTk, i, true);
        return this;
    }

    public EW lc(int i) {
        this.PS.setUnSelectedColor(i);
        return this;
    }

    public EW oA(int i) {
        this.bTk = i;
        EW(this.dZO, this.oA, i, this.oIF, true);
        return this;
    }

    public EW NP(int i) {
        this.PS.setSelectedColor(i);
        return this;
    }

    public EW lc(boolean z) {
        this.PS.setLoop(z);
        if (this.ypP != z) {
            int EW = Zd.EW(z, this.NP.getCurrentItem(), this.EW.size());
            this.ypP = z;
            C0091EW c0091ew = this.UtC;
            if (c0091ew != null) {
                c0091ew.lc();
                this.NP.setCurrentItem(EW);
            }
        }
        return this;
    }

    public EW EW(int i) {
        this.lc = i;
        NP();
        return this;
    }

    public void NP() {
        removeCallbacks(this.phC);
        postDelayed(this.phC, this.lc);
    }

    public EW EW(float f) {
        this.seu = f;
        return this;
    }

    public EW EW(String str) {
        this.dZO = str;
        EW(str, this.oA, this.bTk, this.oIF, true);
        return this;
    }

    public void EW(String str, int i, int i2, int i3, boolean z) {
        C0091EW c0091ew = this.UtC;
        if (c0091ew != null) {
            c0091ew.lc();
        }
        setClipChildren(false);
        this.NP.setClipChildren(false);
        this.NP.setPageMargin(i);
        ViewGroup.LayoutParams layoutParams = this.NP.getLayoutParams();
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = i2 + i;
            marginLayoutParams.rightMargin = i3 + i;
            this.NP.setLayoutParams(layoutParams);
        }
        if (TextUtils.equals(str, "linear")) {
            this.NP.EW(false, (lc.oA) new com.bytedance.adsdk.ugeno.bTk.NP.EW());
        } else {
            this.NP.EW(false, (lc.oA) null);
        }
        this.NP.setOffscreenPageLimit((int) this.seu);
    }

    public void lc() {
        removeCallbacks(this.phC);
    }

    public void EW() {
        int i;
        EW(this.dZO, this.oA, this.bTk, this.oIF, true);
        if (this.UtC == null) {
            this.UtC = new C0091EW();
            this.NP.EW((lc.Zd) this);
            this.NP.setAdapter(this.UtC);
        }
        int i2 = this.Wd;
        if (i2 < 0 || i2 >= this.EW.size()) {
            this.Wd = 0;
        }
        if (this.ypP) {
            i = this.Wd + 1073741823;
        } else {
            i = this.Wd;
        }
        this.NP.EW(i, true);
        if (!this.ypP) {
            dZO(i);
        }
        if (this.YB) {
            NP();
        }
    }

    public View EW(int i, int i2) {
        if (this.EW.size() == 0) {
            return new View(getContext());
        }
        View oIF = oIF(i2);
        FrameLayout frameLayout = new FrameLayout(getContext());
        if (oIF instanceof ViewGroup) {
            frameLayout.setClipChildren(true);
        }
        if (oIF.getParent() instanceof ViewGroup) {
            ((ViewGroup) oIF.getParent()).removeView(oIF);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        frameLayout.addView(oIF, layoutParams);
        frameLayout.addView(new View(getContext()), new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }

    public EW<T> EW(T t) {
        if (t != null) {
            this.EW.add(t);
            if (this.AJB) {
                this.PS.NP();
            }
        }
        C0091EW c0091ew = this.UtC;
        if (c0091ew != null) {
            c0091ew.lc();
            this.PS.EW(this.Wd, this.NP.getCurrentItem());
        }
        return this;
    }

    @Override // com.bytedance.adsdk.ugeno.dZO.lc.Zd
    public void EW(int i, float f, int i2) {
        if (this.du != null) {
            Zd.EW(this.ypP, i, this.EW.size());
        }
    }
}
