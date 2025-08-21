package r2;

import android.content.Intent;
/* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f4266a;

    /* renamed from: b  reason: collision with root package name */
    public final Intent f4267b;

    /* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
    /* renamed from: r2.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0052a {

        /* renamed from: a  reason: collision with root package name */
        public final a f4268a;

        public C0052a(a aVar) {
            this.f4268a = aVar;
        }
    }

    /* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
    /* loaded from: classes.dex */
    public static class b implements e2.c<a> {
        /* JADX WARN: Code restructure failed: missing block: B:21:0x0095, code lost:
            if ("normal".equals(r6) != false) goto L9;
         */
        /* JADX WARN: Code restructure failed: missing block: B:61:0x015e, code lost:
            if (r6.isEmpty() != false) goto L38;
         */
        /* JADX WARN: Removed duplicated region for block: B:31:0x00d8  */
        /* JADX WARN: Removed duplicated region for block: B:33:0x00e0  */
        /* JADX WARN: Removed duplicated region for block: B:41:0x00fa  */
        /* JADX WARN: Removed duplicated region for block: B:44:0x0107  */
        /* JADX WARN: Removed duplicated region for block: B:47:0x0114  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x0125  */
        /* JADX WARN: Removed duplicated region for block: B:53:0x013b  */
        /* JADX WARN: Removed duplicated region for block: B:54:0x013d  */
        /* JADX WARN: Removed duplicated region for block: B:63:0x0162  */
        /* JADX WARN: Removed duplicated region for block: B:67:? A[RETURN, SYNTHETIC] */
        @Override // e2.a
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void encode(java.lang.Object r6, e2.d r7) {
            /*
                Method dump skipped, instructions count: 360
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: r2.a.b.encode(java.lang.Object, java.lang.Object):void");
        }
    }

    /* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
    /* loaded from: classes.dex */
    public static final class c implements e2.c<C0052a> {
        @Override // e2.a
        public final void encode(Object obj, e2.d dVar) {
            dVar.e(((C0052a) obj).f4268a, "messaging_client_event");
        }
    }

    public a(Intent intent) {
        a1.n.e("evenType must be non-null", "MESSAGE_DELIVERED");
        this.f4266a = "MESSAGE_DELIVERED";
        if (intent != null) {
            this.f4267b = intent;
            return;
        }
        throw new NullPointerException("intent must be non-null");
    }
}
