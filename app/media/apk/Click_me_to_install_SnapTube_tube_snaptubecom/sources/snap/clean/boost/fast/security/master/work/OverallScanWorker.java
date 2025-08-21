package snap.clean.boost.fast.security.master.work;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import o.co1;
import o.cr3;
import o.hr0;
import o.is6;
import o.jb1;
import o.mt;
import o.nd3;
import o.nf1;
import o.rs;
import o.rx3;
import o.s20;
import o.t68;
import o.uu0;
import o.ve6;
import o.vx0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
import snap.clean.boost.fast.security.master.data.JunkInfo;
import snap.clean.boost.fast.security.master.ktx.Preference;
import snap.clean.boost.fast.security.master.task.ScanRootDirManager;
import snap.clean.boost.fast.security.master.task.ScanRootDirManagerOptimize;
@Keep
@Metadata(d1 = {"\u0000W\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001$\b\u0007\u0018\u0000 *2\u00020\u0001:\u0001+B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0017R+\u0010\u001b\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u000e8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u0017R\u0014\u0010\u001f\u001a\u00020\u001e8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001f\u0010 R \u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u000b0!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010%\u001a\u00020$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0018\u0010(\u001a\u0004\u0018\u00010'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)¨\u0006,"}, d2 = {"Lsnap/clean/boost/fast/security/master/work/OverallScanWorker;", "Lsnap/clean/boost/fast/security/master/work/CommonWorker;", "Landroid/content/Context;", "ctx", "Landroidx/work/WorkerParameters;", SnapAdConstants.KEY_PARAMS, "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "Lo/dd8;", "realScanRootDir", "()V", "", "Lsnap/clean/boost/fast/security/master/data/JunkInfo;", "list", "", "isFinish", "maybeNotify", "(Ljava/util/List;Z)V", "Landroidx/work/ListenableWorker$a;", "onRealWork", "()Landroidx/work/ListenableWorker$a;", "isRunning", "setIsRunning", "(Z)V", "<set-?>", "isOverallScanWorkerSucceed$delegate", "Lsnap/clean/boost/fast/security/master/ktx/Preference;", "isOverallScanWorkerSucceed", "()Z", "setOverallScanWorkerSucceed", "", "BATCH_SIZE", "I", "Ljava/lang/ThreadLocal;", "mOverBatchs", "Ljava/lang/ThreadLocal;", "snap/clean/boost/fast/security/master/work/OverallScanWorker$b", "mCallback", "Lsnap/clean/boost/fast/security/master/work/OverallScanWorker$b;", "Lo/is6;", "scanJunkFileCallback", "Lo/is6;", "Companion", "a", "lib-core_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes5.dex */
public final class OverallScanWorker extends CommonWorker {
    @NotNull
    public static final String TAG = "OverallScanWorker";
    private static long costTime;
    private static boolean isScanning;
    private final int BATCH_SIZE;
    @NotNull
    private final Preference isOverallScanWorkerSucceed$delegate;
    @NotNull
    private final b mCallback;
    @NotNull
    private final ThreadLocal<List<JunkInfo>> mOverBatchs;
    @Nullable
    private is6 scanJunkFileCallback;
    static final /* synthetic */ rx3[] $$delegatedProperties = {ve6.g(new MutablePropertyReference1Impl(OverallScanWorker.class, "isOverallScanWorkerSucceed", "isOverallScanWorkerSucceed()Z", 0))};
    @NotNull
    public static final a Companion = new a(null);
    @NotNull
    private static final mt trackInfoMap = new mt();

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public final long a() {
            return OverallScanWorker.costTime;
        }

        public final mt b() {
            return OverallScanWorker.trackInfoMap;
        }

        public final boolean c() {
            return OverallScanWorker.isScanning;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes5.dex */
    public static final class b implements nd3 {
        public b() {
        }

        @Override // o.nd3
        public void a(List list) {
            cr3.f(list, DbParams.KEY_CHANNEL_RESULT);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                JunkInfo junkInfo = (JunkInfo) it2.next();
                t68 t68Var = (t68) OverallScanWorker.Companion.b().get(junkInfo.getJunkType());
                if (t68Var != null) {
                    t68Var.c(junkInfo.getJunkSize());
                }
            }
            OverallScanWorker.this.setOverallScanWorkerSucceed(true);
        }

        @Override // o.nd3
        public void b(float f) {
        }

        @Override // o.nd3
        public void c(JunkInfo junkInfo) {
            cr3.f(junkInfo, "junkInfo");
            List list = (List) OverallScanWorker.this.mOverBatchs.get();
            if (list != null) {
                list.add(junkInfo);
                OverallScanWorker.this.maybeNotify(list, false);
            }
        }

        @Override // o.nd3
        public void d() {
            OverallScanWorker.this.setOverallScanWorkerSucceed(false);
            for (Map.Entry entry : OverallScanWorker.Companion.b().entrySet()) {
                ((t68) entry.getValue()).b();
            }
        }

        @Override // o.nd3
        public void e() {
        }

        @Override // o.nd3
        public void f() {
            if (((List) OverallScanWorker.this.mOverBatchs.get()) == null) {
                OverallScanWorker.this.mOverBatchs.set(new ArrayList());
            }
        }

        @Override // o.nd3
        public void g() {
            List list = (List) OverallScanWorker.this.mOverBatchs.get();
            if (list != null) {
                OverallScanWorker.this.maybeNotify(list, true);
            }
        }

        @Override // o.nd3
        public void onCancel() {
        }
    }

    /* loaded from: classes5.dex */
    public static final class c implements vx0 {
        @Override // o.vx0
        public void onComplete() {
        }

        @Override // o.vx0
        public void onError(Throwable th) {
            cr3.f(th, "e");
            th.printStackTrace();
        }

        @Override // o.vx0
        public void onSubscribe(co1 co1Var) {
            cr3.f(co1Var, "d");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OverallScanWorker(@NotNull Context context, @NotNull WorkerParameters workerParameters) {
        super(context, workerParameters);
        cr3.f(context, "ctx");
        cr3.f(workerParameters, SnapAdConstants.KEY_PARAMS);
        mt mtVar = trackInfoMap;
        GarbageType garbageType = GarbageType.TYPE_APK;
        mtVar.put(garbageType, new t68(garbageType));
        GarbageType garbageType2 = GarbageType.TYPE_AD;
        mtVar.put(garbageType2, new t68(garbageType2));
        GarbageType garbageType3 = GarbageType.TYPE_TEMP;
        mtVar.put(garbageType3, new t68(garbageType3));
        if (rs.d()) {
            GarbageType garbageType4 = GarbageType.TYPE_COMPRESSED_FILE;
            mtVar.put(garbageType4, new t68(garbageType4));
            GarbageType garbageType5 = GarbageType.TYPE_EMPTY_DIR;
            mtVar.put(garbageType5, new t68(garbageType5));
            GarbageType garbageType6 = GarbageType.TYPE_TRASH;
            mtVar.put(garbageType6, new t68(garbageType6));
            GarbageType garbageType7 = GarbageType.TYPE_THUMB;
            mtVar.put(garbageType7, new t68(garbageType7));
        }
        GarbageType garbageType8 = GarbageType.TYPE_LARGE_FILE_IMAGE;
        mtVar.put(garbageType8, new t68(garbageType8));
        GarbageType garbageType9 = GarbageType.TYPE_LARGE_FILE_VIDEO;
        mtVar.put(garbageType9, new t68(garbageType9));
        GarbageType garbageType10 = GarbageType.TYPE_LARGE_FILE_AUDIO;
        mtVar.put(garbageType10, new t68(garbageType10));
        this.isOverallScanWorkerSucceed$delegate = new Preference("app_overall_scan_worker_if_", Boolean.FALSE, null, 4, null);
        this.BATCH_SIZE = 32;
        this.mOverBatchs = new ThreadLocal<>();
        this.mCallback = new b();
    }

    private final boolean isOverallScanWorkerSucceed() {
        return ((Boolean) this.isOverallScanWorkerSucceed$delegate.d(this, $$delegatedProperties[0])).booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void maybeNotify(List<JunkInfo> list, boolean z) {
        if (list.size() > this.BATCH_SIZE || z) {
            jb1.s(s20.a.a()).b(list).b(new c());
            list.clear();
        }
    }

    private final void realScanRootDir() {
        is6 is6Var = this.scanJunkFileCallback;
        if (is6Var != null) {
            if (rs.f()) {
                hr0.a();
                ScanRootDirManagerOptimize.j().i(ScanRootDirManagerOptimize.SCAN_TYPE.JUNK_SCAN, uu0.d(is6Var), true);
                ScanRootDirManagerOptimize.j().p(is6Var);
                return;
            }
            ScanRootDirManager.j().i(ScanRootDirManager.SCAN_TYPE.JUNK_SCAN, uu0.d(is6Var), true);
            ScanRootDirManager.j().p(is6Var);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setOverallScanWorkerSucceed(boolean z) {
        this.isOverallScanWorkerSucceed$delegate.f(this, $$delegatedProperties[0], Boolean.valueOf(z));
    }

    @Override // snap.clean.boost.fast.security.master.work.CommonWorker
    @NotNull
    public ListenableWorker.a onRealWork() {
        this.scanJunkFileCallback = new is6(this.mCallback, 0, jb1.s(s20.a.a()).h());
        costTime = 0L;
        long currentTimeMillis = System.currentTimeMillis();
        realScanRootDir();
        costTime = System.currentTimeMillis() - currentTimeMillis;
        ListenableWorker.a c2 = ListenableWorker.a.c();
        cr3.e(c2, "success()");
        return c2;
    }

    @Override // snap.clean.boost.fast.security.master.work.CommonWorker
    public void setIsRunning(boolean z) {
        isScanning = z;
    }
}
