package r2;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import j2.f0;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.regex.Pattern;
/* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: j  reason: collision with root package name */
    public static final long f4287j = TimeUnit.HOURS.toSeconds(8);

    /* renamed from: a  reason: collision with root package name */
    public final FirebaseInstanceId f4288a;

    /* renamed from: b  reason: collision with root package name */
    public final Context f4289b;

    /* renamed from: c  reason: collision with root package name */
    public final j2.k f4290c;

    /* renamed from: d  reason: collision with root package name */
    public final f0 f4291d;
    public final ScheduledExecutorService e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f4292f;

    /* renamed from: g  reason: collision with root package name */
    public int f4293g;

    /* renamed from: h  reason: collision with root package name */
    public final d.b f4294h;

    /* renamed from: i  reason: collision with root package name */
    public final n f4295i;

    static {
        Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");
    }

    public m(u1.c cVar, FirebaseInstanceId firebaseInstanceId, j2.k kVar, s2.g gVar, i2.c cVar2, m2.c cVar3, Context context, ThreadPoolExecutor threadPoolExecutor, ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        n nVar = new n(context);
        f0 f0Var = new f0(cVar, kVar, threadPoolExecutor, gVar, cVar2, cVar3);
        this.f4292f = false;
        this.f4293g = 0;
        this.f4294h = new d.b();
        this.f4288a = firebaseInstanceId;
        this.f4290c = kVar;
        this.f4295i = nVar;
        this.f4291d = f0Var;
        this.f4289b = context;
        this.e = scheduledThreadPoolExecutor;
    }

    public static <T> T a(s1.h<T> hVar) {
        try {
            return (T) s1.k.b(hVar, 30L, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e = e;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        } catch (ExecutionException e6) {
            Throwable cause = e6.getCause();
            if (!(cause instanceof IOException)) {
                if (cause instanceof RuntimeException) {
                    throw ((RuntimeException) cause);
                }
                throw new IOException(e6);
            }
            throw ((IOException) cause);
        } catch (TimeoutException e7) {
            e = e7;
            throw new IOException("SERVICE_NOT_AVAILABLE", e);
        }
    }

    public static void d() {
        if (!Log.isLoggable("FirebaseMessaging", 3) && Build.VERSION.SDK_INT == 23) {
            Log.isLoggable("FirebaseMessaging", 3);
        }
    }

    public final synchronized void b(long j6) {
        p pVar = new p(this, this.f4289b, this.f4290c, Math.min(Math.max(30L, j6 << 1), f4287j));
        synchronized (this) {
            this.e.schedule(pVar, j6, TimeUnit.SECONDS);
        }
        this.f4292f = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0040, code lost:
        if (r4 == 1) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0042, code lost:
        d();
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0047, code lost:
        r3 = r8.f4288a;
        r3 = (j2.a) a(r3.b(j2.k.b(r3.f989b)));
        a(r8.f4291d.e(r3.getId(), r3.a(), r2));
        d();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean c() {
        /*
            Method dump skipped, instructions count: 236
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.m.c():boolean");
    }

    public final String e() {
        String string;
        synchronized (this.f4295i) {
            n nVar = this.f4295i;
            synchronized (nVar) {
                string = nVar.f4296a.getString("topic_operation_queue", "");
            }
        }
        if (!TextUtils.isEmpty(string)) {
            String[] split = string.split(",");
            if (split.length > 1 && !TextUtils.isEmpty(split[1])) {
                return split[1];
            }
            return null;
        }
        return null;
    }
}
