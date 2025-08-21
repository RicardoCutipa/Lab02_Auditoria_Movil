package com.bytedance.sdk.openadsdk.core.ypP.Zd;

import android.content.Context;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.bytedance.adsdk.ugeno.Zd.NP;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.adsdk.ugeno.core.dms;
import com.bytedance.adsdk.ugeno.core.seu;
import com.bytedance.adsdk.ugeno.core.ypP;
import com.bytedance.sdk.component.adexpress.NP.Wd;
import com.bytedance.sdk.component.adexpress.NP.dZO;
import com.bytedance.sdk.component.adexpress.NP.oIF;
import com.bytedance.sdk.openadsdk.core.NP.lc;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.Wd;
import com.bytedance.sdk.openadsdk.core.seu.du;
import com.bytedance.sdk.openadsdk.core.widget.bTk;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc implements dms, ypP, com.bytedance.sdk.component.adexpress.NP.Zd<View>, com.bytedance.sdk.component.adexpress.dynamic.Zd {
    private static float KW = 0.0f;
    private static float MsH = 0.0f;
    private static float PVN = 0.0f;
    private static float XiW = 0.0f;
    protected static int du = 24;
    private static long rkJ;
    private String DF;
    protected seu EW;
    protected float Jjt;
    private du MP;
    protected long Mw;
    protected Context NP;
    protected long PS;
    protected JSONObject Ps;
    protected float Wd;
    protected com.bytedance.adsdk.ugeno.NP.lc YB;
    protected JSONObject Zd;
    protected EW bTk;
    protected dZO dZO;
    protected float dms;
    private final boolean fH;
    protected WeakReference<View> fg;
    protected com.bytedance.adsdk.ugeno.NP.lc<View> lc;
    private Zd nY;
    protected UtC oA;
    protected FrameLayout oIF;
    private oIF rHn;
    protected Wd seu;
    protected float ypP;
    protected boolean UtC = true;
    public SparseArray<lc.EW> phC = new SparseArray<>();
    private String xW = "";
    private final com.bytedance.sdk.component.dZO.dZO WDI = new com.bytedance.sdk.component.dZO.dZO("ugen_render_template") { // from class: com.bytedance.sdk.openadsdk.core.ypP.Zd.lc.1
        @Override // java.lang.Runnable
        public void run() {
            lc lcVar = lc.this;
            lcVar.Zd = lcVar.EW();
            if (lc.this.MP == null) {
                lc.this.xW = "expressView is null";
            } else {
                lc lcVar2 = lc.this;
                lcVar2.xW = lcVar2.MP.getUgenTemplateErrorReason();
            }
            com.bytedance.sdk.openadsdk.core.Wd.lc().post(lc.this.jio);
        }
    };
    private final Runnable jio = new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ypP.Zd.lc.2
        @Override // java.lang.Runnable
        public void run() {
            if (lc.this.rHn != null) {
                lc lcVar = lc.this;
                lcVar.NP(lcVar.rHn);
            }
        }
    };
    private boolean Uo = false;
    protected AtomicBoolean AJB = new AtomicBoolean(false);

    static {
        if (PS.EW() != null) {
            du = PS.NP();
        }
    }

    public lc(Context context, UtC utC, boolean z, EW ew, ViewGroup viewGroup) {
        this.NP = context;
        this.fH = z;
        this.EW = new seu(context);
        this.oA = utC;
        this.bTk = ew;
        this.oIF = new FrameLayout(context);
        if (viewGroup instanceof du) {
            this.MP = (du) viewGroup;
        }
        this.DF = ew.Zd();
        JSONObject NP = NP();
        this.Ps = NP;
        this.nY = new Zd(this.NP, this.oA, this.DF, NP);
    }

    private void dZO() {
        com.bytedance.adsdk.ugeno.NP.lc<View> lc;
        if (this.lc == null) {
            return;
        }
        if (this.oA.zLM() && (lc = this.lc.lc("tvskip")) != null) {
            lc.lc(8);
        }
        com.bytedance.adsdk.ugeno.NP.lc<View> lc2 = this.lc.lc(ActionType.SKIP);
        if (lc2 != null && (lc2 instanceof com.bytedance.adsdk.ugeno.seu.Zd.lc)) {
            if (!com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Wd(String.valueOf(this.oA.KO())) || this.oA.Mw() == 5 || this.oA.Mw() == 6 || this.oA.Jr() == 3) {
                ((com.bytedance.adsdk.ugeno.seu.Zd.lc) lc2).dZO("local://tt_close_btn");
                lc2.NP();
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.ypP
    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, NP.EW ew) {
    }

    public int Zd() {
        this.EW.EW((ypP) this);
        this.EW.EW((dms) this);
        com.bytedance.adsdk.ugeno.NP.lc<View> EW = this.EW.EW(this.Zd);
        this.lc = EW;
        Zd zd = this.nY;
        if (zd != null && EW != null) {
            zd.EW(EW);
        }
        this.bTk.KW().NP();
        this.bTk.KW().lc();
        this.EW.NP(this.Ps);
        return 0;
    }

    public com.bytedance.adsdk.ugeno.NP.lc bTk() {
        com.bytedance.adsdk.ugeno.NP.lc<View> lcVar = this.lc;
        if (lcVar == null) {
            return null;
        }
        return lcVar.lc("video");
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    public View oA() {
        return this.oIF;
    }

    public com.bytedance.adsdk.ugeno.NP.lc oIF() {
        com.bytedance.adsdk.ugeno.NP.lc<View> lcVar = this.lc;
        if (lcVar == null) {
            return null;
        }
        return lcVar.lc("feedback");
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void onvideoComplate() {
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setSoundMute(boolean z) {
        com.bytedance.adsdk.ugeno.NP.lc<View> lc;
        com.bytedance.adsdk.ugeno.NP.lc<View> lcVar = this.lc;
        if (lcVar != null && (lc = lcVar.lc(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) != null) {
            if (z) {
                ((com.bytedance.adsdk.ugeno.seu.Zd.lc) lc).dZO("local://tt_reward_full_mute");
            } else {
                ((com.bytedance.adsdk.ugeno.seu.Zd.lc) lc).dZO("local://tt_reward_full_unmute");
            }
            lc.NP();
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
        if (this.lc == null) {
            return;
        }
        boolean z2 = true;
        if (i != 1) {
            z2 = false;
        }
        EW(charSequence, z2, i2, z);
        NP(charSequence, z2, i2, z);
    }

    @Override // com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setTimeUpdate(int i) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(oIF oif) {
        this.bTk.KW().EW();
        if (this.Zd == null) {
            oif.EW(133, "ugen template is null real reason is " + this.xW);
        } else if (this.Ps == null) {
            oif.EW(133, "ugen data is null");
        } else {
            int Zd = Zd();
            if (Zd != 0) {
                oif.EW(Zd, "ugen render fail");
            } else if (this.lc != null) {
                NP np = new NP();
                this.seu = np;
                np.EW(true);
                this.seu.EW(lc());
                setSoundMute(this.fH);
                dZO();
                com.bytedance.adsdk.ugeno.NP.lc bTk = bTk();
                this.YB = bTk;
                if (bTk != null && (bTk instanceof com.bytedance.sdk.openadsdk.core.ypP.NP.EW.NP)) {
                    ((NP) this.seu).EW((FrameLayout) ((com.bytedance.sdk.openadsdk.core.ypP.NP.EW.NP) bTk).oKp());
                }
                com.bytedance.adsdk.ugeno.NP.lc oIF = oIF();
                Zd zd = this.nY;
                if (zd != null) {
                    zd.EW();
                }
                if (oIF != null && oIF.seu() != null) {
                    this.fg = new WeakReference<>(oIF.seu());
                }
                this.oIF.addView(this.lc.seu(), new FrameLayout.LayoutParams(this.lc.MP(), this.lc.xW()));
                float XiW2 = this.bTk.XiW();
                float PVN2 = this.bTk.PVN();
                float lc = jio.lc(this.NP, XiW2);
                float lc2 = jio.lc(this.NP, PVN2);
                if (lc() != 7) {
                    this.oIF.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                } else if (PVN2 <= 0.0f) {
                    this.oIF.setLayoutParams(new FrameLayout.LayoutParams((int) lc, -2));
                } else {
                    this.oIF.setLayoutParams(new FrameLayout.LayoutParams((int) lc, (int) lc2));
                }
                if (PVN2 > 0.0f && XiW2 > 0.0f) {
                    this.seu.EW(XiW2);
                    this.seu.NP(PVN2);
                } else {
                    this.oIF.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                    int Zd2 = jio.Zd(this.NP, this.oIF.getMeasuredWidth());
                    int Zd3 = jio.Zd(this.NP, this.oIF.getMeasuredHeight());
                    this.seu.EW(Zd2);
                    this.seu.NP(Zd3);
                }
                if (this.AJB.get()) {
                    oif.EW(137, "ugen render timeout");
                } else {
                    oif.EW(this.oIF, this.seu);
                }
            } else {
                oif.EW(138, "ugen render error");
            }
        }
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    public int lc() {
        return this.oA.rkJ();
    }

    @Override // com.bytedance.sdk.component.adexpress.NP.Zd
    public void EW(oIF oif) {
        this.rHn = oif;
        MP.NP(this.WDI);
    }

    public JSONObject EW() {
        return this.bTk.lc();
    }

    public void EW(boolean z) {
        this.AJB.set(z);
    }

    public void EW(dZO dzo) {
        this.dZO = dzo;
    }

    public void EW(bTk btk) {
        Zd zd = this.nY;
        if (zd != null) {
            zd.EW(btk);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.ypP
    public void EW(AJB ajb, ypP.NP np, ypP.EW ew) {
        if (ajb == null) {
            return;
        }
        if (ajb.NP() == 1 || ajb.NP() == 4) {
            EW(ajb);
        }
        if (ajb.NP() == 10) {
            EW(ajb.lc());
        }
        if (np == null || ajb.Zd() == null) {
            return;
        }
        np.EW(ajb.Zd());
    }

    private void EW(JSONObject jSONObject) {
        com.bytedance.adsdk.ugeno.NP.lc<View> lc;
        if (this.lc == null || jSONObject == null) {
            return;
        }
        String optString = jSONObject.optString("type");
        String optString2 = jSONObject.optString("nodeId");
        if (TextUtils.isEmpty(optString2) || (lc = this.lc.lc(optString2)) == null) {
            return;
        }
        if (TextUtils.equals(optString, "onShow")) {
            lc.lc(0);
        } else if (TextUtils.equals(optString, "onDismiss")) {
            lc.lc(8);
        }
    }

    private void EW(AJB ajb) {
        JSONObject jSONObject;
        boolean z;
        int i;
        String str;
        Zd zd;
        Zd zd2;
        Zd zd3;
        int i2 = 5;
        boolean z2 = true;
        if (this.dZO == null) {
            return;
        }
        String optString = ajb.lc().optString("type");
        if ("swiperLeft".equals(optString) && (zd3 = this.nY) != null) {
            zd3.NP();
        } else if ("swiperRight".equals(optString) && (zd2 = this.nY) != null) {
            zd2.lc();
        } else {
            if (!"swiperClick".equals(optString) || (zd = this.nY) == null) {
                jSONObject = null;
                z = false;
                i = 0;
            } else {
                z = zd.EW(ajb);
                jSONObject = this.nY.Zd();
                i = 2;
            }
            optString.hashCode();
            char c = 65535;
            switch (optString.hashCode()) {
                case -314498168:
                    if (optString.equals("privacy")) {
                        c = 0;
                        break;
                    }
                    break;
                case -191501435:
                    if (optString.equals("feedback")) {
                        c = 1;
                        break;
                    }
                    break;
                case 3363353:
                    if (optString.equals(CampaignEx.JSON_NATIVE_VIDEO_MUTE)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3532159:
                    if (optString.equals(ActionType.SKIP)) {
                        c = 3;
                        break;
                    }
                    break;
                case 112202875:
                    if (optString.equals("video")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1820422063:
                    if (optString.equals("creative")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    i2 = 7;
                    break;
                case 1:
                    i2 = 3;
                    break;
                case 2:
                    break;
                case 3:
                    i2 = 6;
                    break;
                case 4:
                    i2 = 4;
                    break;
                case 5:
                    i2 = 2;
                    break;
                default:
                    i2 = i;
                    break;
            }
            com.bytedance.adsdk.ugeno.NP.lc EW = ajb.EW();
            int[] iArr = new int[2];
            int[] iArr2 = new int[2];
            WeakReference<View> weakReference = this.fg;
            if (weakReference != null) {
                int[] EW2 = jio.EW(weakReference.get());
                if (EW2 != null) {
                    iArr = EW2;
                }
                int[] lc = jio.lc(this.fg.get());
                if (lc != null) {
                    iArr2 = lc;
                }
            }
            Wd.EW EW3 = new Wd.EW().Zd(this.ypP).lc(this.dms).NP(this.Wd).EW(this.Jjt).NP(this.Mw).EW(this.PS).lc(iArr[0]).Zd(iArr[1]).oA(iArr2[0]).bTk(iArr2[1]).EW(this.phC);
            if (ajb.NP() == 1 && !this.UtC) {
                z2 = false;
            }
            Wd.EW EW4 = EW3.EW(z2);
            if (EW == null) {
                str = "";
            } else {
                str = EW.DF() + "_" + EW.nY();
            }
            this.dZO.EW(ajb.EW().seu(), i2, EW4.EW(str).NP(z).NP(jSONObject).EW());
        }
    }

    public JSONObject NP() {
        return this.bTk.MsH();
    }

    private void NP(CharSequence charSequence, boolean z, int i, boolean z2) {
        com.bytedance.adsdk.ugeno.NP.lc<View> lc;
        View seu;
        com.bytedance.adsdk.ugeno.NP.lc<View> lcVar = this.lc;
        if (lcVar == null || (lc = lcVar.lc(ActionType.SKIP)) == null || (seu = lc.seu()) == null) {
            return;
        }
        int i2 = 0;
        if (!z && !z2) {
            i2 = 8;
        }
        seu.setVisibility(i2);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0058, code lost:
        if (com.bytedance.sdk.openadsdk.core.ypP.Zd.lc.KW <= r2) goto L23;
     */
    @Override // com.bytedance.adsdk.ugeno.core.dms
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(com.bytedance.adsdk.ugeno.NP.lc r12, android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.ypP.Zd.lc.EW(com.bytedance.adsdk.ugeno.NP.lc, android.view.MotionEvent):void");
    }

    private void EW(CharSequence charSequence, boolean z, int i, boolean z2) {
        com.bytedance.adsdk.ugeno.NP.lc<View> lc;
        int i2;
        com.bytedance.adsdk.ugeno.NP.lc<View> lcVar = this.lc;
        if (lcVar == null || (lc = lcVar.lc("countdown")) == null) {
            return;
        }
        View seu = lc.seu();
        if (seu instanceof TextView) {
            try {
                i2 = Integer.parseInt((String) charSequence);
            } catch (Exception unused) {
                com.bytedance.sdk.component.utils.ypP.EW("UGenRender", "parse duration exception", charSequence);
                i2 = 0;
            }
            if (!z2 && i2 > 0 && !this.Uo) {
                seu.setVisibility(0);
                if (!z && this.bTk.EW() && com.bytedance.sdk.component.adexpress.Zd.oIF.NP(this.bTk.Zd())) {
                    ((TextView) seu).setText(String.format(com.bytedance.sdk.component.utils.du.EW(com.bytedance.sdk.component.adexpress.Zd.EW(), "tt_reward_full_skip"), Integer.valueOf(i)));
                    return;
                } else if (!"open_ad".equals(this.bTk.Zd()) && this.bTk.EW()) {
                    this.Uo = true;
                    seu.setVisibility(8);
                    return;
                } else {
                    ((TextView) seu).setText(((Object) charSequence) + "s");
                    return;
                }
            }
            seu.setVisibility(8);
        }
    }
}
