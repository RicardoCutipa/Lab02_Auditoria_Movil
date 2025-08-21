package t4;

import java.lang.reflect.Method;
import y4.f;
/* compiled from: PlatformImplementations.kt */
/* loaded from: classes.dex */
public class a {

    /* compiled from: PlatformImplementations.kt */
    /* renamed from: t4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0058a {

        /* renamed from: a  reason: collision with root package name */
        public static final Method f4458a;

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0030, code lost:
            if (y4.f.a(r5, java.lang.Throwable.class) != false) goto L11;
         */
        static {
            /*
                java.lang.Class<java.lang.Throwable> r0 = java.lang.Throwable.class
                java.lang.reflect.Method[] r1 = r0.getMethods()
                y4.f.c(r1)
                int r2 = r1.length
                r3 = 0
                r4 = 0
            Lc:
                r5 = 0
                if (r4 >= r2) goto L3b
                r6 = r1[r4]
                java.lang.String r7 = r6.getName()
                java.lang.String r8 = "addSuppressed"
                boolean r7 = y4.f.a(r7, r8)
                r8 = 1
                if (r7 == 0) goto L33
                java.lang.Class[] r7 = r6.getParameterTypes()
                java.lang.String r9 = "getParameterTypes(...)"
                y4.f.e(r7, r9)
                int r9 = r7.length
                if (r9 != r8) goto L2c
                r5 = r7[r3]
            L2c:
                boolean r5 = y4.f.a(r5, r0)
                if (r5 == 0) goto L33
                goto L34
            L33:
                r8 = 0
            L34:
                if (r8 == 0) goto L38
                r5 = r6
                goto L3b
            L38:
                int r4 = r4 + 1
                goto Lc
            L3b:
                t4.a.C0058a.f4458a = r5
                int r0 = r1.length
            L3e:
                if (r3 >= r0) goto L52
                r2 = r1[r3]
                java.lang.String r2 = r2.getName()
                java.lang.String r4 = "getSuppressed"
                boolean r2 = y4.f.a(r2, r4)
                if (r2 == 0) goto L4f
                goto L52
            L4f:
                int r3 = r3 + 1
                goto L3e
            L52:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: t4.a.C0058a.<clinit>():void");
        }
    }

    public void a(Throwable th, Throwable th2) {
        f.f(th, "cause");
        Method method = C0058a.f4458a;
        if (method != null) {
            method.invoke(th, th2);
        }
    }
}
