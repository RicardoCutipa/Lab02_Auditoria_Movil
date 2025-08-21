package com.snaptube.taskManager;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Handler;
import android.os.Message;
import android.os.PowerManager;
import android.util.LongSparseArray;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.video.g;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import o.gx7;
import o.hl;
import o.i27;
import o.js7;
import o.ky5;
import o.me4;
import o.ml3;
import o.ns1;
import o.pm4;
import o.qm1;
import o.va0;
import o.vu;
import o.y19;
import o.yx7;
/* loaded from: classes4.dex */
public class d implements Handler.Callback {
    public final Context a;
    public vu d;
    public final WifiManager.WifiLock g;
    public PowerManager.WakeLock h;
    public int b = Config.x2();
    public int c = Config.u();
    public final List e = new ArrayList();
    public final Map f = new LinkedHashMap();
    public final ReceiverMonitor.c i = new a();
    public final FfmpegTaskScheduler.e j = new b();
    public final TaskMessageCenter.d k = new c();
    public final SharedPreferences.OnSharedPreferenceChangeListener l = new SharedPreferences$OnSharedPreferenceChangeListenerC0457d();

    /* loaded from: classes4.dex */
    public class a implements ReceiverMonitor.c {
        public a() {
        }

        @Override // com.snaptube.premium.receiver.ReceiverMonitor.c
        public void x(NetworkInfo networkInfo) {
            d.this.z();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements FfmpegTaskScheduler.e {
        public b() {
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.e
        public void a() {
            d.this.z();
        }
    }

    /* loaded from: classes4.dex */
    public class c extends TaskMessageCenter.d {
        public c() {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
            d.this.z();
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            if (d.this.o(taskInfo)) {
                d.this.u(taskInfo);
            }
            d.this.z();
            if (taskInfo.i == TaskInfo.TaskStatus.FINISH) {
                pm4.a(taskInfo);
            }
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
        }
    }

    /* renamed from: com.snaptube.taskManager.d$d  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class SharedPreferences$OnSharedPreferenceChangeListenerC0457d implements SharedPreferences.OnSharedPreferenceChangeListener {

        /* renamed from: com.snaptube.taskManager.d$d$a */
        /* loaded from: classes4.dex */
        public class a implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ int b;

            public a(int i, int i2) {
                this.a = i;
                this.b = i2;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.b = this.a;
                d.this.c = this.b;
                d.this.z();
            }
        }

        public SharedPreferences$OnSharedPreferenceChangeListenerC0457d() {
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if (!"wifi_download_thread".equals(str) && !"data_download_thread".equals(str) && !"setting_enable_wifi_only".equals(str)) {
                if ("key_download_speed_limit".equals(str)) {
                    ns1.b(Config.L());
                    return;
                }
                return;
            }
            yx7.a(new a(Config.x2(), Config.u()));
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TaskInfo.TaskType.values().length];
            a = iArr;
            try {
                iArr[TaskInfo.TaskType.TASK_MP3.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TaskInfo.TaskType.TASK_1080P.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TaskInfo.TaskType.TASK_WEBM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TaskInfo.TaskType.TASK_WEBM_MP3.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[TaskInfo.TaskType.TASK_M4A.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[TaskInfo.TaskType.TASK_VIDEO.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[TaskInfo.TaskType.TASK_DIRECT_DOWNLOAD.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[TaskInfo.TaskType.TASK_APK.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[TaskInfo.TaskType.TASK_PATCH.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[TaskInfo.TaskType.TASK_PLUGIN.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[TaskInfo.TaskType.TASK_EXTRACT_AUDIO.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[TaskInfo.TaskType.TASK_WHATSAPP.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[TaskInfo.TaskType.TASK_LYRIC.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[TaskInfo.TaskType.TASK_BLOB.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[TaskInfo.TaskType.TASK_SUBTITLE.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[TaskInfo.TaskType.TASK_BT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    public d(Context context) {
        this.a = context.getApplicationContext();
        this.h = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "TaskScheduler.wakelock");
        WifiManager wifiManager = (WifiManager) context.getSystemService("wifi");
        if (wifiManager != null) {
            this.g = wifiManager.createWifiLock(3, "TaskScheduler.wifilock");
        } else {
            this.g = null;
        }
    }

    public static void j(SecurityException securityException) {
        boolean z;
        if (ContextCompat.checkSelfPermission(PhoenixApplication.y(), "android.permission.WAKE_LOCK") == 0) {
            z = true;
        } else {
            z = false;
        }
        ProductionEnv.throwExceptForDebugging(new SecurityException("Wake lock granted: " + z, securityException));
    }

    public static boolean p(TaskInfo taskInfo) {
        if (taskInfo == null) {
            return false;
        }
        switch (e.a[taskInfo.b.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return true;
            default:
                return false;
        }
    }

    public final void f() {
        if (!this.h.isHeld()) {
            try {
                this.h.acquire();
            } catch (SecurityException e2) {
                j(e2);
            }
        }
        WifiManager.WifiLock wifiLock = this.g;
        if (wifiLock != null && !wifiLock.isHeld()) {
            try {
                this.g.acquire();
            } catch (SecurityException e3) {
                j(e3);
            }
        }
    }

    public final void g() {
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            gx7 gx7Var = (gx7) it2.next();
            if (gx7Var.I().S) {
                n(gx7Var);
                it2.remove();
            }
        }
    }

    public final void h(TaskInfo taskInfo) {
        gx7 i = i(taskInfo);
        if (i != null) {
            i.v();
            TaskInfoDBUtils.m0(taskInfo.a);
        }
    }

    @Override // android.os.Handler.Callback
    public boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 1) {
            if (i != 2) {
                return false;
            }
            y((TaskInfo) message.obj);
            return true;
        }
        yx7.c.removeMessages(1);
        s();
        return true;
    }

    public final gx7 i(TaskInfo taskInfo) {
        switch (e.a[taskInfo.b.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
                return new g(this.a, taskInfo);
            case 7:
                return new qm1(this.a, taskInfo);
            case 8:
                if (!(taskInfo instanceof com.snaptube.taskManager.datasets.a)) {
                    return null;
                }
                return new hl(this.a, (com.snaptube.taskManager.datasets.a) taskInfo);
            case 9:
                if (!(taskInfo instanceof ml3)) {
                    return null;
                }
                return new i27(this.a, (ml3) taskInfo);
            case 10:
                return new ky5(this.a, taskInfo);
            case 11:
                return new com.snaptube.taskManager.task.video.c(this.a, taskInfo);
            case 12:
                return new y19(this.a, taskInfo);
            case 13:
                return new me4(this.a, taskInfo);
            case 14:
                return new va0(this.a, taskInfo);
            case 15:
                return new js7(this.a, taskInfo);
            default:
                return null;
        }
    }

    public final void k(LongSparseArray longSparseArray, List list) {
        for (gx7 gx7Var : this.e) {
            TaskInfo taskInfo = (TaskInfo) longSparseArray.get(gx7Var.H());
            if (taskInfo != null && taskInfo.U) {
                return;
            }
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TaskInfo taskInfo2 = (TaskInfo) it2.next();
            if (taskInfo2.U) {
                it2.remove();
                x(taskInfo2);
                return;
            }
        }
    }

    public final void l(int i, int i2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        while (this.e.size() > i) {
            List list = this.e;
            gx7 gx7Var = (gx7) list.remove(list.size() - 1);
            if (!z && gx7Var.I().B()) {
                arrayList.add(0, gx7Var);
            } else if (v(z, gx7Var)) {
                n(gx7Var);
            }
        }
        while (arrayList.size() > i2) {
            n((gx7) arrayList.remove(arrayList.size() - 1));
        }
        if (!arrayList.isEmpty()) {
            this.e.addAll(arrayList);
        }
        if (!z2) {
            g();
        }
    }

    public final void m(long j) {
        TaskInfoDBUtils.h1(j, TaskInfo.TaskStatus.PENDING);
    }

    public final void n(gx7 gx7Var) {
        gx7Var.J();
        m(gx7Var.H());
    }

    public final boolean o(TaskInfo taskInfo) {
        if (taskInfo.b == TaskInfo.TaskType.TASK_SUBTITLE) {
            return true;
        }
        return false;
    }

    public final boolean q(TaskInfo taskInfo) {
        TaskInfo.TaskStatus taskStatus;
        if (o(taskInfo) && ((taskStatus = taskInfo.i) == TaskInfo.TaskStatus.RUNNING || taskStatus == TaskInfo.TaskStatus.PENDING || taskStatus == TaskInfo.TaskStatus.PAUSED)) {
            return true;
        }
        return false;
    }

    public final void r() {
        if (this.h.isHeld()) {
            this.h.release();
        }
        WifiManager.WifiLock wifiLock = this.g;
        if (wifiLock != null && wifiLock.isHeld()) {
            this.g.release();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0200  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0222 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0194 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:189:0x01ef A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01bf A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s() {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.taskManager.d.s():void");
    }

    public final void t(Map map) {
        ProductionEnv.d("TaskScheduler", "scheduleSubtitleTask");
        if (map.isEmpty()) {
            ProductionEnv.d("TaskScheduler", "没有字幕需要下载>> ");
            return;
        }
        Iterator it2 = this.f.values().iterator();
        while (it2.hasNext()) {
            TaskInfo taskInfo = (TaskInfo) it2.next();
            TaskInfo.TaskStatus taskStatus = taskInfo.i;
            if (taskStatus == TaskInfo.TaskStatus.FINISH || taskStatus == TaskInfo.TaskStatus.ERROR) {
                it2.remove();
                ProductionEnv.d("TaskScheduler", "移除已完成字幕下载 >> " + taskInfo.i());
            }
        }
        if (!this.f.isEmpty()) {
            ProductionEnv.d("TaskScheduler", "当前有字幕在下载，不触发下一个字幕下载 >> " + ((TaskInfo) this.f.values().iterator().next()).i());
            return;
        }
        TaskInfo taskInfo2 = (TaskInfo) map.values().iterator().next();
        ProductionEnv.d("TaskScheduler", "触发一个字幕下载>> filePath =" + taskInfo2.i());
        x(taskInfo2);
    }

    public final void u(TaskInfo taskInfo) {
        yx7.c.removeMessages(2);
        Message obtain = Message.obtain();
        obtain.what = 2;
        obtain.obj = taskInfo;
        yx7.c.sendMessage(obtain);
    }

    public final boolean v(boolean z, gx7 gx7Var) {
        if (!z) {
            return true;
        }
        if ((gx7Var instanceof ky5) || gx7Var.I().U) {
            return false;
        }
        return gx7Var.I().x;
    }

    public void w() {
        yx7.f(this);
        this.d = new vu("task-scheduler", 0, yx7.d());
        ns1.b(Config.L());
        PhoenixApplication.J().x(this.k);
        Config.c0().registerOnSharedPreferenceChangeListener(this.l);
        ReceiverMonitor.d().c(this.i);
        FfmpegTaskScheduler.y().h(this.j);
        z();
    }

    public final void x(TaskInfo taskInfo) {
        TaskInfo.TaskStatus taskStatus = taskInfo.i;
        TaskInfo.TaskStatus taskStatus2 = TaskInfo.TaskStatus.RUNNING;
        if (taskStatus != taskStatus2 && TaskInfoDBUtils.i1(taskInfo.a, taskStatus, taskStatus2) <= 0) {
            return;
        }
        taskInfo.i = taskStatus2;
        gx7 i = i(taskInfo);
        if (i == null) {
            ProductionEnv.errorLog("TaskScheduler", "Unsupported task type: " + taskInfo.b);
            return;
        }
        ProductionEnv.i("TaskScheduler", "startTask: type:" + taskInfo.b + " title:" + taskInfo.k + " Referrer:" + taskInfo.n() + " path:" + taskInfo.i());
        if (o(taskInfo)) {
            this.f.put(i.F(), taskInfo);
        } else {
            this.e.add(i);
        }
        this.d.g(i);
    }

    public final void y(TaskInfo taskInfo) {
        TaskInfo.TaskStatus taskStatus = taskInfo.i;
        if (taskStatus == TaskInfo.TaskStatus.FINISH || taskStatus == TaskInfo.TaskStatus.ERROR) {
            ProductionEnv.d("TaskScheduler", "字幕下载结束 status = >> " + taskInfo.i.name() + "<>" + taskInfo.i());
            this.f.remove(taskInfo.w);
            TaskInfoDBUtils.m0(taskInfo.a);
            ProductionEnv.d("TaskScheduler", "字幕下载结束 删除下载记录");
        }
    }

    public final void z() {
        yx7.c.removeMessages(1);
        yx7.c.sendEmptyMessageDelayed(1, 200L);
    }
}
