package com.mbridge.msdk.foundation.db;

import android.content.ContentValues;
import android.database.Cursor;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.out.Campaign;
/* loaded from: classes3.dex */
public class i extends a<Campaign> {
    private static final String a = "com.mbridge.msdk.foundation.db.i";
    private static i b;

    private i(g gVar) {
        super(gVar);
    }

    public static i a(g gVar) {
        if (b == null) {
            synchronized (i.class) {
                try {
                    if (b == null) {
                        b = new i(gVar);
                    }
                } finally {
                }
            }
        }
        return b;
    }

    private synchronized boolean b(String str) {
        try {
            Cursor rawQuery = getReadableDatabase().rawQuery("SELECT play_time FROM dailyplaycap WHERE unit_id='" + str + "'", null);
            if (rawQuery != null && rawQuery.getCount() > 0) {
                rawQuery.close();
                return true;
            }
            if (rawQuery != null) {
                rawQuery.close();
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private synchronized void c(String str) {
        try {
        } catch (Throwable unused) {
            ad.c(a, "resetTimeAndTimestamp error");
        }
        if (getWritableDatabase() == null) {
            return;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("first_insert_timestamp", (Integer) 0);
        contentValues.put("play_time", (Integer) 0);
        getWritableDatabase().update("dailyplaycap", contentValues, "unit_id = '" + str + "'", null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00d0, code lost:
        if (r1 != null) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d2, code lost:
        r1.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00d9, code lost:
        if (r1 == null) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00dd, code lost:
        return;
     */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0078 A[Catch: all -> 0x006b, Exception -> 0x006f, TryCatch #7 {Exception -> 0x006f, all -> 0x006b, blocks: (B:14:0x003f, B:16:0x0045, B:18:0x0066, B:26:0x0078, B:27:0x0081), top: B:58:0x003f }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void a(java.lang.String r18) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.i.a(java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0063, code lost:
        if (r0 != null) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0065, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x007f, code lost:
        if (r0 == null) goto L20;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0082, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(java.lang.String r11, int r12) {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L59
            r2.<init>()     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = "SELECT * FROM dailyplaycap where unit_id ='"
            r2.append(r3)     // Catch: java.lang.Throwable -> L59
            r2.append(r11)     // Catch: java.lang.Throwable -> L59
            java.lang.String r3 = "'"
            r2.append(r3)     // Catch: java.lang.Throwable -> L59
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L59
            android.database.sqlite.SQLiteDatabase r3 = r10.getReadableDatabase()     // Catch: java.lang.Throwable -> L59
            android.database.Cursor r0 = r3.rawQuery(r2, r0)     // Catch: java.lang.Throwable -> L59
            if (r0 == 0) goto L63
            int r2 = r0.getCount()     // Catch: java.lang.Throwable -> L59
            if (r2 <= 0) goto L63
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L59
            if (r2 == 0) goto L63
            java.lang.String r2 = "first_insert_timestamp"
            int r2 = r0.getColumnIndex(r2)     // Catch: java.lang.Throwable -> L59
            long r2 = r0.getLong(r2)     // Catch: java.lang.Throwable -> L59
            java.lang.String r4 = "play_time"
            int r4 = r0.getColumnIndex(r4)     // Catch: java.lang.Throwable -> L59
            int r4 = r0.getInt(r4)     // Catch: java.lang.Throwable -> L59
            long r4 = (long) r4     // Catch: java.lang.Throwable -> L59
            r6 = 0
            int r8 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r8 == 0) goto L63
            long r6 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L59
            r8 = 86400000(0x5265c00, double:4.2687272E-316)
            long r6 = r6 - r8
            int r8 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r8 <= 0) goto L5b
            r10.c(r11)     // Catch: java.lang.Throwable -> L59
            goto L63
        L59:
            r11 = move-exception
            goto L69
        L5b:
            if (r12 <= 0) goto L63
            long r11 = (long) r12
            int r2 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r2 < 0) goto L63
            r1 = 1
        L63:
            if (r0 == 0) goto L82
        L65:
            r0.close()     // Catch: java.lang.Throwable -> L82
            goto L82
        L69:
            java.lang.String r12 = com.mbridge.msdk.foundation.db.i.a     // Catch: java.lang.Throwable -> L83
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L83
            r2.<init>()     // Catch: java.lang.Throwable -> L83
            java.lang.String r3 = "isOverCap is error"
            r2.append(r3)     // Catch: java.lang.Throwable -> L83
            r2.append(r11)     // Catch: java.lang.Throwable -> L83
            java.lang.String r11 = r2.toString()     // Catch: java.lang.Throwable -> L83
            com.mbridge.msdk.foundation.tools.ad.c(r12, r11)     // Catch: java.lang.Throwable -> L83
            if (r0 == 0) goto L82
            goto L65
        L82:
            return r1
        L83:
            r11 = move-exception
            if (r0 == 0) goto L89
            r0.close()     // Catch: java.lang.Throwable -> L89
        L89:
            throw r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.db.i.a(java.lang.String, int):boolean");
    }
}
