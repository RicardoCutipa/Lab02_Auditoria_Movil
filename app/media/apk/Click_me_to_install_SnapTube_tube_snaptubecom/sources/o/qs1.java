package o;

import android.content.ContentValues;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadRequest;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.TaskTrace;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import java.util.concurrent.Callable;
/* loaded from: classes4.dex */
public abstract class qs1 extends gx7 {
    public long k;
    public long l;
    public boolean m;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // o.w3
        public void call(Object obj) {
            qs1.this.v0(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            qs1.this.v0(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Callable {
        public c() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Void call() {
            String i = qs1.this.d.i();
            String w0 = qs1.this.w0(i);
            if (TextUtils.isEmpty(w0) || !di2.X(new File(i), new File(w0))) {
                return null;
            }
            try {
                a46.d().a(w0, false);
                qs1.this.H0(w0);
            } catch (Exception e) {
                di2.s(i);
                di2.s(w0);
                ProductionEnv.throwExceptForDebugging(e);
            }
            return null;
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public final /* synthetic */ StringBuilder a;
        public final /* synthetic */ File b;
        public final /* synthetic */ g c;
        public final /* synthetic */ TaskError d;

        public d(StringBuilder sb, File file, g gVar, TaskError taskError) {
            this.a = sb;
            this.b = file;
            this.c = gVar;
            this.d = taskError;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Boolean bool) {
            if (bool.booleanValue()) {
                StringBuilder sb = this.a;
                sb.append("dst size:");
                sb.append(this.b.length());
                g gVar = this.c;
                if (gVar != null) {
                    gVar.onSuccess(this.a.toString());
                    return;
                }
                return;
            }
            qs1.this.x(this.d, this.a.toString());
        }
    }

    /* loaded from: classes4.dex */
    public class e implements w3 {
        public final /* synthetic */ StringBuilder a;

        public e(StringBuilder sb) {
            this.a = sb;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            StringBuilder sb = this.a;
            sb.append("|error:");
            sb.append(th.toString());
            qs1.this.K0(this.a.toString());
        }
    }

    /* loaded from: classes4.dex */
    public class f implements Callable {
        public final /* synthetic */ StringBuilder a;
        public final /* synthetic */ File b;
        public final /* synthetic */ File c;

        public f(StringBuilder sb, File file, File file2) {
            this.a = sb;
            this.b = file;
            this.c = file2;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public Boolean call() {
            Path path;
            Path path2;
            StandardCopyOption standardCopyOption;
            this.a.append("[move]");
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    path = this.b.toPath();
                    path2 = this.c.toPath();
                    standardCopyOption = StandardCopyOption.REPLACE_EXISTING;
                    Files.move(path, path2, standardCopyOption);
                    return Boolean.TRUE;
                } catch (Exception e) {
                    StringBuilder sb = this.a;
                    sb.append("[e]");
                    sb.append(e.getMessage());
                    return Boolean.FALSE;
                }
            }
            this.a.append("[copy]");
            return Boolean.valueOf(di2.g(this.b, this.c));
        }
    }

    /* loaded from: classes4.dex */
    public interface g {
        void onSuccess(String str);
    }

    public qs1(Context context, TaskInfo taskInfo) {
        super(context, taskInfo);
    }

    public static void u0(DownloadInfo downloadInfo, String str) {
        if (downloadInfo == null) {
            ProductionEnv.debugLog("download-task", "downloadInfo is null. " + str);
            return;
        }
        ProductionEnv.debugLog("download-task", str + ", id=" + downloadInfo.getId() + ", identity=" + downloadInfo.h() + ", title=" + downloadInfo.getTitle() + ", path=" + downloadInfo.getFilePath());
    }

    public void A0() {
        J0();
    }

    public void B0(File file, File file2, String str, TaskError taskError, g gVar) {
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(": [before]");
        sb.append(r68.d(file, file2));
        if (!file.exists() && file2.exists() && file2.length() > 0) {
            sb.append("[exist]dst size:");
            sb.append(file2.length());
            K0(sb.toString());
        } else if (file.exists() && file.renameTo(file2)) {
            sb.append("[rename]dst size:");
            sb.append(file2.length());
            if (gVar != null) {
                gVar.onSuccess(sb.toString());
            }
        } else {
            rx.c.K(new f(sb, file, file2)).x0(pu6.d()).W(yh.c()).s0(new d(sb, file2, gVar, taskError), new e(sb));
        }
    }

    public void C0() {
        if (this.k <= 0) {
            return;
        }
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task").setAction("all_file_ok");
        gx7.C(reportPropertyBuilder, this.d);
        O(reportPropertyBuilder);
        bo6.K().g(reportPropertyBuilder);
    }

    public void D0() {
        if (!wx7.a(I())) {
            x(TaskError.NO_STORAGE_PERMISSION, "Fail to start task due to permission issue.");
            return;
        }
        TaskInfo taskInfo = this.d;
        if (taskInfo.i != TaskInfo.TaskStatus.RUNNING) {
            return;
        }
        if (TextUtils.isEmpty(taskInfo.i())) {
            x(TaskError.FILE_PATH_EMPTY, null);
            return;
        }
        this.l = 0L;
        int i = -1;
        long j = 0;
        for (int i2 = 0; i2 < z0(); i2++) {
            File y0 = y0(i2);
            if (y0.exists()) {
                this.l += y0.length();
            } else if (i < 0) {
                i = i2;
            }
            if (this.i < 0) {
                DownloadRequest x0 = x0(i2);
                if (j >= 0 && x0 != null) {
                    long j2 = x0.h;
                    if (j2 > 0) {
                        j += j2;
                    }
                }
                j = -1;
            }
        }
        if (j > 0) {
            d0(j);
        }
        if (i < 0) {
            A0();
            return;
        }
        File y02 = y0(i);
        DownloadRequest x02 = x0(i);
        if (this.d.u > 0) {
            if (dr1.A().O(this.d.u, y02.getAbsolutePath(), x02.a, x02.d)) {
                return;
            }
            dr1.A().q(this.d.u);
            this.d.u = -1L;
        }
        DownloadInfo y = dr1.A().y(x02.c);
        if (y != null) {
            if (y.getStatus() != DownloadInfo.Status.CREATED && y.getStatus() != DownloadInfo.Status.PENDING) {
                if ((y.getStatus() == DownloadInfo.Status.DOWNLOADING || y.getStatus() == DownloadInfo.Status.PAUSED) && this.d.u < 0) {
                    dr1.A().q(y.getId());
                }
            } else {
                dr1.A().q(y.getId());
            }
        }
        if (TextUtils.isEmpty(y02.getPath())) {
            String str = x02.a;
            TaskError taskError = TaskError.FILE_PATH_EMPTY;
            TaskTrace.log(str, taskError.getDescription());
            x(taskError, null);
            return;
        }
        x02.b(y02.getName());
        File parentFile = y02.getParentFile();
        if (parentFile == null) {
            String str2 = x02.a;
            TaskError taskError2 = TaskError.FILE_PATH_EMPTY;
            TaskTrace.log(str2, taskError2.getDescription());
            x(taskError2, null);
            return;
        }
        x02.c(parentFile.getAbsolutePath());
        StringBuilder sb = new StringBuilder();
        try {
            y = dr1.A().S(x02);
        } catch (Throwable th) {
            sb.append(th.getMessage());
        }
        if (y == null) {
            TaskError taskError3 = TaskError.START_DOWNLOAD_REQUEST_FAILED;
            String description = taskError3.getDescription();
            u0(null, description);
            TaskTrace.log(x02.a, description);
            if (!com.phoenix.download.b.d(x02.h)) {
                sb.append("; ");
                sb.append(r68.f(x02.h));
                y(TaskError.NO_ENOUGH_SPACE, description, sb.toString());
                return;
            }
            y(taskError3, description, sb.toString());
            return;
        }
        this.d.u = y.getId();
        if (this.d.u <= 0) {
            u0(y, "Invalid download info");
            String str3 = x02.a;
            TaskError taskError4 = TaskError.INVALID_DOWNLOAD_INFO;
            TaskTrace.log(str3, taskError4.getDescription());
            x(taskError4, "Invalid download info");
            return;
        }
        u0(y, "Download started !");
        F0(this.d.u);
    }

    public final boolean E0(long j) {
        this.m = true;
        if (Config.a3() && !this.d.G && j > 0) {
            String d2 = ps1.d(j);
            if (!TextUtils.isEmpty(d2) && !this.d.i().startsWith(d2)) {
                String b2 = ps1.b(d2, this.d.i());
                if (TextUtils.isEmpty(b2)) {
                    return false;
                }
                v();
                this.d.P(b2);
                i0(b2, true);
                boolean X = X();
                if (X) {
                    es1.j(this.d);
                }
                return X;
            }
        }
        return false;
    }

    public final void F0(long j) {
        TaskInfo taskInfo = this.d;
        taskInfo.u = j;
        TaskInfoDBUtils.Z0(taskInfo.a, j);
    }

    public final void G0() {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        gx7.C(reportPropertyBuilder, this.d);
        reportPropertyBuilder.setEventName("Task").setAction("task_start");
        O(reportPropertyBuilder);
        bo6.K().g(reportPropertyBuilder);
    }

    public final void H0(String str) {
        TaskInfo taskInfo = this.d;
        if (taskInfo.G) {
            taskInfo.M = this.d.M + ".spf";
        }
        TaskInfo taskInfo2 = this.d;
        String str2 = taskInfo2.l;
        if (str2 != null && str2.equals(taskInfo2.i())) {
            this.d.l = str;
        }
        this.d.P(str);
        ContentValues contentValues = new ContentValues();
        contentValues.put("filePath", str);
        contentValues.put("originPath", this.d.M);
        contentValues.put("thumbnailUrl", this.d.l);
        TaskInfoDBUtils.a1(this.d.a, contentValues, true);
    }

    public final void I0(DownloadInfo downloadInfo, boolean z) {
        long e2;
        boolean z2;
        if (this.d.i == TaskInfo.TaskStatus.RUNNING) {
            if (z) {
                e2 = downloadInfo.i();
            } else {
                e2 = downloadInfo.e();
            }
            long j = e2 + this.l;
            long j2 = this.i;
            if (j2 <= 0) {
                j2 = downloadInfo.i() + this.l;
            }
            long j3 = j2;
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - this.k < 700 && j < j3) {
                z2 = false;
            } else {
                this.k = currentTimeMillis;
                z2 = true;
            }
            if (j > 0) {
                TaskInfo taskInfo = this.d;
                if (taskInfo.c == 0 && taskInfo.e == 0) {
                    a0();
                }
            }
            k0(downloadInfo.c(), j, j3, z2);
            l0(downloadInfo.f("running_description"), z2);
        }
    }

    public void J0() {
        K0(null);
    }

    public void K0(String str) {
        if (this.d.B == TaskInfo.ContentType.AUDIO && Config.s4() && !MediaUtil.k(this.d.i())) {
            rx.c.K(new c()).x0(pu6.d()).W(yh.c()).s0(new a(str), new b(str));
        } else {
            v0(str);
        }
    }

    @Override // o.gx7
    public void P() {
        super.P();
        if (this.d.u > 0) {
            dr1.A().q(this.d.u);
        }
    }

    @Override // o.gx7
    public void Q() {
        if (this.d.u > 0) {
            dr1.A().q(this.d.u);
        }
        super.Q();
    }

    @Override // o.gx7
    public void U(DownloadInfo downloadInfo) {
        super.U(downloadInfo);
        I0(downloadInfo, false);
    }

    @Override // o.gx7
    public void V(DownloadInfo downloadInfo) {
        CharSequence b2;
        int i;
        if (downloadInfo.getStatus() == DownloadInfo.Status.SUCCESS) {
            I0(downloadInfo, true);
            this.d.u = -1L;
            D0();
            return;
        }
        File file = new File(downloadInfo.getFilePath());
        long i2 = downloadInfo.i() - downloadInfo.e();
        boolean e2 = com.phoenix.download.b.e(ps1.c(file), i2);
        if (downloadInfo.getStatus() == DownloadInfo.Status.DOWNLOADING) {
            b2 = "";
        } else {
            b2 = com.phoenix.download.b.b(downloadInfo, e2);
        }
        if (b2 != null) {
            l0(b2.toString(), true);
        }
        if (downloadInfo.getStatus() == DownloadInfo.Status.FAILED) {
            StringBuilder sb = new StringBuilder();
            StringBuilder sb2 = new StringBuilder();
            if (downloadInfo.d() != null) {
                com.wandoujia.download.rpc.h d2 = downloadInfo.d();
                i = d2.d();
                sb2.append("status code is ");
                sb2.append(i);
                if (486 == i) {
                    sb2.append(", filePath is ");
                    sb2.append(d2.m);
                    sb2.append(", uri is ");
                    sb2.append(d2.b);
                    sb2.append(", totalBytes is ");
                    sb2.append(d2.f);
                    if (!TextUtils.isEmpty(d2.m)) {
                        sb2.append(", filePath length is ");
                        sb2.append(new File(d2.m).length());
                    }
                }
            } else {
                i = 0;
            }
            sb.append(r68.f(i2));
            sb.append(", ");
            sb.append(r68.e(downloadInfo.getFilePath()));
            String sb3 = sb.toString();
            if (!e2) {
                os1.d();
                if (this.m || !E0(i2)) {
                    z(TaskError.NO_ENOUGH_SPACE, sb2.toString(), sb3, i);
                    if (po7.b(downloadInfo.d().d())) {
                        bv8.e(PhoenixApplication.y());
                        return;
                    }
                    return;
                }
                return;
            }
            z(TaskError.DOWNLOAD_FAILED, sb2.toString(), sb3, i);
        } else if (downloadInfo.d() != null && downloadInfo.d().d() == 3003) {
            n0(TaskInfo.TaskStatus.PENDING);
        }
    }

    @Override // o.gx7
    public void W() {
        super.W();
        if (this.d.u > 0) {
            dr1.A().J(this.d.u);
        }
    }

    @Override // o.gx7
    public void Y() {
        super.Y();
        if (this.d.g0 == 0) {
            G0();
        }
        TaskInfo taskInfo = this.d;
        int i = taskInfo.g0 + 1;
        taskInfo.g0 = i;
        TaskInfoDBUtils.g1(taskInfo.a, i);
        if (!wx7.a(I())) {
            x(TaskError.NO_STORAGE_PERMISSION, "Fail to start task due to permission issue.");
        }
    }

    @Override // o.gx7
    public boolean e0(DownloadInfo downloadInfo) {
        if (this.d.u > 0 && downloadInfo.getId() == this.d.u) {
            return true;
        }
        return false;
    }

    public final void v0(String str) {
        String i = this.d.i();
        if (MediaUtil.k(i)) {
            String C = di2.C(i);
            long length = new File(i).length();
            x(TaskError.INVALID_MEDIA_FILE, "|ext:" + C + "|size:" + length + "|msg:" + str);
            return;
        }
        A();
    }

    public final String w0(String str) {
        String str2;
        String C;
        String str3;
        String str4;
        int lastIndexOf = str.lastIndexOf(File.separatorChar);
        int lastIndexOf2 = str.lastIndexOf(46);
        if (lastIndexOf2 > 0 && lastIndexOf2 > lastIndexOf) {
            str2 = str.substring(0, lastIndexOf2);
        } else {
            str2 = str;
        }
        if (TextUtils.isEmpty(di2.C(str))) {
            str3 = "";
        } else {
            str3 = "." + C.toLowerCase();
        }
        for (int i = 0; i < 9999; i++) {
            if (i <= 0) {
                str4 = "";
            } else {
                str4 = "_" + i;
            }
            File file = new File(str2 + str4 + str3 + ".spf");
            if (!file.exists() && TaskInfoDBUtils.v0(file.getPath()) == null) {
                return file.getPath();
            }
        }
        return null;
    }

    public abstract DownloadRequest x0(int i);

    public abstract File y0(int i);

    public abstract int z0();
}
