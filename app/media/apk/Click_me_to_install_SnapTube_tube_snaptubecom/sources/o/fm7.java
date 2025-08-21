package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.f;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.List;
import o.em7;
/* loaded from: classes2.dex */
public final class fm7 implements com.google.android.exoplayer2.source.f, n.a {
    public final em7.a a;
    public final r78 b;
    public final h54 c;
    public final com.google.android.exoplayer2.drm.a d;
    public final t44 e;
    public final h.a f;
    public final dg g;
    public final TrackGroupArray h;
    public final vz0 i;
    public f.a j;
    public com.google.android.exoplayer2.source.smoothstreaming.manifest.a k;
    public ko0[] l;
    public com.google.android.exoplayer2.source.n m;
    public boolean n;

    public fm7(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, em7.a aVar2, r78 r78Var, vz0 vz0Var, com.google.android.exoplayer2.drm.a aVar3, t44 t44Var, h.a aVar4, h54 h54Var, dg dgVar) {
        this.k = aVar;
        this.a = aVar2;
        this.b = r78Var;
        this.c = h54Var;
        this.d = aVar3;
        this.e = t44Var;
        this.f = aVar4;
        this.g = dgVar;
        this.i = vz0Var;
        this.h = c(aVar, aVar3);
        ko0[] j = j(0);
        this.l = j;
        this.m = vz0Var.a(j);
        aVar4.I();
    }

    public static TrackGroupArray c(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar, com.google.android.exoplayer2.drm.a aVar2) {
        TrackGroup[] trackGroupArr = new TrackGroup[aVar.f.length];
        int i = 0;
        while (true) {
            a.b[] bVarArr = aVar.f;
            if (i < bVarArr.length) {
                Format[] formatArr = bVarArr[i].j;
                Format[] formatArr2 = new Format[formatArr.length];
                for (int i2 = 0; i2 < formatArr.length; i2++) {
                    Format format = formatArr[i2];
                    DrmInitData drmInitData = format.l;
                    if (drmInitData != null) {
                        format = format.e(aVar2.b(drmInitData));
                    }
                    formatArr2[i2] = format;
                }
                trackGroupArr[i] = new TrackGroup(formatArr2);
                i++;
            } else {
                return new TrackGroupArray(trackGroupArr);
            }
        }
    }

    private static ko0[] j(int i) {
        return new ko0[i];
    }

    @Override // com.google.android.exoplayer2.source.f
    public long a(long j, i17 i17Var) {
        ko0[] ko0VarArr;
        for (ko0 ko0Var : this.l) {
            if (ko0Var.a == 2) {
                return ko0Var.a(j, i17Var);
            }
        }
        return j;
    }

    public final ko0 b(com.google.android.exoplayer2.trackselection.c cVar, long j) {
        int b = this.h.b(cVar.getTrackGroup());
        return new ko0(this.k.f[b].a, null, null, this.a.a(this.c, this.k, b, cVar, this.b), this, this.g, j, this.d, this.e, this.f);
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        return this.m.continueLoading(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public List d(List list) {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            com.google.android.exoplayer2.trackselection.c cVar = (com.google.android.exoplayer2.trackselection.c) list.get(i);
            int b = this.h.b(cVar.getTrackGroup());
            for (int i2 = 0; i2 < cVar.length(); i2++) {
                arrayList.add(new StreamKey(b, cVar.getIndexInTrackGroup(i2)));
            }
        }
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.source.f
    public void discardBuffer(long j, boolean z) {
        for (ko0 ko0Var : this.l) {
            ko0Var.discardBuffer(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.f
    public void f(f.a aVar, long j) {
        this.j = aVar;
        aVar.i(this);
    }

    @Override // com.google.android.exoplayer2.source.f
    public long g(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, ar6[] ar6VarArr, boolean[] zArr2, long j) {
        com.google.android.exoplayer2.trackselection.c cVar;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < cVarArr.length; i++) {
            ar6 ar6Var = ar6VarArr[i];
            if (ar6Var != null) {
                ko0 ko0Var = (ko0) ar6Var;
                if (cVarArr[i] != null && zArr[i]) {
                    ((em7) ko0Var.p()).b(cVarArr[i]);
                    arrayList.add(ko0Var);
                } else {
                    ko0Var.A();
                    ar6VarArr[i] = null;
                }
            }
            if (ar6VarArr[i] == null && (cVar = cVarArr[i]) != null) {
                ko0 b = b(cVar, j);
                arrayList.add(b);
                ar6VarArr[i] = b;
                zArr2[i] = true;
            }
        }
        ko0[] j2 = j(arrayList.size());
        this.l = j2;
        arrayList.toArray(j2);
        this.m = this.i.a(this.l);
        return j;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getBufferedPositionUs() {
        return this.m.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getNextLoadPositionUs() {
        return this.m.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f
    public TrackGroupArray getTrackGroups() {
        return this.h;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        return this.m.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.n.a
    /* renamed from: k */
    public void e(ko0 ko0Var) {
        this.j.e(this);
    }

    public void l() {
        for (ko0 ko0Var : this.l) {
            ko0Var.A();
        }
        this.j = null;
        this.f.J();
    }

    public void m(com.google.android.exoplayer2.source.smoothstreaming.manifest.a aVar) {
        this.k = aVar;
        for (ko0 ko0Var : this.l) {
            ((em7) ko0Var.p()).c(aVar);
        }
        this.j.e(this);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void maybeThrowPrepareError() {
        this.c.maybeThrowError();
    }

    @Override // com.google.android.exoplayer2.source.f
    public long readDiscontinuity() {
        if (!this.n) {
            this.f.L();
            this.n = true;
            return C.TIME_UNSET;
        }
        return C.TIME_UNSET;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public void reevaluateBuffer(long j) {
        this.m.reevaluateBuffer(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public long seekToUs(long j) {
        for (ko0 ko0Var : this.l) {
            ko0Var.C(j);
        }
        return j;
    }
}
