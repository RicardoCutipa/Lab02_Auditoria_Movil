package n1;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class m1 {

    /* renamed from: a  reason: collision with root package name */
    public static volatile t1<Boolean> f2942a = s1.f3055a;

    /* renamed from: b  reason: collision with root package name */
    public static final Object f2943b = new Object();

    /* JADX WARN: Removed duplicated region for block: B:26:0x0065 A[Catch: all -> 0x0098, TRY_LEAVE, TryCatch #1 {, blocks: (B:11:0x0026, B:13:0x002e, B:14:0x003a, B:16:0x003c, B:26:0x0065, B:27:0x0069, B:28:0x006f, B:35:0x007c, B:36:0x008a, B:19:0x004a, B:21:0x0056), top: B:44:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x007b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean a(android.content.Context r4, android.net.Uri r5) {
        /*
            java.lang.String r5 = r5.getAuthority()
            java.lang.String r0 = "com.google.android.gms.phenotype"
            boolean r5 = r0.equals(r5)
            r0 = 0
            if (r5 != 0) goto Le
            return r0
        Le:
            n1.t1<java.lang.Boolean> r5 = n1.m1.f2942a
            boolean r5 = r5.a()
            if (r5 == 0) goto L23
            n1.t1<java.lang.Boolean> r4 = n1.m1.f2942a
            java.lang.Object r4 = r4.b()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            return r4
        L23:
            java.lang.Object r5 = n1.m1.f2943b
            monitor-enter(r5)
            n1.t1<java.lang.Boolean> r1 = n1.m1.f2942a     // Catch: java.lang.Throwable -> L98
            boolean r1 = r1.a()     // Catch: java.lang.Throwable -> L98
            if (r1 == 0) goto L3c
            n1.t1<java.lang.Boolean> r4 = n1.m1.f2942a     // Catch: java.lang.Throwable -> L98
            java.lang.Object r4 = r4.b()     // Catch: java.lang.Throwable -> L98
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L98
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L98
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L98
            return r4
        L3c:
            java.lang.String r1 = "com.google.android.gms"
            java.lang.String r2 = r4.getPackageName()     // Catch: java.lang.Throwable -> L98
            boolean r1 = r1.equals(r2)     // Catch: java.lang.Throwable -> L98
            r2 = 1
            if (r1 == 0) goto L4a
            goto L60
        L4a:
            android.content.pm.PackageManager r1 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L98
            java.lang.String r3 = "com.google.android.gms.phenotype"
            android.content.pm.ProviderInfo r1 = r1.resolveContentProvider(r3, r0)     // Catch: java.lang.Throwable -> L98
            if (r1 == 0) goto L62
            java.lang.String r3 = "com.google.android.gms"
            java.lang.String r1 = r1.packageName     // Catch: java.lang.Throwable -> L98
            boolean r1 = r3.equals(r1)     // Catch: java.lang.Throwable -> L98
            if (r1 == 0) goto L62
        L60:
            r1 = 1
            goto L63
        L62:
            r1 = 0
        L63:
            if (r1 == 0) goto L7c
            android.content.pm.PackageManager r4 = r4.getPackageManager()     // Catch: java.lang.Throwable -> L98
            java.lang.String r1 = "com.google.android.gms"
            android.content.pm.ApplicationInfo r4 = r4.getApplicationInfo(r1, r0)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L77 java.lang.Throwable -> L98
            int r4 = r4.flags     // Catch: java.lang.Throwable -> L98
            r4 = r4 & 129(0x81, float:1.81E-43)
            if (r4 == 0) goto L78
            r4 = 1
            goto L79
        L77:
        L78:
            r4 = 0
        L79:
            if (r4 == 0) goto L7c
            r0 = 1
        L7c:
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r0)     // Catch: java.lang.Throwable -> L98
            n1.u1 r0 = new n1.u1     // Catch: java.lang.Throwable -> L98
            r4.getClass()     // Catch: java.lang.Throwable -> L98
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L98
            n1.m1.f2942a = r0     // Catch: java.lang.Throwable -> L98
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L98
            n1.t1<java.lang.Boolean> r4 = n1.m1.f2942a
            java.lang.Object r4 = r4.b()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            return r4
        L98:
            r4 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L98
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.m1.a(android.content.Context, android.net.Uri):boolean");
    }
}
