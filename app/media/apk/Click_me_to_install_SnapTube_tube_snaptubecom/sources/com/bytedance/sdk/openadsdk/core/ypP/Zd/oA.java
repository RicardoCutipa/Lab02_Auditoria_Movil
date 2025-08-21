package com.bytedance.sdk.openadsdk.core.ypP.Zd;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.Zd.NP;
import com.bytedance.adsdk.ugeno.core.dZO;
import com.bytedance.adsdk.ugeno.core.dms;
import com.bytedance.adsdk.ugeno.core.ypP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.Wd;
import com.bytedance.sdk.openadsdk.core.model.XiW;
import com.bytedance.sdk.openadsdk.utils.jio;
import io.intercom.android.sdk.models.carousel.ActionType;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import org.json.JSONObject;
import org.mozilla.javascript.Token;
/* loaded from: classes.dex */
public class oA extends lc {
    public oA(Context context, UtC utC, boolean z, EW ew, ViewGroup viewGroup) {
        super(context, utC, z, ew, viewGroup);
    }

    private void dZO() {
        dZO dzo = new dZO();
        HashMap hashMap = new HashMap();
        hashMap.put("image_info", this.bTk.YB());
        hashMap.put("cache_dir", this.bTk.Wd());
        dzo.EW(hashMap);
        dzo.EW(this.NP);
        dzo.EW(this.Zd);
        dzo.NP(this.Ps);
        this.EW.EW("ad", dzo);
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.Zd.lc
    public JSONObject EW() {
        JSONObject lc = this.bTk.lc();
        if (lc != null) {
            return lc.optJSONObject("xTemplate");
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.Zd.lc
    public JSONObject NP() {
        return this.bTk.lc();
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.Zd.lc
    public int Zd() {
        dZO();
        this.EW.EW((ypP) this);
        this.EW.EW((dms) this);
        XiW uZU = this.oA.uZU();
        try {
            if (uZU != null) {
                this.lc = this.EW.EW(this.Zd, this.Ps, uZU.oA());
            } else {
                this.lc = this.EW.EW(this.Zd, this.Ps, null);
            }
            this.bTk.KW().NP();
            this.bTk.KW().lc();
            return 0;
        } catch (NoClassDefFoundError unused) {
            return 140;
        } catch (UnsatisfiedLinkError unused2) {
            return Token.USE_STACK;
        } catch (Throwable unused3) {
            return Token.SETELEM_OP;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.Zd.lc
    public com.bytedance.adsdk.ugeno.NP.lc bTk() {
        com.bytedance.adsdk.ugeno.NP.lc<View> lcVar = this.lc;
        if (lcVar == null) {
            return null;
        }
        return lcVar.Zd("VideoV3");
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.Zd.lc
    public com.bytedance.adsdk.ugeno.NP.lc oIF() {
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.Zd.lc, com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setSoundMute(boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.Zd.lc, com.bytedance.sdk.component.adexpress.dynamic.Zd
    public void setTime(CharSequence charSequence, int i, int i2, boolean z) {
    }

    @Override // com.bytedance.sdk.openadsdk.core.ypP.Zd.lc, com.bytedance.adsdk.ugeno.core.ypP
    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, String str, NP.EW ew) {
        int i = 6;
        boolean z = true;
        if (this.dZO == null || ew == null) {
            return;
        }
        String NP = ew.NP();
        NP.hashCode();
        char c = 65535;
        switch (NP.hashCode()) {
            case -511324706:
                if (NP.equals("openPrivacy")) {
                    c = 0;
                    break;
                }
                break;
            case -55818203:
                if (NP.equals("pauseVideo")) {
                    c = 1;
                    break;
                }
                break;
            case 3532159:
                if (NP.equals(ActionType.SKIP)) {
                    c = 2;
                    break;
                }
                break;
            case 804386914:
                if (NP.equals("videoControl")) {
                    c = 3;
                    break;
                }
                break;
            case 951590323:
                if (NP.equals("convert")) {
                    c = 4;
                    break;
                }
                break;
            case 1151744482:
                if (NP.equals("muteVideo")) {
                    c = 5;
                    break;
                }
                break;
            case 1671642405:
                if (NP.equals("dislike")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                i = 7;
                break;
            case 1:
            case 3:
                i = 4;
                break;
            case 2:
                break;
            case 4:
                i = 2;
                break;
            case 5:
                i = 5;
                break;
            case 6:
                i = 3;
                break;
            default:
                i = 0;
                break;
        }
        int[] iArr = new int[2];
        int[] iArr2 = new int[2];
        WeakReference<View> weakReference = this.fg;
        if (weakReference != null) {
            int[] EW = jio.EW(weakReference.get());
            if (EW != null) {
                iArr = EW;
            }
            int[] lc = jio.lc(this.fg.get());
            if (lc != null) {
                iArr2 = lc;
            }
        }
        Wd.EW EW2 = new Wd.EW().Zd(this.ypP).lc(this.dms).NP(this.Wd).EW(this.Jjt).NP(this.Mw).EW(this.PS).lc(iArr[0]).Zd(iArr[1]).oA(iArr2[0]).bTk(iArr2[1]).EW(this.phC);
        if (str.equals("tap") && !this.UtC) {
            z = false;
        }
        this.dZO.EW(lcVar.seu(), i, EW2.EW(z).EW(lcVar.DF()).NP(false).EW());
    }
}
