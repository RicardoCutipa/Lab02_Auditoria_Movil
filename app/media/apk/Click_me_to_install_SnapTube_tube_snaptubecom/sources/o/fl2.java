package o;
/* loaded from: classes2.dex */
public class fl2 extends bo5 {
    public static final oh b = oh.e();
    public final com.google.firebase.perf.v1.c a;

    public fl2(com.google.firebase.perf.v1.c cVar) {
        this.a = cVar;
    }

    @Override // o.bo5
    public boolean c() {
        if (!g()) {
            b.j("ApplicationInfo is invalid");
            return false;
        }
        return true;
    }

    public final boolean g() {
        com.google.firebase.perf.v1.c cVar = this.a;
        if (cVar == null) {
            b.j("ApplicationInfo is null");
            return false;
        } else if (!cVar.s()) {
            b.j("GoogleAppId is null");
            return false;
        } else if (!this.a.q()) {
            b.j("AppInstanceId is null");
            return false;
        } else if (!this.a.r()) {
            b.j("ApplicationProcessState is null");
            return false;
        } else if (this.a.p()) {
            if (!this.a.m().l()) {
                b.j("AndroidAppInfo.packageName is null");
                return false;
            } else if (!this.a.m().m()) {
                b.j("AndroidAppInfo.sdkVersion is null");
                return false;
            } else {
                return true;
            }
        } else {
            return true;
        }
    }
}
