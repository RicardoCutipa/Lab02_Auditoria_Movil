package p1;

import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class m3 extends x4 {

    /* renamed from: d  reason: collision with root package name */
    public char f3765d;
    public long e;

    /* renamed from: f  reason: collision with root package name */
    public String f3766f;

    /* renamed from: g  reason: collision with root package name */
    public final o3 f3767g;

    /* renamed from: h  reason: collision with root package name */
    public final o3 f3768h;

    /* renamed from: i  reason: collision with root package name */
    public final o3 f3769i;

    /* renamed from: j  reason: collision with root package name */
    public final o3 f3770j;

    /* renamed from: k  reason: collision with root package name */
    public final o3 f3771k;

    /* renamed from: l  reason: collision with root package name */
    public final o3 f3772l;

    /* renamed from: m  reason: collision with root package name */
    public final o3 f3773m;

    /* renamed from: n  reason: collision with root package name */
    public final o3 f3774n;

    /* renamed from: o  reason: collision with root package name */
    public final o3 f3775o;

    public m3(m4 m4Var) {
        super(m4Var);
        this.f3765d = (char) 0;
        this.e = -1L;
        this.f3767g = new o3(this, 6, false, false);
        this.f3768h = new o3(this, 6, true, false);
        this.f3769i = new o3(this, 6, false, true);
        this.f3770j = new o3(this, 5, false, false);
        this.f3771k = new o3(this, 5, true, false);
        this.f3772l = new o3(this, 5, false, true);
        this.f3773m = new o3(this, 4, false, false);
        this.f3774n = new o3(this, 3, false, false);
        this.f3775o = new o3(this, 2, false, false);
    }

    public static String v(Object obj, boolean z5) {
        String th;
        String className;
        String str = "";
        if (obj == null) {
            return "";
        }
        if (obj instanceof Integer) {
            obj = Long.valueOf(((Integer) obj).intValue());
        }
        if (obj instanceof Long) {
            if (!z5) {
                return String.valueOf(obj);
            }
            Long l6 = (Long) obj;
            if (Math.abs(l6.longValue()) < 100) {
                return String.valueOf(obj);
            }
            if (String.valueOf(obj).charAt(0) == '-') {
                str = "-";
            }
            String valueOf = String.valueOf(Math.abs(l6.longValue()));
            long round = Math.round(Math.pow(10.0d, valueOf.length() - 1));
            long round2 = Math.round(Math.pow(10.0d, valueOf.length()) - 1.0d);
            StringBuilder sb = new StringBuilder(str.length() + str.length() + 43);
            sb.append(str);
            sb.append(round);
            sb.append("...");
            sb.append(str);
            sb.append(round2);
            return sb.toString();
        } else if (obj instanceof Boolean) {
            return String.valueOf(obj);
        } else {
            if (obj instanceof Throwable) {
                Throwable th2 = (Throwable) obj;
                if (z5) {
                    th = th2.getClass().getName();
                } else {
                    th = th2.toString();
                }
                StringBuilder sb2 = new StringBuilder(th);
                String canonicalName = m4.class.getCanonicalName();
                if (TextUtils.isEmpty(canonicalName)) {
                    canonicalName = "";
                } else {
                    int lastIndexOf = canonicalName.lastIndexOf(46);
                    if (lastIndexOf != -1) {
                        canonicalName = canonicalName.substring(0, lastIndexOf);
                    }
                }
                StackTraceElement[] stackTrace = th2.getStackTrace();
                int length = stackTrace.length;
                int i6 = 0;
                while (true) {
                    if (i6 >= length) {
                        break;
                    }
                    StackTraceElement stackTraceElement = stackTrace[i6];
                    if (!stackTraceElement.isNativeMethod() && (className = stackTraceElement.getClassName()) != null) {
                        if (TextUtils.isEmpty(className)) {
                            className = "";
                        } else {
                            int lastIndexOf2 = className.lastIndexOf(46);
                            if (lastIndexOf2 != -1) {
                                className = className.substring(0, lastIndexOf2);
                            }
                        }
                        if (className.equals(canonicalName)) {
                            sb2.append(": ");
                            sb2.append(stackTraceElement);
                            break;
                        }
                    }
                    i6++;
                }
                return sb2.toString();
            } else if (obj instanceof q3) {
                return ((q3) obj).f3882a;
            } else {
                if (z5) {
                    return "-";
                }
                return String.valueOf(obj);
            }
        }
    }

    public static String w(boolean z5, String str, Object obj, Object obj2, Object obj3) {
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String v5 = v(obj, z5);
        String v6 = v(obj2, z5);
        String v7 = v(obj3, z5);
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(str)) {
            sb.append(str);
            str2 = ": ";
        }
        String str3 = ", ";
        if (!TextUtils.isEmpty(v5)) {
            sb.append(str2);
            sb.append(v5);
            str2 = ", ";
        }
        if (!TextUtils.isEmpty(v6)) {
            sb.append(str2);
            sb.append(v6);
        } else {
            str3 = str2;
        }
        if (!TextUtils.isEmpty(v7)) {
            sb.append(str3);
            sb.append(v7);
        }
        return sb.toString();
    }

    public static q3 x(String str) {
        if (str == null) {
            return null;
        }
        return new q3(str);
    }

    public final o3 A() {
        return this.f3767g;
    }

    public final o3 B() {
        return this.f3769i;
    }

    public final o3 C() {
        return this.f3770j;
    }

    public final o3 D() {
        return this.f3772l;
    }

    public final o3 E() {
        return this.f3774n;
    }

    public final o3 F() {
        return this.f3775o;
    }

    public final String G() {
        long abs;
        Pair<String, Long> pair;
        c4 c4Var = q().e;
        c4Var.e.n();
        c4Var.e.n();
        long j6 = c4Var.e.A().getLong(c4Var.f3464a, 0L);
        if (j6 == 0) {
            c4Var.a();
            abs = 0;
        } else {
            ((u1.a) c4Var.e.j()).getClass();
            abs = Math.abs(j6 - System.currentTimeMillis());
        }
        long j7 = c4Var.f3467d;
        if (abs >= j7) {
            if (abs > (j7 << 1)) {
                c4Var.a();
            } else {
                String string = c4Var.e.A().getString(c4Var.f3466c, null);
                long j8 = c4Var.e.A().getLong(c4Var.f3465b, 0L);
                c4Var.a();
                if (string != null && j8 > 0) {
                    pair = new Pair<>(string, Long.valueOf(j8));
                } else {
                    pair = w3.F;
                }
                if (pair != null || pair == w3.F) {
                    return null;
                }
                String valueOf = String.valueOf(pair.second);
                String str = (String) pair.first;
                StringBuilder sb = new StringBuilder(k3.e.c(str, valueOf.length() + 1));
                sb.append(valueOf);
                sb.append(":");
                sb.append(str);
                return sb.toString();
            }
        }
        pair = null;
        if (pair != null) {
        }
        return null;
    }

    @Override // p1.x4
    public final boolean u() {
        return false;
    }

    public final void y(int i6, boolean z5, boolean z6, String str, Object obj, Object obj2, Object obj3) {
        int i7;
        if (!z5 && z(i6)) {
            w(false, str, obj, obj2, obj3);
        }
        if (!z6 && i6 >= 5) {
            a1.n.g(str);
            j4 j4Var = ((m4) this.f98b).f3784j;
            if (j4Var == null || !j4Var.f4054c) {
                return;
            }
            if (i6 < 0) {
                i6 = 0;
            }
            if (i6 >= 9) {
                i7 = 8;
            } else {
                i7 = i6;
            }
            j4Var.a(new p3(this, i7, str, obj, obj2, obj3));
        }
    }

    public final boolean z(int i6) {
        String str;
        String str2;
        synchronized (this) {
            if (this.f3766f == null) {
                Object obj = this.f98b;
                if (((m4) obj).f3779d != null) {
                    str2 = ((m4) obj).f3779d;
                } else {
                    r().h();
                    str2 = "FA";
                }
                this.f3766f = str2;
            }
            str = this.f3766f;
        }
        return Log.isLoggable(str, i6);
    }
}
