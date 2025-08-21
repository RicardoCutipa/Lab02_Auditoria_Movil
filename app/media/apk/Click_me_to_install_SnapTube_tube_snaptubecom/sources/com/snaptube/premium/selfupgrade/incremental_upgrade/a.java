package com.snaptube.premium.selfupgrade.incremental_upgrade;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager;
import com.snaptube.premium.selfupgrade.force.AppForceUpdateHelper;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import o.ml3;
import o.t57;
import o.vv7;
import o.z35;
/* loaded from: classes4.dex */
public class a extends TaskMessageCenter.d {
    public static int m;
    public IUpgradeDownloader$DownloadMode b;
    public String c;
    public String d;
    public long e;
    public int f;
    public d g;
    public UpgradeConfig h;
    public String i;
    public boolean j;
    public String k;
    public String l;

    /* renamed from: com.snaptube.premium.selfupgrade.incremental_upgrade.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class RunnableC0433a implements Runnable {
        public final /* synthetic */ IUpgradeDownloader$DownloadMode a;
        public final /* synthetic */ UpgradeConfig b;
        public final /* synthetic */ d c;

        public RunnableC0433a(IUpgradeDownloader$DownloadMode iUpgradeDownloader$DownloadMode, UpgradeConfig upgradeConfig, d dVar) {
            this.a = iUpgradeDownloader$DownloadMode;
            this.b = upgradeConfig;
            this.c = dVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.r(this.a, this.b, this.c);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ TaskInfo a;

        /* renamed from: com.snaptube.premium.selfupgrade.incremental_upgrade.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0434a implements Runnable {
            public final /* synthetic */ TaskInfo a;

            public RunnableC0434a(TaskInfo taskInfo) {
                this.a = taskInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                b bVar = b.this;
                a.this.x(bVar.a, this.a);
            }
        }

        public b(TaskInfo taskInfo) {
            this.a = taskInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.a.post(new RunnableC0434a(TaskInfoDBUtils.N0(a.this.d)));
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TaskInfo.TaskStatus.values().length];
            a = iArr;
            try {
                iArr[TaskInfo.TaskStatus.FINISH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TaskInfo.TaskStatus.DELETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TaskInfo.TaskStatus.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TaskInfo.TaskStatus.PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[TaskInfo.TaskStatus.RUNNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[TaskInfo.TaskStatus.PAUSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void a(boolean z, IUpgradeDownloader$DownloadMode iUpgradeDownloader$DownloadMode, String str, ml3 ml3Var, UpgradeConfig upgradeConfig);
    }

    public a() {
        super(new Handler(Looper.getMainLooper()));
        this.b = IUpgradeDownloader$DownloadMode.UNKNOWN;
    }

    public static TaskInfo o(UpgradeConfig upgradeConfig, ml3 ml3Var) {
        ml3Var.h0(PhoenixApplication.y().getPackageName());
        ml3Var.k0(upgradeConfig.getVersion());
        ml3Var.t0 = vv7.y();
        ml3Var.k = upgradeConfig.getUpdateTitle();
        if (upgradeConfig.canPatchUpdate()) {
            ml3Var.f487o = upgradeConfig.getPatchUrl();
            ml3Var.v = upgradeConfig.getPatchMd5();
        }
        if (upgradeConfig.canFullUpdate()) {
            ml3Var.w0 = upgradeConfig.getFullUrl();
            ml3Var.x0 = upgradeConfig.getFullMd5();
        }
        if (upgradeConfig.usePatchUpdate()) {
            ml3Var.y0 = 0;
        } else if (upgradeConfig.canFullUpdate()) {
            ml3Var.y0 = 1;
            ml3Var.f487o = upgradeConfig.getFullUrl();
            ml3Var.v = upgradeConfig.getFullMd5();
        }
        ml3Var.w = ml3.a0(ml3Var);
        return ml3Var;
    }

    public static ml3 q(UpgradeConfig upgradeConfig, boolean z, String str, String str2) {
        if (CheckSelfUpgradeManager.k(upgradeConfig)) {
            ml3 ml3Var = new ml3();
            o(upgradeConfig, ml3Var);
            ml3Var.B = TaskInfo.ContentType.PATCH;
            ml3Var.U = z;
            ml3Var.c0(Config.v());
            ml3Var.e0(com.snaptube.premium.selfupgrade.incremental_upgrade.b.g(upgradeConfig));
            ml3Var.d0(CheckSelfUpgradeManager.H(upgradeConfig));
            ml3Var.g0(upgradeConfig.getFullFileSize());
            ml3Var.i0(str);
            ml3Var.j0(str2);
            return ml3Var;
        }
        throw new IllegalStateException("upgradeConfig not ready for download");
    }

    public void A(String str) {
        this.i = str;
    }

    public void B(String str) {
        this.l = str;
    }

    public final boolean C(boolean z) {
        boolean z2 = true;
        if (!t57.i()) {
            return true;
        }
        boolean v = v();
        if (z) {
            return false;
        }
        if (Config.f4()) {
            return (v || s()) ? false : false;
        }
        return !v;
    }

    public void D(IUpgradeDownloader$DownloadMode iUpgradeDownloader$DownloadMode, UpgradeConfig upgradeConfig, d dVar) {
        this.h = upgradeConfig;
        this.a.post(new RunnableC0433a(iUpgradeDownloader$DownloadMode, upgradeConfig, dVar));
    }

    @Override // com.snaptube.taskManager.TaskMessageCenter.d
    public void f(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (this.e == ((Long) it2.next()).longValue()) {
                w(false, null);
            }
        }
    }

    @Override // com.snaptube.taskManager.TaskMessageCenter.d
    public void g(long j) {
    }

    @Override // com.snaptube.taskManager.TaskMessageCenter.d
    public void h(TaskInfo taskInfo) {
    }

    @Override // com.snaptube.taskManager.TaskMessageCenter.d
    public void i(TaskInfo taskInfo) {
        int i;
        if (!TextUtils.equals(this.d, taskInfo.w) || !(taskInfo instanceof ml3)) {
            return;
        }
        ml3 ml3Var = (ml3) taskInfo;
        this.e = ml3Var.a;
        int i2 = c.a[taskInfo.i.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (this.b == IUpgradeDownloader$DownloadMode.AUTOMATIC && (i = this.f) < 3) {
                        this.f = i + 1;
                        p(ml3Var);
                        return;
                    }
                    w(false, null);
                    return;
                }
                return;
            }
            w(false, null);
            return;
        }
        w(true, ml3Var);
        AppForceUpdateHelper.a.q(true);
    }

    @Override // com.snaptube.taskManager.TaskMessageCenter.d
    public void j(TaskInfo taskInfo) {
    }

    public final void p(TaskInfo taskInfo) {
        boolean z;
        if (this.b == IUpgradeDownloader$DownloadMode.MANUALLY) {
            z = true;
        } else {
            z = false;
        }
        taskInfo.x = z;
        this.d = taskInfo.w;
        TaskInfoDBUtils.A().execute(new b(taskInfo));
    }

    public final void r(IUpgradeDownloader$DownloadMode iUpgradeDownloader$DownloadMode, UpgradeConfig upgradeConfig, d dVar) {
        String version;
        long fullFileSize;
        IUpgradeDownloader$DownloadMode iUpgradeDownloader$DownloadMode2;
        ml3 ml3Var;
        if (iUpgradeDownloader$DownloadMode != IUpgradeDownloader$DownloadMode.UNKNOWN && ((iUpgradeDownloader$DownloadMode == (iUpgradeDownloader$DownloadMode2 = this.b) || iUpgradeDownloader$DownloadMode2 != IUpgradeDownloader$DownloadMode.MANUALLY) && upgradeConfig != null)) {
            this.g = dVar;
            this.c = upgradeConfig.getVersion();
            this.b = iUpgradeDownloader$DownloadMode;
            this.e = -1L;
            this.f = 0;
            try {
                ml3Var = q(upgradeConfig, GlobalConfig.isEnableAppUpgradeDownloadWithMobile(), this.k, this.l);
            } catch (IllegalStateException e) {
                ProductionEnv.errorLog("IncrementalDownloader", "taskInfo not valid");
                ml3 ml3Var2 = new ml3();
                ml3Var2.v = upgradeConfig.getFullMd5();
                com.snaptube.premium.selfupgrade.incremental_upgrade.b.l(ml3Var2, "build_taskinfo_error");
                e.printStackTrace();
                ml3Var = null;
            }
            if (ml3Var == null) {
                ml3 ml3Var3 = new ml3();
                ml3Var3.v = upgradeConfig.getFullMd5();
                com.snaptube.premium.selfupgrade.incremental_upgrade.b.l(ml3Var3, "build_taskinfo_error");
                return;
            }
            if (!TextUtils.isEmpty(this.i)) {
                ml3Var.V = this.i;
            }
            ml3Var.k = PhoenixApplication.y().getString(R.string.self_upgrade_task_title);
            p(ml3Var);
            return;
        }
        ml3 ml3Var4 = new ml3();
        ml3Var4.V = this.i;
        try {
            ml3Var4.e0(com.snaptube.premium.selfupgrade.incremental_upgrade.b.g(upgradeConfig));
            ml3Var4.d0(CheckSelfUpgradeManager.H(upgradeConfig));
            if (upgradeConfig == null) {
                version = "";
            } else {
                version = upgradeConfig.getVersion();
            }
            ml3Var4.k0(version);
            if (upgradeConfig == null) {
                fullFileSize = 0;
            } else {
                fullFileSize = upgradeConfig.getFullFileSize();
            }
            ml3Var4.g0(fullFileSize);
            if (upgradeConfig != null) {
                ml3Var4.v = upgradeConfig.getFullMd5();
            }
            com.snaptube.premium.selfupgrade.incremental_upgrade.b.l(ml3Var4, "download_start_cancel");
        } catch (Exception unused) {
            com.snaptube.premium.selfupgrade.incremental_upgrade.b.l(ml3Var4, "download_start_cancel");
        }
    }

    public final boolean s() {
        if (this.h.getPriority() == UpgradeConfig.UpdatePriority.STRONG && TimeUnit.MILLISECONDS.toDays(System.currentTimeMillis() - CheckSelfUpgradeManager.L()) >= 3) {
            return true;
        }
        return false;
    }

    public String t() {
        return this.d;
    }

    public final boolean u(boolean z) {
        if (z) {
            return false;
        }
        if (Config.f4() && s()) {
            return false;
        }
        return true;
    }

    public final boolean v() {
        if (z35.s() == 1) {
            return true;
        }
        return false;
    }

    public final synchronized void w(boolean z, ml3 ml3Var) {
        boolean z2;
        try {
            PhoenixApplication.J().y(this);
            this.d = null;
            this.e = -1L;
            IUpgradeDownloader$DownloadMode iUpgradeDownloader$DownloadMode = this.b;
            this.b = IUpgradeDownloader$DownloadMode.UNKNOWN;
            CheckSelfUpgradeManager.T(iUpgradeDownloader$DownloadMode.name(), z, this.f);
            if (this.g != null) {
                if (z && ml3Var != null && ml3Var.i() != null && new File(ml3Var.i()).exists()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (ml3Var != null && !TextUtils.isEmpty(this.i)) {
                    ml3Var.V = this.i;
                }
                this.g.a(z2, iUpgradeDownloader$DownloadMode, this.c, ml3Var, this.h);
            }
            CheckSelfUpgradeManager.J().v(iUpgradeDownloader$DownloadMode);
        } catch (Throwable th) {
            throw th;
        }
    }

    public final void x(TaskInfo taskInfo, TaskInfo taskInfo2) {
        ml3 ml3Var;
        String str;
        TaskInfo.TaskStatus taskStatus;
        boolean z = taskInfo.U;
        if (taskInfo2 instanceof ml3) {
            ml3Var = (ml3) taskInfo2;
            if (ml3Var.i == TaskInfo.TaskStatus.FINISH && ml3Var.i() != null && new File(ml3Var.i()).exists()) {
                if (taskInfo instanceof ml3) {
                    ml3 ml3Var2 = (ml3) taskInfo;
                    ml3Var.j0(ml3Var2.b0());
                    ml3Var.i0(ml3Var2.Z());
                    TaskInfoDBUtils.p(ml3Var);
                }
                w(true, ml3Var);
                return;
            }
            if (!ml3Var.x && taskInfo.x) {
                TaskInfoDBUtils.v(ml3Var.a, true);
            }
            if (this.b == IUpgradeDownloader$DownloadMode.MANUALLY) {
                if (ml3Var.x) {
                    if (!this.j && ((taskStatus = ml3Var.i) == TaskInfo.TaskStatus.RUNNING || taskStatus == TaskInfo.TaskStatus.PENDING)) {
                        TaskInfoDBUtils.t(ml3Var.a, TaskInfo.TaskStatus.PAUSED);
                        return;
                    }
                } else if (ml3Var.S) {
                    TaskInfoDBUtils.t(ml3Var.a, TaskInfo.TaskStatus.DELETED);
                }
            }
        } else {
            ml3Var = null;
        }
        if (this.b == IUpgradeDownloader$DownloadMode.AUTOMATIC) {
            if (C(z)) {
                if (ml3Var == null && (taskInfo instanceof ml3)) {
                    ml3Var = (ml3) taskInfo;
                } else if (ml3Var == null) {
                    ml3Var = new ml3();
                    ml3Var.v = taskInfo.v;
                }
                if (t57.i()) {
                    str = "IsNotWifi";
                } else {
                    str = "ConfigNotAllow";
                }
                com.snaptube.premium.selfupgrade.incremental_upgrade.b.l(ml3Var, str);
                w(false, null);
                return;
            }
            taskInfo.S = u(z);
            if (ml3Var != null && ml3Var.i == TaskInfo.TaskStatus.ERROR) {
                int i = m;
                if (i >= 4) {
                    com.snaptube.premium.selfupgrade.incremental_upgrade.b.l(ml3Var, "retry_time_more_than_four_times");
                    w(false, null);
                    return;
                }
                m = i + 1;
            }
        }
        PhoenixApplication.J().x(this);
        TaskInfoDBUtils.j(taskInfo, null);
    }

    public void y(boolean z) {
        this.j = z;
    }

    public void z(String str) {
        this.k = str;
    }
}
