package p1;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.bytedance.boost_multidex.Constants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import n1.q0;
import n1.s0;
import n1.s8;
import n1.u0;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
/* loaded from: classes.dex */
public final class d extends w6 {

    /* renamed from: g  reason: collision with root package name */
    public static final String[] f3482g = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};

    /* renamed from: h  reason: collision with root package name */
    public static final String[] f3483h = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};

    /* renamed from: i  reason: collision with root package name */
    public static final String[] f3484i = {"app_version", "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;"};

    /* renamed from: j  reason: collision with root package name */
    public static final String[] f3485j = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};

    /* renamed from: k  reason: collision with root package name */
    public static final String[] f3486k = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};

    /* renamed from: l  reason: collision with root package name */
    public static final String[] f3487l = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: m  reason: collision with root package name */
    public static final String[] f3488m = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};

    /* renamed from: n  reason: collision with root package name */
    public static final String[] f3489n = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    public final e e;

    /* renamed from: f  reason: collision with root package name */
    public final t6 f3490f;

    public d(v6 v6Var) {
        super(v6Var);
        this.f3490f = new t6(j());
        this.e = new e(this, l());
    }

    public static void L(ContentValues contentValues, Object obj) {
        a1.n.d("value");
        a1.n.g(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else if (obj instanceof Double) {
            contentValues.put("value", (Double) obj);
        } else {
            throw new IllegalArgumentException("Invalid value type");
        }
    }

    public final long A(String str, String[] strArr, long j6) {
        Cursor cursor = null;
        try {
            try {
                cursor = y().rawQuery(str, strArr);
                if (cursor.moveToFirst()) {
                    long j7 = cursor.getLong(0);
                    cursor.close();
                    return j7;
                }
                cursor.close();
                return j6;
            } catch (SQLiteException e) {
                k().f3767g.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long B(n1.u0 u0Var) {
        n();
        s();
        a1.n.d(u0Var.z1());
        byte[] j6 = u0Var.j();
        long y5 = v().y(j6);
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", u0Var.z1());
        contentValues.put("metadata_fingerprint", Long.valueOf(y5));
        contentValues.put("metadata", j6);
        try {
            y().insertWithOnConflict("raw_events_metadata", null, contentValues, 4);
            return y5;
        } catch (SQLiteException e) {
            k().f3767g.c("Error storing raw event metadata. appId", m3.x(u0Var.z1()), e);
            throw e;
        }
    }

    public final Object C(Cursor cursor, int i6) {
        int type = cursor.getType(i6);
        if (type != 0) {
            if (type != 1) {
                if (type != 2) {
                    if (type != 3) {
                        if (type != 4) {
                            k().f3767g.a(Integer.valueOf(type), "Loaded invalid unknown value type, ignoring it");
                            return null;
                        }
                        k().f3767g.b("Loaded invalid blob type value, ignoring it");
                        return null;
                    }
                    return cursor.getString(i6);
                }
                return Double.valueOf(cursor.getDouble(i6));
            }
            return Long.valueOf(cursor.getLong(i6));
        }
        k().f3767g.b("Loaded invalid null value from database");
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0055  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String D(long r5) {
        /*
            r4 = this;
            r4.n()
            r4.s()
            r0 = 0
            android.database.sqlite.SQLiteDatabase r1 = r4.y()     // Catch: java.lang.Throwable -> L3a android.database.sqlite.SQLiteException -> L3c
            java.lang.String r2 = "select app_id from apps where app_id in (select distinct app_id from raw_events) and config_fetched_time < ? order by failed_config_fetch_time limit 1;"
            r3 = 1
            java.lang.String[] r3 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L3a android.database.sqlite.SQLiteException -> L3c
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch: java.lang.Throwable -> L3a android.database.sqlite.SQLiteException -> L3c
            r6 = 0
            r3[r6] = r5     // Catch: java.lang.Throwable -> L3a android.database.sqlite.SQLiteException -> L3c
            android.database.Cursor r5 = r1.rawQuery(r2, r3)     // Catch: java.lang.Throwable -> L3a android.database.sqlite.SQLiteException -> L3c
            boolean r1 = r5.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L38 java.lang.Throwable -> L50
            if (r1 != 0) goto L30
            p1.m3 r6 = r4.k()     // Catch: android.database.sqlite.SQLiteException -> L38 java.lang.Throwable -> L50
            p1.o3 r6 = r6.f3775o     // Catch: android.database.sqlite.SQLiteException -> L38 java.lang.Throwable -> L50
            java.lang.String r1 = "No expired configs for apps with pending events"
            r6.b(r1)     // Catch: android.database.sqlite.SQLiteException -> L38 java.lang.Throwable -> L50
            r5.close()
            return r0
        L30:
            java.lang.String r6 = r5.getString(r6)     // Catch: android.database.sqlite.SQLiteException -> L38 java.lang.Throwable -> L50
            r5.close()
            return r6
        L38:
            r6 = move-exception
            goto L3f
        L3a:
            r5 = move-exception
            goto L53
        L3c:
            r5 = move-exception
            r6 = r5
            r5 = r0
        L3f:
            p1.m3 r1 = r4.k()     // Catch: java.lang.Throwable -> L50
            p1.o3 r1 = r1.f3767g     // Catch: java.lang.Throwable -> L50
            java.lang.String r2 = "Error selecting expired configs"
            r1.a(r6, r2)     // Catch: java.lang.Throwable -> L50
            if (r5 == 0) goto L4f
            r5.close()
        L4f:
            return r0
        L50:
            r6 = move-exception
            r0 = r5
            r5 = r6
        L53:
            if (r0 == 0) goto L58
            r0.close()
        L58:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.D(long):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList E(java.lang.String r14) {
        /*
            r13 = this;
            a1.n.d(r14)
            r13.n()
            r13.s()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            android.database.sqlite.SQLiteDatabase r2 = r13.y()     // Catch: java.lang.Throwable -> L7c android.database.sqlite.SQLiteException -> L7e
            java.lang.String r3 = "user_attributes"
            java.lang.String r4 = "name"
            java.lang.String r5 = "origin"
            java.lang.String r6 = "set_timestamp"
            java.lang.String r7 = "value"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5, r6, r7}     // Catch: java.lang.Throwable -> L7c android.database.sqlite.SQLiteException -> L7e
            java.lang.String r5 = "app_id=?"
            r11 = 1
            java.lang.String[] r6 = new java.lang.String[r11]     // Catch: java.lang.Throwable -> L7c android.database.sqlite.SQLiteException -> L7e
            r12 = 0
            r6[r12] = r14     // Catch: java.lang.Throwable -> L7c android.database.sqlite.SQLiteException -> L7e
            r7 = 0
            r8 = 0
            java.lang.String r9 = "rowid"
            java.lang.String r10 = "1000"
            android.database.Cursor r2 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L7c android.database.sqlite.SQLiteException -> L7e
            boolean r3 = r2.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            if (r3 != 0) goto L3d
            r2.close()
            return r0
        L3d:
            java.lang.String r7 = r2.getString(r12)     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            java.lang.String r3 = r2.getString(r11)     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            if (r3 != 0) goto L49
            java.lang.String r3 = ""
        L49:
            r6 = r3
            r3 = 2
            long r8 = r2.getLong(r3)     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            r3 = 3
            java.lang.Object r10 = r13.C(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            if (r10 != 0) goto L66
            p1.m3 r3 = r13.k()     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            p1.o3 r3 = r3.f3767g     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            java.lang.String r4 = "Read invalid user property value, ignoring it. appId"
            p1.q3 r5 = p1.m3.x(r14)     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            r3.a(r5, r4)     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            goto L70
        L66:
            p1.a7 r3 = new p1.a7     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            r4 = r3
            r5 = r14
            r4.<init>(r5, r6, r7, r8, r10)     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            r0.add(r3)     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
        L70:
            boolean r3 = r2.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L7a java.lang.Throwable -> L95
            if (r3 != 0) goto L3d
            r2.close()
            return r0
        L7a:
            r0 = move-exception
            goto L80
        L7c:
            r14 = move-exception
            goto L97
        L7e:
            r0 = move-exception
            r2 = r1
        L80:
            p1.m3 r3 = r13.k()     // Catch: java.lang.Throwable -> L95
            p1.o3 r3 = r3.f3767g     // Catch: java.lang.Throwable -> L95
            java.lang.String r4 = "Error querying user properties. appId"
            p1.q3 r14 = p1.m3.x(r14)     // Catch: java.lang.Throwable -> L95
            r3.c(r4, r14, r0)     // Catch: java.lang.Throwable -> L95
            if (r2 == 0) goto L94
            r2.close()
        L94:
            return r1
        L95:
            r14 = move-exception
            r1 = r2
        L97:
            if (r1 == 0) goto L9c
            r1.close()
        L9c:
            throw r14
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.E(java.lang.String):java.util.ArrayList");
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x008e, code lost:
        k().f3767g.a(1000, "Read more than the max allowed user properties, ignoring excess");
     */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.ArrayList F(java.lang.String r22, java.lang.String r23, java.lang.String r24) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.F(java.lang.String, java.lang.String, java.lang.String):java.util.ArrayList");
    }

    public final List<Pair<n1.u0, Long>> G(String str, int i6, int i7) {
        boolean z5;
        boolean z6;
        byte[] T;
        n();
        s();
        if (i6 > 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        a1.n.b(z5);
        if (i7 > 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        a1.n.b(z6);
        a1.n.d(str);
        Cursor cursor = null;
        try {
            try {
                Cursor query = y().query("queue", new String[]{"rowid", "data", "retry_count"}, "app_id=?", new String[]{str}, null, null, "rowid", String.valueOf(i6));
                if (!query.moveToFirst()) {
                    List<Pair<n1.u0, Long>> emptyList = Collections.emptyList();
                    query.close();
                    return emptyList;
                }
                ArrayList arrayList = new ArrayList();
                int i8 = 0;
                do {
                    long j6 = query.getLong(0);
                    try {
                        T = v().T(query.getBlob(1));
                    } catch (IOException e) {
                        k().f3767g.c("Failed to unzip queued bundle. appId", m3.x(str), e);
                    }
                    if (!arrayList.isEmpty() && T.length + i8 > i7) {
                        break;
                    }
                    try {
                        u0.a aVar = (u0.a) z6.H(n1.u0.s0(), T);
                        if (!query.isNull(2)) {
                            int i9 = query.getInt(2);
                            if (aVar.f2875c) {
                                aVar.k();
                                aVar.f2875c = false;
                            }
                            n1.u0.T0((n1.u0) aVar.f2874b, i9);
                        }
                        i8 += T.length;
                        arrayList.add(Pair.create((n1.u0) aVar.m(), Long.valueOf(j6)));
                    } catch (IOException e6) {
                        k().f3767g.c("Failed to merge queued bundle. appId", m3.x(str), e6);
                    }
                    if (!query.moveToNext()) {
                        break;
                    }
                } while (i8 <= i7);
                query.close();
                return arrayList;
            } catch (SQLiteException e7) {
                k().f3767g.c("Error querying bundles. appId", m3.x(str), e7);
                List<Pair<n1.u0, Long>> emptyList2 = Collections.emptyList();
                if (0 != 0) {
                    cursor.close();
                }
                return emptyList2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0050, code lost:
        k().f3767g.a(1000, "Read more than the max allowed conditional properties, ignoring extra");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<p1.n7> H(java.lang.String r25, java.lang.String[] r26) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.H(java.lang.String, java.lang.String[]):java.util.List");
    }

    public final c I(long j6, String str, long j7, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        a1.n.d(str);
        n();
        s();
        String[] strArr = {str};
        c cVar = new c();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase y5 = y();
                Cursor query = y5.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!query.moveToFirst()) {
                    k().f3770j.a(m3.x(str), "Not updating daily counts, app is not known. appId");
                    query.close();
                    return cVar;
                }
                if (query.getLong(0) == j6) {
                    cVar.f3457b = query.getLong(1);
                    cVar.f3456a = query.getLong(2);
                    cVar.f3458c = query.getLong(3);
                    cVar.f3459d = query.getLong(4);
                    cVar.e = query.getLong(5);
                }
                if (z5) {
                    cVar.f3457b += j7;
                }
                if (z6) {
                    cVar.f3456a += j7;
                }
                if (z7) {
                    cVar.f3458c += j7;
                }
                if (z8) {
                    cVar.f3459d += j7;
                }
                if (z9) {
                    cVar.e += j7;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j6));
                contentValues.put("daily_public_events_count", Long.valueOf(cVar.f3456a));
                contentValues.put("daily_events_count", Long.valueOf(cVar.f3457b));
                contentValues.put("daily_conversions_count", Long.valueOf(cVar.f3458c));
                contentValues.put("daily_error_events_count", Long.valueOf(cVar.f3459d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(cVar.e));
                y5.update("apps", contentValues, "app_id=?", strArr);
                query.close();
                return cVar;
            } catch (SQLiteException e) {
                k().f3767g.c("Error updating daily counts. appId", m3.x(str), e);
                if (0 != 0) {
                    cursor.close();
                }
                return cVar;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final c J(long j6, String str, boolean z5, boolean z6) {
        return I(j6, str, 1L, false, false, z5, false, z6);
    }

    /* JADX WARN: Not initialized variable reg: 14, insn: 0x0143: MOVE  (r18 I:??[OBJECT, ARRAY]) = (r14 I:??[OBJECT, ARRAY]), block:B:65:0x0143 */
    /* JADX WARN: Removed duplicated region for block: B:62:0x013e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p1.h K(java.lang.String r26, java.lang.String r27) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.K(java.lang.String, java.lang.String):p1.h");
    }

    public final void M(String str, Long l6, long j6, n1.q0 q0Var) {
        n();
        s();
        a1.n.g(q0Var);
        a1.n.d(str);
        a1.n.g(l6);
        byte[] j7 = q0Var.j();
        k().f3775o.c("Saving complex main event, appId, data size", o().w(str), Integer.valueOf(j7.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("event_id", l6);
        contentValues.put("children_to_process", Long.valueOf(j6));
        contentValues.put("main_event", j7);
        try {
            if (y().insertWithOnConflict("main_event_params", null, contentValues, 5) == -1) {
                k().f3767g.a(m3.x(str), "Failed to insert complex main event (got -1). appId");
            }
        } catch (SQLiteException e) {
            k().f3767g.c("Error storing complex main event. appId", m3.x(str), e);
        }
    }

    public final void N(List<Long> list) {
        n();
        s();
        a1.n.g(list);
        if (list.size() != 0) {
            if (!l().getDatabasePath("google_app_measurement.db").exists()) {
                return;
            }
            String join = TextUtils.join(",", list);
            StringBuilder sb = new StringBuilder(k3.e.c(join, 2));
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(k3.e.c(sb2, 80));
            sb3.append("SELECT COUNT(1) FROM queue WHERE rowid IN ");
            sb3.append(sb2);
            sb3.append(" AND retry_count =  2147483647 LIMIT 1");
            if (X(sb3.toString(), null) > 0) {
                k().f3770j.b("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                SQLiteDatabase y5 = y();
                StringBuilder sb4 = new StringBuilder(String.valueOf(sb2).length() + 127);
                sb4.append("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN ");
                sb4.append(sb2);
                sb4.append(" AND (retry_count IS NULL OR retry_count < 2147483647)");
                y5.execSQL(sb4.toString());
                return;
            } catch (SQLiteException e) {
                k().f3767g.a(e, "Error incrementing retry count. error");
                return;
            }
        }
        throw new IllegalArgumentException("Given Integer is zero");
    }

    public final void O(n1.u0 u0Var, boolean z5) {
        n();
        s();
        a1.n.d(u0Var.z1());
        if (u0Var.h1()) {
            m0();
            ((u1.a) j()).getClass();
            long currentTimeMillis = System.currentTimeMillis();
            if (u0Var.i1() < currentTimeMillis - m.D.a(null).longValue() || u0Var.i1() > m.D.a(null).longValue() + currentTimeMillis) {
                k().f3770j.d("Storing bundle outside of the max uploading time span. appId, now, timestamp", m3.x(u0Var.z1()), Long.valueOf(currentTimeMillis), Long.valueOf(u0Var.i1()));
            }
            try {
                byte[] U = v().U(u0Var.j());
                k().f3775o.a(Integer.valueOf(U.length), "Saving bundle, size");
                ContentValues contentValues = new ContentValues();
                contentValues.put("app_id", u0Var.z1());
                contentValues.put("bundle_end_timestamp", Long.valueOf(u0Var.i1()));
                contentValues.put("data", U);
                contentValues.put("has_realtime", Integer.valueOf(z5 ? 1 : 0));
                if (u0Var.f0()) {
                    contentValues.put("retry_count", Integer.valueOf(u0Var.n0()));
                }
                try {
                    if (y().insert("queue", null, contentValues) == -1) {
                        k().f3767g.a(m3.x(u0Var.z1()), "Failed to insert bundle (got -1). appId");
                        return;
                    }
                    return;
                } catch (SQLiteException e) {
                    k().f3767g.c("Error storing bundle. appId", m3.x(u0Var.z1()), e);
                    return;
                }
            } catch (IOException e6) {
                k().f3767g.c("Data loss. Failed to serialize bundle. appId", m3.x(u0Var.z1()), e6);
                return;
            }
        }
        throw new IllegalStateException();
    }

    public final void P(h hVar) {
        Long l6;
        a1.n.g(hVar);
        n();
        s();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", hVar.f3582a);
        contentValues.put("name", hVar.f3583b);
        contentValues.put("lifetime_count", Long.valueOf(hVar.f3584c));
        contentValues.put("current_bundle_count", Long.valueOf(hVar.f3585d));
        contentValues.put("last_fire_timestamp", Long.valueOf(hVar.f3586f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(hVar.f3587g));
        contentValues.put("last_bundled_day", hVar.f3588h);
        contentValues.put("last_sampled_complex_event_id", hVar.f3589i);
        contentValues.put("last_sampling_rate", hVar.f3590j);
        contentValues.put("current_session_count", Long.valueOf(hVar.e));
        Boolean bool = hVar.f3591k;
        if (bool != null && bool.booleanValue()) {
            l6 = 1L;
        } else {
            l6 = null;
        }
        contentValues.put("last_exempt_from_sampling", l6);
        try {
            if (y().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                k().f3767g.a(m3.x(hVar.f3582a), "Failed to insert/update event aggregates (got -1). appId");
            }
        } catch (SQLiteException e) {
            k().f3767g.c("Error storing event aggregates. appId", m3.x(hVar.f3582a), e);
        }
    }

    public final void Q(s3 s3Var) {
        n();
        s();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", s3Var.l());
        contentValues.put("app_instance_id", s3Var.p());
        contentValues.put("gmp_app_id", s3Var.s());
        s3Var.f3907a.i().n();
        contentValues.put("resettable_device_id_hash", s3Var.e);
        s3Var.f3907a.i().n();
        contentValues.put("last_bundle_index", Long.valueOf(s3Var.f3912g));
        s3Var.f3907a.i().n();
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(s3Var.f3913h));
        s3Var.f3907a.i().n();
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(s3Var.f3914i));
        contentValues.put("app_version", s3Var.F());
        s3Var.f3907a.i().n();
        contentValues.put("app_store", s3Var.f3917l);
        s3Var.f3907a.i().n();
        contentValues.put("gmp_version", Long.valueOf(s3Var.f3918m));
        s3Var.f3907a.i().n();
        contentValues.put("dev_cert_hash", Long.valueOf(s3Var.f3919n));
        s3Var.f3907a.i().n();
        contentValues.put("measurement_enabled", Boolean.valueOf(s3Var.f3920o));
        s3Var.f3907a.i().n();
        contentValues.put("day", Long.valueOf(s3Var.f3929x));
        s3Var.f3907a.i().n();
        contentValues.put("daily_public_events_count", Long.valueOf(s3Var.f3930y));
        s3Var.f3907a.i().n();
        contentValues.put("daily_events_count", Long.valueOf(s3Var.f3931z));
        s3Var.f3907a.i().n();
        contentValues.put("daily_conversions_count", Long.valueOf(s3Var.A));
        s3Var.f3907a.i().n();
        contentValues.put("config_fetched_time", Long.valueOf(s3Var.F));
        s3Var.f3907a.i().n();
        contentValues.put("failed_config_fetch_time", Long.valueOf(s3Var.G));
        contentValues.put("app_version_int", Long.valueOf(s3Var.G()));
        contentValues.put("firebase_instance_id", s3Var.D());
        s3Var.f3907a.i().n();
        contentValues.put("daily_error_events_count", Long.valueOf(s3Var.B));
        s3Var.f3907a.i().n();
        contentValues.put("daily_realtime_events_count", Long.valueOf(s3Var.C));
        s3Var.f3907a.i().n();
        contentValues.put("health_monitor_sample", s3Var.D);
        s3Var.f3907a.i().n();
        contentValues.put("android_id", Long.valueOf(s3Var.f3921p));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(s3Var.g()));
        s3Var.f3907a.i().n();
        contentValues.put("ssaid_reporting_enabled", Boolean.valueOf(s3Var.f3923r));
        contentValues.put("admob_app_id", s3Var.v());
        s3Var.f3907a.i().n();
        contentValues.put("dynamite_version", Long.valueOf(s3Var.f3926u));
        if (s3Var.h() != null) {
            if (s3Var.h().size() == 0) {
                k().f3770j.a(s3Var.l(), "Safelisted events should not be an empty list. appId");
            } else {
                contentValues.put("safelisted_events", TextUtils.join(",", s3Var.h()));
            }
        }
        s8.b();
        if (r().x(s3Var.l(), m.f3739o0)) {
            contentValues.put("ga_app_id", s3Var.y());
        }
        try {
            SQLiteDatabase y5 = y();
            if (y5.update("apps", contentValues, "app_id = ?", new String[]{s3Var.l()}) == 0 && y5.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                k().f3767g.a(m3.x(s3Var.l()), "Failed to insert/update app (got -1). appId");
            }
        } catch (SQLiteException e) {
            k().f3767g.c("Error storing app. appId", m3.x(s3Var.l()), e);
        }
    }

    public final boolean R(String str, int i6, n1.c0 c0Var) {
        Integer num;
        Boolean bool;
        s();
        n();
        a1.n.d(str);
        a1.n.g(c0Var);
        Integer num2 = null;
        if (TextUtils.isEmpty(c0Var.z())) {
            o3 o3Var = k().f3770j;
            q3 x5 = m3.x(str);
            Integer valueOf = Integer.valueOf(i6);
            if (c0Var.x()) {
                num2 = Integer.valueOf(c0Var.y());
            }
            o3Var.d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", x5, valueOf, String.valueOf(num2));
            return false;
        }
        byte[] j6 = c0Var.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i6));
        if (c0Var.x()) {
            num = Integer.valueOf(c0Var.y());
        } else {
            num = null;
        }
        contentValues.put("filter_id", num);
        contentValues.put("event_name", c0Var.z());
        if (c0Var.G()) {
            bool = Boolean.valueOf(c0Var.H());
        } else {
            bool = null;
        }
        contentValues.put("session_scoped", bool);
        contentValues.put("data", j6);
        try {
            if (y().insertWithOnConflict("event_filters", null, contentValues, 5) == -1) {
                k().f3767g.a(m3.x(str), "Failed to insert event filter (got -1). appId");
                return true;
            }
            return true;
        } catch (SQLiteException e) {
            k().f3767g.c("Error storing event filter. appId", m3.x(str), e);
            return false;
        }
    }

    public final boolean S(String str, int i6, n1.f0 f0Var) {
        Integer num;
        Boolean bool;
        s();
        n();
        a1.n.d(str);
        a1.n.g(f0Var);
        Integer num2 = null;
        if (TextUtils.isEmpty(f0Var.x())) {
            o3 o3Var = k().f3770j;
            q3 x5 = m3.x(str);
            Integer valueOf = Integer.valueOf(i6);
            if (f0Var.v()) {
                num2 = Integer.valueOf(f0Var.w());
            }
            o3Var.d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", x5, valueOf, String.valueOf(num2));
            return false;
        }
        byte[] j6 = f0Var.j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", str);
        contentValues.put("audience_id", Integer.valueOf(i6));
        if (f0Var.v()) {
            num = Integer.valueOf(f0Var.w());
        } else {
            num = null;
        }
        contentValues.put("filter_id", num);
        contentValues.put("property_name", f0Var.x());
        if (f0Var.B()) {
            bool = Boolean.valueOf(f0Var.C());
        } else {
            bool = null;
        }
        contentValues.put("session_scoped", bool);
        contentValues.put("data", j6);
        try {
            if (y().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                k().f3767g.a(m3.x(str), "Failed to insert property filter (got -1). appId");
                return false;
            }
            return true;
        } catch (SQLiteException e) {
            k().f3767g.c("Error storing property filter. appId", m3.x(str), e);
            return false;
        }
    }

    public final boolean T(i iVar, long j6, boolean z5) {
        n();
        s();
        a1.n.d(iVar.f3619a);
        q0.a M = n1.q0.M();
        long j7 = iVar.e;
        if (M.f2875c) {
            M.k();
            M.f2875c = false;
        }
        n1.q0.E(j7, (n1.q0) M.f2874b);
        j jVar = iVar.f3623f;
        jVar.getClass();
        for (String str : jVar.f3637a.keySet()) {
            s0.a O = n1.s0.O();
            O.p(str);
            Object obj = iVar.f3623f.f3637a.get(str);
            z6 v5 = v();
            v5.getClass();
            a1.n.g(obj);
            if (O.f2875c) {
                O.k();
                O.f2875c = false;
            }
            n1.s0.A((n1.s0) O.f2874b);
            if (O.f2875c) {
                O.k();
                O.f2875c = false;
            }
            n1.s0.C((n1.s0) O.f2874b);
            if (O.f2875c) {
                O.k();
                O.f2875c = false;
            }
            n1.s0.E((n1.s0) O.f2874b);
            if (O.f2875c) {
                O.k();
                O.f2875c = false;
            }
            n1.s0.H((n1.s0) O.f2874b);
            if (obj instanceof String) {
                O.q((String) obj);
            } else if (obj instanceof Long) {
                O.o(((Long) obj).longValue());
            } else if (obj instanceof Double) {
                O.n(((Double) obj).doubleValue());
            } else {
                n1.b7.b();
                if (v5.r().x(null, m.G0) && (obj instanceof Bundle[])) {
                    ArrayList E = z6.E((Bundle[]) obj);
                    if (O.f2875c) {
                        O.k();
                        O.f2875c = false;
                    }
                    n1.s0.x((n1.s0) O.f2874b, E);
                } else {
                    v5.k().f3767g.a(obj, "Ignoring invalid (type) event param value");
                }
            }
            M.p(O);
        }
        byte[] j8 = ((n1.q0) M.m()).j();
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", iVar.f3619a);
        contentValues.put("name", iVar.f3620b);
        contentValues.put(Constants.KEY_TIME_STAMP, Long.valueOf(iVar.f3622d));
        contentValues.put("metadata_fingerprint", Long.valueOf(j6));
        contentValues.put("data", j8);
        contentValues.put("realtime", Integer.valueOf(z5 ? 1 : 0));
        try {
            if (y().insert("raw_events", null, contentValues) == -1) {
                k().f3767g.a(m3.x(iVar.f3619a), "Failed to insert raw event (got -1). appId");
                return false;
            }
            return true;
        } catch (SQLiteException e) {
            k().f3767g.c("Error storing raw event. appId", m3.x(iVar.f3619a), e);
            return false;
        }
    }

    public final boolean U(a7 a7Var) {
        n();
        s();
        if (d0(a7Var.f3443a, a7Var.f3445c) == null) {
            if (c7.V(a7Var.f3445c)) {
                long X = X("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{a7Var.f3443a});
                o7 r6 = r();
                String str = a7Var.f3443a;
                r6.getClass();
                n1.v6.b();
                int i6 = 25;
                if (r6.x(null, m.K0)) {
                    i6 = Math.max(Math.min(r6.u(str, m.G), 100), 25);
                }
                if (X >= i6) {
                    return false;
                }
            } else if (!"_npa".equals(a7Var.f3445c) && X("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{a7Var.f3443a, a7Var.f3444b}) >= 25) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", a7Var.f3443a);
        contentValues.put("origin", a7Var.f3444b);
        contentValues.put("name", a7Var.f3445c);
        contentValues.put("set_timestamp", Long.valueOf(a7Var.f3446d));
        L(contentValues, a7Var.e);
        try {
            if (y().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                k().f3767g.a(m3.x(a7Var.f3443a), "Failed to insert/update user property (got -1). appId");
            }
        } catch (SQLiteException e) {
            k().f3767g.c("Error storing user property. appId", m3.x(a7Var.f3443a), e);
        }
        return true;
    }

    public final boolean V(n7 n7Var) {
        n();
        s();
        if (d0(n7Var.f3829a, n7Var.f3831c.f4071b) == null && X("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{n7Var.f3829a}) >= 1000) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("app_id", n7Var.f3829a);
        contentValues.put("origin", n7Var.f3830b);
        contentValues.put("name", n7Var.f3831c.f4071b);
        L(contentValues, n7Var.f3831c.h());
        contentValues.put("active", Boolean.valueOf(n7Var.e));
        contentValues.put("trigger_event_name", n7Var.f3833f);
        contentValues.put("trigger_timeout", Long.valueOf(n7Var.f3835h));
        p();
        contentValues.put("timed_out_event", c7.d0(n7Var.f3834g));
        contentValues.put("creation_timestamp", Long.valueOf(n7Var.f3832d));
        p();
        contentValues.put("triggered_event", c7.d0(n7Var.f3836i));
        contentValues.put("triggered_timestamp", Long.valueOf(n7Var.f3831c.f4072c));
        contentValues.put("time_to_live", Long.valueOf(n7Var.f3837j));
        p();
        contentValues.put("expired_event", c7.d0(n7Var.f3838k));
        try {
            if (y().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                k().f3767g.a(m3.x(n7Var.f3829a), "Failed to insert/update conditional user property (got -1)");
            }
        } catch (SQLiteException e) {
            k().f3767g.c("Error storing conditional user property", m3.x(n7Var.f3829a), e);
        }
        return true;
    }

    public final long W() {
        Cursor cursor = null;
        try {
            try {
                cursor = y().rawQuery("select rowid from raw_events order by rowid desc limit 1;", null);
                if (!cursor.moveToFirst()) {
                    cursor.close();
                    return -1L;
                }
                long j6 = cursor.getLong(0);
                cursor.close();
                return j6;
            } catch (SQLiteException e) {
                k().f3767g.a(e, "Error querying raw events");
                if (cursor != null) {
                    cursor.close();
                }
                return -1L;
            }
        } catch (Throwable th) {
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
    }

    public final long X(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor rawQuery = y().rawQuery(str, strArr);
                if (rawQuery.moveToFirst()) {
                    long j6 = rawQuery.getLong(0);
                    rawQuery.close();
                    return j6;
                }
                throw new SQLiteException("Database returned empty set");
            } catch (SQLiteException e) {
                k().f3767g.c("Database error", str, e);
                throw e;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    public final List<n7> Y(String str, String str2, String str3) {
        a1.n.d(str);
        n();
        s();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return H(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0189 A[Catch: SQLiteException -> 0x0297, all -> 0x02be, TryCatch #0 {SQLiteException -> 0x0297, blocks: (B:10:0x006d, B:12:0x00cc, B:17:0x00d6, B:21:0x00f3, B:25:0x0112, B:29:0x0131, B:33:0x0150, B:37:0x0178, B:41:0x018e, B:45:0x01b4, B:49:0x01d3, B:51:0x01ef, B:55:0x01fd, B:54:0x01f9, B:56:0x0200, B:58:0x0208, B:63:0x0212, B:65:0x021d, B:69:0x0225, B:73:0x023e, B:75:0x0249, B:76:0x025b, B:78:0x026a, B:79:0x0273, B:81:0x0284, B:72:0x023a, B:40:0x0189), top: B:103:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01d2  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01ef A[Catch: SQLiteException -> 0x0297, all -> 0x02be, TryCatch #0 {SQLiteException -> 0x0297, blocks: (B:10:0x006d, B:12:0x00cc, B:17:0x00d6, B:21:0x00f3, B:25:0x0112, B:29:0x0131, B:33:0x0150, B:37:0x0178, B:41:0x018e, B:45:0x01b4, B:49:0x01d3, B:51:0x01ef, B:55:0x01fd, B:54:0x01f9, B:56:0x0200, B:58:0x0208, B:63:0x0212, B:65:0x021d, B:69:0x0225, B:73:0x023e, B:75:0x0249, B:76:0x025b, B:78:0x026a, B:79:0x0273, B:81:0x0284, B:72:0x023a, B:40:0x0189), top: B:103:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x021d A[Catch: SQLiteException -> 0x0297, all -> 0x02be, TryCatch #0 {SQLiteException -> 0x0297, blocks: (B:10:0x006d, B:12:0x00cc, B:17:0x00d6, B:21:0x00f3, B:25:0x0112, B:29:0x0131, B:33:0x0150, B:37:0x0178, B:41:0x018e, B:45:0x01b4, B:49:0x01d3, B:51:0x01ef, B:55:0x01fd, B:54:0x01f9, B:56:0x0200, B:58:0x0208, B:63:0x0212, B:65:0x021d, B:69:0x0225, B:73:0x023e, B:75:0x0249, B:76:0x025b, B:78:0x026a, B:79:0x0273, B:81:0x0284, B:72:0x023a, B:40:0x0189), top: B:103:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x023a A[Catch: SQLiteException -> 0x0297, all -> 0x02be, TryCatch #0 {SQLiteException -> 0x0297, blocks: (B:10:0x006d, B:12:0x00cc, B:17:0x00d6, B:21:0x00f3, B:25:0x0112, B:29:0x0131, B:33:0x0150, B:37:0x0178, B:41:0x018e, B:45:0x01b4, B:49:0x01d3, B:51:0x01ef, B:55:0x01fd, B:54:0x01f9, B:56:0x0200, B:58:0x0208, B:63:0x0212, B:65:0x021d, B:69:0x0225, B:73:0x023e, B:75:0x0249, B:76:0x025b, B:78:0x026a, B:79:0x0273, B:81:0x0284, B:72:0x023a, B:40:0x0189), top: B:103:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0249 A[Catch: SQLiteException -> 0x0297, all -> 0x02be, TryCatch #0 {SQLiteException -> 0x0297, blocks: (B:10:0x006d, B:12:0x00cc, B:17:0x00d6, B:21:0x00f3, B:25:0x0112, B:29:0x0131, B:33:0x0150, B:37:0x0178, B:41:0x018e, B:45:0x01b4, B:49:0x01d3, B:51:0x01ef, B:55:0x01fd, B:54:0x01f9, B:56:0x0200, B:58:0x0208, B:63:0x0212, B:65:0x021d, B:69:0x0225, B:73:0x023e, B:75:0x0249, B:76:0x025b, B:78:0x026a, B:79:0x0273, B:81:0x0284, B:72:0x023a, B:40:0x0189), top: B:103:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x026a A[Catch: SQLiteException -> 0x0297, all -> 0x02be, TryCatch #0 {SQLiteException -> 0x0297, blocks: (B:10:0x006d, B:12:0x00cc, B:17:0x00d6, B:21:0x00f3, B:25:0x0112, B:29:0x0131, B:33:0x0150, B:37:0x0178, B:41:0x018e, B:45:0x01b4, B:49:0x01d3, B:51:0x01ef, B:55:0x01fd, B:54:0x01f9, B:56:0x0200, B:58:0x0208, B:63:0x0212, B:65:0x021d, B:69:0x0225, B:73:0x023e, B:75:0x0249, B:76:0x025b, B:78:0x026a, B:79:0x0273, B:81:0x0284, B:72:0x023a, B:40:0x0189), top: B:103:0x006d }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0284 A[Catch: SQLiteException -> 0x0297, all -> 0x02be, TRY_LEAVE, TryCatch #0 {SQLiteException -> 0x0297, blocks: (B:10:0x006d, B:12:0x00cc, B:17:0x00d6, B:21:0x00f3, B:25:0x0112, B:29:0x0131, B:33:0x0150, B:37:0x0178, B:41:0x018e, B:45:0x01b4, B:49:0x01d3, B:51:0x01ef, B:55:0x01fd, B:54:0x01f9, B:56:0x0200, B:58:0x0208, B:63:0x0212, B:65:0x021d, B:69:0x0225, B:73:0x023e, B:75:0x0249, B:76:0x025b, B:78:0x026a, B:79:0x0273, B:81:0x0284, B:72:0x023a, B:40:0x0189), top: B:103:0x006d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p1.s3 Z(java.lang.String r35) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.Z(java.lang.String):p1.s3");
    }

    public final void a0(String str, String str2) {
        a1.n.d(str);
        a1.n.d(str2);
        n();
        s();
        try {
            y().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            k().f3767g.d("Error deleting user property. appId", m3.x(str), o().B(str2), e);
        }
    }

    public final void b0(String str, ArrayList arrayList) {
        a1.n.d(str);
        s();
        n();
        SQLiteDatabase y5 = y();
        try {
            long X = X("select count(1) from audience_filter_values where app_id=?", new String[]{str});
            int max = Math.max(0, Math.min(2000, r().u(str, m.F)));
            if (X <= max) {
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            for (int i6 = 0; i6 < arrayList.size(); i6++) {
                Integer num = (Integer) arrayList.get(i6);
                if (num != null) {
                    arrayList2.add(Integer.toString(num.intValue()));
                } else {
                    return;
                }
            }
            String join = TextUtils.join(",", arrayList2);
            StringBuilder sb = new StringBuilder(k3.e.c(join, 2));
            sb.append("(");
            sb.append(join);
            sb.append(")");
            String sb2 = sb.toString();
            StringBuilder sb3 = new StringBuilder(k3.e.c(sb2, 140));
            sb3.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
            sb3.append(sb2);
            sb3.append(" order by rowid desc limit -1 offset ?)");
            y5.delete("audience_filter_values", sb3.toString(), new String[]{str, Integer.toString(max)});
        } catch (SQLiteException e) {
            k().f3767g.c("Database error querying filters. appId", m3.x(str), e);
        }
    }

    public final long c0(String str) {
        a1.n.d(str);
        n();
        s();
        try {
            return y().delete("raw_events", "rowid in (select rowid from raw_events where app_id=? order by rowid desc limit -1 offset ?)", new String[]{str, String.valueOf(Math.max(0, Math.min(1000000, r().u(str, m.f3740p))))});
        } catch (SQLiteException e) {
            k().f3767g.c("Error deleting over the limit events. appId", m3.x(str), e);
            return 0L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p1.a7 d0(java.lang.String r19, java.lang.String r20) {
        /*
            r18 = this;
            r8 = r20
            a1.n.d(r19)
            a1.n.d(r20)
            r18.n()
            r18.s()
            r9 = 0
            android.database.sqlite.SQLiteDatabase r10 = r18.y()     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7c
            java.lang.String r11 = "user_attributes"
            java.lang.String r0 = "set_timestamp"
            java.lang.String r1 = "value"
            java.lang.String r2 = "origin"
            java.lang.String[] r12 = new java.lang.String[]{r0, r1, r2}     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7c
            java.lang.String r13 = "app_id=? and name=?"
            r0 = 2
            java.lang.String[] r14 = new java.lang.String[r0]     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7c
            r1 = 0
            r14[r1] = r19     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7c
            r2 = 1
            r14[r2] = r8     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7c
            r15 = 0
            r16 = 0
            r17 = 0
            android.database.Cursor r10 = r10.query(r11, r12, r13, r14, r15, r16, r17)     // Catch: java.lang.Throwable -> L78 android.database.sqlite.SQLiteException -> L7c
            boolean r3 = r10.moveToFirst()     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L74
            if (r3 != 0) goto L3d
            r10.close()
            return r9
        L3d:
            long r5 = r10.getLong(r1)     // Catch: java.lang.Throwable -> L70 android.database.sqlite.SQLiteException -> L74
            r11 = r18
            java.lang.Object r7 = r11.C(r10, r2)     // Catch: android.database.sqlite.SQLiteException -> L6e java.lang.Throwable -> L9d
            java.lang.String r3 = r10.getString(r0)     // Catch: android.database.sqlite.SQLiteException -> L6e java.lang.Throwable -> L9d
            p1.a7 r0 = new p1.a7     // Catch: android.database.sqlite.SQLiteException -> L6e java.lang.Throwable -> L9d
            r1 = r0
            r2 = r19
            r4 = r20
            r1.<init>(r2, r3, r4, r5, r7)     // Catch: android.database.sqlite.SQLiteException -> L6e java.lang.Throwable -> L9d
            boolean r1 = r10.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L6e java.lang.Throwable -> L9d
            if (r1 == 0) goto L6a
            p1.m3 r1 = r18.k()     // Catch: android.database.sqlite.SQLiteException -> L6e java.lang.Throwable -> L9d
            p1.o3 r1 = r1.f3767g     // Catch: android.database.sqlite.SQLiteException -> L6e java.lang.Throwable -> L9d
            java.lang.String r2 = "Got multiple records for user property, expected one. appId"
            p1.q3 r3 = p1.m3.x(r19)     // Catch: android.database.sqlite.SQLiteException -> L6e java.lang.Throwable -> L9d
            r1.a(r3, r2)     // Catch: android.database.sqlite.SQLiteException -> L6e java.lang.Throwable -> L9d
        L6a:
            r10.close()
            return r0
        L6e:
            r0 = move-exception
            goto L80
        L70:
            r0 = move-exception
            r11 = r18
            goto L9e
        L74:
            r0 = move-exception
            r11 = r18
            goto L80
        L78:
            r0 = move-exception
            r11 = r18
            goto L9f
        L7c:
            r0 = move-exception
            r11 = r18
            r10 = r9
        L80:
            p1.m3 r1 = r18.k()     // Catch: java.lang.Throwable -> L9d
            p1.o3 r1 = r1.f3767g     // Catch: java.lang.Throwable -> L9d
            java.lang.String r2 = "Error querying user property. appId"
            p1.q3 r3 = p1.m3.x(r19)     // Catch: java.lang.Throwable -> L9d
            p1.k3 r4 = r18.o()     // Catch: java.lang.Throwable -> L9d
            java.lang.String r4 = r4.B(r8)     // Catch: java.lang.Throwable -> L9d
            r1.d(r2, r3, r4, r0)     // Catch: java.lang.Throwable -> L9d
            if (r10 == 0) goto L9c
            r10.close()
        L9c:
            return r9
        L9d:
            r0 = move-exception
        L9e:
            r9 = r10
        L9f:
            if (r9 == 0) goto La4
            r9.close()
        La4:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.d0(java.lang.String, java.lang.String):p1.a7");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final p1.n7 e0(java.lang.String r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 285
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.e0(java.lang.String, java.lang.String):p1.n7");
    }

    public final void f0(String str, String str2) {
        a1.n.d(str);
        a1.n.d(str2);
        n();
        s();
        try {
            y().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e) {
            k().f3767g.d("Error deleting conditional property", m3.x(str), o().B(str2), e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.Integer, java.util.List<n1.c0>> g0(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.s()
            r12.n()
            a1.n.d(r13)
            a1.n.d(r14)
            d.b r0 = new d.b
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.y()
            r9 = 0
            java.lang.String r2 = "event_filters"
            java.lang.String r3 = "audience_id"
            java.lang.String r4 = "data"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L92
            java.lang.String r4 = "app_id=? AND event_name=?"
            r5 = 2
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L92
            r10 = 0
            r5[r10] = r13     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L92
            r11 = 1
            r5[r11] = r14     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L92
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L92
            boolean r1 = r14.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            if (r1 != 0) goto L40
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            r14.close()
            return r13
        L40:
            byte[] r1 = r14.getBlob(r11)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            n1.c0$a r2 = n1.c0.I()     // Catch: android.database.sqlite.SQLiteException -> L74 java.io.IOException -> L76 java.lang.Throwable -> Laa
            n1.i3$a r1 = p1.z6.H(r2, r1)     // Catch: android.database.sqlite.SQLiteException -> L74 java.io.IOException -> L76 java.lang.Throwable -> Laa
            n1.c0$a r1 = (n1.c0.a) r1     // Catch: android.database.sqlite.SQLiteException -> L74 java.io.IOException -> L76 java.lang.Throwable -> Laa
            n1.i3 r1 = r1.m()     // Catch: android.database.sqlite.SQLiteException -> L74 java.io.IOException -> L76 java.lang.Throwable -> Laa
            n1.c0 r1 = (n1.c0) r1     // Catch: android.database.sqlite.SQLiteException -> L74 java.io.IOException -> L76 java.lang.Throwable -> Laa
            int r2 = r14.getInt(r10)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            java.lang.Object r3 = r0.get(r3)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            java.util.List r3 = (java.util.List) r3     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            if (r3 != 0) goto L70
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            r3.<init>()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            r0.put(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
        L70:
            r3.add(r1)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            goto L86
        L74:
            r0 = move-exception
            goto L95
        L76:
            r1 = move-exception
            p1.m3 r2 = r12.k()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            p1.o3 r2 = r2.f3767g     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            java.lang.String r3 = "Failed to merge filter. appId"
            p1.q3 r4 = p1.m3.x(r13)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            r2.c(r3, r4, r1)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
        L86:
            boolean r1 = r14.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            if (r1 != 0) goto L40
            r14.close()
            return r0
        L90:
            r13 = move-exception
            goto Lac
        L92:
            r14 = move-exception
            r0 = r14
            r14 = r9
        L95:
            p1.m3 r1 = r12.k()     // Catch: java.lang.Throwable -> Laa
            p1.o3 r1 = r1.f3767g     // Catch: java.lang.Throwable -> Laa
            java.lang.String r2 = "Database error querying filters. appId"
            p1.q3 r13 = p1.m3.x(r13)     // Catch: java.lang.Throwable -> Laa
            r1.c(r2, r13, r0)     // Catch: java.lang.Throwable -> Laa
            if (r14 == 0) goto La9
            r14.close()
        La9:
            return r9
        Laa:
            r13 = move-exception
            r9 = r14
        Lac:
            if (r9 == 0) goto Lb1
            r9.close()
        Lb1:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.g0(java.lang.String, java.lang.String):java.util.Map");
    }

    public final void h0() {
        s();
        y().beginTransaction();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r9v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.Integer, java.util.List<n1.f0>> i0(java.lang.String r13, java.lang.String r14) {
        /*
            r12 = this;
            r12.s()
            r12.n()
            a1.n.d(r13)
            a1.n.d(r14)
            d.b r0 = new d.b
            r0.<init>()
            android.database.sqlite.SQLiteDatabase r1 = r12.y()
            r9 = 0
            java.lang.String r2 = "property_filters"
            java.lang.String r3 = "audience_id"
            java.lang.String r4 = "data"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L92
            java.lang.String r4 = "app_id=? AND property_name=?"
            r5 = 2
            java.lang.String[] r5 = new java.lang.String[r5]     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L92
            r10 = 0
            r5[r10] = r13     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L92
            r11 = 1
            r5[r11] = r14     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L92
            r6 = 0
            r7 = 0
            r8 = 0
            android.database.Cursor r14 = r1.query(r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L90 android.database.sqlite.SQLiteException -> L92
            boolean r1 = r14.moveToFirst()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            if (r1 != 0) goto L40
            java.util.Map r13 = java.util.Collections.emptyMap()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            r14.close()
            return r13
        L40:
            byte[] r1 = r14.getBlob(r11)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            n1.f0$a r2 = n1.f0.D()     // Catch: android.database.sqlite.SQLiteException -> L74 java.io.IOException -> L76 java.lang.Throwable -> Laa
            n1.i3$a r1 = p1.z6.H(r2, r1)     // Catch: android.database.sqlite.SQLiteException -> L74 java.io.IOException -> L76 java.lang.Throwable -> Laa
            n1.f0$a r1 = (n1.f0.a) r1     // Catch: android.database.sqlite.SQLiteException -> L74 java.io.IOException -> L76 java.lang.Throwable -> Laa
            n1.i3 r1 = r1.m()     // Catch: android.database.sqlite.SQLiteException -> L74 java.io.IOException -> L76 java.lang.Throwable -> Laa
            n1.f0 r1 = (n1.f0) r1     // Catch: android.database.sqlite.SQLiteException -> L74 java.io.IOException -> L76 java.lang.Throwable -> Laa
            int r2 = r14.getInt(r10)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            java.lang.Object r3 = r0.get(r3)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            java.util.List r3 = (java.util.List) r3     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            if (r3 != 0) goto L70
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            r3.<init>()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            r0.put(r2, r3)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
        L70:
            r3.add(r1)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            goto L86
        L74:
            r0 = move-exception
            goto L95
        L76:
            r1 = move-exception
            p1.m3 r2 = r12.k()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            p1.o3 r2 = r2.f3767g     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            java.lang.String r3 = "Failed to merge filter"
            p1.q3 r4 = p1.m3.x(r13)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            r2.c(r3, r4, r1)     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
        L86:
            boolean r1 = r14.moveToNext()     // Catch: android.database.sqlite.SQLiteException -> L74 java.lang.Throwable -> Laa
            if (r1 != 0) goto L40
            r14.close()
            return r0
        L90:
            r13 = move-exception
            goto Lac
        L92:
            r14 = move-exception
            r0 = r14
            r14 = r9
        L95:
            p1.m3 r1 = r12.k()     // Catch: java.lang.Throwable -> Laa
            p1.o3 r1 = r1.f3767g     // Catch: java.lang.Throwable -> Laa
            java.lang.String r2 = "Database error querying filters. appId"
            p1.q3 r13 = p1.m3.x(r13)     // Catch: java.lang.Throwable -> Laa
            r1.c(r2, r13, r0)     // Catch: java.lang.Throwable -> Laa
            if (r14 == 0) goto La9
            r14.close()
        La9:
            return r9
        Laa:
            r13 = move-exception
            r9 = r14
        Lac:
            if (r9 == 0) goto Lb1
            r9.close()
        Lb1:
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.i0(java.lang.String, java.lang.String):java.util.Map");
    }

    public final long j0(String str) {
        long A;
        a1.n.d(str);
        a1.n.d("first_open_count");
        n();
        s();
        SQLiteDatabase y5 = y();
        y5.beginTransaction();
        long j6 = 0;
        try {
            try {
                try {
                    A = A("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                    if (A == -1) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("app_id", str);
                        contentValues.put("first_open_count", (Integer) 0);
                        contentValues.put("previous_install_count", (Integer) 0);
                        if (y5.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                            k().f3767g.c("Failed to insert column (got -1). appId", m3.x(str), "first_open_count");
                            y5.endTransaction();
                            return -1L;
                        }
                        A = 0;
                    }
                } catch (SQLiteException e) {
                    e = e;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put("app_id", str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + A));
                    if (y5.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        k().f3767g.c("Failed to update column (got 0). appId", m3.x(str), "first_open_count");
                        y5.endTransaction();
                        return -1L;
                    }
                    y5.setTransactionSuccessful();
                    y5.endTransaction();
                    return A;
                } catch (SQLiteException e6) {
                    e = e6;
                    j6 = A;
                    k().f3767g.d("Error inserting column. appId", m3.x(str), "first_open_count", e);
                    y5.endTransaction();
                    return j6;
                }
            } catch (Throwable th) {
                th = th;
                y5.endTransaction();
                throw th;
            }
        } catch (SQLiteException e7) {
            e = e7;
        } catch (Throwable th2) {
            th = th2;
            y5.endTransaction();
            throw th;
        }
    }

    public final void k0() {
        s();
        y().endTransaction();
    }

    public final long l0(String str) {
        a1.n.d(str);
        return A("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    public final void m0() {
        n();
        s();
        if (!l().getDatabasePath("google_app_measurement.db").exists()) {
            return;
        }
        long a6 = q().f4021i.a();
        ((u1.a) j()).getClass();
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (Math.abs(elapsedRealtime - a6) > m.f3758y.a(null).longValue()) {
            q().f4021i.b(elapsedRealtime);
            n();
            s();
            if (l().getDatabasePath("google_app_measurement.db").exists()) {
                SQLiteDatabase y5 = y();
                ((u1.a) j()).getClass();
                int delete = y5.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(System.currentTimeMillis()), String.valueOf(m.D.a(null).longValue())});
                if (delete > 0) {
                    k().f3775o.a(Integer.valueOf(delete), "Deleted stale rows. rowsDeleted");
                }
            }
        }
    }

    @Override // p1.w6
    public final boolean u() {
        return false;
    }

    public final void x() {
        s();
        y().setTransactionSuccessful();
    }

    public final SQLiteDatabase y() {
        n();
        try {
            return this.e.getWritableDatabase();
        } catch (SQLiteException e) {
            k().f3770j.a(e, "Error opening database");
            throw e;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String z() {
        /*
            r6 = this;
            android.database.sqlite.SQLiteDatabase r0 = r6.y()
            r1 = 0
            java.lang.String r2 = "select app_id from queue order by has_realtime desc, rowid asc limit 1;"
            android.database.Cursor r0 = r0.rawQuery(r2, r1)     // Catch: java.lang.Throwable -> L22 android.database.sqlite.SQLiteException -> L24
            boolean r2 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L1e android.database.sqlite.SQLiteException -> L20
            if (r2 == 0) goto L1a
            r2 = 0
            java.lang.String r1 = r0.getString(r2)     // Catch: java.lang.Throwable -> L1e android.database.sqlite.SQLiteException -> L20
            r0.close()
            return r1
        L1a:
            r0.close()
            return r1
        L1e:
            r1 = move-exception
            goto L38
        L20:
            r2 = move-exception
            goto L27
        L22:
            r0 = move-exception
            goto L3b
        L24:
            r0 = move-exception
            r2 = r0
            r0 = r1
        L27:
            p1.m3 r3 = r6.k()     // Catch: java.lang.Throwable -> L1e
            p1.o3 r3 = r3.f3767g     // Catch: java.lang.Throwable -> L1e
            java.lang.String r4 = "Database error getting next bundle app id"
            r3.a(r2, r4)     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L37
            r0.close()
        L37:
            return r1
        L38:
            r5 = r1
            r1 = r0
            r0 = r5
        L3b:
            if (r1 == 0) goto L40
            r1.close()
        L40:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: p1.d.z():java.lang.String");
    }
}
