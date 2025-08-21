package u4;

import y4.f;
/* compiled from: JDK7PlatformImplementations.kt */
/* loaded from: classes.dex */
public class a extends t4.a {

    /* compiled from: JDK7PlatformImplementations.kt */
    /* renamed from: u4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0060a {

        /* renamed from: a  reason: collision with root package name */
        public static final Integer f4530a;

        /* JADX WARN: Removed duplicated region for block: B:10:0x001c  */
        static {
            /*
                r0 = 0
                java.lang.String r1 = "android.os.Build$VERSION"
                java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch: java.lang.Throwable -> L18
                java.lang.String r2 = "SDK_INT"
                java.lang.reflect.Field r1 = r1.getField(r2)     // Catch: java.lang.Throwable -> L18
                java.lang.Object r1 = r1.get(r0)     // Catch: java.lang.Throwable -> L18
                boolean r2 = r1 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> L18
                if (r2 == 0) goto L19
                java.lang.Integer r1 = (java.lang.Integer) r1     // Catch: java.lang.Throwable -> L18
                goto L1a
            L18:
            L19:
                r1 = r0
            L1a:
                if (r1 == 0) goto L28
                int r2 = r1.intValue()
                if (r2 <= 0) goto L24
                r2 = 1
                goto L25
            L24:
                r2 = 0
            L25:
                if (r2 == 0) goto L28
                r0 = r1
            L28:
                u4.a.C0060a.f4530a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: u4.a.C0060a.<clinit>():void");
        }
    }

    @Override // t4.a
    public final void a(Throwable th, Throwable th2) {
        boolean z5;
        f.f(th, "cause");
        Integer num = C0060a.f4530a;
        if (num != null && num.intValue() < 19) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (z5) {
            th.addSuppressed(th2);
        } else {
            super.a(th, th2);
        }
    }
}
