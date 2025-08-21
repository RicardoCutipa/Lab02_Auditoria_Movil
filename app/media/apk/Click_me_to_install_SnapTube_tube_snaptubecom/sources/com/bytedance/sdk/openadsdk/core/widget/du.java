package com.bytedance.sdk.openadsdk.core.widget;

import android.content.Context;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.utils.jio;
import o.e05;
/* loaded from: classes.dex */
public class du {
    private View EW;
    private TextView NP;
    private com.bytedance.sdk.openadsdk.core.Wd.NP.EW Zd;
    private boolean bTk = false;
    private ViewGroup dZO;
    private Context lc;
    private NP oA;
    private e05 oIF;

    /* loaded from: classes.dex */
    public enum EW {
        PAUSE_VIDEO,
        RELEASE_VIDEO,
        START_VIDEO
    }

    /* loaded from: classes.dex */
    public interface NP {
        boolean AJB();

        void YB();
    }

    private void Zd() {
        View view = this.EW;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lc() {
        if (this.lc == null) {
            return;
        }
        Zd();
    }

    private void NP() {
        this.oIF = null;
    }

    public void EW(Context context, ViewGroup viewGroup) {
        if (context == null || !(viewGroup instanceof ViewGroup)) {
            return;
        }
        this.dZO = viewGroup;
        this.lc = com.bytedance.sdk.openadsdk.core.PS.EW().getApplicationContext();
    }

    private void EW(Context context, View view, boolean z) {
        ViewGroup.LayoutParams EW2;
        if (context == null || view == null || this.EW != null || (EW2 = EW(this.dZO)) == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.dms.Jjt jjt = new com.bytedance.sdk.openadsdk.dms.Jjt(context);
        this.EW = jjt;
        jjt.setLayoutParams(EW2);
        this.dZO.addView(this.EW);
        this.NP = (TextView) this.EW.findViewById(com.bytedance.sdk.openadsdk.utils.dms.VPP);
        View findViewById = this.EW.findViewById(com.bytedance.sdk.openadsdk.utils.dms.KO);
        if (z) {
            findViewById.setClickable(true);
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.widget.du.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    du.this.lc();
                    if (du.this.Zd != null) {
                        du.this.Zd.EW(EW.START_VIDEO, (String) null);
                    }
                }
            });
            return;
        }
        findViewById.setOnClickListener(null);
        findViewById.setClickable(false);
    }

    private ViewGroup.LayoutParams EW(ViewGroup viewGroup) {
        if (viewGroup instanceof RelativeLayout) {
            return new RelativeLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof LinearLayout) {
            return new LinearLayout.LayoutParams(-1, -1);
        }
        if (viewGroup instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        return null;
    }

    public void EW(com.bytedance.sdk.openadsdk.core.Wd.NP.EW ew, NP np) {
        this.oA = np;
        this.Zd = ew;
    }

    public boolean EW(int i, e05 e05Var, boolean z) {
        Context context = this.lc;
        if (context == null || e05Var == null) {
            return true;
        }
        EW(context, this.dZO, z);
        this.oIF = e05Var;
        if (i == 1 || i == 2) {
            return EW(i);
        }
        return true;
    }

    private boolean EW(int i) {
        NP np;
        if (EW() || this.bTk) {
            return true;
        }
        if (this.Zd != null && (np = this.oA) != null) {
            if (np.AJB()) {
                this.Zd.oA(null, null);
            }
            this.Zd.EW(EW.PAUSE_VIDEO, (String) null);
        }
        EW(this.oIF, true);
        return false;
    }

    public void EW(boolean z) {
        if (z) {
            NP();
        }
        Zd();
    }

    public boolean EW() {
        View view = this.EW;
        return view != null && view.getVisibility() == 0;
    }

    private void EW(e05 e05Var, boolean z) {
        View view;
        String str;
        View view2;
        if (e05Var == null || (view = this.EW) == null || this.lc == null || view.getVisibility() == 0) {
            return;
        }
        NP np = this.oA;
        if (np != null) {
            np.YB();
        }
        double ceil = Math.ceil((e05Var.F() * 1.0d) / 1048576.0d);
        if (z) {
            str = String.format(com.bytedance.sdk.component.utils.du.EW(this.lc, "tt_video_without_wifi_tips"), Float.valueOf(Double.valueOf(ceil).floatValue()));
        } else {
            str = com.bytedance.sdk.component.utils.du.EW(this.lc, "tt_video_without_wifi_tips") + com.bytedance.sdk.component.utils.du.EW(this.lc, "tt_video_bytesize");
        }
        jio.EW(this.EW, 0);
        jio.EW(this.NP, str);
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: ");
        if (!jio.Zd(this.EW) || (view2 = this.EW) == null) {
            return;
        }
        view2.bringToFront();
        Log.i("VideoTrafficTipLayout", "showTrafficTipCover: bringToFront");
    }
}
