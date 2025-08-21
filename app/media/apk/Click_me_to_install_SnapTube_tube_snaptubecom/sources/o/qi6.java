package o;

import com.vungle.ads.internal.ui.AdActivity;
import java.net.Proxy;
/* loaded from: classes5.dex */
public final class qi6 {
    public static final qi6 a = new qi6();

    public final String a(di6 di6Var, Proxy.Type type) {
        cr3.f(di6Var, AdActivity.REQUEST_KEY_EXTRA);
        cr3.f(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(di6Var.h());
        sb.append(' ');
        qi6 qi6Var = a;
        if (qi6Var.b(di6Var, type)) {
            sb.append(di6Var.k());
        } else {
            sb.append(qi6Var.c(di6Var.k()));
        }
        sb.append(" HTTP/1.1");
        String sb2 = sb.toString();
        cr3.e(sb2, "StringBuilder().apply(builderAction).toString()");
        return sb2;
    }

    public final boolean b(di6 di6Var, Proxy.Type type) {
        if (!di6Var.g() && type == Proxy.Type.HTTP) {
            return true;
        }
        return false;
    }

    public final String c(m73 m73Var) {
        cr3.f(m73Var, "url");
        String d = m73Var.d();
        String f = m73Var.f();
        if (f != null) {
            return d + '?' + ((Object) f);
        }
        return d;
    }
}
