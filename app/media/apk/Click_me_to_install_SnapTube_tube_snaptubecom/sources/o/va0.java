package o;

import android.content.Context;
import com.phoenix.download.DownloadRequest;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.io.File;
/* loaded from: classes4.dex */
public final class va0 extends qs1 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va0(Context context, TaskInfo taskInfo) {
        super(context, taskInfo);
        cr3.f(context, "context");
        cr3.f(taskInfo, "taskInfo");
    }

    @Override // o.qs1, o.gx7
    public void Y() {
        super.Y();
        A();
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
}
