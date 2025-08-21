package g5;

import java.net.InetSocketAddress;
import java.net.Proxy;
import javax.annotation.Nullable;
/* compiled from: Route.java */
/* loaded from: classes.dex */
public final class e0 {

    /* renamed from: a  reason: collision with root package name */
    public final a f1589a;

    /* renamed from: b  reason: collision with root package name */
    public final Proxy f1590b;

    /* renamed from: c  reason: collision with root package name */
    public final InetSocketAddress f1591c;

    public e0(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar != null) {
            if (inetSocketAddress != null) {
                this.f1589a = aVar;
                this.f1590b = proxy;
                this.f1591c = inetSocketAddress;
                return;
            }
            throw new NullPointerException("inetSocketAddress == null");
        }
        throw new NullPointerException("address == null");
    }

    public final boolean equals(@Nullable Object obj) {
        if (obj instanceof e0) {
            e0 e0Var = (e0) obj;
            if (e0Var.f1589a.equals(this.f1589a) && e0Var.f1590b.equals(this.f1590b) && e0Var.f1591c.equals(this.f1591c)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = this.f1590b.hashCode();
        return this.f1591c.hashCode() + ((hashCode + ((this.f1589a.hashCode() + 527) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder c6 = c.b.c("Route{");
        c6.append(this.f1591c);
        c6.append("}");
        return c6.toString();
    }
}
