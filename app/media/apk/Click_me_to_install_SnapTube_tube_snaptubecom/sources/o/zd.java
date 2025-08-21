package o;

import android.text.TextUtils;
import android.util.Pair;
import com.phoenix.download.DownloadInfo;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.premium.ads.DownloadedPackageNameCache;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder;
import java.io.File;
import java.lang.ref.WeakReference;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import o.zd;
/* loaded from: classes4.dex */
public class zd extends a80 {
    public TaskMessageCenter.d b = new b();
    public final Set a = new HashSet();

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ String a;
        public final /* synthetic */ bf3 b;

        public a(String str, bf3 bf3Var) {
            this.a = str;
            this.b = bf3Var;
        }

        public static /* synthetic */ void b(bf3 bf3Var, TaskInfo taskInfo) {
            boolean z;
            float f;
            if (taskInfo.i == TaskInfo.TaskStatus.RUNNING) {
                z = true;
            } else {
                z = false;
            }
            bf3Var.setIsRunning(z);
            if (taskInfo.i == TaskInfo.TaskStatus.DELETED) {
                f = -1.0f;
            } else {
                f = taskInfo.c / 100.0f;
            }
            bf3Var.setProgress(f);
        }

        @Override // java.lang.Runnable
        public void run() {
            final TaskInfo taskInfo;
            Iterator it2 = TaskInfoDBUtils.u0().iterator();
            while (true) {
                if (it2.hasNext()) {
                    taskInfo = (TaskInfo) it2.next();
                    if ((taskInfo instanceof com.snaptube.taskManager.datasets.a) && TextUtils.equals(((com.snaptube.taskManager.datasets.a) taskInfo).getPackageName(), this.a)) {
                        break;
                    }
                } else {
                    taskInfo = null;
                    break;
                }
            }
            if (taskInfo != null) {
                final bf3 bf3Var = this.b;
                o18.k(new Runnable() { // from class: o.yd
                    @Override // java.lang.Runnable
                    public final void run() {
                        zd.a.b(bf3.this, taskInfo);
                    }
                });
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b extends TaskMessageCenter.d {
        public b() {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                long longValue = ((Long) it2.next()).longValue();
                TaskInfo c = px7.c(longValue);
                if (c != null) {
                    c.i = TaskInfo.TaskStatus.DELETED;
                    k(c);
                    px7.d(longValue);
                }
            }
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
            k(TaskInfoDBUtils.x0(j));
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
            k(taskInfo);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            if (taskInfo.i == TaskInfo.TaskStatus.PENDING) {
                px7.b(taskInfo.a, taskInfo);
            }
            if (taskInfo.i == TaskInfo.TaskStatus.FINISH) {
                px7.d(taskInfo.a);
            }
            k(taskInfo);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
            k(taskInfo);
        }

        public final void k(TaskInfo taskInfo) {
            float f;
            boolean z;
            if (!TaskInfoDBUtils.T(taskInfo)) {
                return;
            }
            if (taskInfo.c == 0 && taskInfo.i == TaskInfo.TaskStatus.PENDING) {
                return;
            }
            com.snaptube.taskManager.datasets.a aVar = (com.snaptube.taskManager.datasets.a) taskInfo;
            TaskInfo.TaskStatus taskStatus = aVar.i;
            if (taskStatus == TaskInfo.TaskStatus.DELETED) {
                DownloadedPackageNameCache.a.c(aVar.r0);
            } else if (taskStatus == TaskInfo.TaskStatus.FINISH) {
                DownloadedPackageNameCache.a.b(aVar.r0);
            }
            Iterator it2 = zd.this.a.iterator();
            while (it2.hasNext()) {
                Pair pair = (Pair) it2.next();
                String str = (String) pair.first;
                bf3 bf3Var = (bf3) ((WeakReference) pair.second).get();
                if (bf3Var == null) {
                    it2.remove();
                } else if (TextUtils.equals(str, aVar.getPackageName())) {
                    if (aVar.i == TaskInfo.TaskStatus.DELETED) {
                        f = -1.0f;
                    } else {
                        f = aVar.c / 100.0f;
                    }
                    bf3Var.setProgress(f);
                    if (aVar.i == TaskInfo.TaskStatus.RUNNING) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bf3Var.setIsRunning(z);
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c extends bp5 {
        public String c;
        public Map d;

        public c(String str, Map map) {
            this.c = str;
            this.d = map;
        }

        @Override // com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder
        public String e() {
            return this.c;
        }

        @Override // o.bp5, com.wandoujia.rpc.http.request.AbstractHttpRequestBuilder
        public void h(AbstractHttpRequestBuilder.Params params) {
            super.h(params);
            Map<String, String> map = this.d;
            if (map != null) {
                params.putAll(map);
            }
        }

        public void i() {
            Map e = ci6.e(1);
            if (this.d == null) {
                this.d = new HashMap();
            }
            this.d.putAll(e);
        }
    }

    public zd() {
        PhoenixApplication.J().x(this.b);
    }

    public static String f(String str) {
        try {
            return ng4.e(str);
        } catch (NoSuchAlgorithmException unused) {
            return str;
        }
    }

    public static String g(String str) {
        return Config.K() + File.separator + str + ".apk";
    }

    @Override // o.a80, o.ae
    public String a(String str, Map map) {
        return new c(str, map).build().getURI().toString();
    }

    @Override // o.a80, o.ae
    public String b(String str, Map map) {
        c cVar = new c(str, map);
        cVar.i();
        return cVar.build().getURI().toString();
    }

    @Override // o.a80, o.ae
    public void c(String str, bf3 bf3Var) {
        if (!TextUtils.isEmpty(str) && bf3Var != null) {
            h(bf3Var);
            this.a.add(new Pair(str, new WeakReference(bf3Var)));
            bf3Var.setPackageName(str);
            bf3Var.setIsInstalled(ho3.k(PhoenixApplication.y(), str));
            o18.i(new a(str, bf3Var));
        }
    }

    @Override // o.a80, o.ae
    public boolean d(String str) {
        return DownloadedPackageNameCache.a.h(str);
    }

    public final void h(bf3 bf3Var) {
        Iterator it2 = this.a.iterator();
        while (it2.hasNext()) {
            if (((bf3) ((WeakReference) ((Pair) it2.next()).second).get()) == bf3Var) {
                it2.remove();
            }
        }
    }

    @Override // o.a80, o.ae
    public void insertAdApkDownloadTask(String str, String str2, String str3, String str4) {
        com.snaptube.taskManager.datasets.a aVar = new com.snaptube.taskManager.datasets.a();
        aVar.a0(str);
        aVar.w = f(str);
        aVar.r = DownloadInfo.ContentType.APP;
        aVar.k = str;
        aVar.f487o = str2;
        aVar.l = str3;
        aVar.P(g(str));
        aVar.B = TaskInfo.ContentType.APK;
        aVar.Z(str4);
        try {
            if (TaskInfoDBUtils.N0(aVar.w) == null) {
                di2.s(aVar.i());
            }
        } catch (Throwable unused) {
        }
        TaskInfoDBUtils.j(aVar, null);
    }

    @Override // o.a80, o.ae
    public boolean installDownloadedApk(String str) {
        TaskInfo N0 = TaskInfoDBUtils.N0(f(str));
        if (N0 != null && N0.i == TaskInfo.TaskStatus.FINISH) {
            AdLogV2Event l = AdLogAttributionCache.j().l(str);
            if (l == null) {
                l = AdLogV2Event.a.b(AdLogV2Action.MANUALLY_INSTALL).H(str).a();
            } else {
                l.setAction(AdLogV2Action.MANUALLY_INSTALL);
            }
            com.snaptube.ads_log_v2.b.g().j(l);
            return ho3.g(N0.i());
        }
        return false;
    }
}
