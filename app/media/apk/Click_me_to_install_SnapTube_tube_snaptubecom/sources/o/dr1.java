package o;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.ContentUris;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.text.TextUtils;
import android.util.LongSparseArray;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadInfoSingle;
import com.phoenix.download.DownloadRequest;
import com.phoenix.download.DownloadService;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BroadcastDeliverActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.premium.track.DurationTracker;
import com.snaptube.taskManager.notification.TaskReceiver;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.rpc.DownloadConstants;
import com.wandoujia.download.rpc.InnerDownloadFilter;
import com.wandoujia.download.rpc.InnerDownloadRequest;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import o.sq5;
import rx.c;
/* loaded from: classes4.dex */
public class dr1 {

    /* renamed from: o  reason: collision with root package name */
    public static final String f547o = "dr1";
    public static dr1 p;
    public final List b;
    public final List c;
    public final com.wandoujia.download.rpc.d d;
    public qr7 i;
    public final it1 j;
    public final jg4 k;
    public final ReceiverMonitor.b l;
    public final nm3 m;
    public final vd7 n;
    public int a = 0;
    public final ExecutorService e = q18.f;
    public final AtomicInteger f = new AtomicInteger(0);
    public boolean g = false;
    public final LongSparseArray h = new LongSparseArray();

    /* loaded from: classes4.dex */
    public class a implements ReceiverMonitor.b {

        /* renamed from: o.dr1$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0509a implements Runnable {
            public final /* synthetic */ InnerDownloadFilter.a a;

            public RunnableC0509a(InnerDownloadFilter.a aVar) {
                this.a = aVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                dr1.this.d.o(this.a.a());
            }
        }

        public a() {
        }

        @Override // com.snaptube.premium.receiver.ReceiverMonitor.b
        public void a(ReceiverMonitor.MediaState mediaState) {
            if (mediaState == ReceiverMonitor.MediaState.MOUNTED) {
                InnerDownloadFilter.a b = InnerDownloadFilter.b();
                ArrayList arrayList = new ArrayList();
                arrayList.add(197);
                b.d(arrayList);
                dr1.this.e.execute(new RunnableC0509a(b));
            } else if (mediaState == ReceiverMonitor.MediaState.UNMOUNTED) {
                dr1.this.R(mediaState.getData());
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
            HashMap hashMap;
            this.a.getStatus();
            DownloadInfo.Status status = DownloadInfo.Status.SUCCESS;
            if (this.a.j() <= 0) {
                switch (h.b[this.a.getStatus().ordinal()]) {
                    case 1:
                        if (this.a.e() == 0) {
                            HashMap hashMap2 = new HashMap();
                            hashMap2.put("type", this.a.getContentType().name().toLowerCase());
                            com.snaptube.premium.track.a.d().e(DurationTracker.a.a(this.a.h(), DurationTracker.Action.DOWNLOAD), hashMap2, DurationTracker.Phase.TOTAL);
                            return;
                        }
                        return;
                    case 2:
                        com.snaptube.premium.track.a.d().f(DurationTracker.a.a(this.a.h(), DurationTracker.Action.DOWNLOAD), DurationTracker.Phase.PENDING);
                        return;
                    case 3:
                        com.snaptube.premium.track.a d = com.snaptube.premium.track.a.d();
                        String h = this.a.h();
                        DurationTracker.Action action = DurationTracker.Action.DOWNLOAD;
                        d.c(DurationTracker.a.a(h, action), DurationTracker.Phase.PENDING);
                        com.snaptube.premium.track.a.d().f(DurationTracker.a.a(this.a.h(), action), DurationTracker.Phase.DOWNLOADING);
                        return;
                    case 4:
                        if (this.a.i() > 0) {
                            hashMap = new HashMap();
                            hashMap.put("length", String.valueOf(this.a.i()));
                        } else {
                            hashMap = null;
                        }
                        com.snaptube.premium.track.a.d().b(DurationTracker.a.a(this.a.h(), DurationTracker.Action.DOWNLOAD), hashMap, DurationTracker.Phase.DOWNLOADING, DurationTracker.Phase.TOTAL);
                        return;
                    case 5:
                    case 6:
                    case 7:
                        com.snaptube.premium.track.a.d().a(DurationTracker.a.a(this.a.h(), DurationTracker.Action.DOWNLOAD));
                        return;
                    default:
                        return;
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class c implements Runnable {
        public final /* synthetic */ DownloadRequest a;

        public c(DownloadRequest downloadRequest) {
            this.a = downloadRequest;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                dr1.this.U(this.a);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d implements it1 {
        public d() {
        }

        @Override // o.it1
        public boolean a(com.wandoujia.download.rpc.h hVar) {
            if (hVar == null) {
                return false;
            }
            if (200 == hVar.d()) {
                int i = h.a[hVar.g.ordinal()];
                return true;
            }
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public class e implements jg4 {
        public e() {
        }

        @Override // o.jg4
        public boolean a(com.wandoujia.download.rpc.h hVar) {
            if (hVar.g == DownloadConstants.ResourceType.APP) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class h {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;
        public static final /* synthetic */ int[] c;

        static {
            int[] iArr = new int[DownloadRequest.VerifyType.values().length];
            c = iArr;
            try {
                iArr[DownloadRequest.VerifyType.MD5.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                c[DownloadRequest.VerifyType.PF5.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            int[] iArr2 = new int[DownloadInfo.Status.values().length];
            b = iArr2;
            try {
                iArr2[DownloadInfo.Status.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[DownloadInfo.Status.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[DownloadInfo.Status.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[DownloadInfo.Status.SUCCESS.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                b[DownloadInfo.Status.CANCELED.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                b[DownloadInfo.Status.PAUSED.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                b[DownloadInfo.Status.FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                b[DownloadInfo.Status.DELETED.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            int[] iArr3 = new int[DownloadConstants.ResourceType.values().length];
            a = iArr3;
            try {
                iArr3[DownloadConstants.ResourceType.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[DownloadConstants.ResourceType.PATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[DownloadConstants.ResourceType.MUSIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[DownloadConstants.ResourceType.VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[DownloadConstants.ResourceType.IMAGE.ordinal()] = 5;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[DownloadConstants.ResourceType.COMIC.ordinal()] = 6;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[DownloadConstants.ResourceType.MISC.ordinal()] = 7;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[DownloadConstants.ResourceType.UNKNOWN.ordinal()] = 8;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                a[DownloadConstants.ResourceType.CAPTION.ordinal()] = 9;
            } catch (NoSuchFieldError unused19) {
            }
        }
    }

    public dr1() {
        d dVar = new d();
        this.j = dVar;
        e eVar = new e();
        this.k = eVar;
        a aVar = new a();
        this.l = aVar;
        f fVar = new f();
        this.m = fVar;
        g gVar = new g();
        this.n = gVar;
        this.b = new LinkedList();
        this.c = new LinkedList();
        com.wandoujia.download.rpc.d dVar2 = new com.wandoujia.download.rpc.d(PhoenixApplication.y(), dVar, eVar, new x35(PhoenixApplication.y()), gVar);
        this.d = dVar2;
        dVar2.q(fVar);
        ReceiverMonitor.d().b(aVar);
    }

    public static synchronized dr1 A() {
        dr1 dr1Var;
        synchronized (dr1.class) {
            try {
                if (p == null) {
                    p = new dr1();
                }
                dr1Var = p;
            } catch (Throwable th) {
                throw th;
            }
        }
        return dr1Var;
    }

    public static boolean B(com.wandoujia.download.rpc.h hVar) {
        if (!wo5.a(hVar.h) && hVar.g == DownloadConstants.ResourceType.APP && !hVar.p && TextUtils.isEmpty(hVar.n)) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void D(String str, nr7 nr7Var) {
        nr7Var.onNext(TaskInfoDBUtils.B0(str));
        nr7Var.onCompleted();
    }

    public static /* synthetic */ void E(List list) {
        if (list != null && !list.isEmpty() && !cp.a.d()) {
            Activity c2 = x6.c();
            if (c2 != null) {
                sq5.a.y(c2).A(R.string.ok).F(c2.getString(R.string.sdcard_pull_out_toast)).t(R.drawable.pic_file_download).c(true).d(true).b().show();
            } else {
                q48.l(GlobalConfig.getAppContext(), R.string.sdcard_pull_out_toast);
            }
        }
    }

    public static InnerDownloadFilter n(com.phoenix.download.a aVar) {
        if (aVar == null) {
            return null;
        }
        InnerDownloadFilter.a b2 = InnerDownloadFilter.b();
        if (aVar.d() != null && !aVar.d().isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (DownloadInfo.ContentType contentType : aVar.d()) {
                arrayList.add(dd1.d(contentType));
            }
            b2.e(arrayList);
        }
        if (aVar.c() != null && !aVar.c().isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            for (DownloadInfo.Status status : aVar.c()) {
                if (dd1.e(status) != null) {
                    arrayList2.addAll(dd1.e(status));
                }
            }
            b2.d(arrayList2);
        }
        if (aVar.b() != null && !aVar.b().isEmpty()) {
            b2.b(aVar.b());
        }
        long f2 = aVar.f();
        long e2 = aVar.e();
        int i = (f2 > (-1L) ? 1 : (f2 == (-1L) ? 0 : -1));
        if (i == 0 && e2 > 0) {
            b2.c(InnerDownloadFilter.Operator.LESS, (int) e2);
        } else if (f2 > 0 && e2 == -1) {
            b2.c(InnerDownloadFilter.Operator.MORE, (int) f2);
        } else if (f2 == e2 && i != 0) {
            b2.c(InnerDownloadFilter.Operator.EQUAL, (int) f2);
        }
        if (aVar.g() != null) {
            b2.f(aVar.g().booleanValue());
        }
        return b2.a();
    }

    public static InnerDownloadRequest o(DownloadRequest downloadRequest) {
        if (downloadRequest == null) {
            ProductionEnv.d(f547o, "Request is null!");
            return null;
        }
        InnerDownloadRequest.b bVar = new InnerDownloadRequest.b(downloadRequest.a, dd1.d(downloadRequest.f));
        if (!TextUtils.isEmpty(downloadRequest.c)) {
            bVar.E(downloadRequest.c);
        }
        if (!TextUtils.isEmpty(downloadRequest.b)) {
            bVar.J(downloadRequest.b);
        }
        if (downloadRequest.t != null && !TextUtils.isEmpty(downloadRequest.u)) {
            int i = h.c[downloadRequest.t.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    bVar.L(InnerDownloadRequest.VerifyType.PF5, downloadRequest.u);
                }
            } else {
                bVar.L(InnerDownloadRequest.VerifyType.MD5, downloadRequest.u);
            }
        }
        return bVar.w(downloadRequest.g).x(downloadRequest.q).z(downloadRequest.i).A(downloadRequest.f351o).B(downloadRequest.n).F(downloadRequest.d).G(downloadRequest.j).C(downloadRequest.k).I(downloadRequest.p).y(downloadRequest.m).K(downloadRequest.h).D(downloadRequest.l).M(downloadRequest.r).H(downloadRequest.s).v();
    }

    public final boolean C(DownloadRequest downloadRequest, com.wandoujia.download.rpc.h hVar) {
        if (hVar.h.equals(downloadRequest.c) && hVar.p == downloadRequest.r && TextUtils.equals(hVar.b, downloadRequest.a) && dd1.b(hVar.g) == downloadRequest.f) {
            return true;
        }
        return false;
    }

    public final void F(DownloadInfo downloadInfo, List list) {
        synchronized (list) {
            try {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    vq1 vq1Var = (vq1) ((WeakReference) it2.next()).get();
                    if (vq1Var != null) {
                        vq1Var.a(downloadInfo);
                    } else {
                        it2.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void G(DownloadInfo downloadInfo, List list) {
        synchronized (list) {
            try {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    vq1 vq1Var = (vq1) ((WeakReference) it2.next()).get();
                    if (vq1Var != null) {
                        vq1Var.b(downloadInfo);
                    } else {
                        it2.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void H(DownloadInfo downloadInfo) {
        if (downloadInfo.isVisible()) {
            int d2 = downloadInfo.d().d();
            if (po7.a(d2) && p()) {
                this.a++;
                bv8.f(PhoenixApplication.y());
            } else if (po7.d(d2) && B(downloadInfo.d())) {
                return;
            }
            F(downloadInfo, this.b);
            this.e.execute(new b(downloadInfo));
            return;
        }
        if (downloadInfo.getStatus() == DownloadInfo.Status.SUCCESS) {
            if (x21.b == null) {
                x21.b = PhoenixApplication.B().getPackageName();
            }
            if (x21.b.equals(downloadInfo.h()) && downloadInfo.getContentType() == DownloadInfo.ContentType.APP && !downloadInfo.isVisible()) {
                I(downloadInfo.d());
            }
        }
        F(downloadInfo, this.c);
    }

    public final void I(com.wandoujia.download.rpc.h hVar) {
        PendingIntent f2;
        Resources resources = PhoenixApplication.y().getResources();
        Intent intent = new Intent(PhoenixApplication.y(), TaskReceiver.class);
        intent.setAction("phoenix.intent.action.DOWNLOAD_OPEN");
        intent.setData(ContentUris.withAppendedId(DownloadConstants.a.a, hVar.a));
        intent.putExtra("app_start_pos_new", "notification_apk");
        String string = PhoenixApplication.y().getString(R.string.self_update_notify_install);
        String string2 = resources.getString(R.string.self_update_install, e08.m(hVar.f));
        if (ai.d()) {
            f2 = BroadcastDeliverActivity.o0(PhoenixApplication.y(), intent);
        } else {
            f2 = yn5.f(PhoenixApplication.y(), 0, intent, 268435456);
        }
        com.snaptube.premium.notification.a.a.d(10205, STNotification.DOWNLOAD_AND_PLAY.builderWithIcon().p(string).o(string2).h(true).N(System.currentTimeMillis()).n(f2).c());
    }

    public void J(long j) {
        DownloadInfo x = x(j);
        if (x != null) {
            K(x);
        }
    }

    public boolean K(DownloadInfo downloadInfo) {
        return L(downloadInfo);
    }

    public final boolean L(DownloadInfo downloadInfo) {
        t();
        return this.d.l(downloadInfo.getId());
    }

    public final void M(vq1 vq1Var, List list) {
        synchronized (list) {
            try {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    if (((vq1) ((WeakReference) it2.next()).get()) == vq1Var) {
                        it2.remove();
                        return;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void N(vq1 vq1Var) {
        M(vq1Var, this.b);
    }

    public boolean O(long j, String str, String str2, String str3) {
        DownloadInfo x = x(j);
        if (x == null || !TextUtils.equals(str, x.getFilePath())) {
            return false;
        }
        return P(x, str2, str3);
    }

    public final boolean P(DownloadInfo downloadInfo, String str, String str2) {
        t();
        if (!this.g) {
            V();
        }
        return this.d.n(downloadInfo.getId(), str, str2);
    }

    public void Q(boolean z) {
        this.g = z;
    }

    public final void R(Uri uri) {
        if (!cp.a.d() && uri != null) {
            final String path = uri.getPath();
            if (TextUtils.isEmpty(path)) {
                return;
            }
            qr7 qr7Var = this.i;
            if (qr7Var != null && !qr7Var.isUnsubscribed()) {
                this.i.unsubscribe();
            }
            this.i = rx.c.m(new c.a() { // from class: o.yq1
                @Override // o.w3
                public final void call(Object obj) {
                    dr1.D(path, (nr7) obj);
                }
            }).x0(pu6.d()).W(yh.c()).s0(new w3() { // from class: o.br1
                @Override // o.w3
                public final void call(Object obj) {
                    dr1.E((List) obj);
                }
            }, new f90());
        }
    }

    public DownloadInfo S(DownloadRequest downloadRequest) {
        return U(downloadRequest);
    }

    public void T(DownloadRequest downloadRequest) {
        if (downloadRequest == null) {
            return;
        }
        this.e.execute(new c(downloadRequest));
    }

    public final DownloadInfo U(DownloadRequest downloadRequest) {
        t();
        if (downloadRequest != null) {
            if (z35.C(PhoenixApplication.y(), true)) {
                if (!com.phoenix.download.b.d(downloadRequest.h)) {
                    os1.d();
                    if (!com.phoenix.download.b.d(downloadRequest.h)) {
                        throw new IllegalStateException("Download start failed: no enough storage");
                    }
                }
                com.wandoujia.download.rpc.h j = this.d.j(downloadRequest.c);
                if (j != null && po7.d(j.d()) && C(downloadRequest, j)) {
                    j.f(PsExtractor.PRIVATE_STREAM_1);
                    DownloadInfo b2 = sq1.b(j);
                    H(b2);
                    this.d.p(j.a, downloadRequest.a);
                    qs1.u0(b2, "error and retry");
                    return b2;
                }
                if (!this.g) {
                    V();
                }
                return new DownloadInfoSingle(this.d.r(o(downloadRequest)));
            }
            bv8.g(PhoenixApplication.y());
            throw new IllegalStateException("Download start failed: no network connected");
        }
        ProductionEnv.errorLog(f547o, "Download Request is null, pls check if lack of params when build this request");
        throw new IllegalArgumentException("Download Request is null, pls check if lack of params when build this request");
    }

    public final void V() {
        DownloadService.n(PhoenixApplication.y());
    }

    public final void l(vq1 vq1Var, List list) {
        synchronized (list) {
            try {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    vq1 vq1Var2 = (vq1) ((WeakReference) it2.next()).get();
                    if (vq1Var2 != null && vq1Var2.equals(vq1Var)) {
                        return;
                    }
                }
                list.add(new WeakReference(vq1Var));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void m(vq1 vq1Var) {
        l(vq1Var, this.b);
    }

    public final boolean p() {
        if (this.a >= 3 || PhoenixApplication.y().getApplicationInfo().targetSdkVersion >= 23) {
            return false;
        }
        return true;
    }

    public void q(long j) {
        DownloadInfo x = x(j);
        if (x != null) {
            r(x);
        }
    }

    public boolean r(DownloadInfo downloadInfo) {
        return s(downloadInfo);
    }

    public final boolean s(DownloadInfo downloadInfo) {
        t();
        synchronized (this.h) {
            this.h.put(downloadInfo.getId(), Integer.valueOf(downloadInfo.d().d()));
        }
        boolean e2 = this.d.e(downloadInfo.getId());
        u(downloadInfo);
        return e2;
    }

    public final void u(DownloadInfo downloadInfo) {
        if (downloadInfo.getStatus() != DownloadInfo.Status.SUCCESS) {
            String k = downloadInfo.k();
            if (!TextUtils.isEmpty(k)) {
                di2.s(k);
                if (ag4.k(k)) {
                    ag4.d(k);
                } else if (wb1.c(downloadInfo.g())) {
                    wb1.a(k);
                }
            }
        } else if ((downloadInfo.getContentType() == DownloadInfo.ContentType.APP || downloadInfo.getContentType() == DownloadInfo.ContentType.PATCH) && !TextUtils.isEmpty(downloadInfo.getFilePath())) {
            di2.s(downloadInfo.getFilePath());
        }
    }

    public void v() {
        DownloadService.o(PhoenixApplication.y());
    }

    public int w(com.phoenix.download.a aVar) {
        t();
        return z(aVar).size();
    }

    public DownloadInfo x(long j) {
        com.wandoujia.download.rpc.h i = this.d.i(j);
        if (i != null) {
            return new DownloadInfoSingle(i);
        }
        return null;
    }

    public DownloadInfo y(String str) {
        com.wandoujia.download.rpc.h j;
        if (str == null || (j = this.d.j(str)) == null) {
            return null;
        }
        return new DownloadInfoSingle(j);
    }

    public List z(com.phoenix.download.a aVar) {
        t();
        List<com.wandoujia.download.rpc.h> k = this.d.k(n(aVar));
        if (k != null && !k.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            for (com.wandoujia.download.rpc.h hVar : k) {
                DownloadInfo b2 = sq1.b(hVar);
                if (!arrayList.contains(b2)) {
                    arrayList.add(b2);
                }
            }
            return arrayList;
        }
        return new ArrayList();
    }

    public static void t() {
    }

    /* loaded from: classes4.dex */
    public class g implements vd7 {
        public g() {
        }

        @Override // o.vd7
        public void a(com.wandoujia.download.rpc.h hVar) {
        }
    }

    /* loaded from: classes4.dex */
    public class f implements nm3 {
        public f() {
        }

        @Override // o.nm3
        public void b(com.wandoujia.download.rpc.h hVar) {
            if (hVar.f >= 0 || !TextUtils.isEmpty(hVar.e)) {
                synchronized (dr1.this.f) {
                    while (dr1.this.f.get() > 0) {
                        try {
                            dr1.this.f.wait();
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                    }
                }
                DownloadInfo a = sq1.a(hVar);
                if (a.isVisible()) {
                    dr1 dr1Var = dr1.this;
                    dr1Var.G(a, dr1Var.b);
                    return;
                }
                dr1 dr1Var2 = dr1.this;
                dr1Var2.G(a, dr1Var2.c);
            }
        }

        @Override // o.nm3
        public void c(com.wandoujia.download.rpc.h hVar) {
            synchronized (dr1.this.f) {
                if (dr1.this.f.get() > 0) {
                    try {
                        dr1.this.f.wait();
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }
                }
            }
            dr1.this.H(sq1.a(hVar));
        }

        @Override // o.nm3
        public void a(long j, String str) {
        }
    }
}
