package com.bytedance.sdk.openadsdk.component.reward.NP;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.core.view.ViewCompat;
import com.bytedance.sdk.component.utils.du;
import com.bytedance.sdk.openadsdk.component.reward.view.AJB;
import com.bytedance.sdk.openadsdk.component.reward.view.RFEndCardBackUpLayout;
import com.bytedance.sdk.openadsdk.core.model.Mw;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.widget.YB;
import com.bytedance.sdk.openadsdk.utils.dms;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class lc extends NP {
    public lc(com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        super(ew);
    }

    public static boolean EW(UtC utC) {
        return Mw.NP(utC) || Mw.lc(utC) || Mw.Zd(utC);
    }

    public static void NP(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar.setOrientation(1);
        frameLayout.addView(oAVar, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        lcVar.setId(dms.xW);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 1.0f;
        oAVar.addView(lcVar, layoutParams);
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar2 = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        lcVar2.setId(dms.AJB);
        lcVar.addView(lcVar2, new FrameLayout.LayoutParams(-1, -1));
        lcVar2.addView(NP.EW(context));
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar3 = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        lcVar3.setId(dms.UtC);
        lcVar3.setVisibility(8);
        lcVar3.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
        layoutParams2.gravity = 17;
        lcVar2.addView(lcVar3, layoutParams2);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        zd.setId(dms.du);
        zd.setScaleType(ImageView.ScaleType.FIT_CENTER);
        lcVar3.addView(zd, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.Zd.NP(lcVar);
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar4 = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        lcVar4.setId(dms.fg);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 0.0f;
        oAVar.addView(lcVar4, layoutParams3);
        lcVar4.addView(NP(context));
        LinearLayout lc = lc(context);
        lc.setBackgroundColor(Color.parseColor("#70161823"));
        lcVar4.addView(lc);
        lc.addView(Zd(context));
        com.bytedance.sdk.openadsdk.component.reward.view.Zd.EW(lcVar4);
    }

    private static ImageView Zd(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        zd.setScaleType(ImageView.ScaleType.FIT_XY);
        zd.setImageResource(du.Zd(context, "tt_up_slide"));
        zd.setId(dms.rHn);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(jio.lc(context, 18.0f), jio.lc(context, 16.0f));
        layoutParams.gravity = 17;
        layoutParams.topMargin = jio.lc(context, 45.0f);
        zd.setLayoutParams(layoutParams);
        return zd;
    }

    private static LinearLayout lc(Context context) {
        com.bytedance.sdk.openadsdk.core.oA.oA oAVar = new com.bytedance.sdk.openadsdk.core.oA.oA(context);
        oAVar.setId(dms.Ps);
        oAVar.setOrientation(1);
        oAVar.setVisibility(8);
        oAVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return oAVar;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean bTk() {
        if (Mw.NP(this.EW.NP)) {
            return true;
        }
        if (!Mw.lc(this.EW.NP) && !Mw.Zd(this.EW.NP)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public RFEndCardBackUpLayout dZO() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void dms() {
        AJB ajb;
        Mw mw;
        if (Mw.NP(this.EW.NP) && (ajb = this.EW.Uo) != null && (mw = ajb.Jjt) != null) {
            if (mw.lc()) {
                this.EW.Uo.NP(0);
                this.EW.Mw.set(true);
            } else {
                this.EW.PS.set(true);
                EW(true, false, true, 80);
            }
        }
        if (Mw.lc(this.EW.NP) || Mw.Zd(this.EW.NP)) {
            EW(true, false, true, 70);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public boolean oA() {
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void oIF() {
    }

    public static void EW(UtC utC, FrameLayout frameLayout, com.bytedance.sdk.openadsdk.component.reward.EW.EW ew) {
        if (Mw.NP(utC)) {
            NP(frameLayout);
        } else if (!Mw.lc(utC) && !Mw.Zd(utC)) {
            NP.EW(frameLayout, ew);
        } else {
            lc(frameLayout);
        }
    }

    public static void lc(FrameLayout frameLayout) {
        Context context = frameLayout.getContext();
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        lcVar.setId(dms.fg);
        frameLayout.addView(lcVar, new FrameLayout.LayoutParams(-1, -1));
        lcVar.addView(NP(context));
        LinearLayout lc = lc(context);
        lc.setBackgroundColor(Color.parseColor("#99161823"));
        lcVar.addView(lc);
        lc.addView(Zd(context));
        com.bytedance.sdk.openadsdk.component.reward.view.Zd.EW(lcVar);
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar2 = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        lcVar2.setId(dms.xW);
        frameLayout.addView(lcVar2, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar3 = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        lcVar3.setId(dms.AJB);
        lcVar2.addView(lcVar3, new FrameLayout.LayoutParams(-1, -1));
        lcVar3.addView(NP.EW(context));
        com.bytedance.sdk.openadsdk.core.oA.lc lcVar4 = new com.bytedance.sdk.openadsdk.core.oA.lc(context);
        lcVar4.setId(dms.UtC);
        lcVar4.setVisibility(8);
        lcVar4.setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        lcVar3.addView(lcVar4, layoutParams);
        com.bytedance.sdk.openadsdk.core.oA.Zd zd = new com.bytedance.sdk.openadsdk.core.oA.Zd(context);
        zd.setId(dms.du);
        zd.setScaleType(ImageView.ScaleType.FIT_CENTER);
        lcVar4.addView(zd, new FrameLayout.LayoutParams(-1, -1));
        com.bytedance.sdk.openadsdk.component.reward.view.Zd.NP(lcVar2);
        View yb = new YB(context);
        yb.setId(dms.WDI);
        yb.setClickable(true);
        yb.setFocusable(true);
        frameLayout.addView(yb, new FrameLayout.LayoutParams(-1, -1));
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void EW(com.bytedance.sdk.openadsdk.component.reward.view.oIF oif) {
        EW(this.NP, oif, this.EW);
    }

    @Override // com.bytedance.sdk.openadsdk.component.reward.NP.NP
    public void EW(FrameLayout frameLayout) {
        com.bytedance.sdk.openadsdk.component.reward.EW.EW ew;
        com.bytedance.sdk.openadsdk.utils.YB yb;
        if (!Mw.lc(this.EW.NP) || (yb = (ew = this.EW).XS) == null) {
            return;
        }
        yb.EW(ew.NP.seu().NP() * 1000);
    }

    private static com.bytedance.sdk.component.seu.Zd NP(Context context) {
        com.bytedance.sdk.component.seu.Zd zd = new com.bytedance.sdk.component.seu.Zd(context, true);
        zd.setId(dms.phC);
        zd.setLayerType(2, null);
        zd.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return zd;
    }
}
