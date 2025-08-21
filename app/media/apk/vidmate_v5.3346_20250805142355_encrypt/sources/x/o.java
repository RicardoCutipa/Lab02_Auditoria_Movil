package x;

import androidx.work.ListenableWorker;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
/* compiled from: WorkRequest.java */
/* loaded from: classes.dex */
public abstract class o {

    /* renamed from: a  reason: collision with root package name */
    public UUID f4626a;

    /* renamed from: b  reason: collision with root package name */
    public g0.o f4627b;

    /* renamed from: c  reason: collision with root package name */
    public Set<String> f4628c;

    /* compiled from: WorkRequest.java */
    /* loaded from: classes.dex */
    public static abstract class a<B extends a<?, ?>, W extends o> {

        /* renamed from: b  reason: collision with root package name */
        public g0.o f4630b;

        /* renamed from: c  reason: collision with root package name */
        public HashSet f4631c = new HashSet();

        /* renamed from: a  reason: collision with root package name */
        public UUID f4629a = UUID.randomUUID();

        public a(Class<? extends ListenableWorker> cls) {
            this.f4630b = new g0.o(this.f4629a.toString(), cls.getName());
            this.f4631c.add(cls.getName());
            c();
        }

        /* JADX WARN: Code restructure failed: missing block: B:8:0x001d, code lost:
            if (r5 == false) goto L16;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final W a() {
            /*
                r6 = this;
                x.o r0 = r6.b()
                g0.o r1 = r6.f4630b
                x.b r1 = r1.f1459j
                int r2 = android.os.Build.VERSION.SDK_INT
                r3 = 1
                r4 = 0
                r5 = 24
                if (r2 < r5) goto L1f
                x.c r5 = r1.f4600h
                java.util.HashSet r5 = r5.f4602a
                int r5 = r5.size()
                if (r5 <= 0) goto L1c
                r5 = 1
                goto L1d
            L1c:
                r5 = 0
            L1d:
                if (r5 != 0) goto L31
            L1f:
                boolean r5 = r1.f4597d
                if (r5 != 0) goto L31
                boolean r5 = r1.f4595b
                if (r5 != 0) goto L31
                r5 = 23
                if (r2 < r5) goto L30
                boolean r1 = r1.f4596c
                if (r1 == 0) goto L30
                goto L31
            L30:
                r3 = 0
            L31:
                g0.o r1 = r6.f4630b
                boolean r1 = r1.f1466q
                if (r1 == 0) goto L42
                if (r3 != 0) goto L3a
                goto L42
            L3a:
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r1 = "Expedited jobs only support network and storage constraints"
                r0.<init>(r1)
                throw r0
            L42:
                java.util.UUID r1 = java.util.UUID.randomUUID()
                r6.f4629a = r1
                g0.o r1 = new g0.o
                g0.o r2 = r6.f4630b
                r1.<init>(r2)
                r6.f4630b = r1
                java.util.UUID r2 = r6.f4629a
                java.lang.String r2 = r2.toString()
                r1.f1451a = r2
                return r0
            */
            throw new UnsupportedOperationException("Method not decompiled: x.o.a.a():x.o");
        }

        public abstract W b();

        public abstract B c();
    }

    public o(UUID uuid, g0.o oVar, HashSet hashSet) {
        this.f4626a = uuid;
        this.f4627b = oVar;
        this.f4628c = hashSet;
    }
}
