package g5;

import java.io.IOException;
/* compiled from: Protocol.java */
/* loaded from: classes.dex */
public enum v {
    f1744b("http/1.0"),
    f1745c("http/1.1"),
    f1746d("spdy/3.1"),
    e("h2"),
    f1747f("h2_prior_knowledge"),
    f1748g("quic");
    

    /* renamed from: a  reason: collision with root package name */
    public final String f1750a;

    v(String str) {
        this.f1750a = str;
    }

    public static v f(String str) {
        v vVar = f1744b;
        if (str.equals("http/1.0")) {
            return vVar;
        }
        v vVar2 = f1745c;
        if (str.equals("http/1.1")) {
            return vVar2;
        }
        v vVar3 = f1747f;
        if (str.equals("h2_prior_knowledge")) {
            return vVar3;
        }
        v vVar4 = e;
        if (str.equals("h2")) {
            return vVar4;
        }
        v vVar5 = f1746d;
        if (str.equals("spdy/3.1")) {
            return vVar5;
        }
        v vVar6 = f1748g;
        if (str.equals("quic")) {
            return vVar6;
        }
        throw new IOException(k3.e.e("Unexpected protocol: ", str));
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.f1750a;
    }
}
