package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class bTk extends oA {
    private static String fg = "";
    private Runnable EW;
    private Runnable NP;
    private ImageView Ps;
    protected com.bytedance.sdk.component.adexpress.dynamic.lc.seu du;
    private volatile boolean phC;

    /* loaded from: classes.dex */
    public static class EW implements com.bytedance.sdk.component.oA.Mw<Bitmap> {
        private final WeakReference<View> EW;
        private final WeakReference<DynamicRootView> NP;
        private final com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO lc;

        public EW(View view, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
            this.EW = new WeakReference<>(view);
            this.NP = new WeakReference<>(dynamicRootView);
            this.lc = dzo;
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(com.bytedance.sdk.component.oA.YB<Bitmap> yb) {
            View view = this.EW.get();
            if (!com.bytedance.sdk.component.adexpress.Zd.NP()) {
                DynamicRootView dynamicRootView = this.NP.get();
                if (dynamicRootView == null) {
                    return;
                }
                if (!"open_ad".equals(dynamicRootView.getRenderRequest().Zd()) && !"splash_ad".equals(dynamicRootView.getRenderRequest().Zd())) {
                    view.setBackground(new BitmapDrawable(yb.NP()));
                } else {
                    view.setBackground(new BitmapDrawable(yb.NP()));
                }
            } else if (view == null) {
            } else {
                view.setBackground(new BitmapDrawable(yb.NP()));
                com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo = this.lc;
                if (dzo == null || dzo.AJB() == null || 6 != this.lc.AJB().EW() || view.getBackground() == null) {
                    return;
                }
                view.getBackground().setAutoMirrored(true);
            }
        }
    }

    /* loaded from: classes.dex */
    public static class NP implements com.bytedance.sdk.component.oA.Mw<Bitmap> {
        private final WeakReference<View> EW;
        private final WeakReference<oA> NP;

        public NP(View view, oA oAVar) {
            this.EW = new WeakReference<>(view);
            this.NP = new WeakReference<>(oAVar);
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(com.bytedance.sdk.component.oA.YB<Bitmap> yb) {
            Bitmap NP;
            oA oAVar;
            View view = this.EW.get();
            if (view == null || (NP = yb.NP()) == null || yb.lc() == null || (oAVar = this.NP.get()) == null) {
                return;
            }
            view.setBackground(oAVar.EW(NP));
        }
    }

    /* loaded from: classes.dex */
    public static class lc implements com.bytedance.sdk.component.oA.dZO {
        private final WeakReference<Context> EW;
        private final int NP;

        public lc(Context context, int i) {
            this.EW = new WeakReference<>(context);
            this.NP = i;
        }

        @Override // com.bytedance.sdk.component.oA.dZO
        public Bitmap EW(Bitmap bitmap) {
            Context context = this.EW.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.Zd.EW.EW(context, bitmap, this.NP);
            }
            return null;
        }
    }

    public bTk(Context context, DynamicRootView dynamicRootView, com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        this.phC = true;
        setTag(Integer.valueOf(getClickArea()));
        String NP2 = dzo.AJB().NP();
        if ("logo-union".equals(NP2)) {
            dynamicRootView.setLogoUnionHeight(this.dZO - ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, this.ypP.NP() + this.ypP.EW())));
        } else if ("scoreCountWithIcon".equals(NP2)) {
            dynamicRootView.setScoreCountWithIcon(this.dZO - ((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, this.ypP.NP() + this.ypP.EW())));
        }
    }

    private String NP(String str) {
        try {
            Map<String, String> YB = this.Wd.getRenderRequest().YB();
            if (YB != null && YB.size() > 0) {
                return YB.get(str);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    private static String getBuildModel() {
        try {
            fg = com.bytedance.sdk.component.utils.phC.EW();
        } catch (Throwable unused) {
            fg = Build.MODEL;
        }
        if (TextUtils.isEmpty(fg)) {
            fg = Build.MODEL;
        }
        return fg;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Drawable lc(String str) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            ArrayList arrayList = new ArrayList();
            String str2 = "";
            for (int i = 0; i < jSONArray.length(); i++) {
                if (jSONArray.getString(i).startsWith("#")) {
                    arrayList.add(jSONArray.getString(i));
                } else if (jSONArray.getString(i).endsWith("deg")) {
                    str2 = jSONArray.getString(i);
                }
            }
            if (arrayList.size() <= 0) {
                return null;
            }
            int[] iArr = new int[arrayList.size()];
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                iArr[i2] = com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF.EW(((String) arrayList.get(i2)).substring(0, 7));
            }
            GradientDrawable EW2 = EW(EW(str2), iArr);
            EW2.setShape(0);
            EW2.setCornerRadius(com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.Jjt()));
            return EW2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        return new FrameLayout.LayoutParams(this.oIF, this.dZO);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        View view = this.Jjt;
        if (view == null) {
            view = this;
        }
        double fg2 = this.dms.AJB().oA().fg();
        if (fg2 < 90.0d && fg2 > 0.0d) {
            com.bytedance.sdk.component.utils.oIF.NP().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk.4
                @Override // java.lang.Runnable
                public void run() {
                    bTk.this.setVisibility(8);
                }
            }, (long) (fg2 * 1000.0d));
        }
        EW(this.dms.AJB().oA().du(), view);
        if (!TextUtils.isEmpty(this.ypP.kso())) {
            EW();
        }
        super.onAttachedToWindow();
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        try {
            removeCallbacks(this.EW);
            removeCallbacks(this.NP);
        } catch (Exception unused) {
        }
    }

    public boolean seu() {
        String str;
        int i;
        int i2;
        Drawable backgroundDrawable;
        DynamicRootView dynamicRootView;
        JSONObject optJSONObject;
        final View view = this.Jjt;
        if (view == null) {
            view = this;
        }
        setContentDescription(this.dms.EW(this.ypP.PVN()));
        String ds = this.ypP.ds();
        String str2 = null;
        if (!TextUtils.isEmpty(ds) && (dynamicRootView = this.Wd) != null && dynamicRootView.getRenderRequest() != null && this.Wd.getRenderRequest().lc() != null && (optJSONObject = this.Wd.getRenderRequest().lc().optJSONObject("creative")) != null) {
            str = EW(optJSONObject.opt(ds));
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = this.ypP.phC();
        }
        com.bytedance.sdk.component.adexpress.EW.EW.lc lc2 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
        if (lc2 != null) {
            i = lc2.Jjt();
            i2 = lc2.Mw();
        } else {
            i = 0;
            i2 = 0;
        }
        if (this.ypP.fg()) {
            int du = this.ypP.du();
            String str3 = this.ypP.NP;
            com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().oA().EW(str3).EW(this.oIF).NP(this.dZO).Zd(i).oA(i2).EW(NP(str3)).lc(2).EW(new lc(this.YB, du)).EW(new NP(view, this));
        } else if (!TextUtils.isEmpty(str)) {
            if (!str.startsWith("http:") && !str.startsWith("https:")) {
                DynamicRootView dynamicRootView2 = this.Wd;
                if (dynamicRootView2 != null && dynamicRootView2.getRenderRequest() != null) {
                    str2 = this.Wd.getRenderRequest().fH();
                }
                str = com.bytedance.sdk.component.adexpress.dynamic.oA.seu.NP(str, str2);
            }
            com.bytedance.sdk.component.oA.AJB lc3 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().oA().EW(str).EW(this.oIF).NP(this.dZO).Zd(i).oA(i2).EW(NP(str)).lc(2);
            EW(lc3);
            if (!com.bytedance.sdk.component.adexpress.Zd.NP()) {
                if ((view instanceof FrameLayout) && TextUtils.equals(this.dms.AJB().NP(), "vessel")) {
                    if (com.bytedance.sdk.component.adexpress.Zd.AJB.NP(str)) {
                        this.Ps = new com.bytedance.sdk.component.adexpress.bTk.dms(this.YB);
                    } else {
                        this.Ps = new ImageView(this.YB);
                    }
                    ((FrameLayout) view).addView(this.Ps, new FrameLayout.LayoutParams(-1, -1));
                    lc3.lc(3).EW(new com.bytedance.sdk.component.oA.Mw() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk.1
                        @Override // com.bytedance.sdk.component.oA.Mw
                        public void EW(int i3, String str4, Throwable th) {
                        }

                        @Override // com.bytedance.sdk.component.oA.Mw
                        public void EW(com.bytedance.sdk.component.oA.YB yb) {
                            Object NP2 = yb.NP();
                            if (NP2 instanceof byte[]) {
                                bTk btk = bTk.this;
                                com.bytedance.sdk.component.adexpress.Zd.bTk.NP(bTk.this.Ps, (byte[]) NP2, btk.oIF, btk.dZO);
                            }
                        }
                    });
                } else {
                    EW(lc3, view);
                }
            } else {
                lc3.EW(new EW(view, this.Wd, this.dms));
            }
        }
        if (getBackground() == null && (backgroundDrawable = getBackgroundDrawable()) != null) {
            view.setBackground(backgroundDrawable);
        }
        if (this.ypP.KW() > 0.0d) {
            postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk.2
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (bTk.this.ypP.WDI() > 0) {
                            bTk btk = bTk.this;
                            Drawable lc4 = btk.lc(btk.Wd.getBgMaterialCenterCalcColor().get(Integer.valueOf(bTk.this.ypP.WDI())));
                            if (lc4 == null) {
                                bTk btk2 = bTk.this;
                                lc4 = btk2.EW(true, btk2.Wd.getBgMaterialCenterCalcColor().get(Integer.valueOf(bTk.this.ypP.WDI())));
                            }
                            if (lc4 != null) {
                                view.setBackground(lc4);
                                return;
                            }
                            View view2 = view;
                            bTk btk3 = bTk.this;
                            view2.setBackground(btk3.EW(true, btk3.Wd.getBgColor()));
                        }
                    } catch (Exception unused) {
                    }
                }
            }, (long) (this.ypP.KW() * 1000.0d));
        }
        View view2 = this.Jjt;
        if (view2 != null) {
            view2.setPadding((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.lc()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.NP()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.Zd()), (int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(this.YB, this.ypP.EW()));
        }
        if (this.Mw || this.ypP.Wd() > 0.0d) {
            setShouldInvisible(true);
            view.setVisibility(4);
            setVisibility(4);
        }
        return true;
    }

    private String EW(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof JSONArray) {
            return EW(((JSONArray) obj).opt(0));
        }
        if (obj instanceof JSONObject) {
            return EW((Object) ((JSONObject) obj).optString("url"));
        }
        return null;
    }

    private void EW(com.bytedance.sdk.component.oA.AJB ajb, final View view) {
        ajb.EW(new com.bytedance.sdk.component.oA.Mw<Bitmap>() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk.3
            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(int i, String str, @Nullable Throwable th) {
            }

            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(com.bytedance.sdk.component.oA.YB<Bitmap> yb) {
                DynamicRootView dynamicRootView = bTk.this.Wd;
                if (dynamicRootView == null) {
                    return;
                }
                if (!"open_ad".equals(dynamicRootView.getRenderRequest().Zd()) && !"splash_ad".equals(bTk.this.Wd.getRenderRequest().Zd())) {
                    view.setBackground(new BitmapDrawable(yb.NP()));
                } else if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    view.setBackground(new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.EW(yb.NP(), ((UtC) bTk.this.Wd.getChildAt(0)).EW));
                } else {
                    view.setBackground(new BitmapDrawable(yb.NP()));
                }
            }
        });
    }

    private static void EW(com.bytedance.sdk.component.oA.AJB ajb) {
        if ("SMARTISAN".equals(Build.BRAND) && "SM901".equals(getBuildModel())) {
            ajb.EW(Bitmap.Config.ARGB_8888);
        }
    }

    private void EW(double d, final View view) {
        if (d > 0.0d) {
            com.bytedance.sdk.component.utils.oIF.NP().postDelayed(new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk.5
                @Override // java.lang.Runnable
                public void run() {
                    if (bTk.this.dms.AJB().oA().TgP() != null) {
                        return;
                    }
                    view.setVisibility(0);
                    bTk.this.setVisibility(0);
                }
            }, (long) (d * 1000.0d));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(ViewGroup viewGroup) {
        if (viewGroup == null || viewGroup.getChildCount() <= 0) {
            return;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            if (viewGroup.getChildAt(i) instanceof com.bytedance.sdk.component.adexpress.dynamic.lc.seu) {
                viewGroup.removeViewAt(i);
            }
        }
    }

    private void EW() {
        if (this.phC) {
            int XDO = this.ypP.XDO();
            int vx = this.ypP.vx();
            Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk.6
                @Override // java.lang.Runnable
                public void run() {
                    DynamicRootView dynamicRootView = bTk.this.Wd;
                    if (dynamicRootView != null && dynamicRootView.getRenderRequest() != null) {
                        com.bytedance.sdk.component.adexpress.NP.dms renderRequest = bTk.this.Wd.getRenderRequest();
                        com.bytedance.sdk.component.adexpress.dynamic.Zd.AJB ajb = new com.bytedance.sdk.component.adexpress.dynamic.Zd.AJB();
                        ajb.EW(renderRequest.Jjt());
                        ajb.NP(renderRequest.Mw());
                        ajb.lc(renderRequest.PS());
                        ajb.EW(renderRequest.UtC());
                        ajb.NP(renderRequest.du());
                        ajb.lc(renderRequest.fg());
                        ajb.Zd(renderRequest.phC());
                        ajb.oA(renderRequest.Ps());
                        bTk btk = bTk.this;
                        bTk btk2 = bTk.this;
                        btk.du = new com.bytedance.sdk.component.adexpress.dynamic.lc.seu(btk2.YB, btk2, btk2.ypP, ajb, renderRequest);
                    } else {
                        bTk btk3 = bTk.this;
                        bTk btk4 = bTk.this;
                        btk3.du = new com.bytedance.sdk.component.adexpress.dynamic.lc.seu(btk4.YB, btk4, btk4.ypP);
                    }
                    bTk btk5 = bTk.this;
                    btk5.NP(btk5.du);
                    if (bTk.this.getParent() instanceof ViewGroup) {
                        ((ViewGroup) bTk.this.getParent()).setClipChildren(false);
                    }
                    bTk.this.setClipChildren(false);
                    bTk.this.du.setTag(2);
                    bTk btk6 = bTk.this;
                    btk6.EW((ViewGroup) btk6);
                    bTk btk7 = bTk.this;
                    btk7.addView(btk7.du, new FrameLayout.LayoutParams(-1, -1));
                    bTk.this.du.lc();
                }
            };
            this.EW = runnable;
            postDelayed(runnable, XDO * 1000);
            if (this.ypP.Zw() || vx >= Integer.MAX_VALUE || XDO >= vx) {
                return;
            }
            Runnable runnable2 = new Runnable() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk.7
                @Override // java.lang.Runnable
                public void run() {
                    bTk btk = bTk.this;
                    if (btk.du != null) {
                        btk.phC = false;
                        bTk.this.du.Zd();
                        bTk.this.du.setVisibility(4);
                        bTk btk2 = bTk.this;
                        btk2.removeView(btk2.du);
                    }
                }
            };
            this.NP = runnable2;
            postDelayed(runnable2, vx * 1000);
        }
    }
}
