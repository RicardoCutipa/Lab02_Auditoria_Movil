package com.snaptube.premium.app.task;

import android.os.Handler;
import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.snaptube.ads.mraid.download.H5ApkDownloadInfo;
import com.snaptube.ads.mraid.download.IDownloadDelegate;
import com.snaptube.ads.mraid.download.IDownloadInfoChange;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Action;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import o.cr3;
import o.di2;
import o.ho3;
import o.i14;
import o.tu2;
import o.zd;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class PlayableApkDownloadDelegate implements IDownloadDelegate {
    public String b;
    public IDownloadInfoChange c;
    public final String a = PlayableApkDownloadDelegate.class.getCanonicalName();
    public final i14 d = kotlin.b.a(LazyThreadSafetyMode.PUBLICATION, new tu2() { // from class: com.snaptube.premium.app.task.PlayableApkDownloadDelegate$onDataChangedListener$2

        /* loaded from: classes4.dex */
        public static final class a extends TaskMessageCenter.d {
            public final /* synthetic */ PlayableApkDownloadDelegate b;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(PlayableApkDownloadDelegate playableApkDownloadDelegate, Handler handler) {
                super(handler);
                this.b = playableApkDownloadDelegate;
            }

            private final void k(TaskInfo taskInfo) {
                String str;
                String str2;
                String str3;
                int e;
                IDownloadInfoChange iDownloadInfoChange;
                str = this.b.a;
                ProductionEnv.d(str, "onChanged..." + taskInfo);
                if (taskInfo != null && (taskInfo instanceof com.snaptube.taskManager.datasets.a)) {
                    str2 = this.b.b;
                    if (str2 != null) {
                        str3 = this.b.b;
                        com.snaptube.taskManager.datasets.a aVar = (com.snaptube.taskManager.datasets.a) taskInfo;
                        if (TextUtils.equals(str3, aVar.getPackageName())) {
                            aVar.i.ordinal();
                            String packageName = aVar.getPackageName();
                            cr3.e(packageName, "taskInfo.getPackageName()");
                            PlayableApkDownloadDelegate playableApkDownloadDelegate = this.b;
                            TaskInfo.TaskStatus taskStatus = aVar.i;
                            cr3.e(taskStatus, "taskInfo.status");
                            e = playableApkDownloadDelegate.e(taskStatus);
                            H5ApkDownloadInfo h5ApkDownloadInfo = new H5ApkDownloadInfo(packageName, e, aVar.c, aVar.d / 1024);
                            iDownloadInfoChange = this.b.c;
                            if (iDownloadInfoChange != null) {
                                iDownloadInfoChange.onDownloadInfoChange(h5ApkDownloadInfo);
                            }
                        }
                    }
                }
            }

            @Override // com.snaptube.taskManager.TaskMessageCenter.d
            public void f(List list) {
                cr3.f(list, "taskIds");
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    k(TaskInfoDBUtils.x0(((Number) it2.next()).longValue()));
                }
            }

            @Override // com.snaptube.taskManager.TaskMessageCenter.d
            public void g(long j) {
                String str;
                str = this.b.a;
                ProductionEnv.d(str, "onTaskOpened...");
                k(TaskInfoDBUtils.x0(j));
            }

            @Override // com.snaptube.taskManager.TaskMessageCenter.d
            public void h(TaskInfo taskInfo) {
                String str;
                str = this.b.a;
                ProductionEnv.d(str, "onTaskProgress...");
                k(taskInfo);
            }

            @Override // com.snaptube.taskManager.TaskMessageCenter.d
            public void i(TaskInfo taskInfo) {
                String str;
                str = this.b.a;
                ProductionEnv.d(str, "onTaskStatusChanged...");
                k(taskInfo);
            }

            @Override // com.snaptube.taskManager.TaskMessageCenter.d
            public void j(TaskInfo taskInfo) {
                String str;
                str = this.b.a;
                ProductionEnv.d(str, "onTaskVisibilityChanged...");
                k(taskInfo);
            }
        }

        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final a invoke() {
            return new a(PlayableApkDownloadDelegate.this, PhoenixApplication.L());
        }
    });

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TaskInfo.TaskStatus.values().length];
            try {
                iArr[TaskInfo.TaskStatus.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TaskInfo.TaskStatus.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TaskInfo.TaskStatus.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TaskInfo.TaskStatus.FINISH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TaskInfo.TaskStatus.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TaskInfo.TaskStatus.DELETED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            a = iArr;
        }
    }

    public final int e(TaskInfo.TaskStatus taskStatus) {
        switch (a.a[taskStatus.ordinal()]) {
            case 1:
            default:
                return 0;
            case 2:
                return 1;
            case 3:
                return 2;
            case 4:
                return 3;
            case 5:
                return 4;
            case 6:
                return 5;
        }
    }

    public final TaskMessageCenter.d f() {
        return (TaskMessageCenter.d) this.d.getValue();
    }

    @Override // com.snaptube.ads.mraid.download.IDownloadDelegate
    public void insertAdApkDownloadTask(String str, String str2, String str3, String str4) {
        cr3.f(str, "packageName");
        cr3.f(str2, "url");
        PhoenixApplication.J().x(f());
        this.b = str;
        com.snaptube.taskManager.datasets.a aVar = new com.snaptube.taskManager.datasets.a();
        aVar.a0(str);
        aVar.w = zd.f(str);
        aVar.r = DownloadInfo.ContentType.APP;
        aVar.k = str;
        aVar.f487o = str2;
        aVar.l = str3;
        aVar.P(zd.g(str));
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

    @Override // com.snaptube.ads.mraid.download.IDownloadDelegate
    public boolean installDownloadedApk(String str) {
        cr3.f(str, "packageName");
        TaskInfo N0 = TaskInfoDBUtils.N0(zd.f(str));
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

    @Override // com.snaptube.ads.mraid.download.IDownloadDelegate
    public void notifyDownloadInfoChange(IDownloadInfoChange iDownloadInfoChange) {
        cr3.f(iDownloadInfoChange, "downloadInfoChange");
        this.c = iDownloadInfoChange;
    }

    @Override // com.snaptube.ads.mraid.download.IDownloadDelegate
    public boolean pauseDownloadTask(String str) {
        cr3.f(str, "packageName");
        TaskInfo N0 = TaskInfoDBUtils.N0(zd.f(str));
        if (N0 != null && N0.i == TaskInfo.TaskStatus.RUNNING) {
            TaskInfoDBUtils.t(N0.a, TaskInfo.TaskStatus.PAUSED);
            return true;
        }
        return false;
    }

    @Override // com.snaptube.ads.mraid.download.IDownloadDelegate
    public boolean startDownloadTask(String str) {
        cr3.f(str, "packageName");
        TaskInfo N0 = TaskInfoDBUtils.N0(zd.f(str));
        if (N0 != null) {
            TaskInfo.TaskStatus taskStatus = N0.i;
            TaskInfo.TaskStatus taskStatus2 = TaskInfo.TaskStatus.RUNNING;
            if (taskStatus != taskStatus2) {
                TaskInfoDBUtils.t(N0.a, taskStatus2);
                return true;
            }
            return false;
        }
        return false;
    }
}
