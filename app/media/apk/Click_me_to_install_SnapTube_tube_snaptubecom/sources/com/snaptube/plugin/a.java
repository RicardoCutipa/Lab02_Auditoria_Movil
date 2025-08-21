package com.snaptube.plugin;

import android.content.Context;
import android.net.NetworkInfo;
import android.os.Looper;
import android.text.TextUtils;
import com.dayuwuxian.em.api.proto.PluginInfo;
import com.phoenix.utils.ThreadPool;
import com.snaptube.plugin.PluginInstallationStatus;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import o.ky5;
import o.ny5;
import o.o18;
import o.q18;
import o.v3;
import o.w3;
import o.yh;
import o.z35;
import rx.subjects.PublishSubject;
/* loaded from: classes3.dex */
public final class a implements ReceiverMonitor.c {
    public static final String m = "a";
    public ScheduledThreadPoolExecutor f;
    public int g;
    public volatile boolean a = false;
    public volatile boolean b = false;
    public final PluginInfoCache c = new PluginInfoCache();
    public final PublishSubject d = PublishSubject.W0();
    public final Map e = new HashMap();
    public final Set i = new HashSet();
    public boolean j = false;
    public boolean k = false;
    public final TaskMessageCenter.d l = new C0388a();
    public Context h = PhoenixApplication.y();

    /* renamed from: com.snaptube.plugin.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public class C0388a extends TaskMessageCenter.d {

        /* renamed from: com.snaptube.plugin.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class RunnableC0389a implements Runnable {
            public final /* synthetic */ PluginInstallationStatus a;
            public final /* synthetic */ TaskInfo b;

            /* renamed from: com.snaptube.plugin.a$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes3.dex */
            public class RunnableC0390a implements Runnable {
                public RunnableC0390a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    String g = RunnableC0389a.this.b.g();
                    ky5.M0(g, "download success" + RunnableC0389a.this.a.a(), RunnableC0389a.this.b.c, "taskFailedTimes : " + RunnableC0389a.this.b.C);
                    if (RunnableC0389a.this.a.b().isSupported()) {
                        TaskInfo taskInfo = RunnableC0389a.this.b;
                        PluginNotify.a(taskInfo, 7, taskInfo.c);
                        RxBus.d().g(1110, RunnableC0389a.this.a.b().getName());
                    } else {
                        TaskInfo taskInfo2 = RunnableC0389a.this.b;
                        PluginNotify.a(taskInfo2, 5, taskInfo2.c);
                    }
                    a.this.y().onNext(RunnableC0389a.this.a);
                }
            }

            public RunnableC0389a(PluginInstallationStatus pluginInstallationStatus, TaskInfo taskInfo) {
                this.a = pluginInstallationStatus;
                this.b = taskInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.a.b().tryLoadNewestVersion(this.a);
                o18.k(new RunnableC0390a());
            }
        }

        public C0388a() {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
            if (taskInfo.i == TaskInfo.TaskStatus.RUNNING) {
                k(taskInfo);
                if (taskInfo.b != TaskInfo.TaskType.TASK_PLUGIN) {
                    return;
                }
                ky5.M0(taskInfo.t(), "downloading", taskInfo.c, "taskFailedTimes : " + taskInfo.C);
            }
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            k(taskInfo);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
        }

        public final void k(TaskInfo taskInfo) {
            PluginInstallationStatus u;
            if (taskInfo != null && taskInfo.b == TaskInfo.TaskType.TASK_PLUGIN && (u = a.u(taskInfo)) != null) {
                PluginInstallationStatus.Status c = u.c();
                if (c == PluginInstallationStatus.Status.FAILED) {
                    if (a.this.m(u.b())) {
                        boolean Q = a.this.Q(u.b(), "auto-retry-when-fail");
                        u.d("can retry download " + Q);
                    } else {
                        u.d("can not retry download");
                    }
                    PluginNotify.a(taskInfo, 5, taskInfo.c);
                    String g = taskInfo.g();
                    ky5.M0(g, "download fail" + u.a(), taskInfo.c, "taskFailedTimes : " + taskInfo.C);
                } else if (c == PluginInstallationStatus.Status.PENDING) {
                    PluginNotify.a(taskInfo, 1, taskInfo.c);
                } else if (c == PluginInstallationStatus.Status.PAUSED) {
                    PluginNotify.a(taskInfo, 4, taskInfo.c);
                } else if (c == PluginInstallationStatus.Status.INSTALLING) {
                    PluginNotify.a(taskInfo, 3, taskInfo.c);
                } else if (c == PluginInstallationStatus.Status.SUCCESS) {
                    o18.i(new RunnableC0389a(u, taskInfo));
                    return;
                }
                a.this.y().onNext(u);
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.n(PhoenixApplication.y());
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public final /* synthetic */ Context a;

        public c(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (z35.B(this.a) && !Config.F2()) {
                a.this.g++;
                try {
                    a.this.t();
                } catch (Throwable th) {
                    th.printStackTrace();
                }
            }
            a.this.M(this.a, 10L);
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class d {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TaskInfo.TaskStatus.values().length];
            a = iArr;
            try {
                iArr[TaskInfo.TaskStatus.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TaskInfo.TaskStatus.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TaskInfo.TaskStatus.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TaskInfo.TaskStatus.FINISH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[TaskInfo.TaskStatus.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[TaskInfo.TaskStatus.DELETED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public a() {
        K();
        M(this.h, 3L);
        s();
        N();
    }

    public static boolean C() {
        if (System.currentTimeMillis() - Config.w0() > GlobalConfig.getPluginCheckMaxAge()) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void F(CountDownLatch countDownLatch) {
        countDownLatch.countDown();
        ProductionEnv.debugLog(m, "requestLatch countdown");
    }

    public static /* synthetic */ void H(Throwable th) {
        String str = m;
        ProductionEnv.debugLog(str, "Error when fetch plugin info: " + th);
    }

    public static PluginInstallationStatus u(TaskInfo taskInfo) {
        PluginId fromName;
        PluginInstallationStatus.Status status;
        if (taskInfo == null || (fromName = PluginId.fromName(ny5.s(taskInfo.w))) == null) {
            return null;
        }
        switch (d.a[taskInfo.i.ordinal()]) {
            case 1:
                status = PluginInstallationStatus.Status.PENDING;
                break;
            case 2:
                status = PluginInstallationStatus.Status.INSTALLING;
                break;
            case 3:
                status = PluginInstallationStatus.Status.PAUSED;
                break;
            case 4:
                status = PluginInstallationStatus.Status.SUCCESS;
                break;
            case 5:
                status = PluginInstallationStatus.Status.FAILED;
                break;
            case 6:
                status = PluginInstallationStatus.Status.UNKNOWN;
                break;
            default:
                status = PluginInstallationStatus.Status.UNKNOWN;
                break;
        }
        return new PluginInstallationStatus(fromName, status, taskInfo.c, taskInfo.f, "");
    }

    public final int A(PluginId pluginId) {
        int i;
        synchronized (this.e) {
            try {
                Integer num = (Integer) this.e.get(pluginId);
                i = 1;
                if (num != null && num.intValue() < 3) {
                    i = 1 + num.intValue();
                }
                this.e.put(pluginId, Integer.valueOf(i));
            } catch (Throwable th) {
                throw th;
            }
        }
        return i;
    }

    public final boolean B(long j) {
        if (j > GlobalConfig.getPluginMobileDownloadSizeLimit()) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ void D(String str, String str2, boolean z) {
        boolean z2;
        synchronized (this.i) {
            z2 = !this.i.contains(str);
            this.i.add(str);
        }
        PluginId fromName = PluginId.fromName(str);
        if (!z2 && !C()) {
            O(fromName, z);
        } else if (t()) {
            p(this.h, fromName, str2, z);
        }
    }

    public final /* synthetic */ void E() {
        if (!C() || !t()) {
            return;
        }
        n(PhoenixApplication.y());
    }

    public final /* synthetic */ void G(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PluginInfo pluginInfo = (PluginInfo) it2.next();
            this.c.d(pluginInfo);
            String str = m;
            ProductionEnv.debugLog(str, "Plugin info: " + pluginInfo);
        }
    }

    public final /* synthetic */ void I() {
        Config.L5(System.currentTimeMillis(), this.c.c());
        String str = m;
        ProductionEnv.debugLog(str, "Last check time:" + System.currentTimeMillis() + ", success:" + this.c.c());
    }

    public final /* synthetic */ void J(RxBus.d dVar) {
        String str;
        boolean z;
        Object obj = dVar.d;
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = dVar.e;
        if (obj2 instanceof Boolean) {
            z = ((Boolean) obj2).booleanValue();
        } else {
            z = true;
        }
        if (!TextUtils.isEmpty(str)) {
            r(str, "upgrade_when_plugin_fails", z);
        }
    }

    public final void K() {
        synchronized (a.class) {
            try {
                if (!this.b) {
                    this.b = true;
                    ReceiverMonitor.d().c(this);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void L() {
        synchronized (this.l) {
            try {
                if (!this.a) {
                    this.a = true;
                    PhoenixApplication.J().x(this.l);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void M(Context context, long j) {
        if (!Config.F2() && this.g <= 10) {
            if (this.f == null) {
                this.f = new ScheduledThreadPoolExecutor(1);
            }
            this.f.schedule(new c(context), j, TimeUnit.SECONDS);
            return;
        }
        ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = this.f;
        if (scheduledThreadPoolExecutor != null) {
            scheduledThreadPoolExecutor.shutdown();
            this.f = null;
        }
        n(context);
    }

    public final void N() {
        RxBus.d().c(1107).a0().W(yh.c()).r0(new w3() { // from class: o.ay5
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.plugin.a.this.J((RxBus.d) obj);
            }
        });
    }

    public final void O(PluginId pluginId, boolean z) {
        PluginInfo v;
        TaskInfo N0;
        if (z && (v = v(pluginId)) != null && (N0 = TaskInfoDBUtils.N0(ny5.h(v.name, v.version))) != null && TaskInfoDBUtils.S(N0)) {
            RxBus.d().g(1108, pluginId);
        }
    }

    public boolean P(Context context) {
        PluginId[] values;
        PluginStatus z;
        if (!z35.B(context) || !Config.F2()) {
            return false;
        }
        if (!Config.F2()) {
            y().onNext(new PluginInstallationStatus(PluginId.FFMPEG, PluginInstallationStatus.Status.FAILED, 0, 0L, "fetch Plugin failed"));
            return false;
        }
        for (PluginId pluginId : PluginId.values()) {
            if (PluginId.FFMPEG == pluginId && ((z = z(pluginId)) == PluginStatus.NOT_INSTALLED || z == PluginStatus.NEED_UPGRADE)) {
                Q(pluginId, PluginId.PLUGIN_FFMPEG);
            }
        }
        return true;
    }

    public boolean Q(PluginId pluginId, String str) {
        PluginInfo v = v(pluginId);
        TaskInfo j = ny5.j(v, str);
        if (j == null) {
            y().onNext(new PluginInstallationStatus(pluginId, PluginInstallationStatus.Status.FAILED, 0, 0L, w(str, v).toString()));
        } else {
            L();
            A(pluginId);
            TaskInfoDBUtils.j(j, null);
        }
        if (j != null) {
            return true;
        }
        return false;
    }

    public final boolean m(PluginId pluginId) {
        boolean z;
        synchronized (this.e) {
            try {
                Integer num = (Integer) this.e.get(pluginId);
                if (num != null && num.intValue() >= 3) {
                    z = false;
                }
                z = true;
            } finally {
            }
        }
        return z;
    }

    public boolean n(Context context) {
        if (this.k) {
            return false;
        }
        return o(context, PluginId.values(), "auto_upgrade");
    }

    public final boolean o(Context context, PluginId[] pluginIdArr, String str) {
        if (!Config.F2()) {
            return false;
        }
        boolean z = !z35.G(context);
        boolean isDownloadPluginInMobileNetworkEnabled = GlobalConfig.isDownloadPluginInMobileNetworkEnabled();
        for (PluginId pluginId : pluginIdArr) {
            PluginInfo v = v(pluginId);
            if (v != null) {
                if (z) {
                    if (pluginId == PluginId.FFMPEG && Config.W3()) {
                        P(context);
                    } else if (isDownloadPluginInMobileNetworkEnabled) {
                        if (B(v.size.longValue())) {
                        }
                    }
                }
                PluginStatus z2 = z(pluginId);
                if (pluginId.shouldDownload() && (z2 == PluginStatus.NOT_INSTALLED || z2 == PluginStatus.NEED_UPGRADE)) {
                    Q(pluginId, str);
                }
            }
        }
        return true;
    }

    public final boolean p(Context context, PluginId pluginId, String str, boolean z) {
        if (!Config.F2()) {
            return false;
        }
        if ((!z35.G(context)) && !GlobalConfig.isDownloadPluginInMobileNetworkEnabled()) {
            return false;
        }
        PluginStatus z2 = z(pluginId);
        if (!pluginId.shouldDownload()) {
            return false;
        }
        if (this.j || z2 == PluginStatus.NEED_UPGRADE) {
            Q(pluginId, str);
            if (z) {
                RxBus.d().g(1108, pluginId);
            }
        }
        return true;
    }

    public void q() {
        PluginId pluginId = PluginId.FFMPEG;
        ny5.c(pluginId, pluginId.getCurrentVersion());
    }

    public final void r(final String str, final String str2, final boolean z) {
        ThreadPool.a(new Runnable() { // from class: o.fy5
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.plugin.a.this.D(str, str2, z);
            }
        });
    }

    public final void s() {
        ThreadPool.a(new Runnable() { // from class: o.zx5
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.plugin.a.this.E();
            }
        });
    }

    public synchronized boolean t() {
        if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            ny5.e().W(q18.c).y(new v3() { // from class: o.by5
                @Override // o.v3
                public final void call() {
                    com.snaptube.plugin.a.F(countDownLatch);
                }
            }).t0(new w3() { // from class: o.cy5
                @Override // o.w3
                public final void call(Object obj) {
                    com.snaptube.plugin.a.this.G((List) obj);
                }
            }, new w3() { // from class: o.dy5
                @Override // o.w3
                public final void call(Object obj) {
                    com.snaptube.plugin.a.H((Throwable) obj);
                }
            }, new v3() { // from class: o.ey5
                @Override // o.v3
                public final void call() {
                    com.snaptube.plugin.a.this.I();
                }
            });
            try {
                String str = m;
                ProductionEnv.debugLog(str, "requestLatch before await");
                countDownLatch.await();
                ProductionEnv.debugLog(str, "requestLatch after await");
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            String str2 = m;
            ProductionEnv.debugLog(str2, "fetchPluginInfo result returned: " + this.c.c());
        } else {
            throw new AssertionError("fetchPluginInfo() must not be invoked in main thread!");
        }
        return this.c.c();
    }

    public PluginInfo v(PluginId pluginId) {
        return this.c.b(pluginId);
    }

    public final StringBuilder w(String str, PluginInfo pluginInfo) {
        StringBuilder sb = new StringBuilder();
        sb.append("refer = ");
        sb.append(str);
        sb.append("taskInfo == null");
        if (pluginInfo == null) {
            sb.append("pluginInfo == null");
        } else {
            sb.append("name:");
            sb.append(pluginInfo.name);
            sb.append("support:");
            sb.append(pluginInfo.supported);
            sb.append("version:");
            sb.append(pluginInfo.version);
            sb.append("cpuabi:");
            sb.append(pluginInfo.cpu_abi);
            sb.append("url:");
            sb.append(pluginInfo.url);
            sb.append("md5");
            sb.append(pluginInfo.md5);
            PluginId fromName = PluginId.fromName(pluginInfo.name);
            if (fromName == null) {
                sb.append("pluginIdentity == null");
            } else {
                sb.append("pluginIdentity minVersion:");
                sb.append(fromName.getRequiredMinVersion());
            }
        }
        return sb;
    }

    @Override // com.snaptube.premium.receiver.ReceiverMonitor.c
    public void x(NetworkInfo networkInfo) {
        ThreadPool.a(new b());
    }

    public PublishSubject y() {
        return this.d;
    }

    public PluginStatus z(PluginId pluginId) {
        PluginStatus pluginStatus = PluginStatus.NOT_INSTALLED;
        String o2 = ny5.o(pluginId);
        if (!TextUtils.isEmpty(o2)) {
            pluginStatus = PluginStatus.INSTALLED;
        } else if (pluginId.hasLocalBackup()) {
            pluginStatus = PluginStatus.INSTALLED;
            o2 = pluginId.getRequiredMinVersion();
        }
        PluginInfo b2 = this.c.b(pluginId);
        if (b2 == null) {
            return pluginStatus;
        }
        if (b2.supported.booleanValue() && ny5.v(o2, b2.version)) {
            return PluginStatus.NEED_UPGRADE;
        }
        if (!b2.supported.booleanValue() && pluginStatus != PluginStatus.INSTALLED) {
            return PluginStatus.UNSUPPORTED;
        }
        return pluginStatus;
    }
}
