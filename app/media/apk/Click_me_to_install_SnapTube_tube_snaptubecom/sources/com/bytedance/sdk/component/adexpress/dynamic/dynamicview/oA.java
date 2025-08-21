package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.LayerDrawable;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.mediation.config.model.RequestTimeModel;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class oA extends FrameLayout implements IAnimation, WDI, jio {
    private static final View.OnTouchListener Ps = new View.OnTouchListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA.2
        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            return true;
        }
    };
    private static final View.OnClickListener rHn = new View.OnClickListener() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA.3
        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
        }
    };
    protected int AJB;
    private float EW;
    protected View Jjt;
    protected boolean Mw;
    private float NP;
    protected com.bytedance.sdk.component.adexpress.dynamic.animation.EW.NP PS;
    com.bytedance.sdk.component.adexpress.dynamic.animation.view.lc UtC;
    protected DynamicRootView Wd;
    protected Context YB;
    protected float Zd;
    protected float bTk;
    protected int dZO;
    protected com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dms;
    private float du;
    private float fg;
    protected float lc;
    protected float oA;
    protected int oIF;
    private com.bytedance.sdk.component.utils.fg phC;
    protected int seu;
    protected com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF ypP;

    public oA(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context);
        boolean z;
        this.YB = context;
        this.Wd = dynamicRootView;
        this.dms = dzo;
        this.lc = dzo.bTk();
        this.Zd = dzo.oIF();
        this.oA = dzo.dZO();
        this.bTk = dzo.seu();
        this.seu = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.lc);
        this.AJB = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.Zd);
        this.oIF = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.oA);
        this.dZO = (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.bTk);
        com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif = new com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF(dzo.AJB());
        this.ypP = oif;
        if (oif.UtC() > 0) {
            this.oIF += this.ypP.UtC() * 2;
            this.dZO += this.ypP.UtC() * 2;
            this.seu -= this.ypP.UtC();
            this.AJB -= this.ypP.UtC();
            List<com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO> YB = dzo.YB();
            if (YB != null) {
                for (com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo2 : YB) {
                    dzo2.lc(dzo2.bTk() + com.bytedance.sdk.component.adexpress.Zd.dZO.NP(this.YB, this.ypP.UtC()));
                    dzo2.Zd(dzo2.oIF() + com.bytedance.sdk.component.adexpress.Zd.dZO.NP(this.YB, this.ypP.UtC()));
                    dzo2.EW(com.bytedance.sdk.component.adexpress.Zd.dZO.NP(this.YB, this.ypP.UtC()));
                    dzo2.NP(com.bytedance.sdk.component.adexpress.Zd.dZO.NP(this.YB, this.ypP.UtC()));
                }
            }
        }
        if (this.ypP.Wd() > 0.0d) {
            z = true;
        } else {
            z = false;
        }
        this.Mw = z;
        this.UtC = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.lc();
    }

    public void EW(int i) {
        com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif = this.ypP;
        if (oif != null && oif.EW(i)) {
            seu();
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = getChildAt(i2);
                if (childAt != null && (getChildAt(i2) instanceof oA)) {
                    ((oA) childAt).EW(i);
                }
            }
        }
    }

    public void NP(@NonNull View view) {
        com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk oA;
        com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo = this.dms;
        if (dzo == null || (oA = dzo.AJB().oA()) == null) {
            return;
        }
        view.setTag(2097610716, Boolean.valueOf(oA.yf()));
    }

    public boolean Zd() {
        View.OnTouchListener onTouchListener;
        View.OnClickListener onClickListener;
        View view = this.Jjt;
        if (view == null) {
            view = this;
        }
        if (oA()) {
            onTouchListener = (View.OnTouchListener) getDynamicClickListener();
            onClickListener = (View.OnClickListener) getDynamicClickListener();
        } else {
            onTouchListener = Ps;
            onClickListener = rHn;
        }
        if (onTouchListener != null && onClickListener != null) {
            view.setOnTouchListener(onTouchListener);
            view.setOnClickListener(onClickListener);
            int EW = com.bytedance.sdk.component.adexpress.dynamic.NP.EW.EW(this.ypP);
            if (EW != 2 && EW != 3) {
                view.setOnClickListener(onClickListener);
            } else {
                view.setOnClickListener(rHn);
            }
        }
        EW(view);
        NP(view);
        return true;
    }

    public void bTk() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.oIF, this.dZO);
        layoutParams.topMargin = this.AJB;
        int i = this.seu;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }

    public boolean dZO() {
        com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo = this.dms;
        if (dzo != null && dzo.AJB() != null && this.dms.AJB().oA() != null && this.dms.AJB().oA().TgP() != null) {
            return false;
        }
        return true;
    }

    public Drawable getBackgroundDrawable() {
        return EW(false, "");
    }

    public boolean getBeginInvisibleAndShow() {
        return this.Mw;
    }

    public int getClickArea() {
        return this.ypP.PVN();
    }

    public GradientDrawable getDrawable() {
        return new GradientDrawable();
    }

    public com.bytedance.sdk.component.adexpress.dynamic.bTk.EW getDynamicClickListener() {
        return this.Wd.getDynamicClickListener();
    }

    public int getDynamicHeight() {
        return this.dZO;
    }

    public com.bytedance.sdk.component.adexpress.dynamic.Zd.bTk getDynamicLayoutBrickValue() {
        com.bytedance.sdk.component.adexpress.dynamic.Zd.oA AJB;
        com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo = this.dms;
        if (dzo == null || (AJB = dzo.AJB()) == null) {
            return null;
        }
        return AJB.oA();
    }

    public int getDynamicWidth() {
        return this.oIF;
    }

    public String getImageObjectFit() {
        return this.ypP.FEW();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getMarqueeValue() {
        return this.du;
    }

    public Drawable getMutilBackgroundDrawable() {
        try {
            return new LayerDrawable(EW(NP(this.ypP.jio().replaceAll("/\\*.*\\*/", ""))));
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getRippleValue() {
        return this.EW;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getShineValue() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public float getStretchValue() {
        return this.fg;
    }

    public boolean lc() {
        seu();
        bTk();
        Zd();
        return true;
    }

    public boolean oA() {
        com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif = this.ypP;
        if (oif != null && oif.PVN() != 0) {
            return true;
        }
        return false;
    }

    public void oIF() {
        if (dZO()) {
            return;
        }
        View view = this.Jjt;
        if (view == null) {
            view = this;
        }
        this.PS = new com.bytedance.sdk.component.adexpress.dynamic.animation.EW.NP(view, this.dms.AJB().oA().TgP());
        post(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA.1
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.component.adexpress.dynamic.animation.EW.NP np = oA.this.PS;
                if (np != null) {
                    np.EW();
                }
            }
        });
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        oIF();
        EW();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        NP();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        this.UtC.EW(canvas, this, this);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        com.bytedance.sdk.component.adexpress.dynamic.animation.view.lc lcVar = this.UtC;
        View view = this.Jjt;
        if (view == null) {
            view = this;
        }
        lcVar.EW(view, i, i2);
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z) {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setMarqueeValue(float f) {
        this.du = f;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setRippleValue(float f) {
        this.EW = f;
        postInvalidate();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setShineValue(float f) {
        this.NP = f;
        postInvalidate();
    }

    public void setShouldInvisible(boolean z) {
        this.Mw = z;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.animation.view.IAnimation
    public void setStretchValue(float f) {
        this.fg = f;
        this.UtC.EW(this, f);
    }

    private List<String> NP(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z = false;
        int i2 = 0;
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (str.charAt(i3) == '(') {
                i++;
                z = true;
            } else if (str.charAt(i3) == ')' && i - 1 == 0 && z) {
                int i4 = i3 + 1;
                arrayList.add(str.substring(i2, i4));
                i2 = i4;
                z = false;
            }
        }
        return arrayList;
    }

    public void EW(View view) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("width", this.dms.dZO());
            jSONObject.put("height", this.dms.seu());
            if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.EW.fg, this.ypP.Uo());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.EW.phC, this.dms.AJB().NP());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.EW.Ps, this.dms.lc());
                view.setTag(com.bytedance.sdk.component.adexpress.dynamic.EW.rHn, jSONObject.toString());
                return;
            }
            view.setTag(2097610717, this.ypP.Uo());
            view.setTag(2097610715, this.dms.AJB().NP());
            view.setTag(2097610714, this.dms.lc());
            view.setTag(2097610713, jSONObject.toString());
            int EW = com.bytedance.sdk.component.adexpress.dynamic.NP.EW.EW(this.ypP);
            if (EW == 1) {
                view.setTag(2097610707, new Pair(this.ypP.rkJ(), Long.valueOf(this.ypP.XiW())));
                view.setTag(2097610708, Integer.valueOf(EW));
            }
        } catch (JSONException unused) {
        }
    }

    public void NP() {
        com.bytedance.sdk.component.adexpress.dynamic.animation.EW.NP np = this.PS;
        if (np != null) {
            np.NP();
        }
    }

    public Drawable EW(boolean z, String str) {
        String[] split;
        int[] iArr;
        int MsH;
        if (!TextUtils.isEmpty(this.ypP.jio())) {
            try {
                String jio = this.ypP.jio();
                String substring = jio.substring(jio.indexOf("(") + 1, jio.length() - 1);
                if (substring.contains("rgba") && substring.contains("%")) {
                    split = new String[]{substring.substring(0, substring.indexOf(RequestTimeModel.DELIMITER)).trim(), substring.substring(substring.indexOf(RequestTimeModel.DELIMITER) + 1, substring.indexOf("%") + 1).trim(), substring.substring(substring.indexOf("%") + 2).trim()};
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF.EW(split[1]), com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF.EW(split[2])};
                } else {
                    split = substring.split(", ");
                    iArr = new int[]{com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF.EW(split[1].substring(0, 7)), com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF.EW(split[2].substring(0, 7))};
                }
                try {
                    double parseDouble = Double.parseDouble(substring.substring(substring.indexOf("linear-gradient(") + 1, substring.indexOf("deg")));
                    if (parseDouble > 225.0d && parseDouble < 315.0d) {
                        int i = iArr[1];
                        iArr[1] = iArr[0];
                        iArr[0] = i;
                    }
                } catch (Exception unused) {
                }
                GradientDrawable EW = EW(EW(split[0]), iArr);
                EW.setShape(0);
                EW.setCornerRadius(com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.Jjt()));
                return EW;
            } catch (Exception unused2) {
                Drawable mutilBackgroundDrawable = getMutilBackgroundDrawable();
                if (mutilBackgroundDrawable != null) {
                    return mutilBackgroundDrawable;
                }
            }
        }
        GradientDrawable drawable = getDrawable();
        drawable.setShape(0);
        float EW2 = com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.Jjt());
        drawable.setCornerRadius(EW2);
        if (EW2 < 1.0f) {
            float EW3 = com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.nY());
            float EW4 = com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.DF());
            float EW5 = com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.MP());
            float EW6 = com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.xW());
            float[] fArr = new float[8];
            if (EW3 > 0.0f) {
                fArr[0] = EW3;
                fArr[1] = EW3;
            }
            if (EW4 > 0.0f) {
                fArr[2] = EW4;
                fArr[3] = EW4;
            }
            if (EW5 > 0.0f) {
                fArr[4] = EW5;
                fArr[5] = EW5;
            }
            if (EW6 > 0.0f) {
                fArr[6] = EW6;
                fArr[7] = EW6;
            }
            drawable.setCornerRadii(fArr);
        }
        if (z) {
            MsH = Color.parseColor(str);
        } else {
            MsH = this.ypP.MsH();
        }
        drawable.setColor(MsH);
        if (this.ypP.PS() > 0.0f) {
            drawable.setStroke((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.PS()), this.ypP.Mw());
        } else if (this.ypP.UtC() > 0) {
            drawable.setStroke(this.ypP.UtC(), this.ypP.Mw());
            drawable.setAlpha(50);
            if (TextUtils.equals(this.dms.AJB().NP(), "video-vd")) {
                setLayerType(1, null);
                return new du((int) EW2, this.ypP.UtC());
            }
        }
        return drawable;
    }

    public NP EW(Bitmap bitmap) {
        return new EW(bitmap, null);
    }

    private Drawable[] EW(List<String> list) {
        Drawable[] drawableArr = new Drawable[list.size()];
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (str.contains("linear-gradient")) {
                String[] split = str.substring(str.indexOf("(") + 1, str.length() - 1).split(", ");
                int length = split.length - 1;
                int[] iArr = new int[length];
                int i2 = 0;
                while (i2 < length) {
                    int i3 = i2 + 1;
                    iArr[i2] = com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF.EW(split[i3].substring(0, 7));
                    i2 = i3;
                }
                GradientDrawable EW = EW(EW(split[0]), iArr);
                EW.setShape(0);
                EW.setCornerRadius(com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.Jjt()));
                drawableArr[(list.size() - 1) - i] = EW;
            }
        }
        return drawableArr;
    }

    public GradientDrawable EW(GradientDrawable.Orientation orientation, @ColorInt int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            if (iArr.length == 1) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(iArr[0]);
                return gradientDrawable;
            }
            return new GradientDrawable(orientation, iArr);
        }
        return new GradientDrawable();
    }

    public GradientDrawable.Orientation EW(String str) {
        try {
            int parseFloat = (int) Float.parseFloat(str.substring(0, str.length() - 3));
            if (parseFloat <= 90) {
                return GradientDrawable.Orientation.LEFT_RIGHT;
            }
            if (parseFloat <= 180) {
                return GradientDrawable.Orientation.TOP_BOTTOM;
            }
            if (parseFloat <= 270) {
                return GradientDrawable.Orientation.RIGHT_LEFT;
            }
            return GradientDrawable.Orientation.BOTTOM_TOP;
        } catch (Exception unused) {
            return GradientDrawable.Orientation.LEFT_RIGHT;
        }
    }

    private void EW() {
        if (isShown()) {
            int EW = com.bytedance.sdk.component.adexpress.dynamic.NP.EW.EW(this.ypP);
            if (EW == 2) {
                if (this.phC == null) {
                    this.phC = new com.bytedance.sdk.component.utils.fg(getContext().getApplicationContext(), 1);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA.4
                };
                com.bytedance.sdk.component.adexpress.NP.dms renderRequest = this.Wd.getRenderRequest();
                if (renderRequest != null) {
                    renderRequest.Jjt();
                    renderRequest.phC();
                    renderRequest.du();
                }
            } else if (EW == 3) {
                if (this.phC == null) {
                    this.phC = new com.bytedance.sdk.component.utils.fg(getContext().getApplicationContext(), 2);
                }
                new Object() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA.5
                };
                com.bytedance.sdk.component.adexpress.NP.dms renderRequest2 = this.Wd.getRenderRequest();
                if (renderRequest2 != null) {
                    renderRequest2.PS();
                    renderRequest2.Ps();
                    renderRequest2.UtC();
                    renderRequest2.fg();
                }
            }
        }
    }
}
