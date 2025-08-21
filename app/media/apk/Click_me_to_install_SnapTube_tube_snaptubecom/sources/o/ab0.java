package o;

import com.mbridge.msdk.MBridgeConstans;
import com.vungle.ads.internal.ui.AdActivity;
import java.util.HashMap;
/* loaded from: classes4.dex */
public abstract class ab0 {
    public static final void a(com.wandoujia.download.rpc.g gVar, Throwable th) {
        cr3.f(gVar, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(th, "error");
        c(gVar, th, null, null, 12, null);
    }

    public static final void b(com.wandoujia.download.rpc.g gVar, Throwable th, Integer num, String str) {
        cr3.f(gVar, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(th, "error");
        HashMap hashMap = new HashMap();
        String str2 = gVar.e;
        cr3.e(str2, "request.title");
        hashMap.put("title", str2);
        String str3 = gVar.c;
        cr3.e(str3, "request.filePath");
        hashMap.put(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str3);
        hashMap.put("arg2", Integer.valueOf(tc8.d(gVar.b) ? 1 : 0));
        String str4 = "exist:" + di2.v(gVar.c) + "|size:" + di2.H(gVar.c) + "|current:" + gVar.a;
        if (str != null) {
            str4 = ((Object) str4) + "|videoId:" + str;
        }
        hashMap.put("extra_info", str4);
        if (num != null) {
            hashMap.put("error_no", Integer.valueOf(num.intValue()));
        }
        l42.b("download_inner_fail", gVar.b, th, hashMap);
    }

    public static /* synthetic */ void c(com.wandoujia.download.rpc.g gVar, Throwable th, Integer num, String str, int i, Object obj) {
        if ((i & 4) != 0) {
            num = null;
        }
        if ((i & 8) != 0) {
            str = null;
        }
        b(gVar, th, num, str);
    }
}
