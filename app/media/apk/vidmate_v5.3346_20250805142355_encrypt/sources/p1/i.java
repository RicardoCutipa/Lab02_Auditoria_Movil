package p1;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public final String f3619a;

    /* renamed from: b  reason: collision with root package name */
    public final String f3620b;

    /* renamed from: c  reason: collision with root package name */
    public final String f3621c;

    /* renamed from: d  reason: collision with root package name */
    public final long f3622d;
    public final long e;

    /* renamed from: f  reason: collision with root package name */
    public final j f3623f;

    public i(m4 m4Var, String str, String str2, String str3, long j6, long j7, j jVar) {
        a1.n.d(str2);
        a1.n.d(str3);
        a1.n.g(jVar);
        this.f3619a = str2;
        this.f3620b = str3;
        this.f3621c = TextUtils.isEmpty(str) ? null : str;
        this.f3622d = j6;
        this.e = j7;
        if (j7 != 0 && j7 > j6) {
            m4Var.k().f3770j.c("Event created with reverse previous/current timestamps. appId, name", m3.x(str2), m3.x(str3));
        }
        this.f3623f = jVar;
    }

    public final i a(m4 m4Var, long j6) {
        return new i(m4Var, this.f3621c, this.f3619a, this.f3620b, this.f3622d, j6, this.f3623f);
    }

    public final String toString() {
        String str = this.f3619a;
        String str2 = this.f3620b;
        String valueOf = String.valueOf(this.f3623f);
        StringBuilder sb = new StringBuilder(valueOf.length() + k3.e.c(str2, k3.e.c(str, 33)));
        sb.append("Event{appId='");
        sb.append(str);
        sb.append("', name='");
        sb.append(str2);
        sb.append("', params=");
        sb.append(valueOf);
        sb.append('}');
        return sb.toString();
    }

    public i(m4 m4Var, String str, String str2, String str3, long j6, Bundle bundle) {
        j jVar;
        a1.n.d(str2);
        a1.n.d(str3);
        this.f3619a = str2;
        this.f3620b = str3;
        this.f3621c = TextUtils.isEmpty(str) ? null : str;
        this.f3622d = j6;
        this.e = 0L;
        if (!bundle.isEmpty()) {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    m4Var.k().f3767g.b("Param name can't be null");
                    it.remove();
                } else {
                    Object e02 = m4Var.o().e0(bundle2.get(next), next);
                    if (e02 == null) {
                        m4Var.k().f3770j.a(m4Var.p().A(next), "Param value can't be null");
                        it.remove();
                    } else {
                        m4Var.o().J(bundle2, next, e02);
                    }
                }
            }
            jVar = new j(bundle2);
        } else {
            jVar = new j(new Bundle());
        }
        this.f3623f = jVar;
    }
}
