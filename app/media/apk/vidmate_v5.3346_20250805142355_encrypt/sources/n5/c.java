package n5;

import g5.v;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;
/* compiled from: Jdk9Platform.java */
/* loaded from: classes.dex */
public final class c extends e {

    /* renamed from: c  reason: collision with root package name */
    public final Method f3234c;

    /* renamed from: d  reason: collision with root package name */
    public final Method f3235d;

    public c(Method method, Method method2) {
        this.f3234c = method;
        this.f3235d = method2;
    }

    @Override // n5.e
    public final void f(SSLSocket sSLSocket, String str, List<v> list) {
        try {
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            ArrayList b6 = e.b(list);
            this.f3234c.invoke(sSLParameters, b6.toArray(new String[b6.size()]));
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw h5.c.a("unable to set ssl parameters", e);
        }
    }

    @Override // n5.e
    @Nullable
    public final String i(SSLSocket sSLSocket) {
        try {
            String str = (String) this.f3235d.invoke(sSLSocket, new Object[0]);
            if (str != null) {
                if (!str.equals("")) {
                    return str;
                }
                return null;
            }
            return null;
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw h5.c.a("unable to get selected protocols", e);
        }
    }
}
