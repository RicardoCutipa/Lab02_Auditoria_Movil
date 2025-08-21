package m2;

import a1.n;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.regex.Pattern;
import n1.q2;
import n2.a;
import org.json.JSONException;
import org.json.JSONObject;
import p1.p5;
import r0.l;
import s1.k;
import s1.u;
/* compiled from: FirebaseInstallations.java */
/* loaded from: classes.dex */
public final class b implements c {

    /* renamed from: l  reason: collision with root package name */
    public static final Object f2479l = new Object();

    /* renamed from: m  reason: collision with root package name */
    public static final a f2480m = new a();

    /* renamed from: a  reason: collision with root package name */
    public final u1.c f2481a;

    /* renamed from: b  reason: collision with root package name */
    public final o2.c f2482b;

    /* renamed from: c  reason: collision with root package name */
    public final n2.c f2483c;

    /* renamed from: d  reason: collision with root package name */
    public final j f2484d;
    public final n2.b e;

    /* renamed from: f  reason: collision with root package name */
    public final h f2485f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f2486g;

    /* renamed from: h  reason: collision with root package name */
    public final ExecutorService f2487h;

    /* renamed from: i  reason: collision with root package name */
    public final ThreadPoolExecutor f2488i;

    /* renamed from: j  reason: collision with root package name */
    public String f2489j;

    /* renamed from: k  reason: collision with root package name */
    public final ArrayList f2490k;

    /* compiled from: FirebaseInstallations.java */
    /* loaded from: classes.dex */
    public class a implements ThreadFactory {

        /* renamed from: a  reason: collision with root package name */
        public final AtomicInteger f2491a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            return new Thread(runnable, String.format("firebase-installations-executor-%d", Integer.valueOf(this.f2491a.getAndIncrement())));
        }
    }

    public b(u1.c cVar, l2.a<s2.g> aVar, l2.a<i2.c> aVar2) {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue();
        a aVar3 = f2480m;
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 30L, timeUnit, linkedBlockingQueue, aVar3);
        cVar.a();
        o2.c cVar2 = new o2.c(cVar.f4488a, aVar, aVar2);
        n2.c cVar3 = new n2.c(cVar);
        if (q2.f3004c == null) {
            q2.f3004c = new q2(0);
        }
        q2 q2Var = q2.f3004c;
        if (j.f2499d == null) {
            j.f2499d = new j(q2Var);
        }
        j jVar = j.f2499d;
        n2.b bVar = new n2.b(cVar);
        h hVar = new h();
        this.f2486g = new Object();
        this.f2490k = new ArrayList();
        this.f2481a = cVar;
        this.f2482b = cVar2;
        this.f2483c = cVar3;
        this.f2484d = jVar;
        this.e = bVar;
        this.f2485f = hVar;
        this.f2487h = threadPoolExecutor;
        this.f2488i = new ThreadPoolExecutor(0, 1, 30L, timeUnit, new LinkedBlockingQueue(), aVar3);
    }

    @Override // m2.c
    public final u a() {
        d();
        s1.i iVar = new s1.i();
        e eVar = new e(this.f2484d, iVar);
        synchronized (this.f2486g) {
            this.f2490k.add(eVar);
        }
        u<TResult> uVar = iVar.f4360a;
        this.f2487h.execute(new p5(this, false, 1));
        return uVar;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
        r3 = e(r2);
        r4 = r7.f2483c;
        r6 = new n2.a.C0041a(r2);
        r6.f3192a = r3;
        r6.b(3);
        r2 = r6.a();
        r4.a(r2);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(boolean r8) {
        /*
            r7 = this;
            java.lang.Object r0 = m2.b.f2479l
            monitor-enter(r0)
            u1.c r1 = r7.f2481a     // Catch: java.lang.Throwable -> L61
            r1.a()     // Catch: java.lang.Throwable -> L61
            android.content.Context r1 = r1.f4488a     // Catch: java.lang.Throwable -> L61
            p.f r1 = p.f.a(r1)     // Catch: java.lang.Throwable -> L61
            n2.c r2 = r7.f2483c     // Catch: java.lang.Throwable -> L5a
            n2.a r2 = r2.b()     // Catch: java.lang.Throwable -> L5a
            int r3 = r2.f3187c     // Catch: java.lang.Throwable -> L5a
            r4 = 1
            r5 = 2
            if (r3 == r5) goto L1e
            if (r3 != r4) goto L1d
            goto L1e
        L1d:
            r4 = 0
        L1e:
            if (r4 == 0) goto L38
            java.lang.String r3 = r7.e(r2)     // Catch: java.lang.Throwable -> L5a
            n2.c r4 = r7.f2483c     // Catch: java.lang.Throwable -> L5a
            n2.a$a r6 = new n2.a$a     // Catch: java.lang.Throwable -> L5a
            r6.<init>(r2)     // Catch: java.lang.Throwable -> L5a
            r6.f3192a = r3     // Catch: java.lang.Throwable -> L5a
            r2 = 3
            r6.b(r2)     // Catch: java.lang.Throwable -> L5a
            n2.a r2 = r6.a()     // Catch: java.lang.Throwable -> L5a
            r4.a(r2)     // Catch: java.lang.Throwable -> L5a
        L38:
            if (r1 == 0) goto L3d
            r1.c()     // Catch: java.lang.Throwable -> L61
        L3d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            if (r8 == 0) goto L4c
            n2.a$a r0 = new n2.a$a
            r0.<init>(r2)
            r1 = 0
            r0.f3194c = r1
            n2.a r2 = r0.a()
        L4c:
            r7.h(r2)
            java.util.concurrent.ThreadPoolExecutor r0 = r7.f2488i
            p1.x3 r1 = new p1.x3
            r1.<init>(r7, r8, r5)
            r0.execute(r1)
            return
        L5a:
            r8 = move-exception
            if (r1 == 0) goto L60
            r1.c()     // Catch: java.lang.Throwable -> L61
        L60:
            throw r8     // Catch: java.lang.Throwable -> L61
        L61:
            r8 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L61
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: m2.b.b(boolean):void");
    }

    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r10v2 */
    public final n2.a c(n2.a aVar) {
        ?? r10;
        boolean z5;
        int responseCode;
        boolean z6;
        o2.b f6;
        String str;
        String str2;
        o2.c cVar = this.f2482b;
        u1.c cVar2 = this.f2481a;
        cVar2.a();
        String str3 = cVar2.f4490c.f4499a;
        String str4 = aVar.f3186b;
        u1.c cVar3 = this.f2481a;
        cVar3.a();
        String str5 = cVar3.f4490c.f4504g;
        String str6 = aVar.e;
        o2.e eVar = cVar.f3303d;
        synchronized (eVar) {
            if (eVar.f3307c != 0) {
                eVar.f3305a.f2500a.getClass();
                if (System.currentTimeMillis() <= eVar.f3306b) {
                    z5 = false;
                }
            }
            z5 = true;
        }
        if (z5) {
            int i6 = 2;
            URL a6 = o2.c.a(String.format("projects/%s/installations/%s/authTokens:generate", str5, str4));
            int i7 = 0;
            for (r10 = 1; i7 <= r10; r10 = 1) {
                HttpURLConnection c6 = cVar.c(a6, str3);
                try {
                    try {
                        c6.setRequestMethod("POST");
                        c6.addRequestProperty("Authorization", "FIS_v2 " + str6);
                        c6.setDoOutput(r10);
                        o2.c.h(c6);
                        responseCode = c6.getResponseCode();
                        cVar.f3303d.a(responseCode);
                        if (responseCode >= 200 && responseCode < 300) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } finally {
                        c6.disconnect();
                    }
                } catch (IOException | AssertionError unused) {
                }
                if (z6) {
                    f6 = o2.c.f(c6);
                } else {
                    o2.c.b(c6, null, str3, str5);
                    if (responseCode != 401 && responseCode != 404) {
                        if (responseCode != 429) {
                            if (responseCode < 500 || responseCode >= 600) {
                                Long l6 = 0L;
                                if (l6 == null) {
                                    str2 = " tokenExpirationTimestamp";
                                } else {
                                    str2 = "";
                                }
                                if (str2.isEmpty()) {
                                    o2.b bVar = new o2.b(null, l6.longValue(), i6);
                                    c6.disconnect();
                                    f6 = bVar;
                                } else {
                                    throw new IllegalStateException("Missing required properties:" + str2);
                                }
                            } else {
                                c6.disconnect();
                                i7++;
                                i6 = 2;
                            }
                        } else {
                            throw new d("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                        }
                    }
                    Long l7 = 0L;
                    if (l7 == null) {
                        str = " tokenExpirationTimestamp";
                    } else {
                        str = "";
                    }
                    if (str.isEmpty()) {
                        o2.b bVar2 = new o2.b(null, l7.longValue(), 3);
                        c6.disconnect();
                        f6 = bVar2;
                    } else {
                        try {
                            throw new IllegalStateException("Missing required properties:" + str);
                            break;
                        } catch (IOException | AssertionError unused2) {
                            continue;
                        }
                    }
                }
                int b6 = p.i.b(f6.f3298c);
                if (b6 != 0) {
                    if (b6 != 1) {
                        if (b6 == 2) {
                            synchronized (this) {
                                this.f2489j = null;
                            }
                            a.C0041a c0041a = new a.C0041a(aVar);
                            c0041a.b(2);
                            return c0041a.a();
                        }
                        throw new d("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    a.C0041a h6 = aVar.h();
                    h6.f3197g = "BAD CONFIG";
                    h6.b(5);
                    return h6.a();
                }
                String str7 = f6.f3296a;
                long j6 = f6.f3297b;
                j jVar = this.f2484d;
                jVar.getClass();
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                jVar.f2500a.getClass();
                long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                a.C0041a c0041a2 = new a.C0041a(aVar);
                c0041a2.f3194c = str7;
                c0041a2.e = Long.valueOf(j6);
                c0041a2.f3196f = Long.valueOf(seconds);
                return c0041a2.a();
            }
            throw new d("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new d("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void d() {
        u1.c cVar = this.f2481a;
        cVar.a();
        n.e("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", cVar.f4490c.f4500b);
        u1.c cVar2 = this.f2481a;
        cVar2.a();
        n.e("Please set your Project ID. A valid Firebase Project ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", cVar2.f4490c.f4504g);
        u1.c cVar3 = this.f2481a;
        cVar3.a();
        n.e("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", cVar3.f4490c.f4499a);
        u1.c cVar4 = this.f2481a;
        cVar4.a();
        String str = cVar4.f4490c.f4500b;
        Pattern pattern = j.f2498c;
        n.a("Please set your Application ID. A valid Firebase App ID is required to communicate with Firebase server APIs: It identifies your application with Firebase.Please refer to https://firebase.google.com/support/privacy/init-options.", str.contains(":"));
        u1.c cVar5 = this.f2481a;
        cVar5.a();
        n.a("Please set a valid API key. A Firebase API key is required to communicate with Firebase server APIs: It authenticates your project with Google.Please refer to https://firebase.google.com/support/privacy/init-options.", j.f2498c.matcher(cVar5.f4490c.f4499a).matches());
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x001c, code lost:
        if ("[DEFAULT]".equals(r0.f4489b) != false) goto L8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String e(n2.a r6) {
        /*
            r5 = this;
            u1.c r0 = r5.f2481a
            r0.a()
            java.lang.String r0 = r0.f4489b
            java.lang.String r1 = "CHIME_ANDROID_SDK"
            boolean r0 = r0.equals(r1)
            if (r0 != 0) goto L1e
            u1.c r0 = r5.f2481a
            r0.a()
            java.lang.String r0 = r0.f4489b
            java.lang.String r1 = "[DEFAULT]"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L27
        L1e:
            int r6 = r6.f3187c
            r0 = 1
            if (r6 != r0) goto L24
            goto L25
        L24:
            r0 = 0
        L25:
            if (r0 != 0) goto L31
        L27:
            m2.h r6 = r5.f2485f
            r6.getClass()
            java.lang.String r6 = m2.h.a()
            return r6
        L31:
            n2.b r6 = r5.e
            android.content.SharedPreferences r0 = r6.f3199a
            monitor-enter(r0)
            android.content.SharedPreferences r1 = r6.f3199a     // Catch: java.lang.Throwable -> L5f
            monitor-enter(r1)     // Catch: java.lang.Throwable -> L5f
            android.content.SharedPreferences r2 = r6.f3199a     // Catch: java.lang.Throwable -> L5c
            java.lang.String r3 = "|S|id"
            r4 = 0
            java.lang.String r2 = r2.getString(r3, r4)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5c
            if (r2 == 0) goto L47
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            goto L4c
        L47:
            java.lang.String r2 = r6.a()     // Catch: java.lang.Throwable -> L5f
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
        L4c:
            boolean r6 = android.text.TextUtils.isEmpty(r2)
            if (r6 == 0) goto L5b
            m2.h r6 = r5.f2485f
            r6.getClass()
            java.lang.String r2 = m2.h.a()
        L5b:
            return r2
        L5c:
            r6 = move-exception
            monitor-exit(r1)     // Catch: java.lang.Throwable -> L5c
            throw r6     // Catch: java.lang.Throwable -> L5f
        L5f:
            r6 = move-exception
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5f
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: m2.b.e(n2.a):java.lang.String");
    }

    public final n2.a f(n2.a aVar) {
        boolean z5;
        int responseCode;
        boolean z6;
        o2.a e;
        String str = aVar.f3186b;
        String str2 = null;
        if (str != null && str.length() == 11) {
            n2.b bVar = this.e;
            synchronized (bVar.f3199a) {
                String[] strArr = n2.b.f3198c;
                int i6 = 0;
                while (true) {
                    if (i6 >= 4) {
                        break;
                    }
                    String str3 = strArr[i6];
                    String str4 = bVar.f3200b;
                    String string = bVar.f3199a.getString("|T|" + str4 + "|" + str3, null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            try {
                                str2 = new JSONObject(string).getString("token");
                            } catch (JSONException unused) {
                            }
                        } else {
                            str2 = string;
                        }
                    } else {
                        i6++;
                    }
                }
            }
        }
        o2.c cVar = this.f2482b;
        u1.c cVar2 = this.f2481a;
        cVar2.a();
        String str5 = cVar2.f4490c.f4499a;
        String str6 = aVar.f3186b;
        u1.c cVar3 = this.f2481a;
        cVar3.a();
        String str7 = cVar3.f4490c.f4504g;
        u1.c cVar4 = this.f2481a;
        cVar4.a();
        String str8 = cVar4.f4490c.f4500b;
        o2.e eVar = cVar.f3303d;
        synchronized (eVar) {
            if (eVar.f3307c != 0) {
                eVar.f3305a.f2500a.getClass();
                if (System.currentTimeMillis() <= eVar.f3306b) {
                    z5 = false;
                }
            }
            z5 = true;
        }
        if (z5) {
            URL a6 = o2.c.a(String.format("projects/%s/installations", str7));
            for (int i7 = 0; i7 <= 1; i7++) {
                HttpURLConnection c6 = cVar.c(a6, str5);
                try {
                    try {
                        c6.setRequestMethod("POST");
                        c6.setDoOutput(true);
                        if (str2 != null) {
                            c6.addRequestProperty("x-goog-fis-android-iid-migration-auth", str2);
                        }
                        o2.c.g(c6, str6, str8);
                        responseCode = c6.getResponseCode();
                        cVar.f3303d.a(responseCode);
                        if (responseCode >= 200 && responseCode < 300) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                    } catch (IOException | AssertionError unused2) {
                    }
                    if (z6) {
                        e = o2.c.e(c6);
                        c6.disconnect();
                    } else {
                        o2.c.b(c6, str8, str5, str7);
                        if (responseCode != 429) {
                            if (responseCode < 500 || responseCode >= 600) {
                                o2.a aVar2 = new o2.a(null, null, null, null, 2);
                                c6.disconnect();
                                e = aVar2;
                            } else {
                                c6.disconnect();
                            }
                        } else {
                            try {
                                throw new d("Firebase servers have received too many requests from this client in a short period of time. Please try again later.");
                                break;
                            } catch (IOException | AssertionError unused3) {
                                continue;
                            }
                        }
                    }
                    int b6 = p.i.b(e.e);
                    if (b6 != 0) {
                        if (b6 == 1) {
                            a.C0041a h6 = aVar.h();
                            h6.f3197g = "BAD CONFIG";
                            h6.b(5);
                            return h6.a();
                        }
                        throw new d("Firebase Installations Service is unavailable. Please try again later.");
                    }
                    String str9 = e.f3293b;
                    String str10 = e.f3294c;
                    j jVar = this.f2484d;
                    jVar.getClass();
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    jVar.f2500a.getClass();
                    long seconds = timeUnit.toSeconds(System.currentTimeMillis());
                    String b7 = e.f3295d.b();
                    long c7 = e.f3295d.c();
                    a.C0041a c0041a = new a.C0041a(aVar);
                    c0041a.f3192a = str9;
                    c0041a.b(4);
                    c0041a.f3194c = b7;
                    c0041a.f3195d = str10;
                    c0041a.e = Long.valueOf(c7);
                    c0041a.f3196f = Long.valueOf(seconds);
                    return c0041a.a();
                } finally {
                    c6.disconnect();
                }
            }
            throw new d("Firebase Installations Service is unavailable. Please try again later.");
        }
        throw new d("Firebase Installations Service is unavailable. Please try again later.");
    }

    public final void g(Exception exc) {
        synchronized (this.f2486g) {
            Iterator it = this.f2490k.iterator();
            while (it.hasNext()) {
                if (((i) it.next()).b(exc)) {
                    it.remove();
                }
            }
        }
    }

    @Override // m2.c
    public final u getId() {
        String str;
        d();
        synchronized (this) {
            str = this.f2489j;
        }
        if (str != null) {
            return k.e(str);
        }
        s1.i iVar = new s1.i();
        f fVar = new f(iVar);
        synchronized (this.f2486g) {
            this.f2490k.add(fVar);
        }
        u<TResult> uVar = iVar.f4360a;
        this.f2487h.execute(new l(3, this));
        return uVar;
    }

    public final void h(n2.a aVar) {
        synchronized (this.f2486g) {
            Iterator it = this.f2490k.iterator();
            while (it.hasNext()) {
                if (((i) it.next()).a(aVar)) {
                    it.remove();
                }
            }
        }
    }
}
