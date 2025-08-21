package o;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.model.AdPayload;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.rpc.DownloadConstants;
import com.wandoujia.download.utils.StorageUtil;
import java.io.File;
import java.util.List;
import java.util.concurrent.Callable;
/* loaded from: classes3.dex */
public class ow2 {
    public Context a;
    public TaskMessageCenter.d b;

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging("UnZipException", th);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Callable {
        public final /* synthetic */ String a;
        public final /* synthetic */ TaskInfo b;

        public c(String str, TaskInfo taskInfo) {
            this.a = str;
            this.b = taskInfo;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            synchronized (ow2.k()) {
                try {
                    String m = ow2.m(this.a);
                    String f = ow2.this.f();
                    if (TextUtils.equals(m, f)) {
                        return null;
                    }
                    di2.s(m);
                    ge9.a(this.b.i(), m);
                    ow2.this.t(this.a);
                    ow2.this.s(m);
                    di2.s(f);
                    ProductionEnv.d("GameGuideManager", "unzip : " + this.b.f487o);
                    ProductionEnv.d("GameGuideManager", "current : " + m);
                    ProductionEnv.d("GameGuideManager", "delete : " + f);
                    return null;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class e {
        public static ow2 a = new ow2();
    }

    public static String g() {
        return StorageUtil.e(DownloadConstants.ResourceType.APP) + ".game_files/";
    }

    public static String i() {
        return Config.Z();
    }

    public static String j() {
        return Config.a0();
    }

    public static ow2 k() {
        return e.a;
    }

    public static String m(String str) {
        return g() + str;
    }

    public static boolean p(Intent intent) {
        Uri data;
        if (intent == null || (data = intent.getData()) == null) {
            return false;
        }
        String host = data.getHost();
        String path = data.getPath();
        if (TextUtils.isEmpty(host) || !host.toLowerCase().endsWith(IntentUtil.INTERNAL_URL_HOST) || TextUtils.isEmpty(path) || !path.toLowerCase().startsWith("/game")) {
            return false;
        }
        return true;
    }

    public final synchronized String f() {
        return l().getString("current_game_dir", null);
    }

    public final synchronized String h() {
        return l().getString("downloading_identity", null);
    }

    public final SharedPreferences l() {
        return this.a.getSharedPreferences("pref.game_guide_manager", 0);
    }

    public final synchronized String n() {
        return l().getString("unzipped_identity", null);
    }

    public boolean o() {
        return !TextUtils.isEmpty(i());
    }

    public final void q(TaskInfo taskInfo) {
        String h = h();
        if (taskInfo != null && TextUtils.equals(taskInfo.w, h) && taskInfo.i == TaskInfo.TaskStatus.FINISH) {
            rx.c.K(new c(h, taskInfo)).x0(pu6.d()).W(yh.c()).s0(new a(), new b());
        }
    }

    public void r() {
        String str;
        File[] listFiles;
        if (!o()) {
            return;
        }
        if (NavigationManager.v1(this.a, j())) {
            ProductionEnv.d("GameGuideManager", "launch game app : " + j());
            return;
        }
        String f = f();
        if (!TextUtils.isEmpty(f)) {
            File file = new File(f);
            if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (File file2 : listFiles) {
                    if (file2 != null && file2.isFile() && !TextUtils.isEmpty(file2.getName()) && file2.getName().toLowerCase().startsWith("index")) {
                        str = AdPayload.FILE_SCHEME + file2.getAbsolutePath();
                        break;
                    }
                }
            }
        }
        str = null;
        if (TextUtils.isEmpty(str)) {
            str = i();
        }
        ProductionEnv.d("GameGuideManager", "open game : " + str);
        if (!TextUtils.isEmpty(str)) {
            Intent D = NavigationManager.D(this.a, Uri.parse(str).buildUpon().appendQueryParameter("needSnaptubeJsBridge", "true").build().toString());
            D.putExtra("ad_block", false);
            D.putExtra("show_status_bar", false);
            NavigationManager.q1(this.a, D);
        }
    }

    public final synchronized void s(String str) {
        l().edit().putString("current_game_dir", str).apply();
    }

    public final synchronized void t(String str) {
        l().edit().putString("unzipped_identity", str).apply();
    }

    public final void u() {
        TaskInfo B;
        String h = h();
        if (!TextUtils.equals(h, n()) && (B = TaskInfoDBUtils.B(h)) != null && B.i == TaskInfo.TaskStatus.FINISH) {
            q(B);
        }
    }

    public ow2() {
        this.b = new d();
        this.a = GlobalConfig.getAppContext().getApplicationContext();
        PhoenixApplication.J().x(this.b);
        u();
    }

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        public void call(Object obj) {
        }
    }

    /* loaded from: classes3.dex */
    public class d extends TaskMessageCenter.d {
        public d() {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            ow2.this.q(taskInfo);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
        }
    }
}
