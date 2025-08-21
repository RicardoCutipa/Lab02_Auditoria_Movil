package o;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import o.x68;
/* loaded from: classes2.dex */
public final class ho0 implements tb2 {
    public final Extractor a;
    public final int b;
    public final Format c;
    public final SparseArray d = new SparseArray();
    public boolean e;
    public b f;
    public long g;
    public h17 h;
    public Format[] i;

    /* loaded from: classes2.dex */
    public static final class a implements x68 {
        public final int a;
        public final int b;
        public final Format c;
        public final xx1 d = new xx1();
        public Format e;
        public x68 f;
        public long g;

        public a(int i, int i2, Format format) {
            this.a = i;
            this.b = i2;
            this.c = format;
        }

        @Override // o.x68
        public void a(long j, int i, int i2, int i3, x68.a aVar) {
            long j2 = this.g;
            if (j2 != C.TIME_UNSET && j >= j2) {
                this.f = this.d;
            }
            this.f.a(j, i, i2, i3, aVar);
        }

        @Override // o.x68
        public int b(mb2 mb2Var, int i, boolean z) {
            return this.f.b(mb2Var, i, z);
        }

        @Override // o.x68
        public void c(Format format) {
            Format format2 = this.c;
            if (format2 != null) {
                format = format.j(format2);
            }
            this.e = format;
            this.f.c(format);
        }

        @Override // o.x68
        public void d(em5 em5Var, int i) {
            this.f.d(em5Var, i);
        }

        public void e(b bVar, long j) {
            if (bVar == null) {
                this.f = this.d;
                return;
            }
            this.g = j;
            x68 track = bVar.track(this.a, this.b);
            this.f = track;
            Format format = this.e;
            if (format != null) {
                track.c(format);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        x68 track(int i, int i2);
    }

    public ho0(Extractor extractor, int i, Format format) {
        this.a = extractor;
        this.b = i;
        this.c = format;
    }

    public Format[] a() {
        return this.i;
    }

    public h17 b() {
        return this.h;
    }

    public void c(b bVar, long j, long j2) {
        this.f = bVar;
        this.g = j2;
        if (!this.e) {
            this.a.b(this);
            if (j != C.TIME_UNSET) {
                this.a.seek(0L, j);
            }
            this.e = true;
            return;
        }
        Extractor extractor = this.a;
        if (j == C.TIME_UNSET) {
            j = 0;
        }
        extractor.seek(0L, j);
        for (int i = 0; i < this.d.size(); i++) {
            ((a) this.d.valueAt(i)).e(bVar, j2);
        }
    }

    @Override // o.tb2
    public void endTracks() {
        Format[] formatArr = new Format[this.d.size()];
        for (int i = 0; i < this.d.size(); i++) {
            formatArr[i] = ((a) this.d.valueAt(i)).e;
        }
        this.i = formatArr;
    }

    @Override // o.tb2
    public void h(h17 h17Var) {
        this.h = h17Var;
    }

    @Override // o.tb2
    public x68 track(int i, int i2) {
        boolean z;
        Format format;
        a aVar = (a) this.d.get(i);
        if (aVar == null) {
            if (this.i == null) {
                z = true;
            } else {
                z = false;
            }
            ju.g(z);
            if (i2 == this.b) {
                format = this.c;
            } else {
                format = null;
            }
            aVar = new a(i, i2, format);
            aVar.e(this.f, this.g);
            this.d.put(i, aVar);
        }
        return aVar;
    }
}
