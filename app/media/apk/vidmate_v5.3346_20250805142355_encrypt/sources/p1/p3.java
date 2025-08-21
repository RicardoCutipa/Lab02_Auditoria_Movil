package p1;

import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import java.io.IOException;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class p3 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3862a = 1;

    /* renamed from: b  reason: collision with root package name */
    public final int f3863b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3864c;

    /* renamed from: d  reason: collision with root package name */
    public final Object f3865d;
    public final Object e;

    /* renamed from: f  reason: collision with root package name */
    public final Object f3866f;

    /* renamed from: g  reason: collision with root package name */
    public final Object f3867g;

    public p3(String str, t3 t3Var, int i6, IOException iOException, byte[] bArr, Map map, int i7) {
        a1.n.g(t3Var);
        this.f3865d = t3Var;
        this.f3863b = i6;
        this.e = iOException;
        this.f3866f = bArr;
        this.f3864c = str;
        this.f3867g = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z5;
        switch (this.f3862a) {
            case 0:
                w3 m6 = ((m4) ((m3) this.f3867g).f98b).m();
                if (m6.f4054c) {
                    m3 m3Var = (m3) this.f3867g;
                    boolean z6 = true;
                    if (m3Var.f3765d == 0) {
                        o7 r6 = m3Var.r();
                        if (r6.e == null) {
                            synchronized (r6) {
                                if (r6.e == null) {
                                    ApplicationInfo applicationInfo = r6.l().getApplicationInfo();
                                    String a6 = e1.f.a();
                                    if (applicationInfo != null) {
                                        String str = applicationInfo.processName;
                                        if (str != null && str.equals(a6)) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        r6.e = Boolean.valueOf(z5);
                                    }
                                    if (r6.e == null) {
                                        r6.e = Boolean.TRUE;
                                        r6.k().f3767g.b("My process not in the list of running processes");
                                    }
                                }
                            }
                        }
                        if (r6.e.booleanValue()) {
                            m3 m3Var2 = (m3) this.f3867g;
                            m3Var2.h();
                            m3Var2.f3765d = 'C';
                        } else {
                            m3 m3Var3 = (m3) this.f3867g;
                            m3Var3.h();
                            m3Var3.f3765d = 'c';
                        }
                    }
                    m3 m3Var4 = (m3) this.f3867g;
                    if (m3Var4.e < 0) {
                        m3Var4.r().A();
                        m3Var4.e = 26001L;
                    }
                    char charAt = "01VDIWEA?".charAt(this.f3863b);
                    m3 m3Var5 = (m3) this.f3867g;
                    char c6 = m3Var5.f3765d;
                    long j6 = m3Var5.e;
                    String w5 = m3.w(true, this.f3864c, this.f3865d, this.e, this.f3866f);
                    StringBuilder sb = new StringBuilder(k3.e.c(w5, 24));
                    sb.append("2");
                    sb.append(charAt);
                    sb.append(c6);
                    sb.append(j6);
                    sb.append(":");
                    sb.append(w5);
                    String sb2 = sb.toString();
                    if (sb2.length() > 1024) {
                        sb2 = this.f3864c.substring(0, 1024);
                    }
                    c4 c4Var = m6.e;
                    c4Var.e.n();
                    if (c4Var.e.A().getLong(c4Var.f3464a, 0L) == 0) {
                        c4Var.a();
                    }
                    if (sb2 == null) {
                        sb2 = "";
                    }
                    long j7 = c4Var.e.A().getLong(c4Var.f3465b, 0L);
                    if (j7 <= 0) {
                        SharedPreferences.Editor edit = c4Var.e.A().edit();
                        edit.putString(c4Var.f3466c, sb2);
                        edit.putLong(c4Var.f3465b, 1L);
                        edit.apply();
                        return;
                    }
                    long j8 = j7 + 1;
                    if ((c4Var.e.p().v0().nextLong() & Long.MAX_VALUE) >= Long.MAX_VALUE / j8) {
                        z6 = false;
                    }
                    SharedPreferences.Editor edit2 = c4Var.e.A().edit();
                    if (z6) {
                        edit2.putString(c4Var.f3466c, sb2);
                    }
                    edit2.putLong(c4Var.f3465b, j8);
                    edit2.apply();
                    return;
                }
                ((m3) this.f3867g).getClass();
                return;
            default:
                ((t3) this.f3865d).a(this.f3864c, this.f3863b, (Throwable) this.e, (byte[]) this.f3866f, (Map) this.f3867g);
                return;
        }
    }

    public p3(m3 m3Var, int i6, String str, Object obj, Object obj2, Object obj3) {
        this.f3867g = m3Var;
        this.f3863b = i6;
        this.f3864c = str;
        this.f3865d = obj;
        this.e = obj2;
        this.f3866f = obj3;
    }

    public /* synthetic */ p3(String str, t3 t3Var, int i6, IOException iOException, byte[] bArr, Map map) {
        this(str, t3Var, i6, iOException, bArr, map, 0);
    }
}
