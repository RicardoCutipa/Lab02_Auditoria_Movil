package o;

import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLSocket;
/* loaded from: classes5.dex */
public final class ft3 extends cr5 {
    public static final b i = new b(null);
    public final Method d;
    public final Method e;
    public final Method f;
    public final Class g;
    public final Class h;

    /* loaded from: classes5.dex */
    public static final class a implements InvocationHandler {
        public final List a;
        public boolean b;
        public String c;

        public a(List list) {
            cr3.f(list, "protocols");
            this.a = list;
        }

        public final String a() {
            return this.c;
        }

        public final boolean b() {
            return this.b;
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) {
            cr3.f(obj, "proxy");
            cr3.f(method, "method");
            if (objArr == null) {
                objArr = new Object[0];
            }
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (cr3.a(name, "supports") && cr3.a(Boolean.TYPE, returnType)) {
                return Boolean.TRUE;
            }
            if (cr3.a(name, "unsupported") && cr3.a(Void.TYPE, returnType)) {
                this.b = true;
                return null;
            } else if (cr3.a(name, "protocols") && objArr.length == 0) {
                return this.a;
            } else {
                if ((cr3.a(name, "selectProtocol") || cr3.a(name, "select")) && cr3.a(String.class, returnType) && objArr.length == 1) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof List) {
                        if (obj2 != null) {
                            List list = (List) obj2;
                            int size = list.size();
                            if (size >= 0) {
                                int i = 0;
                                while (true) {
                                    int i2 = i + 1;
                                    Object obj3 = list.get(i);
                                    if (obj3 != null) {
                                        String str = (String) obj3;
                                        if (this.a.contains(str)) {
                                            this.c = str;
                                            return str;
                                        } else if (i == size) {
                                            break;
                                        } else {
                                            i = i2;
                                        }
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                                    }
                                }
                            }
                            String str2 = (String) this.a.get(0);
                            this.c = str2;
                            return str2;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.List<*>");
                    }
                }
                if ((cr3.a(name, "protocolSelected") || cr3.a(name, "selected")) && objArr.length == 1) {
                    Object obj4 = objArr[0];
                    if (obj4 != null) {
                        this.c = (String) obj4;
                        return null;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                }
                return method.invoke(this, Arrays.copyOf(objArr, objArr.length));
            }
        }
    }

    /* loaded from: classes5.dex */
    public static final class b {
        public b() {
        }

        public final cr5 a() {
            String property = System.getProperty("java.specification.version", "unknown");
            try {
                cr3.e(property, "jvmVersion");
                if (Integer.parseInt(property) >= 9) {
                    return null;
                }
            } catch (NumberFormatException unused) {
            }
            try {
                Class<?> cls = Class.forName("org.eclipse.jetty.alpn.ALPN", true, null);
                Class<?> cls2 = Class.forName(cr3.o("org.eclipse.jetty.alpn.ALPN", "$Provider"), true, null);
                Class<?> cls3 = Class.forName(cr3.o("org.eclipse.jetty.alpn.ALPN", "$ClientProvider"), true, null);
                Class<?> cls4 = Class.forName(cr3.o("org.eclipse.jetty.alpn.ALPN", "$ServerProvider"), true, null);
                Method method = cls.getMethod("put", SSLSocket.class, cls2);
                Method method2 = cls.getMethod(QuickDownloadConfigProvider.METHOD_GET, SSLSocket.class);
                Method method3 = cls.getMethod("remove", SSLSocket.class);
                cr3.e(method, "putMethod");
                cr3.e(method2, "getMethod");
                cr3.e(method3, "removeMethod");
                cr3.e(cls3, "clientProviderClass");
                cr3.e(cls4, "serverProviderClass");
                return new ft3(method, method2, method3, cls3, cls4);
            } catch (ClassNotFoundException | NoSuchMethodException unused2) {
                return null;
            }
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    public ft3(Method method, Method method2, Method method3, Class cls, Class cls2) {
        cr3.f(method, "putMethod");
        cr3.f(method2, "getMethod");
        cr3.f(method3, "removeMethod");
        cr3.f(cls, "clientProviderClass");
        cr3.f(cls2, "serverProviderClass");
        this.d = method;
        this.e = method2;
        this.f = method3;
        this.g = cls;
        this.h = cls2;
    }

    @Override // o.cr5
    public void b(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        try {
            this.f.invoke(null, sSLSocket);
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to remove ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to remove ALPN", e2);
        }
    }

    @Override // o.cr5
    public void e(SSLSocket sSLSocket, String str, List list) {
        cr3.f(sSLSocket, "sslSocket");
        cr3.f(list, "protocols");
        try {
            this.d.invoke(null, sSLSocket, Proxy.newProxyInstance(cr5.class.getClassLoader(), new Class[]{this.g, this.h}, new a(cr5.a.b(list))));
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to set ALPN", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to set ALPN", e2);
        }
    }

    @Override // o.cr5
    public String h(SSLSocket sSLSocket) {
        cr3.f(sSLSocket, "sslSocket");
        try {
            InvocationHandler invocationHandler = Proxy.getInvocationHandler(this.e.invoke(null, sSLSocket));
            if (invocationHandler != null) {
                a aVar = (a) invocationHandler;
                if (!aVar.b() && aVar.a() == null) {
                    cr5.l(this, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", 0, null, 6, null);
                    return null;
                } else if (aVar.b()) {
                    return null;
                } else {
                    return aVar.a();
                }
            }
            throw new NullPointerException("null cannot be cast to non-null type okhttp3.internal.platform.Jdk8WithJettyBootPlatform.AlpnProvider");
        } catch (IllegalAccessException e) {
            throw new AssertionError("failed to get ALPN selected protocol", e);
        } catch (InvocationTargetException e2) {
            throw new AssertionError("failed to get ALPN selected protocol", e2);
        }
    }
}
