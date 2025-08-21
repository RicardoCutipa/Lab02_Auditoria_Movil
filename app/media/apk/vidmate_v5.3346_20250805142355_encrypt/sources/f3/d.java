package f3;
/* compiled from: FcmCompat.java */
/* loaded from: classes.dex */
public final class d implements s1.c<Boolean> {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ t2.a f1316a;

    public d(t2.a aVar) {
        this.f1316a = aVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001c  */
    @Override // s1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(s1.h<java.lang.Boolean> r14) {
        /*
            r13 = this;
            t2.a r14 = r13.f1316a
            java.lang.String r6 = "domain_list"
            u2.e r14 = r14.f4442f
            u2.c r0 = r14.f4521c
            java.lang.String r1 = "domain_list"
            u2.d r0 = u2.e.a(r0)
            r2 = 0
            if (r0 != 0) goto L13
        L11:
            r7 = r2
            goto L1a
        L13:
            org.json.JSONObject r0 = r0.f4516b     // Catch: org.json.JSONException -> L11
            java.lang.String r0 = r0.getString(r1)     // Catch: org.json.JSONException -> L11
            r7 = r0
        L1a:
            if (r7 == 0) goto L50
            u2.c r0 = r14.f4521c
            u2.d r8 = u2.e.a(r0)
            if (r8 != 0) goto L25
            goto L7d
        L25:
            java.util.HashSet r9 = r14.f4519a
            monitor-enter(r9)
            java.util.HashSet r0 = r14.f4519a     // Catch: java.lang.Throwable -> L4d
            java.util.Iterator r10 = r0.iterator()     // Catch: java.lang.Throwable -> L4d
        L2e:
            boolean r0 = r10.hasNext()     // Catch: java.lang.Throwable -> L4d
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r10.next()     // Catch: java.lang.Throwable -> L4d
            r1 = r0
            e1.b r1 = (e1.b) r1     // Catch: java.lang.Throwable -> L4d
            java.util.concurrent.Executor r11 = r14.f4520b     // Catch: java.lang.Throwable -> L4d
            p1.g4 r12 = new p1.g4     // Catch: java.lang.Throwable -> L4d
            r4 = 6
            r5 = 0
            r0 = r12
            r2 = r6
            r3 = r8
            r0.<init>(r1, r2, r3, r4, r5)     // Catch: java.lang.Throwable -> L4d
            r11.execute(r12)     // Catch: java.lang.Throwable -> L4d
            goto L2e
        L4b:
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L4d
            goto L7d
        L4d:
            r14 = move-exception
            monitor-exit(r9)     // Catch: java.lang.Throwable -> L4d
            throw r14
        L50:
            u2.c r14 = r14.f4522d
            java.lang.String r0 = "domain_list"
            u2.d r14 = u2.e.a(r14)
            if (r14 != 0) goto L5b
            goto L61
        L5b:
            org.json.JSONObject r14 = r14.f4516b     // Catch: org.json.JSONException -> L61
            java.lang.String r2 = r14.getString(r0)     // Catch: org.json.JSONException -> L61
        L61:
            if (r2 == 0) goto L65
            r7 = r2
            goto L7d
        L65:
            java.lang.String r14 = "String"
            r0 = 2
            java.lang.Object[] r0 = new java.lang.Object[r0]
            r1 = 0
            r0[r1] = r14
            r14 = 1
            r0[r14] = r6
            java.lang.String r14 = "No value of type '%s' exists for parameter key '%s'."
            java.lang.String r14 = java.lang.String.format(r14, r0)
            java.lang.String r0 = "FirebaseRemoteConfig"
            android.util.Log.w(r0, r14)
            java.lang.String r7 = ""
        L7d:
            java.util.HashMap r14 = new java.util.HashMap
            r14.<init>()
            java.lang.String r0 = "domainList"
            r14.put(r0, r7)
            y2.f r0 = y2.f.f4785a
            java.lang.String r1 = "onConfigUpdate"
            r0.safeCall(r1, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: f3.d.d(s1.h):void");
    }
}
