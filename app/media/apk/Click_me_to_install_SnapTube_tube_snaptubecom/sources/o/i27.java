package o;

import android.content.Context;
import android.os.SystemClock;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadRequest;
import com.snaptube.taskManager.task.TaskError;
import java.io.File;
/* loaded from: classes4.dex */
public class i27 extends qm1 {
    public a n;

    /* loaded from: classes4.dex */
    public interface a {
        void a();

        void b();

        File c(int i);

        DownloadRequest d(int i);

        void e(DownloadInfo downloadInfo);

        void onCreate();

        void onDestroy();

        void onStart();
    }

    public i27(Context context, ml3 ml3Var) {
        super(context, ml3Var);
        this.d = ml3Var;
        this.n = new ku2(context, I(), this, new com.snaptube.premium.selfupgrade.incremental_upgrade.b(context));
    }

    @Override // o.qs1
    public void A0() {
        this.n.a();
    }

    @Override // o.qs1
    public void D0() {
        super.D0();
    }

    public void L0() {
        super.A0();
    }

    @Override // o.gx7
    /* renamed from: M0 */
    public ml3 I() {
        return (ml3) this.d;
    }

    @Override // o.gx7
    public void R() {
        super.R();
        this.n.b();
    }

    @Override // o.gx7
    public void S() {
        super.S();
        this.n.onCreate();
    }

    @Override // o.gx7
    public void T() {
        super.T();
        this.n.onDestroy();
    }

    @Override // o.qs1, o.gx7
    public void V(DownloadInfo downloadInfo) {
        this.n.e(downloadInfo);
        super.V(downloadInfo);
    }

    @Override // o.qm1, o.qs1, o.gx7
    public void Y() {
        this.g = SystemClock.uptimeMillis();
        if (!no5.c()) {
            x(TaskError.NO_STORAGE_PERMISSION, "Fail to start task due to permission issue.");
        } else {
            this.n.onStart();
        }
    }

    @Override // o.gx7
    public void f0() {
        super.f0();
    }

    @Override // o.gx7
    public int h0(String str) {
        return super.h0(str);
    }

    @Override // o.qm1, o.qs1
    public DownloadRequest x0(int i) {
        return this.n.d(i);
    }

    @Override // o.qm1, o.qs1
    public File y0(int i) {
        return this.n.c(i);
    }
}
