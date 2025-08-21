package o;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.source.UnrecognizedInputFormatException;
import com.google.android.exoplayer2.source.m;
import com.snaptube.util.ProductionEnv;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.EOFException;
import java.util.Arrays;
import kotlin.Pair;
/* loaded from: classes4.dex */
public final class x52 implements m93, tb2, m.b {
    public static final a m = new a(null);
    public final long a;
    public final long b;
    public final Uri c;
    public final com.google.android.exoplayer2.upstream.a d;
    public final dg e;
    public final ac2 f;
    public final String g;
    public final b h;
    public Pair[] i;
    public h17 j;
    public boolean k;
    public final String l;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public final Extractor[] a;
        public final tb2 b;
        public Extractor c;

        public b(Extractor[] extractorArr, tb2 tb2Var) {
            cr3.f(extractorArr, "mExtractors");
            cr3.f(tb2Var, "mExtractorOutput");
            this.a = extractorArr;
            this.b = tb2Var;
        }

        public final void a() {
            Extractor extractor = this.c;
            if (extractor != null) {
                extractor.release();
            }
            this.c = null;
        }

        public final Extractor b(mb2 mb2Var, Uri uri) {
            cr3.f(mb2Var, MetricTracker.Object.INPUT);
            cr3.f(uri, "uri");
            Extractor extractor = this.c;
            if (extractor != null) {
                return extractor;
            }
            Extractor c = c(mb2Var, uri);
            c.b(this.b);
            this.c = c;
            return c;
        }

        public final Extractor c(mb2 mb2Var, Uri uri) {
            Extractor[] extractorArr;
            for (Extractor extractor : this.a) {
                try {
                    try {
                        if (extractor.a(mb2Var)) {
                            return extractor;
                        }
                    } catch (EOFException e) {
                        ProductionEnv.printStacktrace(e);
                    }
                } finally {
                    mb2Var.resetPeekPosition();
                }
            }
            throw new UnrecognizedInputFormatException("None of the available extractors (" + ni8.G(this.a) + ") could read the stream.", uri);
        }
    }

    public x52(long j, long j2, Uri uri, com.google.android.exoplayer2.upstream.a aVar, dg dgVar, ac2 ac2Var, String str) {
        cr3.f(uri, "mUri");
        cr3.f(aVar, "mDataSource");
        cr3.f(dgVar, "mAllocator");
        cr3.f(ac2Var, "mExtractorFactory");
        this.a = j;
        this.b = j2;
        this.c = uri;
        this.d = aVar;
        this.e = dgVar;
        this.f = ac2Var;
        this.g = str;
        this.i = new Pair[0];
        Extractor[] createExtractors = ac2Var.createExtractors();
        cr3.e(createExtractors, "mExtractorFactory.createExtractors()");
        this.h = new b(createExtractors, this);
        this.l = "ExactCacheLoaderImpl";
    }

    private final void a() {
        this.h.a();
        for (Pair pair : this.i) {
            ((com.google.android.exoplayer2.source.m) pair.component2()).n();
        }
    }

    public final boolean b(long j, long j2) {
        int m2;
        long j3;
        Pair[] pairArr = this.i;
        if (pairArr.length == 0) {
            return true;
        }
        long j4 = Long.MAX_VALUE;
        for (Pair pair : pairArr) {
            j4 = Math.min(j4, ((com.google.android.exoplayer2.source.m) pair.component2()).v());
        }
        long j5 = 1000;
        if (j4 < this.a * j5) {
            return true;
        }
        if (ProductionEnv.isLoggable()) {
            Uri uri = this.c;
            String m3 = e08.m(j);
            if (j2 == -1) {
                m2 = -1;
            } else {
                m2 = e08.m(j2);
            }
            long j6 = this.b;
            long j7 = j4 / j5;
            h17 h17Var = this.j;
            if (h17Var != null) {
                j3 = h17Var.getDurationUs();
            } else {
                j3 = 0;
            }
            ProductionEnv.d("ExactCacheLoaderImpl", "Cached uri: " + uri + "\n    bytes: " + m3 + ", \n    total bytes: " + m2 + ", \n    max range bytes: " + j6 + ", \n    cached time: " + j7 + "ms, \n    duration: " + e08.q(j3 / j5) + "\n    uri: " + this.c + "\n    cache key: " + this.g);
        }
        return false;
    }

    @Override // o.m93
    public void cancel() {
        this.k = true;
        Uri uri = this.c;
        ProductionEnv.debugLog("ExactCacheLoaderImpl", "Cache loader is canceled " + uri);
    }

    @Override // o.m93
    public String getName() {
        return this.l;
    }

    @Override // o.tb2
    public void h(h17 h17Var) {
        this.j = h17Var;
    }

    @Override // o.m93
    public boolean isCanceled() {
        return this.k;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0057 A[Catch: all -> 0x0035, TryCatch #2 {all -> 0x0035, blocks: (B:14:0x0025, B:24:0x003e, B:26:0x0057, B:27:0x0058, B:18:0x002e), top: B:66:0x0025 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0070 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0087 A[EDGE_INSN: B:75:0x0087->B:37:0x0087 ?: BREAK  , SYNTHETIC] */
    @Override // o.m93
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long load() {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.x52.load():long");
    }

    @Override // o.tb2
    public x68 track(int i, int i2) {
        Pair[] pairArr;
        for (Pair pair : this.i) {
            int intValue = ((Number) pair.component1()).intValue();
            com.google.android.exoplayer2.source.m mVar = (com.google.android.exoplayer2.source.m) pair.component2();
            if (intValue == i) {
                return mVar;
            }
        }
        com.google.android.exoplayer2.source.m mVar2 = new com.google.android.exoplayer2.source.m(this.e, null, com.google.android.exoplayer2.drm.a.a);
        mVar2.V(this);
        Pair[] pairArr2 = this.i;
        Object[] copyOf = Arrays.copyOf(pairArr2, pairArr2.length + 1);
        cr3.e(copyOf, "copyOf(mSampleQueues, mSampleQueues.size + 1)");
        Pair[] pairArr3 = (Pair[]) copyOf;
        this.i = pairArr3;
        pairArr3[pairArr3.length - 1] = new Pair(Integer.valueOf(i), mVar2);
        return mVar2;
    }

    @Override // o.tb2
    public void endTracks() {
    }

    @Override // com.google.android.exoplayer2.source.m.b
    public void c(Format format) {
    }
}
