package o;

import android.text.TextUtils;
import android.util.Log;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.common.HttpException;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.TreeSet;
import o.ct1;
/* loaded from: classes3.dex */
public class d78 {
    public static final Random a = new Random();

    /* loaded from: classes3.dex */
    public static class b implements Comparable {
        public final String a;
        public final String b;

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(b bVar) {
            if (bVar == this) {
                return 0;
            }
            try {
                return Integer.compare(Integer.parseInt(this.b), Integer.parseInt(bVar.b));
            } catch (Throwable unused) {
                return 0;
            }
        }

        public String toString() {
            return this.a + SnapAdConstants.KEY_X + this.b;
        }

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }
    }

    public static String a(String str) {
        if (d78.class.getClassLoader() == ax5.a().getClassLoader()) {
            return "native|" + str;
        }
        return "plugin|" + str;
    }

    public static void b(nm4 nm4Var, List list) {
        if (n53.a()) {
            try {
                nm4Var.p = d(list);
            } catch (Exception unused) {
            }
        }
    }

    public static void c(VideoInfo videoInfo, nm4 nm4Var) {
        if (n53.a()) {
            videoInfo.putReportData("ytb_content_type", h(nm4Var));
        }
    }

    public static Map d(List list) {
        HashMap hashMap = new HashMap();
        if (list != null && !list.isEmpty()) {
            TreeSet<b> treeSet = new TreeSet();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Map map = (Map) it2.next();
                String str = (String) map.get("width");
                String str2 = (String) map.get("height");
                if (str != null && str2 != null) {
                    treeSet.add(new b(str, str2));
                }
            }
            String[] strArr = new String[treeSet.size()];
            int i = 0;
            for (b bVar : treeSet) {
                strArr[i] = bVar.toString();
                i++;
            }
            hashMap.put("__video_resolution", Arrays.toString(strArr));
        }
        return hashMap;
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return str.replace("__", "");
    }

    public static Throwable f(Throwable th) {
        while (th != null && th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    public static mf3 g(String str) {
        return uh6.a().setEventName("ExtractVideoInfo").setProperty("action", str);
    }

    public static String h(nm4 nm4Var) {
        if (nm4Var.w) {
            return "live";
        }
        if (nm4Var.x) {
            return "live_replay_new";
        }
        if (nm4Var.y) {
            return "live_replay";
        }
        if (hb9.o(nm4Var.a)) {
            return "shorts_video";
        }
        return "non_shorts_video";
    }

    public static boolean i(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("__")) {
            return true;
        }
        return false;
    }

    public static void j(String str, String str2, String str3, String str4, String str5, String str6, ct1.a aVar) {
        String str7;
        String str8;
        if (aVar == null || a.nextInt(32) > 0) {
            return;
        }
        if (aVar.b()) {
            str7 = "test_download_ok";
        } else {
            str7 = "test_download_fail";
        }
        Throwable th = aVar.c;
        if (th != null) {
            str8 = th.toString();
        } else {
            str8 = "";
        }
        String stackTraceString = Log.getStackTraceString(f(aVar.c));
        mf3 property = uh6.a().setEventName("ExtractVideoInfo").setProperty("action", str7);
        mf3 property2 = property.setProperty("event_url", str + "; " + str3);
        property2.setProperty("error", str8 + ", detail: " + str6).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, stackTraceString).setProperty("from", str4).setProperty("error_no", Integer.valueOf(aVar.a)).setProperty(SiteExtractLog.INFO_HOST, str2).setProperty("extractor_type", a(str5)).setProperty("elapsed", Long.valueOf(aVar.b)).setProperty("signature", ga7.c()).reportEvent();
    }

    public static void k(String str, String str2, String str3, String str4, long j, int i, String str5, Throwable th, String str6) {
        String str7;
        StringBuilder sb = new StringBuilder();
        sb.append(str6);
        sb.append("; error: ");
        String str8 = "";
        if (th == null) {
            str7 = "";
        } else {
            str7 = th.toString();
        }
        sb.append(str7);
        String sb2 = sb.toString();
        Throwable f = f(th);
        if (f instanceof HttpException) {
            i = ((HttpException) f).getStatusCode();
        }
        mf3 property = g(str).setProperty("event_url", str2).setProperty("error", sb2);
        if (f != null) {
            str8 = f.toString();
        }
        property.setProperty("cause", str8).setProperty("elapsed", Long.valueOf(j / 1000)).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(f)).setProperty("from", str5).setProperty("error_no", Integer.valueOf(i)).setProperty(SiteExtractLog.INFO_HOST, str3).setProperty("extractor_type", a(str4)).setProperty("signature", ga7.c()).reportEvent();
    }

    public static void l(String str, String str2, String str3, String str4, long j, String str5, Throwable th, String str6) {
        int i;
        if (th instanceof ExtractException) {
            i = ((ExtractException) th).getErrorCode();
        } else {
            i = 0;
        }
        k(str, str2, str3, str4, j, i, str5, th, str6);
    }

    public static void m(String str, String str2, String str3, long j, String str4, Throwable th) {
        n(str, str2, str3, j, str4, th, "");
    }

    public static void n(String str, String str2, String str3, long j, String str4, Throwable th, String str5) {
        if (a.nextInt(32) > 0) {
            return;
        }
        l("inner_fail", str, str2, str3, j, str4, th, str5);
    }

    public static void o(ExtractResult extractResult) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10 = "js_show_result_fail";
        String str11 = "";
        String str12 = "jsResultError:";
        if (extractResult != null) {
            PageContext g = extractResult.g();
            if (g != null) {
                str7 = g.j();
                str6 = g.h();
            } else {
                str12 = "jsResultError:pageContext is null;";
                str6 = "";
                str7 = str6;
            }
            VideoInfo j = extractResult.j();
            if (j != null) {
                if (j.isValid()) {
                    str10 = "js_show_result_ok";
                } else {
                    str12 = str12 + "videoInfo is invalid";
                }
                str11 = j.getExtractorType();
                if (TextUtils.isEmpty(str7)) {
                    str9 = j.getSource();
                    str8 = str11;
                    str3 = str8;
                    str2 = str9;
                    str5 = str12;
                    str4 = str6;
                    str = str10;
                }
            } else {
                str12 = str12 + "videoInfo is null";
            }
            str8 = str11;
            str9 = str7;
            str3 = str8;
            str2 = str9;
            str5 = str12;
            str4 = str6;
            str = str10;
        } else {
            str = "js_show_result_fail";
            str2 = "";
            str3 = str2;
            str4 = str3;
            str5 = "jsResultError:result is null";
        }
        l(str, str2, zb8.g(str2), str3, 0L, str4, null, str5);
    }
}
