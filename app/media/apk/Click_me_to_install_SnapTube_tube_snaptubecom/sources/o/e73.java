package o;

import com.google.firebase.perf.FirebasePerformance;
/* loaded from: classes5.dex */
public final class e73 {
    public static final e73 a = new e73();

    public static final boolean b(String str) {
        cr3.f(str, "method");
        if (!cr3.a(str, FirebasePerformance.HttpMethod.GET) && !cr3.a(str, FirebasePerformance.HttpMethod.HEAD)) {
            return true;
        }
        return false;
    }

    public static final boolean e(String str) {
        cr3.f(str, "method");
        if (!cr3.a(str, FirebasePerformance.HttpMethod.POST) && !cr3.a(str, FirebasePerformance.HttpMethod.PUT) && !cr3.a(str, FirebasePerformance.HttpMethod.PATCH) && !cr3.a(str, "PROPPATCH") && !cr3.a(str, "REPORT")) {
            return false;
        }
        return true;
    }

    public final boolean a(String str) {
        cr3.f(str, "method");
        if (!cr3.a(str, FirebasePerformance.HttpMethod.POST) && !cr3.a(str, FirebasePerformance.HttpMethod.PATCH) && !cr3.a(str, FirebasePerformance.HttpMethod.PUT) && !cr3.a(str, FirebasePerformance.HttpMethod.DELETE) && !cr3.a(str, "MOVE")) {
            return false;
        }
        return true;
    }

    public final boolean c(String str) {
        cr3.f(str, "method");
        return !cr3.a(str, "PROPFIND");
    }

    public final boolean d(String str) {
        cr3.f(str, "method");
        return cr3.a(str, "PROPFIND");
    }
}
