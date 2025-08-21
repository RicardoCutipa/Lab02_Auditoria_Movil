package com.bytedance.sdk.openadsdk.mediation.EW;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class NP {
    private static final Set<String> EW;

    static {
        HashSet hashSet = new HashSet();
        EW = hashSet;
        hashSet.add("com.bytedance.sdk.openadsdk.adapter.PangleMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.unity.UnityMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.ironsource.IronSourceMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.applovin.AppLovinMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.bigo.BigoMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.gam.GoogleAdManagerMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.dtexchange.DTExchangeMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.chartboost.ChartboostMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.line.LineMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.InmobiMediationAdapter");
        hashSet.add("com.bytedance.sdk.openadsdk.mediation.adapter.webeye.WebEyeMediationAdapter");
    }

    public static List<String> EW() {
        ArrayList arrayList = new ArrayList();
        arrayList.add("pangle");
        arrayList.add("admob");
        arrayList.add("unity");
        arrayList.add("applovin");
        arrayList.add("ironsource");
        arrayList.add("mintegral");
        arrayList.add("vungle");
        arrayList.add("bigo");
        arrayList.add("max");
        arrayList.add("gam");
        arrayList.add("dtexchange");
        arrayList.add("chartboost");
        arrayList.add("line");
        arrayList.add("inmobi");
        arrayList.add("webeye");
        return arrayList;
    }

    public static String EW(String str) {
        if ("pangle".equals(str)) {
            return "com.bytedance.sdk.openadsdk.adapter.PangleMediationAdapter";
        }
        if ("unity".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.unity.UnityMediationAdapter";
        }
        if ("admob".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.admob.AdMobMediationAdapter";
        }
        if ("applovin".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.applovin.AppLovinMediationAdapter";
        }
        if ("ironsource".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.ironsource.IronSourceMediationAdapter";
        }
        if ("mintegral".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.mintegral.MintegralMediationAdapter";
        }
        if ("vungle".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.vungle.VungleMediationAdapter";
        }
        if ("bigo".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.bigo.BigoMediationAdapter";
        }
        if ("gam".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.gam.GoogleAdManagerMediationAdapter";
        }
        if ("dtexchange".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.dtexchange.DTExchangeMediationAdapter";
        }
        if ("chartboost".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.chartboost.ChartboostMediationAdapter";
        }
        if ("line".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.line.LineMediationAdapter";
        }
        if ("inmobi".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.inmobi.InmobiMediationAdapter";
        }
        if ("webeye".equals(str)) {
            return "com.bytedance.sdk.openadsdk.mediation.adapter.webeye.WebEyeMediationAdapter";
        }
        return "";
    }
}
