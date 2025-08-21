package com.bytedance.sdk.component.adexpress.dynamic.lc;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
/* loaded from: classes.dex */
public class AJB {
    public static oIF EW(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.oA oAVar, com.bytedance.sdk.component.adexpress.dynamic.Zd.oIF oif, com.bytedance.sdk.component.adexpress.dynamic.Zd.AJB ajb, com.bytedance.sdk.component.adexpress.NP.dms dmsVar) {
        oIF duVar;
        String str = null;
        if (context == null || oAVar == null || oif == null) {
            return null;
        }
        String kso = oif.kso();
        String fH = dmsVar.fH();
        kso.hashCode();
        char c = 65535;
        switch (kso.hashCode()) {
            case 48:
                if (kso.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) {
                    c = 0;
                    break;
                }
                break;
            case 49:
                if (kso.equals("1")) {
                    c = 1;
                    break;
                }
                break;
            case 50:
                if (kso.equals(MBridgeConstans.API_REUQEST_CATEGORY_APP)) {
                    c = 2;
                    break;
                }
                break;
            case 53:
                if (kso.equals(CampaignEx.CLICKMODE_ON)) {
                    c = 3;
                    break;
                }
                break;
            case 54:
                if (kso.equals("6")) {
                    c = 4;
                    break;
                }
                break;
            case 55:
                if (kso.equals("7")) {
                    c = 5;
                    break;
                }
                break;
            case 56:
                if (kso.equals("8")) {
                    c = 6;
                    break;
                }
                break;
            case 57:
                if (kso.equals(DbParams.GZIP_DATA_ENCRYPT)) {
                    c = 7;
                    break;
                }
                break;
            case 1567:
                if (kso.equals("10")) {
                    c = '\b';
                    break;
                }
                break;
            case 1568:
                if (kso.equals("11")) {
                    c = '\t';
                    break;
                }
                break;
            case 1569:
                if (kso.equals("12")) {
                    c = '\n';
                    break;
                }
                break;
            case 1570:
                if (kso.equals("13")) {
                    c = 11;
                    break;
                }
                break;
            case 1571:
                if (kso.equals("14")) {
                    c = '\f';
                    break;
                }
                break;
            case 1573:
                if (kso.equals("16")) {
                    c = '\r';
                    break;
                }
                break;
            case 1574:
                if (kso.equals("17")) {
                    c = 14;
                    break;
                }
                break;
            case 1575:
                if (kso.equals("18")) {
                    c = 15;
                    break;
                }
                break;
            case 1598:
                if (kso.equals("20")) {
                    c = 16;
                    break;
                }
                break;
            case 1600:
                if (kso.equals("22")) {
                    c = 17;
                    break;
                }
                break;
            case 1601:
                if (kso.equals("23")) {
                    c = 18;
                    break;
                }
                break;
            case 1602:
                if (kso.equals("24")) {
                    c = 19;
                    break;
                }
                break;
            case 1603:
                if (kso.equals("25")) {
                    c = 20;
                    break;
                }
                break;
            case 1607:
                if (kso.equals("29")) {
                    c = 21;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return new oA(context, oAVar, oif);
            case 1:
                return new lc(context, oAVar, oif);
            case 2:
                return new NP(context, oAVar, oif);
            case 3:
                if (oif.ktR() == 1) {
                    return new PS(context, oAVar, oif, oif.OfG());
                }
                return new Mw(context, oAVar, oif);
            case 4:
            case '\t':
                return new Wd(context, oAVar, oif);
            case 5:
            case '\f':
                return new ypP(context, oAVar, oif);
            case 6:
                return new dms(context, oAVar, oif);
            case 7:
            case '\r':
                return new Jjt(context, oAVar, oif, kso, ajb.EW(), ajb.NP(), ajb.Zd(), ajb.oIF());
            case '\b':
                return new Zd(context, oAVar, oif);
            case '\n':
                return new Mw(context, oAVar, oif);
            case 11:
                return new PS(context, oAVar, oif);
            case 14:
            case 15:
                duVar = new du(context, oAVar, oif, kso, ajb);
                break;
            case 16:
                if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    duVar = new YB(context, oAVar, oif, fH + "static/lotties/glass-swipe/glass-swipe.json", "20");
                    break;
                } else {
                    if (!TextUtils.isEmpty(fH)) {
                        str = fH + "brush_mask.json";
                    }
                    duVar = new YB(context, oAVar, oif, str, "20");
                    break;
                }
            case 17:
                if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    duVar = new YB(context, oAVar, oif, fH + "static/lotties/202327swiper-up-star/index.json", "22");
                    break;
                } else {
                    return new UtC(context, oAVar, oif);
                }
            case 18:
                if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    duVar = new YB(context, oAVar, oif, fH + "static/lotties/202327swiper-up-star/click.json", "23");
                    break;
                } else {
                    return null;
                }
            case 19:
                if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    return new EW(context, oAVar, oif);
                }
                if (!TextUtils.isEmpty(fH)) {
                    str = fH + "swiper_up_star.json";
                }
                duVar = new YB(context, oAVar, oif, str, "24");
                break;
            case 20:
                if (com.bytedance.sdk.component.adexpress.Zd.NP()) {
                    duVar = new YB(context, oAVar, oif, fH + "static/lotties/gesture-slide.json", "25");
                    break;
                } else {
                    return null;
                }
            case 21:
                return new bTk(context, oAVar, oif, ajb.EW(), ajb.NP(), ajb.Zd(), ajb.oIF());
            default:
                return null;
        }
        return duVar;
    }
}
