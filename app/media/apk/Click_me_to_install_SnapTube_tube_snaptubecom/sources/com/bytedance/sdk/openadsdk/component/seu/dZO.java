package com.bytedance.sdk.openadsdk.component.seu;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.widget.PS;
import com.bytedance.sdk.openadsdk.utils.jio;
/* loaded from: classes.dex */
public class dZO {
    private static boolean EW;
    private static Drawable NP;
    private TextView Zd;
    private PS lc;

    public static Drawable lc() {
        return NP;
    }

    public void EW(lc lcVar, UtC utC, float f, float f2, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        if (lcVar != null) {
            this.lc = lcVar.getHostAppIcon();
            this.Zd = lcVar.getHostAppName();
            View userInfo = lcVar.getUserInfo();
            if (lcVar instanceof Zd) {
                PS ps = this.lc;
                if (ps != null && (layoutParams2 = ps.getLayoutParams()) != null) {
                    if (utC.Prr() == 1) {
                        int lc = jio.lc(this.lc.getContext(), 40.0f);
                        layoutParams2.width = lc;
                        layoutParams2.height = lc;
                    } else {
                        int lc2 = jio.lc(this.lc.getContext(), 30.0f);
                        layoutParams2.width = lc2;
                        layoutParams2.height = lc2;
                    }
                    this.lc.setLayoutParams(layoutParams2);
                }
                if (this.Zd != null) {
                    if (utC.Prr() == 1) {
                        this.Zd.setTextSize(30.0f);
                    } else {
                        this.Zd.setTextSize(24.0f);
                    }
                }
                if (userInfo != null && (layoutParams = userInfo.getLayoutParams()) != null) {
                    if (utC.Prr() == 1) {
                        layoutParams.height = jio.lc(userInfo.getContext(), 107.0f);
                    } else {
                        layoutParams.height = jio.lc(userInfo.getContext(), 60.0f);
                    }
                    userInfo.setLayoutParams(layoutParams);
                }
            }
            if (userInfo != null) {
                userInfo.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.component.seu.dZO.1
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
        }
    }

    public void NP() {
        if (!EW) {
            try {
                int oIF = seu.NP().oIF();
                if (oIF != 0) {
                    NP = com.bytedance.sdk.openadsdk.core.PS.EW().getResources().getDrawable(oIF);
                }
                EW = true;
            } catch (Throwable unused) {
                EW = true;
            }
        }
    }

    public void EW() {
        String bTk = seu.NP().bTk();
        if (TextUtils.isEmpty(bTk)) {
            this.Zd.setVisibility(8);
        } else {
            this.Zd.setText(bTk);
        }
        NP();
        try {
            Drawable drawable = NP;
            if (drawable == null) {
                this.lc.setVisibility(8);
                return;
            }
            this.lc.setImageDrawable(drawable);
            if (this.Zd.getVisibility() == 8) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.lc.getLayoutParams();
                marginLayoutParams.setMargins(0, 0, 0, 0);
                this.lc.setLayoutParams(marginLayoutParams);
            }
        } catch (Throwable unused) {
            this.lc.setVisibility(8);
        }
    }
}
