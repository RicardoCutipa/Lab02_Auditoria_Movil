package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes3.dex */
public class l extends a<com.mbridge.msdk.foundation.entity.h> {
    private static l a;

    private l(g gVar) {
        super(gVar);
    }

    public static l a(g gVar) {
        if (a == null) {
            synchronized (l.class) {
                try {
                    if (a == null) {
                        a = new l(gVar);
                    }
                } finally {
                }
            }
        }
        return a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
        if (r1 != null) goto L11;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0029, code lost:
        if (r1 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized int a() {
        /*
            r4 = this;
            monitor-enter(r4)
            r0 = 0
            r1 = 0
            java.lang.String r2 = "select count(*) from load_stat"
            android.database.sqlite.SQLiteDatabase r3 = r4.getReadableDatabase()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            android.database.Cursor r1 = r3.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            if (r1 == 0) goto L1e
            boolean r2 = r1.moveToFirst()     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            if (r2 == 0) goto L1e
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L1a java.lang.Exception -> L1c
            goto L1e
        L1a:
            r0 = move-exception
            goto L2e
        L1c:
            r2 = move-exception
            goto L26
        L1e:
            if (r1 == 0) goto L2c
        L20:
            r1.close()     // Catch: java.lang.Throwable -> L24
            goto L2c
        L24:
            r0 = move-exception
            goto L34
        L26:
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L1a
            if (r1 == 0) goto L2c
            goto L20
        L2c:
            monitor-exit(r4)
            return r0
        L2e:
            if (r1 == 0) goto L33
            r1.close()     // Catch: java.lang.Throwable -> L24
        L33:
            throw r0     // Catch: java.lang.Throwable -> L24
        L34:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L24
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.l.a():int");
    }

    public final synchronized void a(com.mbridge.msdk.foundation.entity.h hVar) {
        if (getWritableDatabase() == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(SiteExtractLog.INFO_TIME, hVar.b());
        contentValues.put(CampaignEx.JSON_KEY_AD_SOURCE_ID, Integer.valueOf(hVar.a()));
        contentValues.put("adNum", Integer.valueOf(hVar.c()));
        contentValues.put(CampaignEx.JSON_KEY_CAMPAIGN_UNITID, hVar.d());
        contentValues.put("fb", Integer.valueOf(hVar.e()));
        contentValues.put(CampaignEx.JSON_KEY_HB, Integer.valueOf(hVar.h()));
        contentValues.put(PubnativeInsightCrashModel.ERROR_TIMEOUT, Integer.valueOf(hVar.i()));
        contentValues.put("network_type", Integer.valueOf(hVar.g()));
        contentValues.put("network_type_str", hVar.f());
        getWritableDatabase().insert("load_stat", null, contentValues);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r1v6, types: [java.util.List<com.mbridge.msdk.foundation.entity.h>] */
    public final synchronized List<com.mbridge.msdk.foundation.entity.h> a(int i) {
        ArrayList arrayList;
        ArrayList arrayList2;
        arrayList = 0;
        arrayList = 0;
        arrayList = 0;
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = getReadableDatabase().rawQuery("select * from load_stat LIMIT " + i, null);
                if (rawQuery != null) {
                    try {
                        try {
                            if (rawQuery.getCount() > 0) {
                                arrayList2 = new ArrayList();
                                int i2 = 0;
                                while (rawQuery.moveToNext() && i2 < i) {
                                    try {
                                        i2++;
                                        int i3 = rawQuery.getInt(rawQuery.getColumnIndex(CampaignEx.JSON_KEY_AD_SOURCE_ID));
                                        String string = rawQuery.getString(rawQuery.getColumnIndex(SiteExtractLog.INFO_TIME));
                                        int i4 = rawQuery.getInt(rawQuery.getColumnIndex("adNum"));
                                        String string2 = rawQuery.getString(rawQuery.getColumnIndex(CampaignEx.JSON_KEY_CAMPAIGN_UNITID));
                                        int i5 = rawQuery.getInt(rawQuery.getColumnIndex("fb"));
                                        int i6 = rawQuery.getInt(rawQuery.getColumnIndex(PubnativeInsightCrashModel.ERROR_TIMEOUT));
                                        int i7 = rawQuery.getInt(rawQuery.getColumnIndex("network_type"));
                                        String string3 = rawQuery.getString(rawQuery.getColumnIndex("network_type_str"));
                                        int i8 = rawQuery.getInt(rawQuery.getColumnIndex(CampaignEx.JSON_KEY_HB));
                                        com.mbridge.msdk.foundation.entity.h hVar = new com.mbridge.msdk.foundation.entity.h(i3, string, i4, string2, i5, i6, i7);
                                        hVar.c(string3);
                                        hVar.c(i8);
                                        arrayList2.add(hVar);
                                        int i9 = rawQuery.getInt(rawQuery.getColumnIndex("id"));
                                        if (getWritableDatabase() != null) {
                                            getWritableDatabase().delete("load_stat", "id = ?", new String[]{i9 + ""});
                                        }
                                    } catch (Exception e) {
                                        e = e;
                                        cursor = rawQuery;
                                        e.printStackTrace();
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        arrayList = arrayList2;
                                        return arrayList;
                                    }
                                }
                                arrayList = arrayList2;
                            }
                        } catch (Throwable th) {
                            th = th;
                            arrayList = rawQuery;
                            if (arrayList != 0) {
                                arrayList.close();
                            }
                            throw th;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        arrayList2 = null;
                    }
                }
                if (rawQuery != null) {
                    rawQuery.close();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e3) {
            e = e3;
            arrayList2 = null;
        }
        return arrayList;
    }
}
