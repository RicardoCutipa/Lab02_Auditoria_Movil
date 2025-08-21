package o;

import android.content.Context;
import android.net.Uri;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadRequest;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.TaskError;
import java.io.File;
import java.util.concurrent.Callable;
import o.di2;
/* loaded from: classes4.dex */
public class y19 extends qs1 {
    public long n;

    public y19(Context context, TaskInfo taskInfo) {
        super(context, taskInfo);
        this.n = 0L;
    }

    @Override // o.qs1
    public void D0() {
        rx.c.K(new Callable() { // from class: o.u19
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Void Q0;
                Q0 = y19.this.Q0();
                return Q0;
            }
        }).x0(q18.b).W(yh.c()).s0(new w3() { // from class: o.v19
            @Override // o.w3
            public final void call(Object obj) {
                y19.this.R0((Void) obj);
            }
        }, new w3() { // from class: o.w19
            @Override // o.w3
            public final void call(Object obj) {
                y19.this.S0((Throwable) obj);
            }
        });
    }

    public final /* synthetic */ void P0(long j, int i, long j2) {
        if (System.currentTimeMillis() - this.n > 700) {
            this.n = System.currentTimeMillis();
            k0(j2, (long) (j * i * 0.1d), j, true);
        }
    }

    @Override // o.qs1, o.gx7
    public void Q() {
        super.Q();
    }

    public final /* synthetic */ Void Q0() {
        File y0 = y0(0);
        File y02 = y0(1);
        final long length = y0.length();
        this.n = System.currentTimeMillis();
        di2.j(y0, y02, new di2.a() { // from class: o.x19
            @Override // o.di2.a
            public final void a(int i, long j) {
                y19.this.P0(length, i, j);
            }
        });
        return null;
    }

    @Override // o.gx7
    public void R() {
        super.R();
    }

    public final /* synthetic */ void R0(Void r3) {
        TaskInfo taskInfo = this.d;
        if (taskInfo.r == DownloadInfo.ContentType.IMAGE) {
            TaskInfoDBUtils.u(taskInfo.a, Uri.fromFile(y0(1)).toString());
        } else {
            TaskInfoDBUtils.u(taskInfo.a, taskInfo.i());
        }
        A();
    }

    public final /* synthetic */ void S0(Throwable th) {
        TaskError taskError = TaskError.DOWNLOAD_FAILED;
        y(taskError, "fail to copy file : " + th.getMessage(), t18.c(th));
    }

    @Override // o.gx7
    public void T() {
        super.T();
    }

    @Override // o.qs1, o.gx7
    public void Y() {
        super.Y();
        if (!di2.v(this.d.f487o)) {
            x(TaskError.FILE_PATH_EMPTY, "WhatsApp file not exist.");
        } else {
            D0();
        }
    }

    @Override // o.qs1
    public DownloadRequest x0(int i) {
        return null;
    }

    @Override // o.qs1
    public File y0(int i) {
        if (i == 0) {
            return new File(this.d.f487o);
        }
        return new File(this.d.i());
    }

    @Override // o.qs1
    public int z0() {
        return 1;
    }

    @Override // o.qs1, o.gx7
    public void V(DownloadInfo downloadInfo) {
    }
}
