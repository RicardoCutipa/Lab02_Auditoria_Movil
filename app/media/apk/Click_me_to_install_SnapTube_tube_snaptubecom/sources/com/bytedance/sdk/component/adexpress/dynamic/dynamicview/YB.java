package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import java.lang.ref.WeakReference;
import java.util.Map;
import o.qi3;
import o.ri3;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class YB extends bTk {
    private String EW;

    /* loaded from: classes.dex */
    public static class EW implements com.bytedance.sdk.component.oA.dZO {
        private final WeakReference<Context> EW;

        public EW(Context context) {
            this.EW = new WeakReference<>(context);
        }

        @Override // com.bytedance.sdk.component.oA.dZO
        public Bitmap EW(Bitmap bitmap) {
            Context context = this.EW.get();
            if (context != null) {
                return com.bytedance.sdk.component.adexpress.Zd.EW.EW(context, bitmap, 25);
            }
            return null;
        }
    }

    /* loaded from: classes.dex */
    public static class NP implements com.bytedance.sdk.component.oA.Mw<Bitmap> {
        private WeakReference<View> EW;
        private Resources NP;

        public NP(View view, Resources resources) {
            this.EW = new WeakReference<>(view);
            this.NP = resources;
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(int i, String str, @Nullable Throwable th) {
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(com.bytedance.sdk.component.oA.YB<Bitmap> yb) {
            Bitmap NP;
            View view = this.EW.get();
            if (view == null || (NP = yb.NP()) == null || yb.lc() == null) {
                return;
            }
            view.setBackground(new BitmapDrawable(this.NP, NP));
        }
    }

    public YB(Context context, @NonNull DynamicRootView dynamicRootView, @NonNull com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO dzo) {
        super(context, dynamicRootView, dzo);
        if (!TextUtils.isEmpty(this.ypP.XS()) && dzo.du()) {
            com.bytedance.sdk.component.adexpress.bTk.AJB ajb = new com.bytedance.sdk.component.adexpress.bTk.AJB(context);
            ajb.setAnimationsLoop(this.ypP.yh());
            ajb.setImageLottieTosPath(this.ypP.XS());
            ajb.setLottieAppNameMaxLength(this.ypP.Dz());
            ajb.setLottieAdTitleMaxLength(this.ypP.chG());
            ajb.setLottieAdDescMaxLength(this.ypP.Gx());
            ajb.setData(dzo.fg());
            this.Jjt = ajb;
        } else if (this.ypP.Jjt() > 0.0f) {
            com.bytedance.sdk.component.adexpress.bTk.XiW xiW = new com.bytedance.sdk.component.adexpress.bTk.XiW(context);
            this.Jjt = xiW;
            xiW.setXRound((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, this.ypP.Jjt()));
            ((com.bytedance.sdk.component.adexpress.bTk.XiW) this.Jjt).setYRound((int) com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, this.ypP.Jjt()));
        } else if (!dZO() && "arrowButton".equals(dzo.AJB().NP())) {
            com.bytedance.sdk.component.adexpress.dynamic.animation.view.NP np = new com.bytedance.sdk.component.adexpress.dynamic.animation.view.NP(context);
            np.setBrickNativeValue(this.ypP);
            this.Jjt = np;
        } else if (com.bytedance.sdk.component.adexpress.Zd.AJB.NP(this.ypP.YB())) {
            this.Jjt = new com.bytedance.sdk.component.adexpress.bTk.dms(context);
        } else {
            this.Jjt = new ImageView(context);
        }
        this.EW = getImageKey();
        this.Jjt.setTag(Integer.valueOf(getClickArea()));
        if ("arrowButton".equals(dzo.AJB().NP())) {
            if (this.ypP.NP() <= 0 && this.ypP.EW() <= 0) {
                int max = Math.max(this.oIF, this.dZO);
                this.oIF = max;
                this.dZO = Math.max(max, this.dZO);
            } else {
                int min = Math.min(this.oIF, this.dZO);
                this.oIF = min;
                this.dZO = Math.min(min, this.dZO);
                this.seu = (int) (this.seu + com.bytedance.sdk.component.adexpress.Zd.dZO.EW(context, this.ypP.NP() + (this.ypP.EW() / 2) + 0.5f));
            }
            this.ypP.EW(this.oIF / 2);
        }
        addView(this.Jjt, new FrameLayout.LayoutParams(this.oIF, this.dZO));
    }

    private boolean EW() {
        String ypP = this.ypP.ypP();
        if (this.ypP.fg()) {
            return true;
        }
        if (TextUtils.isEmpty(ypP)) {
            return false;
        }
        try {
            JSONObject jSONObject = new JSONObject(ypP);
            return Math.abs((((float) this.oIF) / (((float) this.dZO) * 1.0f)) - (((float) jSONObject.optInt("width")) / (((float) jSONObject.optInt("height")) * 1.0f))) > 0.01f;
        } catch (JSONException unused) {
            return false;
        }
    }

    private String getImageKey() {
        Map<String, String> YB = this.Wd.getRenderRequest().YB();
        if (YB != null && YB.size() > 0) {
            return YB.get(this.ypP.YB());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        Drawable drawable = ((ImageView) this.Jjt).getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && qi3.a(drawable)) {
            ri3.a(drawable).start();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Drawable drawable = ((ImageView) this.Jjt).getDrawable();
        if (Build.VERSION.SDK_INT >= 28 && qi3.a(drawable)) {
            ri3.a(drawable).stop();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.WDI
    public boolean seu() {
        int i;
        String str;
        super.seu();
        if (!TextUtils.isEmpty(this.ypP.XS())) {
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.CENTER_CROP);
            return true;
        }
        int i2 = 0;
        if ("arrowButton".equals(this.dms.AJB().NP())) {
            ((ImageView) this.Jjt).setImageResource(com.bytedance.sdk.component.utils.du.Zd(this.YB, "tt_white_righterbackicon_titlebar"));
            if (((ImageView) this.Jjt).getDrawable() != null) {
                ((ImageView) this.Jjt).getDrawable().setAutoMirrored(true);
            }
            this.Jjt.setPadding(0, 0, 0, 0);
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.FIT_XY);
            return true;
        }
        this.Jjt.setBackgroundColor(this.ypP.MsH());
        String lc = this.dms.AJB().lc();
        if ("user".equals(lc)) {
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.CENTER_INSIDE);
            ((ImageView) this.Jjt).setColorFilter(this.ypP.oIF());
            ((ImageView) this.Jjt).setImageDrawable(com.bytedance.sdk.component.utils.du.lc(getContext(), "tt_user"));
            int i3 = this.oIF;
            ((ImageView) this.Jjt).setPadding(i3 / 10, this.dZO / 5, i3 / 10, 0);
        } else if (lc != null && lc.startsWith("@")) {
            try {
                ((ImageView) this.Jjt).setImageResource(Integer.parseInt(lc.substring(1)));
            } catch (Exception unused) {
            }
        }
        com.bytedance.sdk.component.oA.Jjt oA = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().oA();
        String YB = this.ypP.YB();
        if (!TextUtils.isEmpty(YB) && !YB.startsWith("http:") && !YB.startsWith("https:")) {
            DynamicRootView dynamicRootView = this.Wd;
            if (dynamicRootView != null && dynamicRootView.getRenderRequest() != null) {
                str = this.Wd.getRenderRequest().fH();
            } else {
                str = null;
            }
            YB = com.bytedance.sdk.component.adexpress.dynamic.oA.seu.NP(YB, str);
        }
        com.bytedance.sdk.component.adexpress.EW.EW.lc lc2 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().lc();
        if (lc2 != null) {
            i2 = lc2.Jjt();
            i = lc2.Mw();
        } else {
            i = 0;
        }
        com.bytedance.sdk.component.oA.AJB oA2 = oA.EW(YB).EW(this.EW).EW(this.oIF).NP(this.dZO).Zd(i2).oA(i);
        String Wd = this.Wd.getRenderRequest().Wd();
        if (!TextUtils.isEmpty(Wd)) {
            oA2.NP(Wd);
        }
        if (EW()) {
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.FIT_CENTER);
            oA2.EW(Bitmap.Config.ARGB_4444).lc(2).EW(new EW(this.YB)).EW(new NP(this.Jjt, getResources()));
        } else {
            if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                oA2.EW((ImageView) this.Jjt);
            }
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.FIT_XY);
        }
        if ((this.Jjt instanceof ImageView) && "cover".equals(getImageObjectFit())) {
            ((ImageView) this.Jjt).setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        if (!com.bytedance.sdk.component.adexpress.Zd.NP()) {
            EW(oA2);
        }
        return true;
    }

    private void EW(com.bytedance.sdk.component.oA.AJB ajb) {
        ajb.lc(3).EW(new com.bytedance.sdk.component.oA.Mw() { // from class: com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YB.1
            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(int i, String str, Throwable th) {
            }

            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(com.bytedance.sdk.component.oA.YB yb) {
                Object NP2 = yb.NP();
                if (NP2 instanceof byte[]) {
                    YB yb2 = YB.this;
                    View view = yb2.Jjt;
                    if (view instanceof ImageView) {
                        com.bytedance.sdk.component.adexpress.Zd.bTk.NP((ImageView) view, (byte[]) NP2, yb2.oIF, yb2.dZO);
                    }
                }
            }
        });
    }
}
