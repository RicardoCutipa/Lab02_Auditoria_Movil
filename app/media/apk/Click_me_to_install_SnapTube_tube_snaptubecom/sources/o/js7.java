package o;

import android.content.Context;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadRequest;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.io.File;
/* loaded from: classes4.dex */
public final class js7 extends qs1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public js7(Context context, TaskInfo taskInfo) {
        super(context, taskInfo);
        cr3.f(context, "context");
        cr3.f(taskInfo, "taskInfo");
    }

    @Override // o.qs1, o.gx7
    public void V(DownloadInfo downloadInfo) {
        super.V(downloadInfo);
    }

    @Override // o.qs1, o.gx7
    public void Y() {
        super.Y();
        D0();
    }

    @Override // o.qs1
    public DownloadRequest x0(int i) {
        DownloadRequest u = DownloadRequest.a().w(DownloadInfo.ContentType.SUBTITLE).z(this.d.f487o).B(this.d.k).D(this.d.f487o).z(String.valueOf(this.d.a)).A(this.d.f487o).u();
        cr3.e(u, "newBuilder()\n      .setC…kInfo.requestUrl).build()");
        return u;
    }

    @Override // o.qs1
    public File y0(int i) {
        return new File(this.d.i());
    }

    @Override // o.qs1
    public int z0() {
        return 1;
    }
}
