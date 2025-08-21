package com.snaptube.premium.share;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import net.pubnative.library.request.PubnativeAsset;
import o.bi2;
import o.hb9;
import o.nf3;
import o.og8;
import o.q18;
import o.w3;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes4.dex */
public class c {

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SharePopupFragment.ShareType.values().length];
            a = iArr;
            try {
                iArr[SharePopupFragment.ShareType.TYPE_AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SharePopupFragment.ShareType.TYPE_SNAPTUBE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;

        public b(String str, String str2) {
            this.a = str;
            this.b = str2;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(TaskInfo taskInfo) {
            if (taskInfo == null) {
                return;
            }
            c.b("click_share", this.a).e(og8.g(taskInfo.n())).f(taskInfo.n()).t(taskInfo.t()).m(taskInfo.d).s(1).i(taskInfo.f).h(taskInfo.O).r("menu").u(this.b).w();
        }
    }

    /* renamed from: com.snaptube.premium.share.c$c  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0438c implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
        }
    }

    /* loaded from: classes4.dex */
    public class d implements Callable {
        public final /* synthetic */ String a;

        public d(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public TaskInfo call() {
            return TaskInfoDBUtils.v0(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class e implements w3 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public e(String str, String str2, String str3) {
            this.a = str;
            this.b = str2;
            this.c = str3;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(TaskInfo taskInfo) {
            if (taskInfo == null) {
                return;
            }
            c.b(this.a, this.b).u(this.c).e(og8.g(taskInfo.n())).f(taskInfo.n()).t(taskInfo.t()).m(taskInfo.d).i(taskInfo.f).h(taskInfo.O).w();
        }
    }

    /* loaded from: classes4.dex */
    public class f implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
        }
    }

    /* loaded from: classes4.dex */
    public class g implements Callable {
        public final /* synthetic */ String a;

        public g(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public TaskInfo call() {
            return TaskInfoDBUtils.v0(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class h implements w3 {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;
        public final /* synthetic */ String f;
        public final /* synthetic */ String g;

        public h(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
            this.a = str;
            this.b = str2;
            this.c = str3;
            this.d = str4;
            this.e = str5;
            this.f = str6;
            this.g = str7;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(TaskInfo taskInfo) {
            if (taskInfo == null) {
                return;
            }
            c.b(this.a, this.b).u(this.c).e(og8.g(taskInfo.n())).f(taskInfo.n()).t(taskInfo.t()).m(taskInfo.d).i(taskInfo.f).h(taskInfo.O).q(this.d).p(c.e(this.e)).o(this.f).s(1).g(this.g).w();
        }
    }

    /* loaded from: classes4.dex */
    public class i implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
        }
    }

    /* loaded from: classes4.dex */
    public class j implements Callable {
        public final /* synthetic */ String a;

        public j(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public TaskInfo call() {
            return TaskInfoDBUtils.v0(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public static class k {
        public nf3 a;

        public k b(String str) {
            this.a.addAllProperties(str);
            return this;
        }

        public k c(String str) {
            this.a.setProperty(PubnativeAsset.CALL_TO_ACTION, str);
            return this;
        }

        public k d(String str) {
            this.a.setProperty("content_id", str);
            return this;
        }

        public k e(String str) {
            this.a.setProperty("content_source", str);
            return this;
        }

        public k f(String str) {
            this.a.setProperty("content_url", str);
            return this;
        }

        public k g(String str) {
            this.a.setProperty("dialog_type", str);
            return this;
        }

        public k h(long j) {
            this.a.setProperty("download_duration", Long.valueOf(j));
            return this;
        }

        public k i(long j) {
            this.a.setProperty("speed", Long.valueOf(j));
            return this;
        }

        public k j(long j) {
            this.a.setProperty("elapsed", Long.valueOf(j));
            return this;
        }

        public k k(String str) {
            this.a.setProperty("error", str);
            return this;
        }

        public k l(String str) {
            this.a.setProperty("event_url", str);
            return this;
        }

        public k m(long j) {
            this.a.setProperty("file_size", Long.valueOf(j));
            return this;
        }

        public k n(Boolean bool) {
            this.a.setProperty("is_own_behavior", bool);
            return this;
        }

        public k o(String str) {
            this.a.setProperty("share_app", str);
            return this;
        }

        public k p(String str) {
            this.a.setProperty("share_dest", str);
            return this;
        }

        public k q(String str) {
            this.a.setProperty("arg3", str);
            return this;
        }

        public k r(String str) {
            this.a.setProperty("dialog_style", str);
            return this;
        }

        public k s(int i) {
            if (i != 0) {
                this.a.setProperty("task_amount", Integer.valueOf(i));
            }
            return this;
        }

        public k t(String str) {
            this.a.setProperty("title", str);
            return this;
        }

        public k u(String str) {
            this.a.setProperty("type", str);
            return this;
        }

        public final void v(String str, String str2) {
            ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
            reportPropertyBuilder.setEventName("NewShare").setAction(str).setProperty("position_source", str2);
            this.a = reportPropertyBuilder;
        }

        public k w() {
            this.a.reportEvent();
            c.g("NewShareLog", this.a);
            return this;
        }
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        return "sys_" + str;
    }

    public static k b(String str, String str2) {
        k kVar = new k();
        kVar.v(str, str2);
        return kVar;
    }

    public static String c(String str, String str2) {
        if ("webview".equals(str)) {
            return "web";
        }
        if ("webview_ops".equals(str)) {
            return "web_ops";
        }
        if (hb9.q(str2)) {
            return "playlist";
        }
        if (hb9.u(str2)) {
            return "channel";
        }
        return "online_video";
    }

    public static String d(SharePopupFragment.ShareType shareType) {
        int i2 = a.a[shareType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    return "unknown";
                }
                return "snaptube_app";
            }
            return "single_downloaded_video";
        }
        return "single_downloaded_music";
    }

    public static String e(String str) {
        if (bi2.a.c(str) == GarbageType.TYPE_LARGE_FILE_AUDIO) {
            return "<no_url>";
        }
        return "<url>";
    }

    public static String f(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return "invalid-url";
        }
        if (TextUtils.isEmpty(str)) {
            return str2;
        }
        if (!str.endsWith("/") && !str2.startsWith("/")) {
            return str + "/" + str2;
        }
        return str + str2;
    }

    public static void h(String str, String str2, String str3, String str4, String str5, String str6) {
        i(str, str2, str3, str4, str5, str6, "menu");
    }

    public static void i(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        rx.c.K(new j(str)).x0(q18.b).s0(new h(str2, str4, str3, str5, str, str6, str7), new i());
    }

    public static void j(String str, String str2, String str3) {
        rx.c.K(new d(str)).x0(q18.b).s0(new b(str2, str3), new C0438c());
    }

    public static void k(String str, String str2, String str3, String str4) {
        rx.c.K(new g(str)).x0(q18.b).s0(new e(str2, str4, str3), new f());
    }

    public static void l(String str) {
        if (str != null && str.contains("linkType=stShare")) {
            Uri parse = Uri.parse(str);
            String queryParameter = parse.getQueryParameter("vc");
            String queryParameter2 = parse.getQueryParameter("random_id");
            String queryParameter3 = parse.getQueryParameter("type");
            ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
            reportPropertyBuilder.setEventName("NewShare").setAction("visit_share_link").setProperty("app_start_pos", queryParameter3).setProperty("share_version_code", queryParameter).setProperty("share_random_id", queryParameter2).setProperty("share_full_url", str);
            reportPropertyBuilder.reportEvent();
        }
    }

    public static String m(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] split = str.split("/");
        if (split.length >= 3) {
            List asList = Arrays.asList(split);
            StringBuilder sb = new StringBuilder();
            int i2 = 0;
            while (i2 < split.length) {
                String str2 = split[i2];
                int lastIndexOf = asList.lastIndexOf(str2);
                if (lastIndexOf > i2) {
                    i2 = lastIndexOf;
                }
                if (sb.length() > 0) {
                    sb.append("/");
                }
                sb.append(str2);
                i2++;
            }
            return sb.toString();
        }
        return str;
    }

    public static void g(String str, nf3 nf3Var) {
    }
}
