package o;

import android.content.ContentValues;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import com.phoenix.download.DownloadInfo;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.history.DownloadHistoryHelper;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.MediaScanUtil;
import com.wandoujia.download.utils.StorageUtil;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
/* loaded from: classes4.dex */
public abstract class gx7 extends uu implements v83 {
    public final Context b;
    public final Handler c;
    public TaskInfo d;
    public c e;
    public boolean f;
    public long g;
    public long h;
    public long i;
    public final vq1 j;

    /* loaded from: classes4.dex */
    public class a implements vq1 {
        public DownloadInfo a;
        public Runnable b = new RunnableC0524a();

        /* renamed from: o.gx7$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0524a implements Runnable {
            public RunnableC0524a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                if (gx7.this.e0(aVar.a)) {
                    a aVar2 = a.this;
                    gx7.this.U(aVar2.a);
                }
            }
        }

        /* loaded from: classes4.dex */
        public class b implements Runnable {
            public final /* synthetic */ DownloadInfo a;

            public b(DownloadInfo downloadInfo) {
                this.a = downloadInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                if (gx7.this.e0(this.a)) {
                    gx7.this.V(this.a);
                }
            }
        }

        public a() {
        }

        @Override // o.vq1
        public void a(DownloadInfo downloadInfo) {
            gx7.this.c.post(new b(downloadInfo));
        }

        @Override // o.vq1
        public void b(DownloadInfo downloadInfo) {
            this.a = downloadInfo;
            gx7.this.c.removeCallbacks(this.b);
            gx7.this.c.post(this.b);
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TaskInfo.TaskStatus.values().length];
            a = iArr;
            try {
                iArr[TaskInfo.TaskStatus.PAUSED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TaskInfo.TaskStatus.DELETED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TaskInfo.TaskStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TaskInfo.TaskStatus.RUNNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[TaskInfo.TaskStatus.FINISH.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[TaskInfo.TaskStatus.ERROR.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public gx7(Context context, TaskInfo taskInfo) {
        Handler handler = new Handler(yx7.d());
        this.c = handler;
        this.g = 0L;
        this.h = 0L;
        this.i = -1L;
        this.j = new a();
        this.b = context;
        this.d = taskInfo;
        this.e = new c(handler);
    }

    public static void C(nf3 nf3Var, TaskInfo taskInfo) {
        String str;
        String str2;
        nf3 property = nf3Var.setProperty("is_private_content", Boolean.valueOf(Config.m().matches(taskInfo.n())));
        if (taskInfo.G) {
            str = "vault";
        } else {
            str = "normal";
        }
        nf3 property2 = property.setProperty("type", str).setProperty("category", taskInfo.e()).setProperty("content_id", null).setProperty("snap_list_id", null).setProperty("category", null).setProperty("editor", null).setProperty("position_source", taskInfo.V).setProperty("title", taskInfo.k).setProperty("scenes", taskInfo.q()).setProperty("content_url", taskInfo.n()).setProperty("file_type", D(taskInfo)).setProperty("elapsed", Long.valueOf(E(taskInfo))).setProperty("file_extension", di2.C(taskInfo.i())).setProperty("video_duration", Long.valueOf(taskInfo.s)).setProperty(Format.Fields.QUALITY, bw2.k(taskInfo.p)).setProperty("format_tag", bw2.k(taskInfo.p)).setProperty("file_size", Long.valueOf(bw2.j(taskInfo.d))).setProperty("extract_duration", Long.valueOf(taskInfo.N)).setProperty("extract_count", Integer.valueOf(taskInfo.Q)).setProperty("extract_from", taskInfo.R).setProperty("from", taskInfo.V).setProperty("process_duration", Long.valueOf(taskInfo.P)).setProperty("download_duration", Long.valueOf(taskInfo.O)).setProperty("speed", Long.valueOf(u(taskInfo))).setProperty("fail_times", Integer.valueOf(taskInfo.C)).setProperty(GuardianManager.COUNT, Integer.valueOf(taskInfo.g0)).setProperty("is_snaptube_internal", Boolean.valueOf(taskInfo.D())).setProperty("arg3", taskInfo.Y).setProperty("file_plan_project", TaskInfoDBUtils.C(taskInfo)).setProperty("is_fast_download", Boolean.valueOf(taskInfo.e0)).setProperty("is_batch_download", Boolean.valueOf(taskInfo.f0)).setProperty("is_playlist_list_batch_download", Boolean.valueOf(taskInfo.c0)).setProperty("extra_info", taskInfo.p()).setProperty("external_download_type", bw2.g(taskInfo.f487o));
        if (gb9.i(taskInfo.n())) {
            str2 = "shorts_video";
        } else {
            str2 = "non_shorts_video";
        }
        property2.setProperty("ytb_content_type", str2);
        if (taskInfo.B != TaskInfo.ContentType.SUBTITLE) {
            nf3Var.setProperty(SiteExtractLog.INFO_HOST, og8.j(taskInfo.n()));
        }
        if (!TextUtils.isEmpty(taskInfo.l0)) {
            nf3Var.addAllProperties(taskInfo.l0);
        }
        if (!TextUtils.isEmpty(taskInfo.b0)) {
            nf3Var.setProperty("playlist_id", taskInfo.m()).setProperty("list_url", taskInfo.b0).setProperty(BaseYoutubeDataAdapter.YTB_PLAYLIST, taskInfo.a0);
        }
        if (gb9.p(taskInfo.n())) {
            nf3Var.setProperty("content_id", gb9.f(taskInfo.n()));
        }
        Map o2 = taskInfo.o();
        if (o2 != null) {
            for (Map.Entry entry : o2.entrySet()) {
                nf3Var.setProperty((String) entry.getKey(), entry.getValue());
            }
        }
    }

    public static String D(TaskInfo taskInfo) {
        TaskInfo.ContentType contentType = taskInfo.B;
        if (contentType == null) {
            contentType = TaskInfo.ContentType.UNKNOWN;
        }
        return contentType.name();
    }

    public static long E(TaskInfo taskInfo) {
        return (System.currentTimeMillis() / 1000) - taskInfo.m;
    }

    public static long u(TaskInfo taskInfo) {
        long j;
        long j2 = 0;
        if (taskInfo == null) {
            return 0L;
        }
        long j3 = (taskInfo.O - taskInfo.P) - taskInfo.N;
        if (j3 > 0) {
            j = (taskInfo.d * 1000) / j3;
        } else {
            j = 0;
        }
        if (j > 0) {
            j2 = j;
        }
        return bw2.i(j2);
    }

    public static void w(TaskInfo taskInfo) {
        if (taskInfo == null) {
            ProductionEnv.throwExceptForDebugging(new Throwable("cancel taskinfo is null"));
            return;
        }
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        C(reportPropertyBuilder, taskInfo);
        reportPropertyBuilder.setEventName("Task").setAction("cancel");
        if (taskInfo instanceof com.snaptube.taskManager.datasets.a) {
            reportPropertyBuilder.addAllProperties(taskInfo.y);
            reportPropertyBuilder.setProperty("guide_app_installed", Boolean.valueOf(ho3.k(PhoenixApplication.y(), ((com.snaptube.taskManager.datasets.a) taskInfo).getPackageName())));
        }
        bo6.K().g(reportPropertyBuilder);
    }

    public final void A() {
        List<File> e;
        j0();
        DownloadHistoryHelper.o(this.d);
        TaskInfo taskInfo = this.d;
        if (!taskInfo.x && taskInfo.T) {
            taskInfo.x = true;
            TaskInfoDBUtils.v(taskInfo.a, true);
        }
        n0(TaskInfo.TaskStatus.FINISH);
        p0();
        TaskInfo taskInfo2 = this.d;
        if (taskInfo2.b == TaskInfo.TaskType.TASK_BT) {
            File file = new File(this.d.i());
            if (file.isDirectory() && (e = jd3.e(file)) != null) {
                for (File file2 : e) {
                    if (file2 != null && !file2.getAbsolutePath().contains(LockManager.a.H())) {
                        MediaScanUtil.e(this.b, file2.getAbsolutePath());
                    }
                }
            }
        } else if (!taskInfo2.G) {
            MediaScanUtil.e(this.b, taskInfo2.i());
        }
        T();
        R();
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        C(reportPropertyBuilder, this.d);
        reportPropertyBuilder.setEventName("Task").setAction("ok");
        O(reportPropertyBuilder);
        N();
        reportPropertyBuilder.setProperty("background_duration", Long.valueOf(this.d.m0 / 1000));
        reportPropertyBuilder.b(ma6.g().a(this.d.n()));
        bo6.K().g(reportPropertyBuilder);
        Config.P2();
    }

    public final void B() {
        n0(TaskInfo.TaskStatus.WARNING);
        T();
    }

    public String F() {
        return this.d.w;
    }

    public TaskInfo.TaskStatus G() {
        return this.d.i;
    }

    public long H() {
        return this.d.a;
    }

    public TaskInfo I() {
        return this.d;
    }

    public void J() {
        W();
    }

    public final /* synthetic */ void K() {
        ur5.a(this);
    }

    public final /* synthetic */ void L() {
        if (ur5.f(this) && ur5.d()) {
            o0();
        }
    }

    public void M() {
        o18.k(new Runnable() { // from class: o.fx7
            @Override // java.lang.Runnable
            public final void run() {
                gx7.this.K();
            }
        });
    }

    public void N() {
        o18.k(new Runnable() { // from class: o.ex7
            @Override // java.lang.Runnable
            public final void run() {
                gx7.this.L();
            }
        });
    }

    public void P() {
        T();
    }

    public void Q() {
        R();
        di2.s(this.d.i());
    }

    public void S() {
        PhoenixApplication.J().x(this.e);
        dr1.A().m(this.j);
        M();
        DownloadHistoryHelper.j(this.d);
    }

    public void T() {
        N();
        c0();
        dr1.A().N(this.j);
        PhoenixApplication.J().y(this.e);
        o();
        this.c.removeCallbacksAndMessages(null);
    }

    public abstract void V(DownloadInfo downloadInfo);

    public void W() {
        T();
    }

    public boolean X() {
        return false;
    }

    public void Y() {
        this.g = SystemClock.uptimeMillis();
    }

    public final void Z(TaskInfo.TaskStatus taskStatus) {
        TaskInfo taskInfo = this.d;
        TaskInfo.TaskStatus taskStatus2 = taskInfo.i;
        if (taskStatus2 == taskStatus) {
            return;
        }
        if (taskStatus2 != TaskInfo.TaskStatus.RUNNING && taskStatus2 != TaskInfo.TaskStatus.PENDING) {
            return;
        }
        taskInfo.i = taskStatus;
        int i = b.a[taskStatus.ordinal()];
        if (i != 1) {
            if (i == 2) {
                P();
                return;
            }
            return;
        }
        W();
    }

    public void a0() {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task").setAction("file_start");
        C(reportPropertyBuilder, this.d);
        O(reportPropertyBuilder);
        bo6.K().g(reportPropertyBuilder);
    }

    public void b0() {
        long currentTimeMillis = (System.currentTimeMillis() / 1000) - this.d.m;
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        nf3 property = reportPropertyBuilder.setEventName("Task").setAction("file_ok").setProperty("download_duration", Long.valueOf(currentTimeMillis));
        long j = 0;
        if (currentTimeMillis > 0) {
            j = this.d.d / currentTimeMillis;
        }
        property.setProperty("speed", Long.valueOf(bw2.i(j)));
        C(reportPropertyBuilder, this.d);
        O(reportPropertyBuilder);
        bo6.K().g(reportPropertyBuilder);
    }

    public final void c0() {
        if (this.g > 0 && !this.f) {
            this.f = true;
            if (this.h > 0) {
                this.d.P += SystemClock.uptimeMillis() - this.h;
            }
            this.d.O += SystemClock.uptimeMillis() - this.g;
            q0();
        }
    }

    public synchronized void d0(long j) {
        if (j > this.i) {
            this.i = j;
        }
    }

    public abstract boolean e0(DownloadInfo downloadInfo);

    public void f0() {
        ContentValues contentValues = new ContentValues();
        try {
            contentValues.put("extra", this.d.h());
            TaskInfoDBUtils.a1(this.d.a, contentValues, true);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public int g0(int i) {
        this.d.C = i;
        ContentValues contentValues = new ContentValues();
        contentValues.put("task_fail_times", Integer.valueOf(i));
        return TaskInfoDBUtils.a1(this.d.a, contentValues, true);
    }

    public int h0(String str) {
        this.d.P(str);
        ContentValues contentValues = new ContentValues();
        contentValues.put("filePath", str);
        return TaskInfoDBUtils.a1(this.d.a, contentValues, true);
    }

    @Override // o.v83
    public void i() {
        o0();
    }

    public int i0(String str, boolean z) {
        this.d.P(str);
        ContentValues contentValues = new ContentValues();
        contentValues.put("filePath", str);
        contentValues.put("has_auto_retry", Integer.valueOf(z ? 1 : 0));
        return TaskInfoDBUtils.a1(this.d.a, contentValues, true);
    }

    public final void j0() {
        long max = Math.max((this.d.m * 1000) + 10, System.currentTimeMillis());
        TaskInfo taskInfo = this.d;
        taskInfo.h0 = max;
        TaskInfoDBUtils.b1(taskInfo.a, max);
    }

    public int k0(long j, long j2, long j3, boolean z) {
        if (this.d.i == TaskInfo.TaskStatus.RUNNING && j2 <= 0) {
            return 0;
        }
        if (j2 > j3) {
            ProductionEnv.d("Download->", "TaskProgressController - fillProgress 超过 100% ~");
        }
        if (j3 > 0) {
            TaskInfo taskInfo = this.d;
            taskInfo.c = (int) ((100 * j2) / j3);
            taskInfo.d = j3;
        }
        TaskInfo taskInfo2 = this.d;
        taskInfo2.f = j;
        taskInfo2.e = j2;
        return TaskInfoDBUtils.d1(taskInfo2.a, taskInfo2.c, j, j2, taskInfo2.d, taskInfo2.j, z);
    }

    public int l0(String str, boolean z) {
        if (str != null && !str.equals(this.d.j)) {
            TaskInfo taskInfo = this.d;
            taskInfo.j = str;
            return TaskInfoDBUtils.d1(taskInfo.a, taskInfo.c, taskInfo.f, taskInfo.e, taskInfo.d, str, z);
        }
        return 0;
    }

    public int m0(int i, String str, boolean z) {
        TaskInfo taskInfo = this.d;
        taskInfo.j = str;
        taskInfo.c = i;
        return TaskInfoDBUtils.d1(taskInfo.a, i, taskInfo.f, taskInfo.e, taskInfo.d, str, z);
    }

    @Override // o.uu
    public void n() {
        throw new RuntimeException("Should never reach here");
    }

    public int n0(TaskInfo.TaskStatus taskStatus) {
        TaskInfo taskInfo = this.d;
        taskInfo.i = taskStatus;
        return TaskInfoDBUtils.h1(taskInfo.a, taskStatus);
    }

    public final void o0() {
        long j;
        long uptimeMillis = SystemClock.uptimeMillis();
        TaskInfo taskInfo = this.d;
        long j2 = taskInfo.m0;
        long c2 = ur5.a.c();
        long j3 = this.g;
        if (j3 == 0) {
            j = Long.MAX_VALUE;
        } else {
            j = uptimeMillis - j3;
        }
        taskInfo.m0 = j2 + Math.min(c2, j);
    }

    public final void p0() {
        if (ag4.k(this.d.i())) {
            long length = new File(this.d.i()).length();
            k0(0L, length, length, false);
        }
    }

    @Override // o.uu
    public void q() {
        S();
        Y();
    }

    public void q0() {
        ContentValues contentValues = new ContentValues();
        try {
            contentValues.put("extra", this.d.h());
            TaskInfoDBUtils.r(this.d.a, contentValues, false);
        } catch (JSONException e) {
            e.printStackTrace();
        }
    }

    public void v() {
        Q();
    }

    public final void x(TaskError taskError, String str) {
        z(taskError, str, null, 0);
    }

    public final void y(TaskError taskError, String str, String str2) {
        z(taskError, str, str2, 0);
    }

    public final void z(TaskError taskError, String str, String str2, int i) {
        boolean z;
        PhoenixApplication.N().t(this.d.n());
        TaskInfo taskInfo = this.d;
        int i2 = taskInfo.C + 1;
        taskInfo.C = i2;
        g0(i2);
        n0(TaskInfo.TaskStatus.ERROR);
        T();
        File parentFile = new File(this.d.i()).getParentFile();
        if (parentFile != null) {
            z = di2.v(parentFile.getAbsolutePath());
        } else {
            z = false;
        }
        boolean o2 = StorageUtil.o(this.d.i());
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        C(reportPropertyBuilder, this.d);
        reportPropertyBuilder.setEventName("Task").setAction("fail").setProperty("error", taskError.appendDetails(str)).setProperty("error_no", String.valueOf(taskError.getErrorCode())).setProperty("dir_exists", String.valueOf(z)).setProperty("removable_disk", String.valueOf(o2)).setProperty("arg2", Integer.valueOf(i));
        if (!android.text.TextUtils.isEmpty(str2)) {
            reportPropertyBuilder.setProperty("arg3", str2);
        }
        if (z) {
            long y = di2.y(parentFile.getAbsolutePath());
            reportPropertyBuilder.setProperty("free_size", String.valueOf(StorageUtil.r(y))).setProperty("shortage_size", String.valueOf(StorageUtil.r(this.d.d - y)));
        }
        O(reportPropertyBuilder);
        bo6.K().g(reportPropertyBuilder);
        TaskInfo taskInfo2 = this.d;
        if (taskInfo2 instanceof ml3) {
            com.snaptube.premium.selfupgrade.incremental_upgrade.b.l((ml3) taskInfo2, taskError.appendDetails(str));
        }
    }

    public void R() {
    }

    /* loaded from: classes4.dex */
    public class c extends TaskMessageCenter.d {
        public c(Handler handler) {
            super(handler);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (((Long) it2.next()).longValue() == gx7.this.H()) {
                    gx7.this.Z(TaskInfo.TaskStatus.DELETED);
                }
            }
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            if (taskInfo.a == gx7.this.H()) {
                gx7.this.Z(taskInfo.i);
            }
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
            if (taskInfo.a == gx7.this.H()) {
                gx7.this.d.x = taskInfo.x;
            }
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
        }
    }

    public void O(nf3 nf3Var) {
    }

    public void U(DownloadInfo downloadInfo) {
    }
}
