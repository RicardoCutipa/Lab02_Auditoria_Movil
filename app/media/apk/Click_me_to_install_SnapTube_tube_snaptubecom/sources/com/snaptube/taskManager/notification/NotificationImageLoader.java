package com.snaptube.taskManager.notification;

import android.app.Notification;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.util.SparseArray;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.engine.GlideException;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.notification.a;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.notification.NotificationImageLoader;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutionException;
import javax.net.ssl.SSLHandshakeException;
import kotlin.Pair;
import o.cr3;
import o.dd8;
import o.du7;
import o.fb1;
import o.gk3;
import o.hi6;
import o.i14;
import o.ii0;
import o.jk1;
import o.jn4;
import o.k65;
import o.kj3;
import o.nf1;
import o.nr7;
import o.pu6;
import o.qr7;
import o.rw1;
import o.tu2;
import o.uu7;
import o.v3;
import o.vu2;
import o.w3;
import o.yh;
import okhttp3.internal.http2.StreamResetException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import rx.c;
/* loaded from: classes4.dex */
public final class NotificationImageLoader {
    public static final a d = new a(null);
    public final Context a;
    public k65 b;
    public final i14 c;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[TaskInfo.ContentType.values().length];
            try {
                iArr[TaskInfo.ContentType.UNKNOWN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TaskInfo.ContentType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TaskInfo.ContentType.IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TaskInfo.ContentType.AUDIO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
            int[] iArr2 = new int[DownloadInfo.ContentType.values().length];
            try {
                iArr2[DownloadInfo.ContentType.VIDEO.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DownloadInfo.ContentType.IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DownloadInfo.ContentType.AUDIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            b = iArr2;
        }
    }

    public NotificationImageLoader(Context context) {
        cr3.f(context, "mContext");
        this.a = context;
        k65 O0 = ((com.snaptube.premium.app.a) fb1.b(context)).O0();
        cr3.e(O0, "getAppComponent<AppCompo…notificationBitmapCache()");
        this.b = O0;
        this.c = kotlin.b.b(new tu2() { // from class: com.snaptube.taskManager.notification.NotificationImageLoader$mCacheLoaders$2
            @Override // o.tu2
            @NotNull
            public final du7 invoke() {
                return new du7();
            }
        });
    }

    public static final void A(uu7 uu7Var, int i, NotificationCompat.e eVar, NotificationImageLoader notificationImageLoader, TaskInfo taskInfo, Throwable th) {
        cr3.f(uu7Var, "$systemFacade");
        cr3.f(eVar, "$builder");
        cr3.f(notificationImageLoader, "this$0");
        cr3.f(taskInfo, "$taskInfo");
        uu7Var.b(i, eVar.c());
        cr3.e(th, "it");
        if (!notificationImageLoader.t(th)) {
            ProductionEnv.logException("LruCacheException", new IllegalArgumentException(" url = " + taskInfo + ".thumbnailUrl", th));
        }
    }

    public static final void B(NotificationImageLoader notificationImageLoader, TaskInfo taskInfo, nr7 nr7Var) {
        cr3.f(notificationImageLoader, "this$0");
        cr3.f(taskInfo, "$taskInfo");
        nr7Var.onNext(notificationImageLoader.p(notificationImageLoader.a, taskInfo));
        nr7Var.onCompleted();
    }

    public static final void C(NotificationImageLoader notificationImageLoader, int i) {
        cr3.f(notificationImageLoader, "this$0");
        notificationImageLoader.s().remove(i);
    }

    public static final void E(NotificationImageLoader notificationImageLoader, String str, nr7 nr7Var) {
        cr3.f(notificationImageLoader, "this$0");
        nr7Var.onNext(kj3.h(notificationImageLoader.a, str));
        nr7Var.onCompleted();
    }

    public static final void F(NotificationImageLoader notificationImageLoader, int i) {
        cr3.f(notificationImageLoader, "this$0");
        notificationImageLoader.s().remove(i);
    }

    public static final void G(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void H(NotificationImageLoader notificationImageLoader, String str, Throwable th) {
        cr3.f(notificationImageLoader, "this$0");
        cr3.e(th, "it");
        if (!notificationImageLoader.t(th)) {
            ProductionEnv.logException("LruCacheException", new IllegalArgumentException(" url = " + str, th));
        }
    }

    public static final void J(NotificationImageLoader notificationImageLoader, String str, nr7 nr7Var) {
        cr3.f(notificationImageLoader, "this$0");
        nr7Var.onNext(gk3.n(kj3.h(notificationImageLoader.a, str), jk1.b(notificationImageLoader.a, 8)));
        nr7Var.onCompleted();
    }

    public static final void K(NotificationImageLoader notificationImageLoader, int i) {
        cr3.f(notificationImageLoader, "this$0");
        notificationImageLoader.s().remove(i);
    }

    public static final void L(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void M(NotificationImageLoader notificationImageLoader, String str, Throwable th) {
        cr3.f(notificationImageLoader, "this$0");
        cr3.e(th, "it");
        if (!notificationImageLoader.t(th)) {
            ProductionEnv.logException("LruCacheException", new IllegalArgumentException(" url = " + str, th));
        }
    }

    public static final void z(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final void D(final int i, final String str, final NotificationCompat.e eVar) {
        cr3.f(eVar, "builder");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Bitmap o2 = o(str);
        if (o2 != null) {
            eVar.x(o2);
            return;
        }
        qr7 qr7Var = (qr7) s().get(i);
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            qr7Var.unsubscribe();
        }
        int size = s().size();
        ProductionEnv.debugLog("NotificationImageLoader", "Running loader size: " + size);
        c z = c.m(new c.a() { // from class: o.ma5
            @Override // o.w3
            public final void call(Object obj) {
                NotificationImageLoader.E(NotificationImageLoader.this, str, (nr7) obj);
            }
        }).x0(pu6.d()).W(yh.c()).z(new v3() { // from class: o.na5
            @Override // o.v3
            public final void call() {
                NotificationImageLoader.F(NotificationImageLoader.this, i);
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.taskManager.notification.NotificationImageLoader$loadLargeIcon$subscription$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Bitmap) obj);
                return dd8.a;
            }

            public final void invoke(Bitmap bitmap) {
                NotificationImageLoader.this.r().a(str, bitmap);
                eVar.x(bitmap);
                a aVar = a.a;
                int i2 = i;
                Notification c = eVar.c();
                cr3.e(c, "builder.build()");
                aVar.d(i2, c);
            }
        };
        s().put(i, z.s0(new w3() { // from class: o.oa5
            @Override // o.w3
            public final void call(Object obj) {
                NotificationImageLoader.G(vu2.this, obj);
            }
        }, new w3() { // from class: o.pa5
            @Override // o.w3
            public final void call(Object obj) {
                NotificationImageLoader.H(NotificationImageLoader.this, str, (Throwable) obj);
            }
        }));
    }

    public final void I(final int i, final String str) {
        if (str == null || o(str) != null) {
            return;
        }
        qr7 qr7Var = (qr7) s().get(i);
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            qr7Var.unsubscribe();
        }
        int size = s().size();
        ProductionEnv.debugLog("NotificationImageLoader", "preloadIcon Running loader size: " + size);
        c z = c.m(new c.a() { // from class: o.ga5
            @Override // o.w3
            public final void call(Object obj) {
                NotificationImageLoader.J(NotificationImageLoader.this, str, (nr7) obj);
            }
        }).x0(pu6.d()).W(yh.c()).z(new v3() { // from class: o.ja5
            @Override // o.v3
            public final void call() {
                NotificationImageLoader.K(NotificationImageLoader.this, i);
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.taskManager.notification.NotificationImageLoader$preloadIcon$subscription$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Bitmap) obj);
                return dd8.a;
            }

            public final void invoke(Bitmap bitmap) {
                NotificationImageLoader.this.r().a(str, bitmap);
            }
        };
        s().put(i, z.s0(new w3() { // from class: o.ka5
            @Override // o.w3
            public final void call(Object obj) {
                NotificationImageLoader.L(vu2.this, obj);
            }
        }, new w3() { // from class: o.la5
            @Override // o.w3
            public final void call(Object obj) {
                NotificationImageLoader.M(NotificationImageLoader.this, str, (Throwable) obj);
            }
        }));
    }

    public final void n(int i) {
        qr7 qr7Var = (qr7) s().get(i);
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        s().remove(i);
    }

    public final Bitmap o(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        Bitmap b2 = this.b.b(str);
        if (b2 != null) {
            return b2;
        }
        int e = ii0.e(str);
        if (e != 0) {
            try {
                Drawable drawable = this.a.getResources().getDrawable(e);
                if (drawable != null && drawable.getIntrinsicWidth() > 0 && drawable.getIntrinsicHeight() > 0) {
                    Bitmap b3 = rw1.b(drawable, 0, 0, null, 7, null);
                    this.b.a(str, b3);
                    return b3;
                }
                return null;
            } catch (Resources.NotFoundException e2) {
                e2.printStackTrace();
            } catch (IllegalArgumentException e3) {
                ProductionEnv.throwExceptForDebugging("UnExpectedException", new IllegalArgumentException("Drawable to bitmap error, url:" + str, e3));
            }
        }
        return null;
    }

    public final Bitmap p(Context context, TaskInfo taskInfo) {
        int i;
        if (TextUtils.isEmpty(taskInfo.i())) {
            return null;
        }
        File file = new File(taskInfo.i());
        if (!file.exists() || !file.isFile()) {
            return null;
        }
        TaskInfo.ContentType contentType = taskInfo.B;
        if (contentType == null) {
            i = -1;
        } else {
            i = b.a[contentType.ordinal()];
        }
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i != 4) {
                    return null;
                }
                String i2 = taskInfo.i();
                cr3.e(i2, "taskInfo.filePath");
                return v(i2);
            }
            String i3 = taskInfo.i();
            cr3.e(i3, "taskInfo.filePath");
            return w(context, i3);
        }
        String i4 = taskInfo.i();
        cr3.e(i4, "taskInfo.filePath");
        DownloadInfo.ContentType contentType2 = taskInfo.r;
        cr3.e(contentType2, "taskInfo.contentType");
        return q(context, i4, contentType2);
    }

    public final Bitmap q(Context context, String str, DownloadInfo.ContentType contentType) {
        int i = b.b[contentType.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                return null;
            }
            return v(str);
        }
        return w(context, str);
    }

    public final k65 r() {
        return this.b;
    }

    public final SparseArray s() {
        return (SparseArray) this.c.getValue();
    }

    public final boolean t(Throwable th) {
        if (!(th instanceof ExecutionException) || !(th.getCause() instanceof GlideException)) {
            return false;
        }
        Throwable cause = th.getCause();
        cr3.d(cause, "null cannot be cast to non-null type com.bumptech.glide.load.engine.GlideException");
        List<Throwable> rootCauses = ((GlideException) cause).getRootCauses();
        if (rootCauses == null || rootCauses.isEmpty()) {
            return false;
        }
        Throwable th2 = rootCauses.get(0);
        if (!(th2 instanceof SocketTimeoutException) && !(th2 instanceof UnknownHostException) && !(th2 instanceof SSLHandshakeException) && !(th2 instanceof ConnectException) && ((!(th2 instanceof HttpException) || ((HttpException) th2).getStatusCode() != 404) && !(th2 instanceof StreamResetException) && !(th2 instanceof SocketException))) {
            return false;
        }
        return true;
    }

    public final boolean u(TaskInfo taskInfo) {
        TaskInfo.ContentType contentType = taskInfo.B;
        if (contentType != TaskInfo.ContentType.VIDEO && contentType != TaskInfo.ContentType.IMAGE && contentType != TaskInfo.ContentType.AUDIO) {
            return false;
        }
        return true;
    }

    public final Bitmap v(String str) {
        MediaMetadataCompat k = jn4.k(str);
        if (k != null) {
            return k.getBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART);
        }
        return null;
    }

    public final Bitmap w(Context context, String str) {
        return (Bitmap) ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.v(context).c().o0(true)).Q0(str).c0(200)).c()).V0().get();
    }

    public final void x(NotificationCompat.e eVar, List list, Bitmap bitmap) {
        if (list == null || bitmap == null) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Pair pair = (Pair) it2.next();
            ((RemoteViews) pair.getFirst()).setImageViewBitmap(((Number) pair.getSecond()).intValue(), bitmap);
        }
        if (list.size() == 1) {
            eVar.m((RemoteViews) ((Pair) list.get(0)).getFirst());
        } else if (list.size() == 2) {
            eVar.r((RemoteViews) ((Pair) list.get(0)).getFirst());
            eVar.q((RemoteViews) ((Pair) list.get(1)).getFirst());
        }
    }

    public final void y(final uu7 uu7Var, final NotificationCompat.e eVar, final int i, final List list, final TaskInfo taskInfo) {
        cr3.f(uu7Var, "systemFacade");
        cr3.f(eVar, "builder");
        cr3.f(taskInfo, "taskInfo");
        String str = taskInfo.l;
        if (str == null) {
            uu7Var.b(i, eVar.c());
            return;
        }
        Bitmap o2 = o(str);
        if (o2 != null) {
            x(eVar, list, o2);
            uu7Var.b(i, eVar.c());
            return;
        }
        if (!u(taskInfo)) {
            uu7Var.b(i, eVar.c());
        }
        qr7 qr7Var = (qr7) s().get(i);
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            qr7Var.unsubscribe();
        }
        int size = s().size();
        ProductionEnv.debugLog("NotificationImageLoader", "Running loader size: " + size);
        c z = c.m(new c.a() { // from class: o.qa5
            @Override // o.w3
            public final void call(Object obj) {
                NotificationImageLoader.B(NotificationImageLoader.this, taskInfo, (nr7) obj);
            }
        }).x0(pu6.d()).W(yh.c()).z(new v3() { // from class: o.ra5
            @Override // o.v3
            public final void call() {
                NotificationImageLoader.C(NotificationImageLoader.this, i);
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.taskManager.notification.NotificationImageLoader$loadIconForLocalAndPost$subscription$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Bitmap) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Bitmap bitmap) {
                NotificationImageLoader.this.x(eVar, list, bitmap);
                uu7Var.b(i, eVar.c());
                NotificationImageLoader.this.r().a(taskInfo.l, bitmap);
            }
        };
        s().put(i, z.s0(new w3() { // from class: o.ha5
            @Override // o.w3
            public final void call(Object obj) {
                NotificationImageLoader.z(vu2.this, obj);
            }
        }, new w3() { // from class: o.ia5
            @Override // o.w3
            public final void call(Object obj) {
                NotificationImageLoader.A(uu7.this, i, eVar, this, taskInfo, (Throwable) obj);
            }
        }));
    }
}
