package n1;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.concurrent.atomic.AtomicInteger;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public abstract class n1<T> {
    @SuppressLint({"StaticFieldLeak"})

    /* renamed from: g  reason: collision with root package name */
    public static Context f2958g;

    /* renamed from: h  reason: collision with root package name */
    public static w1<t1<k1>> f2959h;

    /* renamed from: a  reason: collision with root package name */
    public final r1 f2961a;

    /* renamed from: b  reason: collision with root package name */
    public final String f2962b;

    /* renamed from: c  reason: collision with root package name */
    public final T f2963c;

    /* renamed from: d  reason: collision with root package name */
    public volatile int f2964d = -1;
    public volatile T e;

    /* renamed from: f  reason: collision with root package name */
    public static final Object f2957f = new Object();

    /* renamed from: i  reason: collision with root package name */
    public static final AtomicInteger f2960i = new AtomicInteger();

    /* JADX WARN: Multi-variable type inference failed */
    public n1(r1 r1Var, String str, Object obj) {
        if (r1Var.f3019a != null) {
            this.f2961a = r1Var;
            this.f2962b = str;
            this.f2963c = obj;
            return;
        }
        throw new IllegalArgumentException("Must pass a valid SharedPreferences file name or ContentProvider URI");
    }

    public abstract T a(Object obj);

    public final String b(String str) {
        if (str != null && str.isEmpty()) {
            return this.f2962b;
        }
        String valueOf = String.valueOf(str);
        String valueOf2 = String.valueOf(this.f2962b);
        if (valueOf2.length() != 0) {
            return valueOf.concat(valueOf2);
        }
        return new String(valueOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0097 A[Catch: all -> 0x011c, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0021, B:17:0x0033, B:19:0x0039, B:21:0x0041, B:25:0x005a, B:27:0x006b, B:43:0x00b9, B:45:0x00c7, B:47:0x00da, B:50:0x00e9, B:52:0x00f3, B:54:0x00fd, B:53:0x00f8, B:56:0x0106, B:57:0x0109, B:58:0x010d, B:36:0x0097, B:38:0x00ae, B:42:0x00b7, B:23:0x0052, B:28:0x0070, B:30:0x0079, B:32:0x0090, B:59:0x0112, B:60:0x0119, B:61:0x011a), top: B:68:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c7 A[Catch: all -> 0x011c, TryCatch #0 {, blocks: (B:5:0x000b, B:7:0x000f, B:9:0x0013, B:11:0x0021, B:17:0x0033, B:19:0x0039, B:21:0x0041, B:25:0x005a, B:27:0x006b, B:43:0x00b9, B:45:0x00c7, B:47:0x00da, B:50:0x00e9, B:52:0x00f3, B:54:0x00fd, B:53:0x00f8, B:56:0x0106, B:57:0x0109, B:58:0x010d, B:36:0x0097, B:38:0x00ae, B:42:0x00b7, B:23:0x0052, B:28:0x0070, B:30:0x0079, B:32:0x0090, B:59:0x0112, B:60:0x0119, B:61:0x011a), top: B:68:0x000b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final T c() {
        /*
            Method dump skipped, instructions count: 290
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.n1.c():java.lang.Object");
    }
}
