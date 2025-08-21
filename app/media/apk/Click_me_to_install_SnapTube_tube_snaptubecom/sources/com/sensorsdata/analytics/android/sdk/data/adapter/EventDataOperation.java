package com.sensorsdata.analytics.android.sdk.data.adapter;

import android.content.ContentValues;
import android.content.Context;
import android.net.Uri;
import com.sensorsdata.analytics.android.sdk.SALog;
import org.json.JSONObject;
/* loaded from: classes3.dex */
class EventDataOperation extends DataOperation {
    public EventDataOperation(Context context) {
        super(context);
        this.TAG = "EventDataOperation";
    }

    @Override // com.sensorsdata.analytics.android.sdk.data.adapter.DataOperation
    public void deleteData(Uri uri, String str) {
        super.deleteData(uri, str);
    }

    @Override // com.sensorsdata.analytics.android.sdk.data.adapter.DataOperation
    public int insertData(Uri uri, JSONObject jSONObject) {
        try {
            if (deleteDataLowMemory(uri) != 0) {
                return -2;
            }
            ContentValues contentValues = new ContentValues();
            contentValues.put("data", jSONObject.toString() + "\t" + jSONObject.toString().hashCode());
            contentValues.put(DbParams.KEY_CREATED_AT, Long.valueOf(System.currentTimeMillis()));
            this.contentResolver.insert(uri, contentValues);
            return 0;
        } catch (Throwable th) {
            SALog.i(this.TAG, th.getMessage());
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00aa A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ad  */
    @Override // com.sensorsdata.analytics.android.sdk.data.adapter.DataOperation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String[] queryData(android.net.Uri r8, int r9) {
        /*
            r7 = this;
            r0 = 0
            android.content.ContentResolver r1 = r7.contentResolver     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r2.<init>()     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r3 = "created_at ASC LIMIT "
            r2.append(r3)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r2.append(r9)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            java.lang.String r6 = r2.toString()     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            r3 = 0
            r4 = 0
            r5 = 0
            r2 = r8
            android.database.Cursor r8 = r1.query(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L8f android.database.sqlite.SQLiteException -> L91
            if (r8 == 0) goto L87
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L48
            r9.<init>()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L48
            java.lang.String r1 = ","
            java.lang.String r2 = "["
            r9.append(r2)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L48
            r2 = r0
        L2b:
            boolean r3 = r8.moveToNext()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L48
            if (r3 == 0) goto L82
            boolean r3 = r8.isLast()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L48
            if (r3 == 0) goto L4a
            java.lang.String r1 = "]"
            java.lang.String r2 = "_id"
            int r2 = r8.getColumnIndexOrThrow(r2)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L48
            java.lang.String r2 = r8.getString(r2)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L48
            goto L4a
        L44:
            r9 = move-exception
            r0 = r8
            goto Lab
        L48:
            r9 = move-exception
            goto L93
        L4a:
            java.lang.String r3 = "data"
            int r3 = r8.getColumnIndexOrThrow(r3)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            java.lang.String r3 = r8.getString(r3)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            java.lang.String r3 = r7.parseData(r3)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            if (r4 != 0) goto L2b
            int r4 = r3.length()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            int r4 = r4 + (-1)
            r5 = 0
            r9.append(r3, r5, r4)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            java.lang.String r3 = ",\"_flush_time\":"
            r9.append(r3)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            long r3 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            r9.append(r3)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            java.lang.String r3 = "}"
            r9.append(r3)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            r9.append(r1)     // Catch: java.lang.Throwable -> L44 java.lang.Exception -> L7d
            goto L2b
        L7d:
            r3 = move-exception
            com.sensorsdata.analytics.android.sdk.SALog.printStackTrace(r3)     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L48
            goto L2b
        L82:
            java.lang.String r9 = r9.toString()     // Catch: java.lang.Throwable -> L44 android.database.sqlite.SQLiteException -> L48
            goto L89
        L87:
            r9 = r0
            r2 = r9
        L89:
            if (r8 == 0) goto La1
            r8.close()
            goto La1
        L8f:
            r9 = move-exception
            goto Lab
        L91:
            r9 = move-exception
            r8 = r0
        L93:
            java.lang.String r1 = r7.TAG     // Catch: java.lang.Throwable -> L44
            java.lang.String r2 = "Could not pull records for SensorsData out of database events. Waiting to send."
            com.sensorsdata.analytics.android.sdk.SALog.i(r1, r2, r9)     // Catch: java.lang.Throwable -> L44
            if (r8 == 0) goto L9f
            r8.close()
        L9f:
            r9 = r0
            r2 = r9
        La1:
            if (r2 == 0) goto Laa
            java.lang.String r8 = "1"
            java.lang.String[] r8 = new java.lang.String[]{r2, r9, r8}
            return r8
        Laa:
            return r0
        Lab:
            if (r0 == 0) goto Lb0
            r0.close()
        Lb0:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.sensorsdata.analytics.android.sdk.data.adapter.EventDataOperation.queryData(android.net.Uri, int):java.lang.String[]");
    }

    @Override // com.sensorsdata.analytics.android.sdk.data.adapter.DataOperation
    public int insertData(Uri uri, ContentValues contentValues) {
        try {
            if (deleteDataLowMemory(uri) != 0) {
                return -2;
            }
            this.contentResolver.insert(uri, contentValues);
            return 0;
        } catch (Exception e) {
            SALog.printStackTrace(e);
            return 0;
        }
    }
}
