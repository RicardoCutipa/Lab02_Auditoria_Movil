package snap.clean.boost.fast.security.master.work;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import o.b56;
import o.cr3;
import o.jb1;
import o.mt;
import o.nf1;
import o.rx3;
import o.s20;
import o.t68;
import o.ve6;
import o.xr6;
import org.jetbrains.annotations.NotNull;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.data.JunkInfo;
import snap.clean.boost.fast.security.master.ktx.Preference;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0007\u0018\u0000 \u00162\u00020\u0001:\u0001\u0017B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR+\u0010\u0013\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000b8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u000f¨\u0006\u0018"}, d2 = {"Lsnap/clean/boost/fast/security/master/work/AppCacheScanWorker;", "Lsnap/clean/boost/fast/security/master/work/CommonWorker;", "Landroid/content/Context;", "ctx", "Landroidx/work/WorkerParameters;", SnapAdConstants.KEY_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Landroidx/work/ListenableWorker$a;", "onRealWork", "()Landroidx/work/ListenableWorker$a;", "", "isRunning", "Lo/dd8;", "setIsRunning", "(Z)V", "<set-?>", "isAppCacheScanWorkerSucceed$delegate", "Lsnap/clean/boost/fast/security/master/ktx/Preference;", "isAppCacheScanWorkerSucceed", "()Z", "setAppCacheScanWorkerSucceed", "Companion", "a", "lib-core_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes5.dex */
public final class AppCacheScanWorker extends CommonWorker {
    @NotNull
    public static final String TAG = "AppCacheScanWorker";
    private static long costTime;
    private static boolean isScanning;
    @NotNull
    private final Preference isAppCacheScanWorkerSucceed$delegate;
    static final /* synthetic */ rx3[] $$delegatedProperties = {ve6.g(new MutablePropertyReference1Impl(AppCacheScanWorker.class, "isAppCacheScanWorkerSucceed", "isAppCacheScanWorkerSucceed()Z", 0))};
    @NotNull
    public static final a Companion = new a(null);
    @NotNull
    private static final mt trackInfoMap = new mt();

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final long a() {
            return AppCacheScanWorker.costTime;
        }

        public final mt b() {
            return AppCacheScanWorker.trackInfoMap;
        }

        public final boolean c() {
            return AppCacheScanWorker.isScanning;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppCacheScanWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        cr3.f(context, "ctx");
        cr3.f(workerParameters, SnapAdConstants.KEY_PARAMS);
        this.isAppCacheScanWorkerSucceed$delegate = new Preference("app_cache_scan_worker_if_succeed", Boolean.FALSE, null, 4, null);
    }

    private final boolean isAppCacheScanWorkerSucceed() {
        return ((Boolean) this.isAppCacheScanWorkerSucceed$delegate.d(this, $$delegatedProperties[0])).booleanValue();
    }

    private final void setAppCacheScanWorkerSucceed(boolean z) {
        this.isAppCacheScanWorkerSucceed$delegate.f(this, $$delegatedProperties[0], Boolean.valueOf(z));
    }

    @Override // snap.clean.boost.fast.security.master.work.CommonWorker
    @NotNull
    public ListenableWorker.a onRealWork() {
        setAppCacheScanWorkerSucceed(false);
        b56.a(TAG, "worker start");
        costTime = 0L;
        long currentTimeMillis = System.currentTimeMillis();
        List<JunkInfo> h = xr6.h(false, null, null);
        costTime = System.currentTimeMillis() - currentTimeMillis;
        b56.a(TAG, "size: " + h.size());
        jb1.s(s20.a.a()).z(h);
        trackInfoMap.clear();
        for (JunkInfo junkInfo : h) {
            if (junkInfo.isChild()) {
                mt mtVar = trackInfoMap;
                if (((t68) mtVar.get(junkInfo.getJunkType())) == null) {
                    GarbageType junkType = junkInfo.getJunkType();
                    if (junkType == null) {
                        junkType = GarbageType.TYPE_UNKNOWN;
                    }
                    mtVar.put(junkInfo.getJunkType(), new t68(junkType));
                }
                t68 t68Var = (t68) mtVar.get(junkInfo.getJunkType());
                if (t68Var != null) {
                    t68Var.c(junkInfo.getJunkSize());
                }
            } else {
                for (JunkInfo junkInfo2 : junkInfo.getChildren()) {
                    mt mtVar2 = trackInfoMap;
                    if (((t68) mtVar2.get(junkInfo2.getJunkType())) == null) {
                        GarbageType junkType2 = junkInfo2.getJunkType();
                        if (junkType2 == null) {
                            junkType2 = GarbageType.TYPE_UNKNOWN;
                        }
                        mtVar2.put(junkInfo2.getJunkType(), new t68(junkType2));
                    }
                    t68 t68Var2 = (t68) mtVar2.get(junkInfo2.getJunkType());
                    if (t68Var2 != null) {
                        t68Var2.c(junkInfo2.getJunkSize());
                    }
                }
            }
        }
        b56.a(TAG, "worker success");
        setAppCacheScanWorkerSucceed(true);
        ListenableWorker.a c = ListenableWorker.a.c();
        cr3.e(c, "success()");
        return c;
    }

    @Override // snap.clean.boost.fast.security.master.work.CommonWorker
    public void setIsRunning(boolean z) {
        isScanning = z;
    }
}
