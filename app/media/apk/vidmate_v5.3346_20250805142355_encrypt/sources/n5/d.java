package n5;

import g5.v;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.Nullable;
import javax.net.ssl.SSLSocket;
/* compiled from: JdkWithJettyBootPlatform.java */
/* loaded from: classes.dex */
public final class d extends e {

    /* renamed from: c  reason: collision with root package name */
    public final Method f3236c;

    /* renamed from: d  reason: collision with root package name */
    public final Method f3237d;
    public final Method e;

    /* renamed from: f  reason: collision with root package name */
    public final Class<?> f3238f;

    /* renamed from: g  reason: collision with root package name */
    public final Class<?> f3239g;

    /* compiled from: JdkWithJettyBootPlatform.java */
    /* loaded from: classes.dex */
    public static class a implements InvocationHandler {

        /* renamed from: a  reason: collision with root package name */
        public final List<String> f3240a;

        /* renamed from: b  reason: collision with root package name */
        public boolean f3241b;

        /* renamed from: c  reason: collision with root package name */
        public String f3242c;

        public a(ArrayList arrayList) {
            this.f3240a = arrayList;
        }

        @Override // java.lang.reflect.InvocationHandler
        public final Object invoke(Object obj, Method method, Object[] objArr) {
            String name = method.getName();
            Class<?> returnType = method.getReturnType();
            if (objArr == null) {
                objArr = h5.c.f1848b;
            }
            if (name.equals("supports") && Boolean.TYPE == returnType) {
                return Boolean.TRUE;
            }
            if (name.equals("unsupported") && Void.TYPE == returnType) {
                this.f3241b = true;
                return null;
            } else if (name.equals("protocols") && objArr.length == 0) {
                return this.f3240a;
            } else {
                if ((name.equals("selectProtocol") || name.equals("select")) && String.class == returnType && objArr.length == 1) {
                    Object obj2 = objArr[0];
                    if (obj2 instanceof List) {
                        List list = (List) obj2;
                        int size = list.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            if (this.f3240a.contains(list.get(i6))) {
                                String str = (String) list.get(i6);
                                this.f3242c = str;
                                return str;
                            }
                        }
                        String str2 = this.f3240a.get(0);
                        this.f3242c = str2;
                        return str2;
                    }
                }
                if ((name.equals("protocolSelected") || name.equals("selected")) && objArr.length == 1) {
                    this.f3242c = (String) objArr[0];
                    return null;
                }
                return method.invoke(this, objArr);
            }
        }
    }

    public d(Method method, Method method2, Method method3, Class<?> cls, Class<?> cls2) {
        this.f3236c = method;
        this.f3237d = method2;
        this.e = method3;
        this.f3238f = cls;
        this.f3239g = cls2;
    }

    @Override // n5.e
    public final void a(SSLSocket sSLSocket) {
        try {
            this.e.invoke(null, sSLSocket);
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw h5.c.a("unable to remove alpn", e);
        }
    }

    @Override // n5.e
    public final void f(SSLSocket sSLSocket, String str, List<v> list) {
        try {
            this.f3236c.invoke(null, sSLSocket, Proxy.newProxyInstance(e.class.getClassLoader(), new Class[]{this.f3238f, this.f3239g}, new a(e.b(list))));
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw h5.c.a("unable to set alpn", e);
        }
    }

    @Override // n5.e
    @Nullable
    public final String i(SSLSocket sSLSocket) {
        try {
            a aVar = (a) Proxy.getInvocationHandler(this.f3237d.invoke(null, sSLSocket));
            boolean z5 = aVar.f3241b;
            if (!z5 && aVar.f3242c == null) {
                e.f3243a.l(4, "ALPN callback dropped: HTTP/2 is disabled. Is alpn-boot on the boot class path?", null);
                return null;
            } else if (z5) {
                return null;
            } else {
                return aVar.f3242c;
            }
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw h5.c.a("unable to get selected protocol", e);
        }
    }
}
