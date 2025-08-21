package com.mbridge.msdk.mbsignalcommon.c;

import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.ad;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
/* loaded from: classes3.dex */
public final class a {
    private static InterfaceC0305a a;

    /* renamed from: com.mbridge.msdk.mbsignalcommon.c.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0305a {
        boolean a(b.C0306a c0306a);
    }

    /* loaded from: classes3.dex */
    public static abstract class b {

        /* renamed from: com.mbridge.msdk.mbsignalcommon.c.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public static class C0306a extends Throwable {
            private Class<?> a;
            private String b;

            public C0306a(String str) {
                super(str);
            }

            public final void a(Class<?> cls) {
                this.a = cls;
            }

            @Override // java.lang.Throwable
            public final String toString() {
                if (getCause() != null) {
                    return C0306a.class.getName() + ": " + getCause();
                }
                return super.toString();
            }

            public C0306a(Exception exc) {
                super(exc);
            }

            public final void a(String str) {
                this.b = str;
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class c<C> {
        protected Class<C> a;

        public c(Class<C> cls) {
            this.a = cls;
        }

        public final d a(String str, Class<?>... clsArr) throws b.C0306a {
            return new d(this.a, str, clsArr, 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(b.C0306a c0306a) throws b.C0306a {
        InterfaceC0305a interfaceC0305a = a;
        if (interfaceC0305a != null && interfaceC0305a.a(c0306a)) {
            return;
        }
        throw c0306a;
    }

    public static <T> c<T> a(ClassLoader classLoader, String str) throws b.C0306a {
        try {
            return new c<>(classLoader.loadClass(str));
        } catch (Exception e) {
            b(new b.C0306a(e));
            return new c<>(null);
        }
    }

    /* loaded from: classes3.dex */
    public static class d {
        protected final Method a;

        public d(Class<?> cls, String str, Class<?>[] clsArr, int i) throws b.C0306a {
            Method method = null;
            if (cls == null) {
                return;
            }
            while (cls != Object.class && cls != null) {
                try {
                    method = cls.getDeclaredMethod(str, clsArr);
                    break;
                } catch (NoSuchMethodException e) {
                    if (MBridgeConstans.DEBUG && cls.getSuperclass() == Object.class) {
                        e.printStackTrace();
                    }
                    cls = cls.getSuperclass();
                } catch (SecurityException e2) {
                    try {
                        try {
                            if (MBridgeConstans.DEBUG && cls.getSuperclass() == Object.class) {
                                e2.printStackTrace();
                            }
                            cls = cls.getSuperclass();
                        } catch (Exception e3) {
                            b.C0306a c0306a = new b.C0306a(e3);
                            c0306a.a(cls);
                            c0306a.a(str);
                            a.b(c0306a);
                        }
                    } finally {
                        this.a = method;
                    }
                }
            }
            if (method != null) {
                if (i > 0 && (method.getModifiers() & i) != i) {
                    a.b(new b.C0306a(method + " does not match modifiers: " + i));
                }
                method.setAccessible(true);
            }
        }

        public final Object a(Object obj, Object... objArr) throws IllegalArgumentException, InvocationTargetException {
            Method method = this.a;
            if (method == null) {
                return null;
            }
            try {
                return method.invoke(obj, objArr);
            } catch (Exception e) {
                ad.a("MappingedMethod", "invoke error:" + e.getMessage());
                return null;
            }
        }

        public final Method a() {
            return this.a;
        }
    }
}
