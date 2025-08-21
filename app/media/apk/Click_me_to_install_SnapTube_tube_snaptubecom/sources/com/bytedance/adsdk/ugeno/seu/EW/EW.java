package com.bytedance.adsdk.ugeno.seu.EW;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.EW;
import com.bytedance.adsdk.ugeno.NP.lc;
import com.bytedance.adsdk.ugeno.oIF.EW;
import com.bytedance.adsdk.ugeno.oIF.Zd;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import com.bytedance.adsdk.ugeno.seu.bTk.NP;
import io.intercom.android.sdk.models.carousel.AppearanceType;
/* loaded from: classes.dex */
public class EW extends NP {
    private String JWZ;
    private int Pfm;
    private String TTc;
    private boolean TgP;
    private int Ws;
    private EW.C0096EW ZdT;
    private String aKF;
    private boolean tKy;
    private String xPu;

    public EW(Context context) {
        super(context);
        this.TTc = "row";
    }

    private void lc() {
        if (TextUtils.isEmpty(this.aKF)) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.seu.bTk.EW) this.bTk).setCompoundDrawables(null, null, null, null);
        if (this.aKF.startsWith("local://")) {
            try {
                String replace = this.aKF.replace("local://", "");
                Context context = this.lc;
                NP(dZO.EW(context, Zd.EW(context, replace)));
                return;
            } catch (Throwable unused) {
                return;
            }
        }
        com.bytedance.adsdk.ugeno.Zd.EW().NP().EW(this.AJB, this.aKF, new EW.InterfaceC0086EW() { // from class: com.bytedance.adsdk.ugeno.seu.EW.EW.1
            @Override // com.bytedance.adsdk.ugeno.EW.InterfaceC0086EW
            public void EW(final Bitmap bitmap) {
                if (bitmap == null) {
                    return;
                }
                dZO.EW(new Runnable() { // from class: com.bytedance.adsdk.ugeno.seu.EW.EW.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EW.this.NP(new BitmapDrawable(((lc) EW.this).lc.getResources(), bitmap));
                    }
                });
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.seu.bTk.NP, com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
        lc();
        ((com.bytedance.adsdk.ugeno.seu.bTk.EW) this.bTk).setGravity(17);
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void uZU() {
        super.uZU();
        if (this.TgP) {
            ((com.bytedance.adsdk.ugeno.seu.bTk.EW) this.bTk).setTextColor(((NP) this).NP);
        }
        if (this.tKy) {
            if (this.YG) {
                EW(this.Xlf);
            } else {
                Zd(this.jio);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void vWG() {
        super.vWG();
        if (this.TgP) {
            ((com.bytedance.adsdk.ugeno.seu.bTk.EW) this.bTk).setTextColor(this.Pfm);
        }
        if (this.tKy) {
            if (this.YG) {
                EW(this.ZdT);
            } else {
                Zd(this.Ws);
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.seu.bTk.NP, com.bytedance.adsdk.ugeno.NP.lc
    public void EW(String str, String str2) {
        super.EW(str, str2);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -962590849:
                if (str.equals("direction")) {
                    c = 0;
                    break;
                }
                break;
            case -808924190:
                if (str.equals("highlightTextColor")) {
                    c = 1;
                    break;
                }
                break;
            case -104120541:
                if (str.equals("highlightedTextColor")) {
                    c = 2;
                    break;
                }
                break;
            case 100313435:
                if (str.equals(AppearanceType.IMAGE)) {
                    c = 3;
                    break;
                }
                break;
            case 496106759:
                if (str.equals("highlightImage")) {
                    c = 4;
                    break;
                }
                break;
            case 1126933377:
                if (str.equals("highlightBackgroundColor")) {
                    c = 5;
                    break;
                }
                break;
            case 1132404089:
                if (str.equals("highlightBackgroundImage")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.TTc = str2;
                return;
            case 1:
            case 2:
                this.Pfm = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2);
                this.TgP = true;
                return;
            case 3:
                this.aKF = str2;
                return;
            case 4:
                this.JWZ = str2;
                return;
            case 5:
                if (com.bytedance.adsdk.ugeno.oIF.EW.lc(str2)) {
                    this.YG = true;
                    this.ZdT = com.bytedance.adsdk.ugeno.oIF.EW.NP(str2);
                } else {
                    this.Ws = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2);
                    this.YG = false;
                }
                this.tKy = true;
                return;
            case 6:
                this.xPu = str2;
                return;
            default:
                return;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public void NP(Drawable drawable) {
        char c;
        if (drawable == null) {
            return;
        }
        String str = this.TTc;
        switch (str.hashCode()) {
            case -1781065991:
                if (str.equals("column_reverse")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -1354837162:
                if (str.equals("column")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 113114:
                if (str.equals("row")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            ((com.bytedance.adsdk.ugeno.seu.bTk.EW) this.bTk).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable, (Drawable) null);
        } else if (c == 1) {
            ((com.bytedance.adsdk.ugeno.seu.bTk.EW) this.bTk).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, drawable, (Drawable) null, (Drawable) null);
        } else if (c != 2) {
            ((com.bytedance.adsdk.ugeno.seu.bTk.EW) this.bTk).setCompoundDrawablesWithIntrinsicBounds(drawable, (Drawable) null, (Drawable) null, (Drawable) null);
        } else {
            ((com.bytedance.adsdk.ugeno.seu.bTk.EW) this.bTk).setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, drawable);
        }
    }
}
