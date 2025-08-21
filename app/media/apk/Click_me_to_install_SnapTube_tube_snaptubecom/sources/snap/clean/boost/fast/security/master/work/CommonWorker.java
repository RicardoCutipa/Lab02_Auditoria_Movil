package snap.clean.boost.fast.security.master.work;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import com.snaptube.ads.mraid.SnapAdConstants;
import kotlin.Metadata;
import o.au6;
import o.b56;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b&\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000f\u0010\u0010R\"\u0010\r\u001a\u00020\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0011\u001a\u0004\b\r\u0010\u0012\"\u0004\b\u0013\u0010\u0010¨\u0006\u0016"}, d2 = {"Lsnap/clean/boost/fast/security/master/work/CommonWorker;", "Landroidx/work/Worker;", "Landroid/content/Context;", "ctx", "Landroidx/work/WorkerParameters;", SnapAdConstants.KEY_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$a;", "doWork", "()Landroidx/work/ListenableWorker$a;", "onRealWork", "", "isRunning", "Lo/dd8;", "setIsRunning", "(Z)V", "Z", "()Z", "setRunning", "Companion", "a", "lib-core_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes5.dex */
public abstract class CommonWorker extends Worker {
    @NotNull
    public static final a Companion = new a(null);
    @NotNull
    public static final String TAG = "CommonWorker";
    private boolean isRunning;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        cr3.f(context, "ctx");
        cr3.f(workerParameters, SnapAdConstants.KEY_PARAMS);
    }

    @Override // androidx.work.Worker
    @NotNull
    public ListenableWorker.a doWork() {
        ListenableWorker.a a2;
        if (this.isRunning) {
            ListenableWorker.a a3 = ListenableWorker.a.a();
            cr3.e(a3, "failure()");
            return a3;
        }
        try {
            try {
                au6 au6Var = au6.a;
                au6Var.d();
                this.isRunning = true;
                setIsRunning(true);
                a2 = onRealWork();
                this.isRunning = false;
                setIsRunning(false);
                au6Var.b();
            } catch (Exception e) {
                b56.a(TAG, "worker fail");
                b56.b(TAG, e);
                a2 = ListenableWorker.a.a();
                cr3.e(a2, "{\n      debugLog(TAG, \"w…   Result.failure()\n    }");
                this.isRunning = false;
                setIsRunning(false);
                au6.a.b();
            }
            return a2;
        } catch (Throwable th) {
            this.isRunning = false;
            setIsRunning(false);
            au6.a.b();
            throw th;
        }
    }

    public final boolean isRunning() {
        return this.isRunning;
    }

    public abstract ListenableWorker.a onRealWork();

    public abstract void setIsRunning(boolean z);

    public final void setRunning(boolean z) {
        this.isRunning = z;
    }
}
