package com.bytedance.sdk.openadsdk.core.ypP.EW;

import android.content.ContentValues;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.sdk.openadsdk.core.PS;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class lc {
    public static int EW = 20;
    private static volatile lc NP;
    private final Object lc = new Object();
    private final LruCache<String, EW> Zd = new LruCache<String, EW>(EW) { // from class: com.bytedance.sdk.openadsdk.core.ypP.EW.lc.1
        @Override // android.util.LruCache
        /* renamed from: EW */
        public int sizeOf(String str, EW ew) {
            return 1;
        }
    };

    private lc() {
    }

    public static lc EW() {
        if (NP == null) {
            synchronized (lc.class) {
                try {
                    if (NP == null) {
                        NP = new lc();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    public static String Zd() {
        return "ALTER TABLE ugen_template ADD COLUMN rit TEXT ";
    }

    public static String lc() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS ugen_template (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , rit TEXT , update_time TEXT)").toString();
    }

    public List<EW> NP() {
        ArrayList arrayList = new ArrayList();
        com.bytedance.sdk.openadsdk.multipro.aidl.lc lcVar = new com.bytedance.sdk.openadsdk.multipro.aidl.lc(com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW(), "ugen_template", null, null, null, null, null, null));
        try {
            if (lcVar.moveToFirst()) {
                do {
                    int columnIndex = lcVar.getColumnIndex("id");
                    int columnIndex2 = lcVar.getColumnIndex("md5");
                    int columnIndex3 = lcVar.getColumnIndex("url");
                    int columnIndex4 = lcVar.getColumnIndex("data");
                    int columnIndex5 = lcVar.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = lcVar.getColumnIndex("rit");
                        String string = columnIndex6 != -1 ? lcVar.getString(columnIndex6) : null;
                        String string2 = lcVar.getString(columnIndex);
                        String string3 = lcVar.getString(columnIndex2);
                        String string4 = lcVar.getString(columnIndex3);
                        EW EW2 = new EW().EW(string2).NP(string3).lc(string4).Zd(lcVar.getString(columnIndex4)).oA(string).EW(Long.valueOf(lcVar.getLong(columnIndex5)));
                        arrayList.add(EW2);
                        synchronized (this.lc) {
                            this.Zd.put(string2, EW2);
                        }
                    }
                } while (lcVar.moveToNext());
            }
        } finally {
            try {
                return arrayList;
            } finally {
            }
        }
        return arrayList;
    }

    public EW EW(String str, String str2) {
        EW ew;
        EW EW2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.lc) {
            ew = this.Zd.get(str);
        }
        if (ew != null) {
            if (TextUtils.equals(str2, ew.NP())) {
                return ew;
            }
            NP(str2);
            return null;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.lc lcVar = new com.bytedance.sdk.openadsdk.multipro.aidl.lc(com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW(), "ugen_template", null, "id=? AND md5=?", new String[]{str, str2}, null, null, null));
        try {
            if (lcVar.moveToFirst()) {
                do {
                    int columnIndex = lcVar.getColumnIndex("id");
                    int columnIndex2 = lcVar.getColumnIndex("md5");
                    int columnIndex3 = lcVar.getColumnIndex("url");
                    int columnIndex4 = lcVar.getColumnIndex("data");
                    int columnIndex5 = lcVar.getColumnIndex("update_time");
                    if (columnIndex != -1 && columnIndex2 != -1 && columnIndex3 != -1 && columnIndex5 != -1 && columnIndex4 != -1) {
                        int columnIndex6 = lcVar.getColumnIndex("rit");
                        String string = lcVar.getString(columnIndex);
                        String string2 = lcVar.getString(columnIndex2);
                        String string3 = lcVar.getString(columnIndex3);
                        String string4 = lcVar.getString(columnIndex4);
                        if (TextUtils.isEmpty(string4)) {
                            return null;
                        }
                        EW2 = new EW().EW(string).NP(string2).Zd(string4).lc(string3).oA(columnIndex6 != -1 ? lcVar.getString(columnIndex6) : null).EW(Long.valueOf(lcVar.getLong(columnIndex5)));
                        synchronized (this.lc) {
                            this.Zd.put(string, EW2);
                        }
                    }
                    return null;
                } while (lcVar.moveToNext());
                return EW2;
            }
        } finally {
            try {
                return null;
            } finally {
            }
        }
        return null;
    }

    private void NP(String str) {
        if (!TextUtils.isEmpty(str) && this.Zd.size() > 0) {
            synchronized (this.lc) {
                this.Zd.remove(str);
            }
        }
    }

    public void EW(EW ew) {
        if (ew == null || TextUtils.isEmpty(ew.EW())) {
            return;
        }
        com.bytedance.sdk.openadsdk.multipro.aidl.lc lcVar = new com.bytedance.sdk.openadsdk.multipro.aidl.lc(com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW(), "ugen_template", null, "id=?", new String[]{ew.EW()}, null, null, null));
        boolean z = lcVar.getCount() > 0;
        try {
            lcVar.close();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", ew.EW());
            contentValues.put("md5", ew.NP());
            contentValues.put("url", ew.lc());
            contentValues.put("data", ew.oA());
            contentValues.put("rit", ew.bTk());
            contentValues.put("update_time", ew.Zd());
            if (z) {
                com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW(), "ugen_template", contentValues, "id=?", new String[]{ew.EW()});
            } else {
                com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW(), "ugen_template", contentValues);
            }
            synchronized (this.lc) {
                this.Zd.put(ew.EW(), ew);
            }
        } catch (Throwable unused) {
        }
    }

    public Set<EW> EW(String str) {
        EW ew;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashSet hashSet = new HashSet();
        com.bytedance.sdk.openadsdk.multipro.aidl.lc lcVar = new com.bytedance.sdk.openadsdk.multipro.aidl.lc(com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW(), "ugen_template", null, "rit=?", new String[]{str}, null, null, null));
        try {
            if (lcVar.moveToFirst()) {
                do {
                    int columnIndex = lcVar.getColumnIndex("id");
                    if (columnIndex != -1) {
                        String string = lcVar.getString(columnIndex);
                        if (!TextUtils.isEmpty(string)) {
                            synchronized (this.lc) {
                                ew = this.Zd.get(string);
                            }
                            if (ew != null) {
                                hashSet.add(ew);
                            } else {
                                EW ew2 = new EW();
                                int columnIndex2 = lcVar.getColumnIndex("data");
                                if (columnIndex2 != -1) {
                                    String string2 = lcVar.getString(columnIndex2);
                                    if (!TextUtils.isEmpty(string2)) {
                                        ew2.Zd(string2);
                                        ew2.EW(string);
                                        ew2.oA(str);
                                        int columnIndex3 = lcVar.getColumnIndex("md5");
                                        int columnIndex4 = lcVar.getColumnIndex("url");
                                        int columnIndex5 = lcVar.getColumnIndex("update_time");
                                        if (columnIndex3 != -1) {
                                            ew2.NP(lcVar.getString(columnIndex3));
                                        }
                                        if (columnIndex4 != -1) {
                                            ew2.lc(lcVar.getString(columnIndex4));
                                        }
                                        if (columnIndex5 != -1) {
                                            ew2.EW(Long.valueOf(lcVar.getLong(columnIndex5)));
                                        }
                                        hashSet.add(ew2);
                                        synchronized (this.lc) {
                                            this.Zd.put(string, ew2);
                                        }
                                    }
                                }
                            }
                        }
                    }
                } while (lcVar.moveToNext());
            }
        } finally {
            try {
                return hashSet;
            } finally {
            }
        }
        return hashSet;
    }

    public void EW(Set<String> set) {
        if (set == null || set.isEmpty()) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (String str : strArr) {
                NP(str);
                com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW(), "ugen_template", "id=?", new String[]{str});
            }
        }
    }
}
