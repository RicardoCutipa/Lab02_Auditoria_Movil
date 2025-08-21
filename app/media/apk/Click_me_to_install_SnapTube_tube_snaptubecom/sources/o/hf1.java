package o;

import com.google.android.exoplayer2.upstream.cache.Cache;
import java.util.Comparator;
import java.util.TreeSet;
/* loaded from: classes4.dex */
public final class hf1 implements com.google.android.exoplayer2.upstream.cache.b {
    public final long a;
    public final TreeSet b = new TreeSet(new Comparator() { // from class: o.gf1
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int g;
            g = hf1.g((rf0) obj, (rf0) obj2);
            return g;
        }
    });
    public long c;

    public hf1(long j) {
        this.a = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static int g(rf0 rf0Var, rf0 rf0Var2) {
        long j = rf0Var.f;
        long j2 = rf0Var2.f;
        if (j - j2 == 0) {
            return rf0Var.compareTo(rf0Var2);
        }
        if (j < j2) {
            return -1;
        }
        return 1;
    }

    private void h(Cache cache, long j) {
        while (this.c + j > this.a && !this.b.isEmpty()) {
            try {
                cache.a((rf0) this.b.first());
            } catch (Cache.CacheException unused) {
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void a(Cache cache, rf0 rf0Var, rf0 rf0Var2) {
        e(cache, rf0Var);
        c(cache, rf0Var2);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.b
    public boolean b() {
        return true;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void c(Cache cache, rf0 rf0Var) {
        this.b.add(rf0Var);
        this.c += rf0Var.c;
        h(cache, 0L);
    }

    @Override // com.google.android.exoplayer2.upstream.cache.b
    public void d(Cache cache, String str, long j, long j2) {
        if (j2 != -1) {
            h(cache, j2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.cache.Cache.a
    public void e(Cache cache, rf0 rf0Var) {
        this.b.remove(rf0Var);
        this.c -= rf0Var.c;
    }

    @Override // com.google.android.exoplayer2.upstream.cache.b
    public void onCacheInitialized() {
    }
}
