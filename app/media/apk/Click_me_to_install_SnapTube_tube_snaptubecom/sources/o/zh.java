package o;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;
import o.ti1;
/* loaded from: classes5.dex */
public class zh implements qh7 {
    public static final a f;
    public static final ti1.a g;
    public final Class a;
    public final Method b;
    public final Method c;
    public final Method d;
    public final Method e;

    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: o.zh$a$a  reason: collision with other inner class name */
        /* loaded from: classes5.dex */
        public static final class C0584a implements ti1.a {
            public final /* synthetic */ String a;

            public C0584a(String str) {
                this.a = str;
            }

            @Override // o.ti1.a
            public boolean a(SSLSocket sSLSocket) {
                cr3.f(sSLSocket, "sslSocket");
                String name = sSLSocket.getClass().getName();
                cr3.e(name, "sslSocket.javaClass.name");
                return wq7.M(name, cr3.o(this.a, "."), false, 2, null);
            }

            @Override // o.ti1.a
            public qh7 b(SSLSocket sSLSocket) {
                cr3.f(sSLSocket, "sslSocket");
                return zh.f.b(sSLSocket.getClass());
            }
        }

        public a() {
        }

        public final zh b(Class cls) {
            Class cls2 = cls;
            while (cls2 != null && !cr3.a(cls2.getSimpleName(), "OpenSSLSocketImpl")) {
                cls2 = cls2.getSuperclass();
                if (cls2 == null) {
                    throw new AssertionError(cr3.o("No OpenSSLSocketImpl superclass of socket of type ", cls));
                }
            }
            cr3.c(cls2);
            return new zh(cls2);
        }

        public final ti1.a c(String str) {
            cr3.f(str, "packageName");
            return new C0584a(str);
        }

        public final ti1.a d() {
            return zh.g;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    static {
        a aVar = new a(null);
        f = aVar;
        g = aVar.c("com.google.android.gms.org.conscrypt");
    }

    public zh(Class cls) {
        cr3.f(cls, "sslSocketClass");
        this.a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        cr3.e(declaredMethod, "sslSocketClass.getDeclar…:class.javaPrimitiveType)");
        this.b = declaredMethod;
        this.c = cls.getMethod("setHostname", String.class);
        this.d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // o.qh7
    public boolean a(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        return this.a.isInstance(sSLSocket);
    }

    @Override // o.qh7
    public String b(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        if (!a(sSLSocket)) {
            return null;
        }
        try {
            byte[] bArr = (byte[]) this.d.invoke(sSLSocket, null);
            if (bArr == null) {
                return null;
            }
            return new String(bArr, gl0.b);
        } catch (IllegalAccessException e) {
            throw new AssertionError(e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if ((cause instanceof NullPointerException) && cr3.a(((NullPointerException) cause).getMessage(), "ssl == null")) {
                return null;
            }
            throw new AssertionError(e2);
        }
    }

    @Override // o.qh7
    public void c(SSLSocket sSLSocket, String str, List list) {
        cr3.f(sSLSocket, "sslSocket");
        cr3.f(list, "protocols");
        if (a(sSLSocket)) {
            try {
                this.b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.c.invoke(sSLSocket, str);
                }
                this.e.invoke(sSLSocket, cr5.a.c(list));
            } catch (IllegalAccessException e) {
                throw new AssertionError(e);
            } catch (InvocationTargetException e2) {
                throw new AssertionError(e2);
            }
        }
    }

    @Override // o.qh7
    public boolean isSupported() {
        return th.f.b();
    }
}
