package com.wandoujia.download.rpc;

import android.content.ContentUris;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.util.ProductionEnv;
import com.twmacinta.util.MD5State;
import com.wandoujia.download.model.segments.DownloadConfigInfo;
import com.wandoujia.download.rpc.DownloadConstants;
import com.wandoujia.download.rpc.InnerDownloadFilter;
import com.wandoujia.download.utils.StorageUtil;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import net.pubnative.library.request.PubnativeAsset;
import o.d03;
import o.rh2;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public abstract class c {

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[InnerDownloadFilter.Operator.values().length];
            a = iArr;
            try {
                iArr[InnerDownloadFilter.Operator.EQUAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[InnerDownloadFilter.Operator.MORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[InnerDownloadFilter.Operator.LESS.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[InnerDownloadFilter.Operator.LIKE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("buffer") && jSONObject.has(GuardianManager.COUNT) && jSONObject.has(RemoteConfigConstants$ResponseFieldKey.STATE)) {
                return str;
            }
            return b(jSONObject).toString();
        } catch (Exception unused) {
            return str;
        }
    }

    public static JSONObject b(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                try {
                    try {
                        jSONObject2.put(GuardianManager.COUNT, jSONObject.getLong(next));
                    } catch (Exception unused) {
                        JSONArray jSONArray = jSONObject.getJSONArray(next);
                        if (jSONArray.length() == 64) {
                            jSONObject2.put("buffer", jSONArray);
                        } else if (jSONArray.length() == 4) {
                            jSONObject2.put(RemoteConfigConstants$ResponseFieldKey.STATE, jSONArray);
                        }
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
            return jSONObject2;
        } catch (Exception unused2) {
            return jSONObject;
        }
    }

    public static int c(Context context, long j) {
        return e.h(context).f(ContentUris.withAppendedId(DownloadConstants.a.a, j), null, null);
    }

    public static String d(InnerDownloadFilter innerDownloadFilter) {
        StringBuilder sb = new StringBuilder();
        if (innerDownloadFilter != null) {
            int i = 0;
            for (InnerDownloadFilter.a.C0480a c0480a : innerDownloadFilter.a()) {
                String columnName = c0480a.a.getColumnName();
                i++;
                if (i == 1) {
                    sb.append(" (");
                    sb.append(columnName);
                } else {
                    sb.append(" AND (");
                    sb.append(columnName);
                }
                int i2 = a.a[c0480a.b.ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 != 3) {
                            if (i2 == 4) {
                                List list = c0480a.c;
                                for (int i3 = 0; i3 < list.size(); i3++) {
                                    if (i3 == 0) {
                                        sb.append(" LIKE ");
                                        sb.append((String) list.get(i3));
                                    } else {
                                        sb.append(" AND ");
                                        sb.append(columnName);
                                        sb.append(" LIKE ");
                                        sb.append((String) list.get(i3));
                                    }
                                }
                            }
                        } else {
                            sb.append(" < ");
                            sb.append((String) c0480a.c.get(0));
                        }
                    } else {
                        sb.append(" > ");
                        sb.append((String) c0480a.c.get(0));
                    }
                } else {
                    List list2 = c0480a.c;
                    for (int i4 = 0; i4 < list2.size(); i4++) {
                        if (i4 == 0) {
                            sb.append(" = ");
                            sb.append((String) list2.get(i4));
                        } else {
                            sb.append(" OR ");
                            sb.append(columnName);
                            sb.append(" = ");
                            sb.append((String) list2.get(i4));
                        }
                    }
                }
                sb.append(')');
            }
        }
        return sb.toString();
    }

    public static String e(int i, int i2, InnerDownloadFilter.FilterArea filterArea, boolean z) {
        StringBuilder sb = new StringBuilder();
        if (i2 != 0 && i != 0 && filterArea != null) {
            if (z) {
                sb.append(filterArea.getColumnName());
                sb.append(" ASC LIMIT ");
                sb.append(i2);
                sb.append(" offset ");
                sb.append(i);
            } else {
                sb.append(filterArea.getColumnName());
                sb.append(" DESC LIMIT ");
                sb.append(i2);
                sb.append(" offset ");
                sb.append(i);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x006c, code lost:
        if (r2 == null) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List f(android.content.Context r9, java.util.List r10) {
        /*
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "resouce_identity IN ("
            r0.<init>(r1)
            java.util.Iterator r1 = r10.iterator()
        Lb:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L25
            r1.next()
            java.lang.String r2 = "?"
            r0.append(r2)
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto Lb
            java.lang.String r2 = ","
            r0.append(r2)
            goto Lb
        L25:
            java.lang.String r1 = ")"
            r0.append(r1)
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r2 = 0
            com.wandoujia.download.rpc.e r3 = com.wandoujia.download.rpc.e.h(r9)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            android.net.Uri r4 = com.wandoujia.download.rpc.DownloadConstants.a.a     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            java.lang.String r6 = r0.toString()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            r9 = 0
            java.lang.String[] r9 = new java.lang.String[r9]     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            java.lang.Object[] r9 = r10.toArray(r9)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            r7 = r9
            java.lang.String[] r7 = (java.lang.String[]) r7     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            java.lang.String r8 = "_id DESC"
            r5 = 0
            android.database.Cursor r2 = r3.l(r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            r2.moveToFirst()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
        L4e:
            boolean r9 = r2.isAfterLast()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            if (r9 != 0) goto L63
            com.wandoujia.download.rpc.h r9 = p(r2)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            r1.add(r9)     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            r2.moveToNext()     // Catch: java.lang.Throwable -> L5f java.lang.Exception -> L61
            goto L4e
        L5f:
            r9 = move-exception
            goto L70
        L61:
            r9 = move-exception
            goto L67
        L63:
            r2.close()
            goto L6f
        L67:
            java.lang.String r10 = "DownloadDbException"
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r10, r9)     // Catch: java.lang.Throwable -> L5f
            if (r2 == 0) goto L6f
            goto L63
        L6f:
            return r1
        L70:
            if (r2 == 0) goto L75
            r2.close()
        L75:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wandoujia.download.rpc.c.f(android.content.Context, java.util.List):java.util.List");
    }

    public static h g(Context context, String str) {
        List f = f(context, Arrays.asList(str));
        if (!f.isEmpty()) {
            return (h) f.get(0);
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003b, code lost:
        if (r7 == null) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.wandoujia.download.rpc.h h(android.content.Context r7, java.lang.Long r8) {
        /*
            r0 = 0
            com.wandoujia.download.rpc.e r1 = com.wandoujia.download.rpc.e.h(r7)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            android.net.Uri r2 = com.wandoujia.download.rpc.DownloadConstants.a.a     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            java.lang.String r4 = "_id= ?"
            long r7 = r8.longValue()     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            java.lang.String r7 = java.lang.Long.toString(r7)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            java.lang.String[] r5 = new java.lang.String[]{r7}     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            r6 = 0
            r3 = 0
            android.database.Cursor r7 = r1.l(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L32 java.lang.Exception -> L34
            boolean r8 = r7.moveToFirst()     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            if (r8 == 0) goto L2e
            com.wandoujia.download.rpc.h r8 = p(r7)     // Catch: java.lang.Throwable -> L29 java.lang.Exception -> L2c
            r7.close()
            return r8
        L29:
            r8 = move-exception
            r0 = r7
            goto L3f
        L2c:
            r8 = move-exception
            goto L36
        L2e:
            r7.close()
            goto L3e
        L32:
            r8 = move-exception
            goto L3f
        L34:
            r8 = move-exception
            r7 = r0
        L36:
            java.lang.String r1 = "DownloadDbException"
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r1, r8)     // Catch: java.lang.Throwable -> L29
            if (r7 == 0) goto L3e
            goto L2e
        L3e:
            return r0
        L3f:
            if (r0 == 0) goto L44
            r0.close()
        L44:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wandoujia.download.rpc.c.h(android.content.Context, java.lang.Long):com.wandoujia.download.rpc.h");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003e, code lost:
        if (r1 == null) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0041, code lost:
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List i(android.content.Context r2, com.wandoujia.download.rpc.InnerDownloadFilter r3, int r4, int r5, com.wandoujia.download.rpc.InnerDownloadFilter.FilterArea r6, boolean r7) {
        /*
            java.lang.String r7 = e(r4, r5, r6, r7)
            java.lang.String r5 = d(r3)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1 = 0
            com.wandoujia.download.rpc.e r2 = com.wandoujia.download.rpc.e.h(r2)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            android.net.Uri r3 = com.wandoujia.download.rpc.DownloadConstants.a.a     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            r4 = 0
            r6 = 0
            android.database.Cursor r1 = r2.l(r3, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            if (r1 == 0) goto L33
        L1c:
            boolean r2 = r1.moveToNext()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            if (r2 == 0) goto L33
            com.wandoujia.download.rpc.h r2 = p(r1)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            r0.add(r2)     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L2c
            goto L1c
        L2a:
            r2 = move-exception
            goto L42
        L2c:
            r2 = move-exception
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L2a java.lang.Exception -> L31
            goto L1c
        L31:
            r2 = move-exception
            goto L39
        L33:
            if (r1 == 0) goto L41
        L35:
            r1.close()
            goto L41
        L39:
            java.lang.String r3 = "DownloadDbException"
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r3, r2)     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L41
            goto L35
        L41:
            return r0
        L42:
            if (r1 == 0) goto L47
            r1.close()
        L47:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wandoujia.download.rpc.c.i(android.content.Context, com.wandoujia.download.rpc.InnerDownloadFilter, int, int, com.wandoujia.download.rpc.InnerDownloadFilter$FilterArea, boolean):java.util.List");
    }

    public static String j(String[] strArr) {
        if (strArr != null) {
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < strArr.length; i++) {
                if (i == strArr.length - 1) {
                    sb.append(strArr[i]);
                } else {
                    sb.append(strArr[i]);
                    sb.append(";");
                }
            }
            return sb.toString();
        }
        return null;
    }

    public static int k(String str, Cursor cursor) {
        return cursor.getInt(cursor.getColumnIndexOrThrow(str));
    }

    public static long l(String str, Cursor cursor) {
        return cursor.getLong(cursor.getColumnIndexOrThrow(str));
    }

    public static String m(String str, Cursor cursor) {
        return cursor.getString(cursor.getColumnIndexOrThrow(str));
    }

    public static long n(Context context, InnerDownloadRequest innerDownloadRequest) {
        String str;
        String str2;
        ContentValues contentValues = new ContentValues();
        contentValues.put("uri", innerDownloadRequest.a);
        contentValues.put("allowed_download_without_wifi", Boolean.valueOf(innerDownloadRequest.f));
        long j = 0;
        if (TextUtils.isEmpty(innerDownloadRequest.m)) {
            long j2 = innerDownloadRequest.g;
            if (j2 > 0) {
                str = StorageUtil.f(innerDownloadRequest.d, j2);
            } else {
                str = StorageUtil.e(innerDownloadRequest.d);
            }
        } else {
            str = innerDownloadRequest.m;
        }
        if (!TextUtils.isEmpty(str) && !str.endsWith("/")) {
            str = str + "/";
        }
        o(contentValues, "filename", str);
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(innerDownloadRequest.n)) {
            if (TextUtils.isEmpty(LockManager.a.G(str + innerDownloadRequest.n))) {
                str2 = rh2.k(innerDownloadRequest.n);
            } else {
                str2 = innerDownloadRequest.n;
            }
            contentValues.put("_data", str + str2);
        }
        DownloadConstants.VerifyType verifyType = innerDownloadRequest.t;
        if (verifyType != null) {
            contentValues.put("verify_type", verifyType.toString());
        }
        if (!TextUtils.isEmpty(innerDownloadRequest.u)) {
            contentValues.put("verify_value", innerDownloadRequest.u);
        }
        contentValues.put("visible", Boolean.valueOf(innerDownloadRequest.r));
        contentValues.put("no_integrity", Boolean.TRUE);
        String str3 = innerDownloadRequest.e;
        if (str3 != null) {
            contentValues.put("resource_extras", str3);
        }
        contentValues.put("resource_type", Integer.valueOf(innerDownloadRequest.d.ordinal()));
        o(contentValues, "source", innerDownloadRequest.i);
        contentValues.put("current_bytes", (Long) 0L);
        long j3 = innerDownloadRequest.g;
        if (j3 > 0) {
            j = j3;
        }
        contentValues.put(DownloadModel.TOTAL_BYTES, Long.valueOf(j));
        contentValues.put("status", Integer.valueOf((int) PsExtractor.PRIVATE_STREAM_1));
        o(contentValues, "title", innerDownloadRequest.b);
        o(contentValues, PubnativeAsset.DESCRIPTION, innerDownloadRequest.h);
        o(contentValues, CampaignEx.JSON_KEY_ICON_URL, innerDownloadRequest.k);
        contentValues.put("check_size", Long.valueOf(innerDownloadRequest.p));
        contentValues.put("resouce_identity", innerDownloadRequest.c);
        contentValues.put("allowed_download_without_wifi", Boolean.valueOf(innerDownloadRequest.f));
        o(contentValues, "dservice_urls", j(innerDownloadRequest.l));
        contentValues.put("speed_limit", Long.valueOf(innerDownloadRequest.s));
        if (innerDownloadRequest.j != null) {
            try {
                contentValues.put("headers_list", new JSONObject(innerDownloadRequest.j).toString());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        try {
            ProductionEnv.debugLog("download-task", "Values to insert: " + contentValues);
            Uri j4 = e.h(context).j(DownloadConstants.a.a, contentValues);
            ProductionEnv.debugLog("download-task", "Uri returned from DB: " + j4);
            if (j4 != null) {
                return ContentUris.parseId(j4);
            }
            return -1L;
        } catch (Exception e2) {
            ProductionEnv.throwExceptForDebugging("DownloadDbException", e2);
            return -1L;
        }
    }

    public static void o(ContentValues contentValues, String str, Object obj) {
        if (obj != null) {
            contentValues.put(str, obj.toString());
        }
    }

    public static h p(Cursor cursor) {
        boolean z;
        boolean z2;
        boolean z3;
        h hVar = new h();
        boolean z4 = false;
        if (k("allowed_download_without_wifi", cursor) != 0) {
            z = true;
        } else {
            z = false;
        }
        hVar.A = z;
        hVar.r = l("current_bytes", cursor);
        hVar.e = m(PubnativeAsset.DESCRIPTION, cursor);
        hVar.m = m("_data", cursor);
        hVar.z = m("filename", cursor);
        hVar.a = l("_id", cursor);
        hVar.q = l("lastmod", cursor);
        hVar.c = m("mimetype", cursor);
        hVar.b = m("uri", cursor);
        hVar.E = m("notification_class", cursor);
        hVar.g = DownloadConstants.ResourceType.values()[k("resource_type", cursor)];
        hVar.h = m("resouce_identity", cursor);
        hVar.i = m("resource_extras", cursor);
        hVar.f(k("status", cursor));
        hVar.d = m("title", cursor);
        hVar.f = l(DownloadModel.TOTAL_BYTES, cursor);
        hVar.F = m("use_agent", cursor);
        if (k("visible", cursor) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        hVar.p = z2;
        if (k("no_integrity", cursor) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        hVar.D = z3;
        hVar.B = k("failed_times", cursor);
        hVar.k = m("source", cursor);
        hVar.G = k("check_size", cursor);
        hVar.l = m(CampaignEx.JSON_KEY_ICON_URL, cursor);
        hVar.j = l(IntentUtil.DURATION, cursor);
        String m = m("segment_config", cursor);
        hVar.w = q(m("dservice_urls", cursor));
        if (!TextUtils.isEmpty(m)) {
            hVar.x = DownloadConfigInfo.fromJson(m);
        }
        String m2 = m("verify_type", cursor);
        if (!TextUtils.isEmpty(m2)) {
            hVar.u = (DownloadConstants.VerifyType) Enum.valueOf(DownloadConstants.VerifyType.class, m2);
        }
        hVar.v = m("verify_value", cursor);
        hVar.s = m("md5_checksum", cursor);
        hVar.n = m("retried_urls", cursor);
        hVar.f506o = k("last_url_retried_times", cursor);
        hVar.t = l("speed_limit", cursor);
        hVar.e(l("speed", cursor));
        try {
            hVar.H = (MD5State) d03.b(a(m("md5_state", cursor)), MD5State.class);
        } catch (Exception e) {
            e.printStackTrace();
        }
        try {
            String m3 = m("headers_list", cursor);
            if (!TextUtils.isEmpty(m3)) {
                JSONObject jSONObject = new JSONObject(m3);
                HashMap hashMap = new HashMap();
                Iterator<String> keys = jSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    JSONArray jSONArray = jSONObject.getJSONArray(next);
                    if (jSONArray != null) {
                        LinkedList linkedList = new LinkedList();
                        for (int i = 0; i < jSONArray.length(); i++) {
                            linkedList.add(jSONArray.getString(i));
                        }
                        hashMap.put(next, linkedList);
                    }
                }
                hVar.K = hashMap;
            } else {
                String m4 = m(Format.Fields.HEADERS, cursor);
                if (!TextUtils.isEmpty(m4)) {
                    JSONObject jSONObject2 = new JSONObject(m4);
                    HashMap hashMap2 = new HashMap();
                    Iterator<String> keys2 = jSONObject2.keys();
                    while (keys2.hasNext()) {
                        String next2 = keys2.next();
                        hashMap2.put(next2, Arrays.asList(jSONObject2.getString(next2)));
                    }
                    hVar.K = hashMap2;
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        if (k("is_download_with_multi_thread", cursor) != 0) {
            z4 = true;
        }
        hVar.L = z4;
        try {
            String m5 = m("downloaded_sections", cursor);
            if (!TextUtils.isEmpty(m5)) {
                hVar.M = com.wandoujia.mtdownload.c.c(m5);
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
        return hVar;
    }

    public static String[] q(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.split(";");
        }
        return null;
    }

    public static int r(Context context, long j, ContentValues contentValues) {
        return e.h(context).m(ContentUris.withAppendedId(DownloadConstants.a.a, j), contentValues, null, null);
    }
}
