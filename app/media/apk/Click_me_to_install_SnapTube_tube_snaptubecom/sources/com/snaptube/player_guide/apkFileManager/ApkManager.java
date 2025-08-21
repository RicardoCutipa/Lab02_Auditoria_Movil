package com.snaptube.player_guide.apkFileManager;

import android.text.TextUtils;
import com.snaptube.player_guide.apkFileManager.ApkManager;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.download.rpc.DownloadConstants;
import com.wandoujia.download.utils.StorageUtil;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.LazyThreadSafetyMode;
import kotlin.b;
import o.cr3;
import o.di2;
import o.i14;
import o.nf1;
import o.r83;
import o.rd1;
import o.tu2;
import org.jetbrains.annotations.NotNull;
import rx.c;
/* loaded from: classes3.dex */
public final class ApkManager implements r83 {
    public static final a b = new a(null);
    public static final i14 c = b.a(LazyThreadSafetyMode.SYNCHRONIZED, new tu2() { // from class: com.snaptube.player_guide.apkFileManager.ApkManager$Companion$instance$2
        @Override // o.tu2
        @NotNull
        public final ApkManager invoke() {
            return new ApkManager();
        }
    });
    public String a;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public final ApkManager a() {
            return (ApkManager) ApkManager.c.getValue();
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final Boolean m(ApkManager apkManager, int i) {
        cr3.f(apkManager, "this$0");
        return Boolean.valueOf(apkManager.k(i));
    }

    @Override // o.r83
    public String a(String str, String str2) {
        cr3.f(str, "packageName");
        return str + "_" + str2 + ".apk";
    }

    @Override // o.r83
    public void b(String str) {
        this.a = str;
        ProductionEnv.debugLog("ApkManager", "set mCurrentVersion = " + str);
    }

    @Override // o.r83
    public String c() {
        String str = this.a;
        ProductionEnv.debugLog("ApkManager", "get mCurrentVersion = " + str);
        return this.a;
    }

    @Override // o.r83
    public boolean d(String str) {
        List<TaskInfo> C0 = TaskInfoDBUtils.C0();
        cr3.e(C0, "syncQueryFinishedApkTasks()");
        for (TaskInfo taskInfo : C0) {
            if (taskInfo instanceof com.snaptube.taskManager.datasets.a) {
                com.snaptube.taskManager.datasets.a aVar = (com.snaptube.taskManager.datasets.a) taskInfo;
                if (TextUtils.equals(aVar.getPackageName(), str) && taskInfo.i == TaskInfo.TaskStatus.FINISH && di2.v(aVar.i())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // o.r83
    public String e(String str, String str2) {
        cr3.f(str, "packageName");
        String o2 = o();
        String a2 = a(str, str2);
        return o2 + a2;
    }

    public final boolean h(TaskInfo taskInfo) {
        File file = new File(o());
        if (!file.exists() || !file.isDirectory() || !(taskInfo instanceof com.snaptube.taskManager.datasets.a)) {
            return false;
        }
        com.snaptube.taskManager.datasets.a aVar = (com.snaptube.taskManager.datasets.a) taskInfo;
        if (aVar.V()) {
            TaskInfoDBUtils.n0(taskInfo, "delete_expire_date");
            return true;
        }
        if (aVar.W()) {
            TaskInfoDBUtils.n0(taskInfo, "delete_expire_days");
            return true;
        }
        return false;
    }

    public void i() {
        long v0 = Config.v0();
        long currentTimeMillis = System.currentTimeMillis();
        Thread currentThread = Thread.currentThread();
        ProductionEnv.debugLog("ApkManager", "check When launch => lastCheckTime " + v0 + " and now " + currentTimeMillis + " and currentThread is " + currentThread);
        if (rd1.h(v0, currentTimeMillis)) {
            return;
        }
        List<TaskInfo> C0 = TaskInfoDBUtils.C0();
        cr3.e(C0, "syncQueryFinishedApkTasks()");
        for (TaskInfo taskInfo : C0) {
            boolean h = h(taskInfo);
            String i = taskInfo.i();
            ProductionEnv.debugLog("ApkManager", "checkWithAPKFile => delete task  " + i + " hadDeleteData = " + h);
        }
        boolean k = k(1);
        Config.n5(currentTimeMillis);
        ProductionEnv.debugLog("ApkManager", "checkWithAPKFile => delete dir hadDelete = " + k);
    }

    public final int j() {
        File file = new File(o());
        int i = 0;
        if (!file.exists() || !file.isDirectory()) {
            return 0;
        }
        List C0 = TaskInfoDBUtils.C0();
        cr3.e(C0, "syncQueryFinishedApkTasks()");
        if (C0.isEmpty()) {
            return 0;
        }
        long n = n();
        long p = p(C0);
        if (n > 0 && p < n) {
            return 0;
        }
        long j = p - n;
        int size = C0.size();
        int i2 = 0;
        while (j > 0 && i < size) {
            TaskInfoDBUtils.n0((TaskInfo) C0.get(i), "delete_dir_size");
            j -= ((TaskInfo) C0.get(i)).d;
            Object obj = C0.get(i);
            ProductionEnv.debugLog("ApkManager", " delete file index => " + i + " and target task " + obj + " and remove size = " + j);
            i++;
            i2++;
        }
        ProductionEnv.debugLog("ApkManager", " cleanWithDirSize file and deleteCount => " + i2 + " and totalSize = " + (size - i2));
        return i2;
    }

    public boolean k(int i) {
        if ((i & 1) != 0 && j() > 0) {
            return true;
        }
        return false;
    }

    public final c l(final int i) {
        c K = c.K(new Callable() { // from class: o.ll
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Boolean m;
                m = ApkManager.m(ApkManager.this, i);
                return m;
            }
        });
        cr3.e(K, "fromCallable {\n      delete(deleteFlag)\n    }");
        return K;
    }

    public long n() {
        return Config.e0(50) * 1232896;
    }

    public String o() {
        String e = StorageUtil.e(DownloadConstants.ResourceType.APP);
        return e + ".guide_apps/";
    }

    public final long p(List list) {
        Iterator it2 = list.iterator();
        long j = 0;
        while (it2.hasNext()) {
            j += ((TaskInfo) it2.next()).d;
        }
        return j;
    }
}
