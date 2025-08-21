package com.snaptube.premium.sites;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.sites.SiteInfo;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import o.da1;
import o.jd3;
import o.s60;
/* loaded from: classes4.dex */
public class a extends s60 {
    public a(Context context) {
        super(context, "sites.db", null, 2);
    }

    public static boolean o0(SpeeddialInfo speeddialInfo) {
        if (speeddialInfo != null && q0(speeddialInfo.url)) {
            return true;
        }
        return false;
    }

    public static boolean q0(String str) {
        if (str != null && str.startsWith("intent://app/adslist") && str.endsWith("appwall")) {
            return true;
        }
        return false;
    }

    private void t(SQLiteDatabase sQLiteDatabase) {
        r(sQLiteDatabase, "tbl_speeddial");
        o(sQLiteDatabase, "tbl_bookmark");
    }

    private void x(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
    }

    private void y(SQLiteDatabase sQLiteDatabase) {
        x(sQLiteDatabase, "tbl_speeddial");
        x(sQLiteDatabase, "tbl_bookmark");
    }

    public static /* synthetic */ int z0(Map map, SiteInfo siteInfo, SiteInfo siteInfo2) {
        int i;
        int i2 = Integer.MAX_VALUE;
        if (map.containsKey(siteInfo.getUrl())) {
            i = ((Integer) map.get(siteInfo.getUrl())).intValue();
        } else {
            i = Integer.MAX_VALUE;
        }
        if (map.containsKey(siteInfo2.getUrl())) {
            i2 = ((Integer) map.get(siteInfo2.getUrl())).intValue();
        }
        return Integer.compare(i, i2);
    }

    public final List A0(SQLiteDatabase sQLiteDatabase, String str, int... iArr) {
        da1 speeddialInfo;
        int length = iArr.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = String.valueOf(iArr[i]);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("type");
        sb.append("=?");
        for (int i2 = 0; i2 < length - 1; i2++) {
            sb.append(" or ");
            sb.append("type");
            sb.append("=?");
        }
        Cursor query = sQLiteDatabase.query(str, null, sb.toString(), strArr, null, null, "create_time ASC");
        ArrayList arrayList = new ArrayList(query.getCount());
        while (query.moveToNext()) {
            try {
                if (str.equals("tbl_bookmark")) {
                    speeddialInfo = new SiteInfo();
                } else if (str.equals("tbl_speeddial")) {
                    speeddialInfo = new SpeeddialInfo();
                } else {
                    throw new IllegalArgumentException("Illegal table name: " + str);
                }
                speeddialInfo.onReadFromDatabase(query);
                arrayList.add(speeddialInfo);
            } catch (Throwable th) {
                jd3.a(query);
                throw th;
            }
        }
        jd3.a(query);
        return arrayList;
    }

    public List B0() {
        return A0(getReadableDatabase(), "tbl_bookmark", 4, 2);
    }

    public List C0(String str, String[] strArr) {
        Cursor query = getWritableDatabase().query("tbl_speeddial", null, str, strArr, null, null, "position ASC");
        ArrayList arrayList = new ArrayList(query.getCount());
        while (query.moveToNext()) {
            try {
                SpeeddialInfo speeddialInfo = new SpeeddialInfo();
                speeddialInfo.onReadFromDatabase(query);
                if (!o0(speeddialInfo) || PhoenixApplication.B().m()) {
                    arrayList.add(speeddialInfo);
                }
            } catch (Throwable th) {
                jd3.a(query);
                throw th;
            }
        }
        jd3.a(query);
        if (E0(arrayList)) {
            return J0(arrayList);
        }
        return arrayList;
    }

    public List D0() {
        List A0 = A0(getReadableDatabase(), "tbl_bookmark", 1);
        K0(A0, C0("type IN (?,?,?)", new String[]{String.valueOf(2), String.valueOf(1), String.valueOf(5)}));
        return A0;
    }

    public final boolean E0(List list) {
        List c = SpeedDialUtil.c();
        if (list.size() < c.size()) {
            return true;
        }
        for (int i = 0; i < c.size(); i++) {
            if (!((SpeeddialInfo) c.get(i)).url.equals(((SpeeddialInfo) list.get(i)).url)) {
                return false;
            }
            ((SpeeddialInfo) list.get(i)).setPackageNameList(((SpeeddialInfo) c.get(i)).packageNameList);
        }
        return true;
    }

    public int F0(long j) {
        return u(getWritableDatabase(), "tbl_bookmark", j);
    }

    public int G0(String str) {
        return w(getWritableDatabase(), "tbl_bookmark", str);
    }

    public int H0(String str) {
        return w(getWritableDatabase(), "tbl_speeddial", str);
    }

    public final void I0() {
        List B0 = B0();
        while (!B0.isEmpty() && ((SiteInfo) B0.get(B0.size() - 1)).getType() == 4) {
            F0(((SiteInfo) B0.get(B0.size() - 1)).getId());
            B0.remove(B0.size() - 1);
        }
        for (int i = 0; i < B0.size() - 1; i++) {
            if (((SiteInfo) B0.get(i)).getType() == 4 && ((SiteInfo) B0.get(i + 1)).getType() == 4) {
                F0(((SiteInfo) B0.get(i)).getId());
                B0.remove(i);
            }
        }
    }

    public final List J0(List list) {
        if (list.size() <= 1) {
            return list;
        }
        SpeedDialUtil.n(list);
        return list;
    }

    public final void K0(List list, List list2) {
        final HashMap hashMap = new HashMap();
        for (int i = 0; i < list2.size(); i++) {
            hashMap.put(((SpeeddialInfo) list2.get(i)).getUrl(), Integer.valueOf(i));
        }
        Collections.sort(list, new Comparator() { // from class: o.od7
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int z0;
                z0 = com.snaptube.premium.sites.a.z0(hashMap, (SiteInfo) obj, (SiteInfo) obj2);
                return z0;
            }
        });
    }

    public void L0(List list) {
        S0("tbl_bookmark", list);
    }

    public final int M0(SQLiteDatabase sQLiteDatabase, String str, long j, ContentValues contentValues) {
        return sQLiteDatabase.update(str, contentValues, "_id=?", new String[]{String.valueOf(j)});
    }

    public final int N0(SQLiteDatabase sQLiteDatabase, String str, String str2, ContentValues contentValues) {
        return sQLiteDatabase.update(str, contentValues, "url=?", new String[]{String.valueOf(str2)});
    }

    public void O0(List list, String str) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        v(writableDatabase, "tbl_bookmark", 2);
        v(writableDatabase, "tbl_bookmark", 4);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            f(writableDatabase, (SiteInfo) it2.next());
        }
        Config.j5(str);
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
    }

    public void P0(List list) {
        S0("tbl_speeddial", list);
    }

    public void Q0(List list) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            SpeeddialInfo speeddialInfo = (SpeeddialInfo) it2.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put("position", Integer.valueOf(speeddialInfo.getPosition()));
            writableDatabase.update("tbl_speeddial", contentValues, "_id=?", new String[]{String.valueOf(speeddialInfo.getId())});
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
    }

    public final long R0(SQLiteDatabase sQLiteDatabase, String str, SpeeddialInfo speeddialInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(speeddialInfo.type));
        return N0(sQLiteDatabase, str, speeddialInfo.getUrl(), contentValues);
    }

    public final void S0(String str, List list) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        writableDatabase.beginTransaction();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            SiteInfo siteInfo = (SiteInfo) it2.next();
            ContentValues contentValues = new ContentValues();
            contentValues.put("small_icon_url", siteInfo.getSmallIconUrl());
            contentValues.put("large_icon_url", siteInfo.getLargeIconUrl());
            contentValues.put("background_color", siteInfo.getBackgroundColor());
            contentValues.put("foreground_color", siteInfo.getForegroundColor());
            contentValues.put(CampaignEx.JSON_KEY_TIMESTAMP, Long.valueOf(siteInfo.getTimestamp()));
            writableDatabase.update(str, contentValues, "url=?", new String[]{siteInfo.getUrl()});
        }
        writableDatabase.setTransactionSuccessful();
        writableDatabase.endTransaction();
    }

    public int U() {
        return m(getWritableDatabase(), "tbl_speeddial");
    }

    public void Y(SiteInfo siteInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", (Integer) 3);
        M0(getWritableDatabase(), "tbl_bookmark", siteInfo.getId(), contentValues);
        I0();
    }

    public final int Z(SQLiteDatabase sQLiteDatabase, String str, long j) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", (Integer) 5);
        return M0(getWritableDatabase(), str, j, contentValues);
    }

    public int d0(long j) {
        return Z(getWritableDatabase(), "tbl_speeddial", j);
    }

    public int e0(String str) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", (Integer) 5);
        return N0(getWritableDatabase(), "tbl_speeddial", str, contentValues);
    }

    public long f(SQLiteDatabase sQLiteDatabase, SiteInfo siteInfo) {
        if (r0(siteInfo.getUrl())) {
            return -1L;
        }
        return l0(sQLiteDatabase, "tbl_bookmark", siteInfo);
    }

    public long g(SQLiteDatabase sQLiteDatabase, SpeeddialInfo speeddialInfo) {
        if (x0(sQLiteDatabase, "tbl_speeddial", speeddialInfo.getUrl())) {
            return R0(sQLiteDatabase, "tbl_speeddial", speeddialInfo);
        }
        if (speeddialInfo.getPosition() != -1) {
            return n0(sQLiteDatabase, "tbl_speeddial", speeddialInfo);
        }
        Cursor query = sQLiteDatabase.query("tbl_speeddial", new String[]{"position"}, null, null, null, null, "position DESC", "1");
        try {
            if (query.moveToFirst()) {
                speeddialInfo.setPosition(query.getInt(query.getColumnIndexOrThrow("position")) + 1);
            } else {
                speeddialInfo.setPosition(0);
            }
            jd3.a(query);
            return n0(sQLiteDatabase, "tbl_speeddial", speeddialInfo);
        } catch (Throwable th) {
            jd3.a(query);
            throw th;
        }
    }

    public void g0(SpeeddialInfo speeddialInfo) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", (Integer) 3);
        M0(getWritableDatabase(), "tbl_speeddial", speeddialInfo.getId(), contentValues);
    }

    public void k(SQLiteDatabase sQLiteDatabase, List list) {
        sQLiteDatabase.beginTransaction();
        try {
            try {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    l(sQLiteDatabase, (SpeeddialInfo) it2.next());
                }
                sQLiteDatabase.setTransactionSuccessful();
            } catch (Exception e) {
                ProductionEnv.printStacktrace(e);
            }
            sQLiteDatabase.endTransaction();
        } catch (Throwable th) {
            sQLiteDatabase.endTransaction();
            throw th;
        }
    }

    public long l(SQLiteDatabase sQLiteDatabase, SpeeddialInfo speeddialInfo) {
        if (y0(speeddialInfo.getUrl())) {
            return -1L;
        }
        if (speeddialInfo.getPosition() != -1) {
            return n0(sQLiteDatabase, "tbl_speeddial", speeddialInfo);
        }
        Cursor query = sQLiteDatabase.query("tbl_speeddial", new String[]{"position"}, null, null, null, null, "position DESC", "1");
        try {
            if (query.moveToFirst()) {
                speeddialInfo.setPosition(query.getInt(query.getColumnIndexOrThrow("position")) + 1);
            } else {
                speeddialInfo.setPosition(0);
            }
            jd3.a(query);
            return n0(sQLiteDatabase, "tbl_speeddial", speeddialInfo);
        } catch (Throwable th) {
            jd3.a(query);
            throw th;
        }
    }

    public final long l0(SQLiteDatabase sQLiteDatabase, String str, SiteInfo siteInfo) {
        ContentValues contentValues = new ContentValues();
        siteInfo.onAddToDatabase(contentValues);
        return sQLiteDatabase.insert(str, null, contentValues);
    }

    public final int m(SQLiteDatabase sQLiteDatabase, String str) {
        String[] strArr = {String.valueOf(2), String.valueOf(1)};
        Cursor rawQuery = sQLiteDatabase.rawQuery("select count(*) from " + str + " where type=? or type=?", strArr);
        try {
            int i = 0;
            if (rawQuery.moveToFirst()) {
                i = rawQuery.getInt(0);
            }
            return i;
        } finally {
            jd3.a(rawQuery);
        }
    }

    public final long n0(SQLiteDatabase sQLiteDatabase, String str, SpeeddialInfo speeddialInfo) {
        ContentValues contentValues = new ContentValues();
        speeddialInfo.onAddToDatabase(contentValues);
        return sQLiteDatabase.insert(str, null, contentValues);
    }

    public final void o(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("CREATE TABLE " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,url TEXT,title TEXT,small_icon_url TEXT,large_icon_url TEXT,background_color TEXT,foreground_color TEXT,create_time INTEGER," + CampaignEx.JSON_KEY_TIMESTAMP + " INTEGER,type INTEGER,hot INTEGER)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        y(sQLiteDatabase);
        t(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onDowngrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        onCreate(sQLiteDatabase);
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i == 1 && i2 > 1) {
            sQLiteDatabase.execSQL("ALTER TABLE tbl_speeddial ADD COLUMN hot INTEGER");
            sQLiteDatabase.execSQL("ALTER TABLE tbl_bookmark ADD COLUMN hot INTEGER");
        }
    }

    public final void r(SQLiteDatabase sQLiteDatabase, String str) {
        sQLiteDatabase.execSQL("CREATE TABLE " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,url TEXT,title TEXT,small_icon_url TEXT,large_icon_url TEXT,background_color TEXT,foreground_color TEXT,create_time INTEGER," + CampaignEx.JSON_KEY_TIMESTAMP + " INTEGER,type INTEGER,position INTEGER,hot INTEGER)");
    }

    public boolean r0(String str) {
        return w0(getReadableDatabase(), "tbl_bookmark", str);
    }

    public final int u(SQLiteDatabase sQLiteDatabase, String str, long j) {
        return sQLiteDatabase.delete(str, "_id=?", new String[]{String.valueOf(j)});
    }

    public final void v(SQLiteDatabase sQLiteDatabase, String str, int i) {
        sQLiteDatabase.delete(str, "type=?", new String[]{String.valueOf(i)});
    }

    public final int w(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        return sQLiteDatabase.delete(str, "url=?", new String[]{str2});
    }

    public final boolean w0(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        Cursor query = sQLiteDatabase.query(str, null, "url=? and type IN (?,?)", new String[]{str2, String.valueOf(2), String.valueOf(1)}, null, null, null, "1");
        boolean moveToFirst = query.moveToFirst();
        query.close();
        return moveToFirst;
    }

    public final boolean x0(SQLiteDatabase sQLiteDatabase, String str, String str2) {
        Cursor query = sQLiteDatabase.query(str, null, "url=? and type IN (?,?,?)", new String[]{str2, String.valueOf(2), String.valueOf(1), String.valueOf(5)}, null, null, null, "1");
        boolean moveToFirst = query.moveToFirst();
        query.close();
        return moveToFirst;
    }

    public boolean y0(String str) {
        return w0(getReadableDatabase(), "tbl_speeddial", str);
    }
}
