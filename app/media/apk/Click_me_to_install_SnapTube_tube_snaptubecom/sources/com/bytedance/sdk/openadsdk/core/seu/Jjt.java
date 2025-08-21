package com.bytedance.sdk.openadsdk.core.seu;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.utils.jio;
import o.d05;
import o.ui9;
/* loaded from: classes.dex */
public class Jjt extends com.bytedance.sdk.openadsdk.core.Wd.NP.bTk implements View.OnClickListener {
    private boolean Mw;

    public Jjt(@NonNull Context context, @NonNull com.bytedance.sdk.openadsdk.core.model.UtC utC, String str, com.bytedance.sdk.openadsdk.Zd.oIF oif) {
        super(context, utC, false, str, false, false, oif);
        this.Mw = false;
        setOnClickListener(this);
        setNeedNativeVideoPlayBtnVisible(false);
    }

    private void PS() {
        jio.EW((View) this.oIF, 0);
        jio.EW((View) this.dZO, 0);
        jio.EW((View) this.AJB, 8);
    }

    private void UtC() {
        oIF();
        RelativeLayout relativeLayout = this.oIF;
        if (relativeLayout != null) {
            if (relativeLayout.getVisibility() == 0) {
                return;
            }
            com.bytedance.sdk.openadsdk.PS.lc.EW().EW(this.EW.kso().a(), this.EW.kso().C(), this.EW.kso().j(), this.dZO, this.EW);
        }
        PS();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk
    public void EW(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk
    public void NP() {
        if (!this.oA || !fH.NP(this.ypP)) {
            this.Zd = false;
        }
        super.NP();
    }

    public void Zd() {
        ImageView imageView = this.AJB;
        if (imageView != null) {
            jio.EW((View) imageView, 8);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk
    public void lc() {
        if (this.Mw) {
            super.lc();
        }
    }

    public void oA() {
        oIF();
        jio.EW((View) this.oIF, 0);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ImageView imageView = this.seu;
        if (imageView != null && imageView.getVisibility() == 0) {
            jio.oA(this.oIF);
        }
        lc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk, android.view.View
    public void onWindowFocusChanged(boolean z) {
        ImageView imageView = this.seu;
        if (imageView != null && imageView.getVisibility() == 0) {
            UtC();
        } else {
            super.onWindowFocusChanged(z);
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.Wd.NP.bTk, android.view.View
    public void onWindowVisibilityChanged(int i) {
        ImageView imageView = this.seu;
        if (imageView != null && imageView.getVisibility() == 0) {
            UtC();
        } else {
            super.onWindowVisibilityChanged(i);
        }
    }

    public void setCanInterruptVideoPlay(boolean z) {
        this.Mw = z;
    }

    public void setShouldCheckNetChange(boolean z) {
        ui9 ui9Var = this.NP;
        if (ui9Var != null) {
            ui9Var.oA(z);
        }
    }

    public void setShowAdInteractionView(boolean z) {
        d05 dms;
        ui9 ui9Var = this.NP;
        if (ui9Var != null && (dms = ui9Var.dms()) != null) {
            dms.EW(z);
        }
    }
}
