package com.mbridge.msdk.mbbid.common;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.g;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.c.i;
import com.mbridge.msdk.foundation.same.DomainNameUtils;
import com.mbridge.msdk.foundation.same.report.d.d;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.foundation.tools.ad;
import com.mbridge.msdk.foundation.tools.ag;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.foundation.tools.e;
import com.mbridge.msdk.foundation.tools.x;
import com.mbridge.msdk.foundation.tools.y;
import com.mbridge.msdk.foundation.tools.z;
import com.mbridge.msdk.mbbid.out.BidConstants;
import com.mbridge.msdk.out.MBConfiguration;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
/* loaded from: classes3.dex */
public final class b extends a {
    public static Map<String, String> a = new HashMap();
    public static JSONArray b;

    public static String a(Context context, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(BidConstants.BID_FILTER_KEY_UNIT_ID, str);
        return a(context, hashMap);
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00ca, code lost:
        r14 = java.lang.System.currentTimeMillis();
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d0, code lost:
        if (r5 <= 0) goto L73;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00e1, code lost:
        if ((r14 - r5) >= (r9.optInt("ttl") * 1000)) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00e3, code lost:
        r4 = r9.optDouble("rate");
        r0 = new java.util.Random().nextInt(100);
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00f8, code lost:
        if (r4 == 0.0d) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x0101, code lost:
        if ((r4 * 100.0d) < r0) goto L64;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0103, code lost:
        r0 = 1;
        r4 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x0106, code lost:
        r0 = 2;
        r4 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0108, code lost:
        r6 = r0;
        r16 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x010c, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010d, code lost:
        r5 = r0;
        r4 = r9;
        r0 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0111, code lost:
        a(r19, r11, r14);
        r4 = 0;
        r6 = 2;
        r16 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0118, code lost:
        r0 = r4;
        r4 = r9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x011b, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x011c, code lost:
        r5 = r0;
        r4 = r9;
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0125, code lost:
        a(r19, r11, r14);
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x0128, code lost:
        r4 = r9;
        r0 = 0;
        r6 = 2;
        r16 = 1;
     */
    /* JADX WARN: Removed duplicated region for block: B:64:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0152 A[Catch: all -> 0x01c2, TryCatch #2 {all -> 0x01c2, blocks: (B:66:0x0148, B:68:0x0152, B:70:0x01a6, B:73:0x01c5, B:75:0x01e0, B:77:0x01e8, B:78:0x020b, B:80:0x0215, B:81:0x0238, B:83:0x0242, B:84:0x0265, B:86:0x0274, B:87:0x0280), top: B:101:0x0148 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0294 A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0296 A[ORIG_RETURN, RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static boolean b(android.content.Context r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 669
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbbid.common.b.b(android.content.Context, java.lang.String):boolean");
    }

    public static String a(Context context, Map<String, String> map) {
        String str;
        String str2;
        a = map;
        try {
            if (com.mbridge.msdk.foundation.controller.c.m().c() == null) {
                com.mbridge.msdk.foundation.controller.c.m().b(context);
            }
            if (b == null) {
                b = h.a().a(com.mbridge.msdk.foundation.controller.c.m().k()).ak();
            }
            str = SameMD5.getMD5(ai.d());
            try {
                if (b(context, str)) {
                    return "";
                }
                Map<String, String> map2 = a;
                if (map2 == null || !map2.containsKey(BidConstants.BID_FILTER_KEY_UNIT_ID)) {
                    str2 = "";
                } else {
                    str2 = a.get(BidConstants.BID_FILTER_KEY_UNIT_ID);
                }
                return a(context, str2, str);
            } catch (Exception unused) {
                return a(context, "", str);
            }
        } catch (Exception unused2) {
            str = "";
        }
    }

    private static String a(Context context, String str, String str2) {
        long j;
        String str3;
        StringBuffer stringBuffer = new StringBuffer();
        if (context != null) {
            try {
                if (com.mbridge.msdk.foundation.controller.c.m().c() == null) {
                    com.mbridge.msdk.foundation.controller.c.m().b(context);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    ad.b("BidCommon", e.getMessage());
                }
            }
        }
        g b2 = h.a().b(com.mbridge.msdk.foundation.controller.c.m().k());
        if (b2 == null) {
            h.a();
            b2 = i.a();
        }
        stringBuffer.append(e.c());
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(z.w());
        stringBuffer.append("|");
        stringBuffer.append(z.m());
        stringBuffer.append("|");
        stringBuffer.append(z.l(context));
        stringBuffer.append("|");
        stringBuffer.append(MBConfiguration.SDK_VERSION);
        stringBuffer.append("|");
        stringBuffer.append(z.i(context));
        stringBuffer.append(SnapAdConstants.KEY_X);
        stringBuffer.append(z.g(context));
        stringBuffer.append("|");
        stringBuffer.append(z.g());
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(ai.b(20));
        stringBuffer.append("|");
        stringBuffer.append(System.currentTimeMillis());
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.same.a.d);
        stringBuffer.append("|");
        stringBuffer.append(z.o());
        stringBuffer.append("|");
        stringBuffer.append(z.f());
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(ag.b());
        stringBuffer.append("|");
        stringBuffer.append(ag.a());
        stringBuffer.append("|");
        try {
            j = y.a();
        } catch (Exception unused) {
            j = 0;
        }
        if (j > 0) {
            stringBuffer.append(j);
            stringBuffer.append("|");
        } else {
            stringBuffer.append("");
            stringBuffer.append("|");
        }
        stringBuffer.append("|");
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.a.a.a.a().a("b"));
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.a.a.a.a().a(com.snaptube.player_guide.c.a));
        stringBuffer.append("|");
        stringBuffer.append(z.i());
        if (b2 == null) {
            str3 = "";
        } else {
            str3 = b2.a();
        }
        stringBuffer.append("|");
        stringBuffer.append(str3);
        stringBuffer.append("|");
        stringBuffer.append(ai.a());
        stringBuffer.append("|");
        String c = ai.c();
        if (TextUtils.isEmpty(c)) {
            c = "";
        }
        stringBuffer.append(c);
        stringBuffer.append("|");
        stringBuffer.append(ai.c(str));
        stringBuffer.append("|");
        if (b2 != null && b2.au() == 1 && com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_DEVICE_ID)) {
            stringBuffer.append("");
        }
        stringBuffer.append("|");
        stringBuffer.append(z.y());
        stringBuffer.append("|");
        stringBuffer.append(z.u(context));
        stringBuffer.append("|");
        stringBuffer.append(z.t() + "");
        stringBuffer.append("|");
        stringBuffer.append(z.c(com.mbridge.msdk.foundation.controller.c.m().h()) + "");
        stringBuffer.append("|");
        stringBuffer.append(z.u());
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.controller.authoritycontroller.b.a() ? "1" : MBridgeConstans.API_REUQEST_CATEGORY_APP);
        stringBuffer.append("|");
        if (com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().c(MBridgeConstans.AUTHORITY_GENERAL_DATA)) {
            stringBuffer.append("");
        }
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append("1");
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.foundation.controller.authoritycontroller.c.j().f());
        stringBuffer.append("|");
        if (z.q() != 0) {
            stringBuffer.append(z.q() + "");
        }
        if (DomainNameUtils.getInstance().isExcludeCNDomain()) {
            stringBuffer.append("|");
            stringBuffer.append(1);
        } else {
            stringBuffer.append("|");
            stringBuffer.append("");
        }
        stringBuffer.append("|");
        stringBuffer.append("");
        stringBuffer.append("|");
        stringBuffer.append(str2);
        stringBuffer.append("|");
        stringBuffer.append(z.k(context));
        stringBuffer.append("|");
        stringBuffer.append(z.j(context));
        stringBuffer.append("|");
        stringBuffer.append(e.d());
        stringBuffer.append("|");
        stringBuffer.append(e.a());
        stringBuffer.append("|");
        stringBuffer.append(com.mbridge.msdk.f.c.a);
        stringBuffer.append("|");
        stringBuffer.append("");
        return x.b(stringBuffer.toString());
    }

    private static void a(Context context, String str, long j) {
        ak.a(context, str, Long.valueOf(j));
    }

    private static boolean a(String str, String str2) {
        String[] split;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        if (str.equals(str2)) {
            return true;
        }
        for (String str3 : str.split("-")) {
            if (!TextUtils.isEmpty(str3) && str3.length() > 2 && str3.startsWith("{") && str3.endsWith("}")) {
                String substring = str3.substring(1, str3.length() - 1);
                Map<String, String> map = a;
                if (map != null && map.containsKey(substring)) {
                    String valueOf = String.valueOf(a.get(substring));
                    if (!TextUtils.isEmpty(valueOf)) {
                        str = str.replace(str3, valueOf + "");
                    }
                } else if (BidConstants.BID_FILTER_KEY_NETWORK.equals(str3)) {
                    str = str.replace(str3, z.l(com.mbridge.msdk.foundation.controller.c.m().c()) + "");
                }
            }
        }
        return str.equals(str2);
    }

    private static void a(String str, int i) {
        d dVar = new d();
        dVar.a("filter", Integer.valueOf(i));
        dVar.a("lrid", str);
        com.mbridge.msdk.foundation.same.report.d.c.a().b("2000124", dVar);
    }
}
