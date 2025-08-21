package com.bytedance.sdk.openadsdk.core.dZO;

import android.content.ContentValues;
import android.text.TextUtils;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Wd;
import com.bytedance.sdk.openadsdk.multipro.aidl.lc;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.vungle.ads.internal.signals.SignalManager;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class NP {
    private static volatile NP EW;

    public static NP EW() {
        if (EW == null) {
            synchronized (NP.class) {
                try {
                    if (EW == null) {
                        EW = new NP();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public List<Wd> EW(String str, int i) {
        String str2;
        ArrayList arrayList = new ArrayList();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i != -1) {
            str2 = String.valueOf(System.currentTimeMillis() - (i * SignalManager.TWENTY_FOUR_HOURS_MILLIS));
        } else {
            str2 = "-1";
        }
        String str3 = str2;
        String valueOf = String.valueOf(System.currentTimeMillis());
        lc lcVar = new lc(com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW(), "user_value", null, "rit_id=? AND (gen_time>=? AND gen_time<?)", new String[]{str, str3, valueOf}, null, null, null));
        try {
            int columnIndex = lcVar.getColumnIndex("rit_id");
            int columnIndex2 = lcVar.getColumnIndex("cpm");
            int columnIndex3 = lcVar.getColumnIndex("adn_name");
            int columnIndex4 = lcVar.getColumnIndex("adn_slot_id");
            int columnIndex5 = lcVar.getColumnIndex("gen_time");
            if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex4 != -1 && columnIndex5 != -1 && lcVar.moveToFirst()) {
                do {
                    arrayList.add(new Wd(lcVar.getString(columnIndex), lcVar.getString(columnIndex2), lcVar.getString(columnIndex3), lcVar.getString(columnIndex4), lcVar.getLong(columnIndex5)));
                } while (lcVar.moveToNext());
            }
        } catch (Throwable th) {
            try {
                ypP.EW("PAGMUserValueDBHelper", "getUserValue error", th);
            } finally {
                lcVar.close();
            }
        }
        EW(str, str3, valueOf);
        return arrayList;
    }

    public void EW(final Wd wd) {
        if (wd == null || TextUtils.isEmpty(wd.EW()) || TextUtils.isEmpty(wd.NP()) || TextUtils.isEmpty(wd.lc()) || TextUtils.isEmpty(wd.Zd())) {
            return;
        }
        MP.oIF().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dZO.NP.1
            @Override // java.lang.Runnable
            public void run() {
                ContentValues contentValues = new ContentValues();
                contentValues.put("rit_id", wd.EW());
                contentValues.put("cpm", wd.NP());
                contentValues.put("adn_name", wd.lc());
                contentValues.put("adn_slot_id", wd.Zd());
                contentValues.put("gen_time", Long.valueOf(wd.oA()));
                com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW(), "user_value", contentValues);
            }
        });
    }

    private void EW(final String str, final String str2, final String str3) {
        MP.oIF().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.dZO.NP.2
            @Override // java.lang.Runnable
            public void run() {
                com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW(), "user_value", "rit_id=? AND (gen_time<? OR gen_time>?)", new String[]{str, str2, str3});
            }
        });
    }
}
