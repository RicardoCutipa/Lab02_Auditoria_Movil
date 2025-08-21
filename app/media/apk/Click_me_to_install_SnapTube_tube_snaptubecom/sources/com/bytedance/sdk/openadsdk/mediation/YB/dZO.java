package com.bytedance.sdk.openadsdk.mediation.YB;

import android.text.TextUtils;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class dZO {
    private static boolean EW = false;
    private static boolean NP = false;

    public static List<String> EW() {
        Field[] declaredFields = com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA.class.getDeclaredFields();
        if (declaredFields == null || declaredFields.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!TextUtils.isEmpty(field.getName()) && !Modifier.isFinal(field.getModifiers())) {
                arrayList.add(field.getName());
            }
        }
        arrayList.remove("mTotalWaterFallCount");
        arrayList.remove("mWaterFallConfigList");
        arrayList.remove("mWaterFallConfMap");
        arrayList.remove("mTotalLoadLevelCount");
        arrayList.remove("mCurrentCommonAdMaxCpm");
        arrayList.remove("mLoadSortLevelList");
        arrayList.remove("hasServerBidding");
        arrayList.remove("hasClientOrMultiLevel");
        arrayList.remove("mRitInfoJson");
        return arrayList;
    }

    public static void NP(List<String> list, String str) {
    }

    public static List<String> NP() {
        Field[] declaredFields = com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt.class.getDeclaredFields();
        if (declaredFields == null || declaredFields.length == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Field field : declaredFields) {
            if (!TextUtils.isEmpty(field.getName()) && !Modifier.isFinal(field.getModifiers())) {
                arrayList.add(field.getName());
            }
        }
        arrayList.remove("mServerBiddingWinner");
        return arrayList;
    }

    public static void EW(List<String> list, String str) {
        if (list == null || TextUtils.isEmpty(str)) {
            return;
        }
        list.remove(str);
    }
}
