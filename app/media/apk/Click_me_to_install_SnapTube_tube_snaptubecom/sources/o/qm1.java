package o;

import android.content.Context;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadRequest;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.io.File;
/* loaded from: classes4.dex */
public class qm1 extends qs1 {
    public qm1(Context context, TaskInfo taskInfo) {
        super(context, taskInfo);
    }

    @Override // o.qs1, o.gx7
    public void Y() {
        super.Y();
        D0();
    }

    @Override // o.qs1
    public DownloadRequest x0(int i) {
        DownloadInfo.ContentType contentType;
        DownloadRequest.a a = DownloadRequest.a();
        TaskInfo.ContentType contentType2 = this.d.B;
        TaskInfo.ContentType contentType3 = TaskInfo.ContentType.EXTENSION;
        if (contentType2 == contentType3) {
            contentType = DownloadInfo.ContentType.EXTENSION;
        } else {
            contentType = DownloadInfo.ContentType.VIDEO_YOUTUBE;
        }
        DownloadRequest.a A = a.w(contentType).z(String.valueOf(this.d.a)).B(this.d.k).D(this.d.f487o).y(this.d.l).A(this.d.n());
        TaskInfo taskInfo = this.d;
        if (taskInfo.B != contentType3) {
            A.E(DownloadRequest.VerifyType.MD5, taskInfo.v);
        }
        return A.u();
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
