package o;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.download.DownloadInfo;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.apkFileManager.ApkManager;
import com.snaptube.player_guide.view.PreDownloadHelper;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.util.concurrent.Callable;
import javax.inject.Inject;
import javax.inject.Named;
/* loaded from: classes3.dex */
public class n81 extends l81 {
    public static final String n = "n81";
    public final String g;
    public final String h;
    public final String i;
    public String j;
    public String k;
    public r83 l;
    @Inject
    @Named(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    ee5 m;

    /* loaded from: classes3.dex */
    public class b implements Callable {
        public b() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public String call() {
            gn6.g("getVersion");
            n81 n81Var = n81.this;
            return x13.c(n81Var.m, n81Var.h);
        }
    }

    public n81(String str, String str2, String str3, String str4, PlayerGuideAdPos playerGuideAdPos) {
        super("download_apk", str, playerGuideAdPos);
        this.g = str2;
        this.h = str3;
        this.i = str4;
        this.l = ApkManager.b.a();
        ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).H(this);
    }

    @Override // o.l81
    public boolean g() {
        if (super.g() && URLUtil.isValidUrl(this.h)) {
            return true;
        }
        return false;
    }

    @Override // o.l81
    public boolean h(Context context) {
        if (no5.g()) {
            s(context);
            return true;
        } else if (w()) {
            lo5.d(context, "cta_action");
            return true;
        } else {
            return true;
        }
    }

    public String p() {
        return this.l.e(this.c, this.k);
    }

    public String q() {
        return m03.c(this.d, this.k);
    }

    public com.snaptube.taskManager.datasets.a r() {
        com.snaptube.taskManager.datasets.a aVar = new com.snaptube.taskManager.datasets.a();
        aVar.a0(this.c);
        aVar.P(p());
        aVar.w = q();
        aVar.k = this.g;
        aVar.f487o = this.h;
        aVar.r = DownloadInfo.ContentType.APP;
        aVar.B = TaskInfo.ContentType.APK;
        aVar.Z(this.i);
        aVar.l = this.j;
        aVar.D = this.d.getName();
        aVar.A = this.k;
        aVar.X(m03.n(this.d));
        aVar.Y(m03.o(this.d));
        return aVar;
    }

    public void s(Context context) {
        if (TextUtils.equals("null", this.k) && this.h.endsWith("latest.apk")) {
            String c = this.l.c();
            if (!TextUtils.isEmpty(c) && !TextUtils.equals("null", c)) {
                this.k = c;
                t(context);
                return;
            }
            rx.c.K(new b()).W(yh.c()).x0(pu6.d()).u0(new a(context));
            return;
        }
        t(context);
    }

    public boolean t(Context context) {
        TaskInfo taskInfo;
        if (m03.a(this.d)) {
            taskInfo = PreDownloadHelper.a(this.d);
            if (taskInfo == null) {
                ProductionEnv.d(n, "onRealExecute: downloadTaskInfo is null");
                return false;
            }
            TaskInfoDBUtils.v(taskInfo.a, true);
        } else {
            taskInfo = null;
        }
        co3.a(this.d);
        IPlayerGuideConfig.a p = m03.p(this.d);
        if (com.snaptube.player_guide.h.b(p, IPlayerGuideConfig.Key.BROADCAST_REFERRER_WHEN_INSTALLED.getName(), Boolean.FALSE).booleanValue()) {
            com.snaptube.player_guide.d.c(this.c, this.d, p);
        }
        if (com.snaptube.player_guide.h.b(p, IPlayerGuideConfig.Key.USE_REFERRER_PROVIDER_WHEN_INSTALLED.getName(), Boolean.TRUE).booleanValue()) {
            com.snaptube.player_guide.e.a.c(this.d, this.c);
        }
        if (taskInfo == null) {
            taskInfo = TaskInfoDBUtils.B(q());
        }
        if (taskInfo != null) {
            ProductionEnv.d(n, "onRealExecute: existTaskInfo status is " + taskInfo.i);
            TaskInfo.TaskStatus taskStatus = taskInfo.i;
            if (taskStatus == TaskInfo.TaskStatus.FINISH) {
                if (di2.v(taskInfo.i())) {
                    ho3.i(taskInfo.i(), this.i, (com.snaptube.taskManager.datasets.a) taskInfo, "manually_install");
                } else {
                    ApkManager.b.a().k(1);
                    TaskInfoDBUtils.j(r(), null);
                }
            } else if (taskStatus == TaskInfo.TaskStatus.ERROR) {
                new hl6(context, taskInfo).execute();
                if (!m03.a0(taskInfo)) {
                    x(context);
                }
            } else if (taskStatus != TaskInfo.TaskStatus.RUNNING && taskStatus != TaskInfo.TaskStatus.PENDING) {
                new yk6(context, taskInfo).execute();
                x(context);
            }
        } else {
            ProductionEnv.d(n, "onRealExecute: buildTask");
            com.snaptube.taskManager.datasets.a r = r();
            ApkManager.b.a().k(1);
            TaskInfoDBUtils.j(r(), null);
            File file = new File(p());
            if (file.isFile() && file.exists()) {
                ho3.i(file.getPath(), this.i, r, "manually_install");
            } else {
                x(context);
            }
        }
        return true;
    }

    public void u(String str) {
        this.j = str;
    }

    public void v(Long l) {
        this.k = String.valueOf(l);
    }

    public boolean w() {
        String d = d("ignore_request_permission");
        if (!TextUtils.isEmpty(d) && !"false".equalsIgnoreCase(d)) {
            return false;
        }
        return true;
    }

    public final void x(Context context) {
        try {
            q48.h(context, context.getResources().getString(R.string.toast_start_downloading, this.g));
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
    }

    /* loaded from: classes3.dex */
    public class a implements qd5 {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // o.qd5
        /* renamed from: a */
        public void onNext(String str) {
            n81.this.k = str;
            n81.this.l.b(str);
            n81.this.t(this.a);
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            String str = n81.n;
            ProductionEnv.debugLog(str, "error " + th);
            n81.this.t(this.a);
        }

        @Override // o.qd5
        public void onCompleted() {
        }
    }
}
