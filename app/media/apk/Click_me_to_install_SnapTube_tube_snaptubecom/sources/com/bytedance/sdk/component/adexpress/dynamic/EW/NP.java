package com.bytedance.sdk.component.adexpress.dynamic.EW;

import android.content.Context;
import com.bytedance.sdk.component.adexpress.NP.dms;
import com.bytedance.sdk.component.adexpress.Zd;
import com.bytedance.sdk.component.adexpress.dynamic.Zd.dZO;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.AJB;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DF;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.DynamicRootView;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Jjt;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.KW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MP;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.MsH;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Mw;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.PS;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.PVN;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.UtC;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Wd;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.XiW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.YB;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.bTk;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.fH;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.fg;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.lc;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.nY;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oIF;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.phC;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rHn;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.rkJ;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.seu;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.xW;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.ypP;
/* loaded from: classes.dex */
public class NP {
    public static oA EW(Context context, DynamicRootView dynamicRootView, dZO dzo) {
        dms renderRequest;
        if (context == null || dynamicRootView == null || dzo == null || dzo.AJB() == null) {
            return null;
        }
        switch (dzo.AJB().EW()) {
            case -1:
                return new DF(context, dynamicRootView, dzo);
            case 0:
                return new XiW(context, dynamicRootView, dzo);
            case 1:
                return new YB(context, dynamicRootView, dzo);
            case 2:
                return new oIF(context, dynamicRootView, dzo);
            case 3:
                return new seu(context, dynamicRootView, dzo);
            case 4:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.dms(context, dynamicRootView, dzo);
            case 5:
                return new Wd(context, dynamicRootView, dzo);
            case 6:
            case 9:
            case 17:
                return new bTk(context, dynamicRootView, dzo);
            case 7:
                return new xW(context, dynamicRootView, dzo);
            case 8:
                return new UtC(context, dynamicRootView, dzo);
            case 10:
                return new Mw(context, dynamicRootView, dzo);
            case 11:
                return new rkJ(context, dynamicRootView, dzo);
            case 12:
                return new AJB(context, dynamicRootView, dzo);
            case 13:
                return new PVN(context, dynamicRootView, dzo);
            case 14:
                return new MsH(context, dynamicRootView, dzo);
            case 15:
                if (Zd.NP()) {
                    return new KW(context, dynamicRootView, dzo);
                }
                return new nY(context, dynamicRootView, dzo);
            case 16:
                return new YB(context, dynamicRootView, dzo);
            case 18:
                return new fH(context, dynamicRootView, dzo);
            case 19:
                return new rHn(context, dynamicRootView, dzo);
            case 20:
                return new fg(context, dynamicRootView, dzo);
            case 21:
                return new phC(context, dynamicRootView, dzo);
            case 22:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.dZO(context, dynamicRootView, dzo);
            case 23:
                return new PS(context, dynamicRootView, dzo);
            case 24:
                return new com.bytedance.sdk.component.adexpress.dynamic.dynamicview.Zd(context, dynamicRootView, dzo);
            case 25:
                return new ypP(context, dynamicRootView, dzo);
            case 26:
                if ("vertical".equals(dzo.AJB().oA().Prr())) {
                    return new MP(context, dynamicRootView, dzo);
                }
                return new lc(context, dynamicRootView, dzo);
            case 27:
                return new nY(context, dynamicRootView, dzo);
            case 28:
                if (!Zd.NP() || (renderRequest = dynamicRootView.getRenderRequest()) == null) {
                    return null;
                }
                return new Jjt(context, dynamicRootView, dzo, renderRequest.fH());
            default:
                return null;
        }
    }
}
