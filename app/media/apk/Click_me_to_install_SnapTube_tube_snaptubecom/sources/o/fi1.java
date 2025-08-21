package o;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.List;
import o.em7;
/* loaded from: classes2.dex */
public class fi1 implements em7 {
    public final h54 a;
    public final int b;
    public final ho0[] c;
    public final com.google.android.exoplayer2.upstream.a d;
    public com.google.android.exoplayer2.trackselection.c e;
    public com.google.android.exoplayer2.source.smoothstreaming.manifest.a f;
    public int g;
    public IOException h;

    /* loaded from: classes2.dex */
    public static final class a implements em7.a {
        public final a.InterfaceC0227a a;

        public a(a.InterfaceC0227a interfaceC0227a) {
            this.a = interfaceC0227a;
        }

        @Override // o.em7.a
        public em7 a(h54 h54Var, com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, int i, com.google.android.exoplayer2.trackselection.c cVar, r78 r78Var) {
            com.google.android.exoplayer2.upstream.a createDataSource = this.a.createDataSource();
            if (r78Var != null) {
                createDataSource.b(r78Var);
            }
            return new fi1(h54Var, aVar, i, cVar, createDataSource);
        }
    }

    /* loaded from: classes2.dex */
    public static final class b extends l50 {
        public final a.b e;
        public final int f;

        public b(a.b bVar, int i, int i2) {
            super(i2, bVar.k - 1);
            this.e = bVar;
            this.f = i;
        }
    }

    public fi1(h54 h54Var, com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, int i, com.google.android.exoplayer2.trackselection.c cVar, com.google.android.exoplayer2.upstream.a aVar2) {
        p68[] p68VarArr;
        int i2;
        this.a = h54Var;
        this.f = aVar;
        this.b = i;
        this.e = cVar;
        this.d = aVar2;
        a.b bVar = aVar.f[i];
        this.c = new ho0[cVar.length()];
        for (int i3 = 0; i3 < this.c.length; i3++) {
            int indexInTrackGroup = cVar.getIndexInTrackGroup(i3);
            Format format = bVar.j[indexInTrackGroup];
            if (format.l != null) {
                p68VarArr = aVar.e.c;
            } else {
                p68VarArr = null;
            }
            int i4 = bVar.a;
            if (i4 == 2) {
                i2 = 4;
            } else {
                i2 = 0;
            }
            this.c[i3] = new ho0(new FragmentedMp4Extractor(3, null, new Track(indexInTrackGroup, i4, bVar.c, C.TIME_UNSET, aVar.g, format, 0, p68VarArr, i2, null, null)), bVar.a, format);
        }
    }

    public static uk4 h(Format format, com.google.android.exoplayer2.upstream.a aVar, Uri uri, String str, int i, long j, long j2, long j3, int i2, Object obj, ho0 ho0Var) {
        return new o31(aVar, new DataSpec(uri, 0L, -1L, str), format, i2, obj, j, j2, j3, C.TIME_UNSET, i, 1, j, ho0Var);
    }

    private long i(long j) {
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.f;
        if (!aVar.d) {
            return C.TIME_UNSET;
        }
        a.b bVar = aVar.f[this.b];
        int i = bVar.k - 1;
        return (bVar.e(i) + bVar.c(i)) - j;
    }

    @Override // o.lo0
    public long a(long j, i17 i17Var) {
        long j2;
        a.b bVar = this.f.f[this.b];
        int d = bVar.d(j);
        long e = bVar.e(d);
        if (e < j && d < bVar.k - 1) {
            j2 = bVar.e(d + 1);
        } else {
            j2 = e;
        }
        return ni8.D0(j, i17Var, e, j2);
    }

    @Override // o.em7
    public void b(com.google.android.exoplayer2.trackselection.c cVar) {
        this.e = cVar;
    }

    @Override // o.em7
    public void c(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar) {
        a.b[] bVarArr = this.f.f;
        int i = this.b;
        a.b bVar = bVarArr[i];
        int i2 = bVar.k;
        a.b bVar2 = aVar.f[i];
        if (i2 != 0 && bVar2.k != 0) {
            int i3 = i2 - 1;
            long e = bVar.e(i3) + bVar.c(i3);
            long e2 = bVar2.e(0);
            if (e <= e2) {
                this.g += i2;
            } else {
                this.g += bVar.d(e2);
            }
        } else {
            this.g += i2;
        }
        this.f = aVar;
    }

    @Override // o.lo0
    public final void e(long j, long j2, List list, io0 io0Var) {
        int e;
        long j3 = j2;
        if (this.h != null) {
            return;
        }
        com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar = this.f;
        a.b bVar = aVar.f[this.b];
        if (bVar.k == 0) {
            io0Var.b = !aVar.d;
            return;
        }
        if (list.isEmpty()) {
            e = bVar.d(j3);
        } else {
            e = (int) (((uk4) list.get(list.size() - 1)).e() - this.g);
            if (e < 0) {
                this.h = new BehindLiveWindowException();
                return;
            }
        }
        if (e >= bVar.k) {
            io0Var.b = !this.f.d;
            return;
        }
        long j4 = j3 - j;
        long i = i(j);
        int length = this.e.length();
        vk4[] vk4VarArr = new vk4[length];
        for (int i2 = 0; i2 < length; i2++) {
            vk4VarArr[i2] = new b(bVar, this.e.getIndexInTrackGroup(i2), e);
        }
        this.e.b(j, j4, i, list, vk4VarArr);
        long e2 = bVar.e(e);
        long c = e2 + bVar.c(e);
        if (!list.isEmpty()) {
            j3 = C.TIME_UNSET;
        }
        long j5 = j3;
        int i3 = e + this.g;
        int selectedIndex = this.e.getSelectedIndex();
        ho0 ho0Var = this.c[selectedIndex];
        io0Var.a = h(this.e.getSelectedFormat(), this.d, bVar.a(this.e.getIndexInTrackGroup(selectedIndex), e), null, i3, e2, c, j5, this.e.getSelectionReason(), this.e.getSelectionData(), ho0Var);
    }

    @Override // o.lo0
    public boolean g(go0 go0Var, boolean z, Exception exc, long j) {
        if (z && j != C.TIME_UNSET) {
            com.google.android.exoplayer2.trackselection.c cVar = this.e;
            if (cVar.blacklist(cVar.c(go0Var.c), j)) {
                return true;
            }
        }
        return false;
    }

    @Override // o.lo0
    public int getPreferredQueueSize(long j, List list) {
        if (this.h == null && this.e.length() >= 2) {
            return this.e.evaluateQueueSize(j, list);
        }
        return list.size();
    }

    @Override // o.lo0
    public void maybeThrowError() {
        IOException iOException = this.h;
        if (iOException == null) {
            this.a.maybeThrowError();
            return;
        }
        throw iOException;
    }

    @Override // o.lo0
    public void d(go0 go0Var) {
    }
}
