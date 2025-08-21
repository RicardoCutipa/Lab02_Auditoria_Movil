package com.bytedance.sdk.component.adexpress.EW.NP;

import android.content.ContentValues;
import android.database.Cursor;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import com.bytedance.sdk.component.utils.ypP;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class bTk {
    public static int EW = 20;
    private static volatile bTk NP;
    private volatile ConcurrentHashMap<String, com.bytedance.sdk.component.adexpress.EW.lc.lc> oA;
    private final Object Zd = new Object();
    private AtomicBoolean bTk = new AtomicBoolean(false);
    private LruCache<String, com.bytedance.sdk.component.adexpress.EW.lc.NP> oIF = new LruCache<String, com.bytedance.sdk.component.adexpress.EW.lc.NP>(EW) { // from class: com.bytedance.sdk.component.adexpress.EW.NP.bTk.1
        @Override // android.util.LruCache
        /* renamed from: EW */
        public int sizeOf(String str, com.bytedance.sdk.component.adexpress.EW.lc.NP np) {
            return 1;
        }
    };
    private Set<String> lc = Collections.synchronizedSet(new HashSet());

    private bTk() {
    }

    public static void EW(int i) {
        EW = i;
    }

    private void Zd(String str) {
        LruCache<String, com.bytedance.sdk.component.adexpress.EW.lc.NP> lruCache;
        if (!TextUtils.isEmpty(str) && (lruCache = this.oIF) != null && lruCache.size() > 0) {
            synchronized (this.Zd) {
                this.oIF.remove(str);
            }
        }
    }

    public Set<String> NP(String str) {
        if (!TextUtils.isEmpty(str) && com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP() != null) {
            HashSet hashSet = new HashSet();
            Cursor EW2 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP().EW("template_diff_new", null, "rit=?", new String[]{str}, null, null, null);
            if (EW2 != null) {
                try {
                    try {
                        if (EW2.moveToFirst()) {
                            do {
                                hashSet.add(EW2.getString(EW2.getColumnIndex("id")));
                            } while (EW2.moveToNext());
                            return hashSet;
                        }
                    } catch (Exception e) {
                        Log.e("TmplDbHelper", "", e);
                    }
                } finally {
                    EW2.close();
                }
            }
        }
        return null;
    }

    public void lc(String str) {
        com.bytedance.sdk.component.adexpress.EW.lc.lc lcVar;
        try {
            if (this.oA == null || this.oA.isEmpty() || (lcVar = this.oA.get(str)) == null) {
                return;
            }
            if (!TextUtils.isEmpty(lcVar.EW()) && com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().bTk() != null) {
                com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().bTk();
            }
            this.oA.remove(str);
        } catch (Throwable unused) {
        }
    }

    public static bTk EW() {
        if (NP == null) {
            synchronized (bTk.class) {
                try {
                    if (NP == null) {
                        NP = new bTk();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    public static String lc() {
        return new StringBuilder("CREATE TABLE IF NOT EXISTS template_diff_new (_id INTEGER PRIMARY KEY AUTOINCREMENT,rit TEXT ,id TEXT UNIQUE,md5 TEXT ,url TEXT , data TEXT , version TEXT , update_time TEXT)").toString();
    }

    public com.bytedance.sdk.component.adexpress.EW.lc.NP EW(String str) {
        com.bytedance.sdk.component.adexpress.EW.lc.NP np;
        com.bytedance.sdk.component.adexpress.EW.lc.NP EW2;
        if (TextUtils.isEmpty(str) || com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP() == null) {
            return null;
        }
        synchronized (this.Zd) {
            np = this.oIF.get(String.valueOf(str));
        }
        if (np != null) {
            return np;
        }
        Cursor EW3 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP().EW("template_diff_new", null, "id=?", new String[]{str}, null, null, null);
        if (EW3 != null) {
            try {
                if (EW3.moveToFirst()) {
                    do {
                        String string = EW3.getString(EW3.getColumnIndex("rit"));
                        String string2 = EW3.getString(EW3.getColumnIndex("id"));
                        String string3 = EW3.getString(EW3.getColumnIndex("md5"));
                        String string4 = EW3.getString(EW3.getColumnIndex("url"));
                        String string5 = EW3.getString(EW3.getColumnIndex("data"));
                        String string6 = EW3.getString(EW3.getColumnIndex("version"));
                        EW2 = new com.bytedance.sdk.component.adexpress.EW.lc.NP().EW(string).NP(string2).lc(string3).Zd(string4).oA(string5).bTk(string6).EW(Long.valueOf(EW3.getLong(EW3.getColumnIndex("update_time"))));
                        synchronized (this.Zd) {
                            this.oIF.put(string2, EW2);
                        }
                        this.lc.add(string2);
                    } while (EW3.moveToNext());
                    return EW2;
                }
            } catch (Throwable th) {
                try {
                    ypP.EW("TmplDbHelper", "getTemplate error", th);
                } finally {
                    EW3.close();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public List<com.bytedance.sdk.component.adexpress.EW.lc.NP> NP() {
        if (com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP() == null) {
            return null;
        }
        boolean z = this.bTk.get();
        this.bTk.set(true);
        ArrayList arrayList = new ArrayList();
        Cursor EW2 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP().EW("template_diff_new", null, null, null, null, null, null);
        if (EW2 != null) {
            while (EW2.moveToNext()) {
                try {
                    String string = EW2.getString(EW2.getColumnIndex("rit"));
                    String string2 = EW2.getString(EW2.getColumnIndex("id"));
                    String string3 = EW2.getString(EW2.getColumnIndex("md5"));
                    String string4 = EW2.getString(EW2.getColumnIndex("url"));
                    String string5 = EW2.getString(EW2.getColumnIndex("data"));
                    String string6 = EW2.getString(EW2.getColumnIndex("version"));
                    arrayList.add(new com.bytedance.sdk.component.adexpress.EW.lc.NP().EW(string).NP(string2).lc(string3).Zd(string4).oA(string5).bTk(string6).EW(Long.valueOf(EW2.getLong(EW2.getColumnIndex("update_time")))));
                    synchronized (this.Zd) {
                        this.oIF.put(string2, arrayList.get(arrayList.size() - 1));
                    }
                    this.lc.add(string2);
                    if (!z && com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().bTk() != null) {
                        if (this.oA == null) {
                            this.oA = new ConcurrentHashMap<>();
                        }
                        if (string2 != null && !this.oA.contains(string2)) {
                            this.oA.put(string2, new com.bytedance.sdk.component.adexpress.EW.lc.lc(string, string2, string3));
                        }
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
        return arrayList;
    }

    public void EW(com.bytedance.sdk.component.adexpress.EW.lc.NP np, boolean z) {
        if (np == null || com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP() == null || TextUtils.isEmpty(np.NP())) {
            return;
        }
        Cursor EW2 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP().EW("template_diff_new", null, "id=?", new String[]{np.NP()}, null, null, null);
        boolean z2 = EW2 != null && EW2.getCount() > 0;
        if (EW2 != null) {
            try {
                r2 = EW2.moveToFirst() ? EW2.getString(EW2.getColumnIndex("rit")) : null;
                EW2.close();
            } catch (Throwable unused) {
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("rit", np.EW());
        contentValues.put("id", np.NP());
        contentValues.put("md5", np.lc());
        contentValues.put("url", np.Zd());
        contentValues.put("data", np.oA());
        contentValues.put("version", np.bTk());
        contentValues.put("update_time", np.oIF());
        if (z2) {
            com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP().EW("template_diff_new", contentValues, "id=?", new String[]{np.NP()});
        } else {
            com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP().EW("template_diff_new", contentValues);
        }
        synchronized (this.Zd) {
            this.oIF.put(np.NP(), np);
        }
        this.lc.add(np.NP());
        if (z) {
            return;
        }
        try {
            if (com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().bTk() == null) {
                return;
            }
            if (this.oA == null) {
                this.oA = new ConcurrentHashMap<>();
            }
            com.bytedance.sdk.component.adexpress.EW.lc.lc lcVar = new com.bytedance.sdk.component.adexpress.EW.lc.lc(np.EW(), np.NP(), np.lc());
            this.oA.put(np.NP(), lcVar);
            if (r2 != null) {
                com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().bTk();
                lcVar.NP();
            }
            com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().bTk();
            np.EW();
        } catch (Throwable unused2) {
        }
    }

    public void EW(Set<String> set) {
        if (set == null || set.isEmpty() || com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP() == null) {
            return;
        }
        String[] strArr = (String[]) set.toArray(new String[set.size()]);
        if (strArr.length > 0) {
            for (int i = 0; i < strArr.length; i++) {
                Zd(strArr[i]);
                com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().NP().EW("template_diff_new", "id=?", new String[]{strArr[i]});
                lc(strArr[i]);
            }
        }
    }
}
