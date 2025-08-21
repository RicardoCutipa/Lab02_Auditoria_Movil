package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.source.f;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.List;
import o.ar6;
import o.i17;
import o.ju;
import o.on4;
import o.vz0;
/* loaded from: classes2.dex */
public final class i implements f, f.a {
    public final f[] a;
    public final vz0 c;
    public f.a e;
    public TrackGroupArray f;
    public n h;
    public final ArrayList d = new ArrayList();
    public final IdentityHashMap b = new IdentityHashMap();
    public f[] g = new f[0];

    public i(vz0 vz0Var, f... fVarArr) {
        this.c = vz0Var;
        this.a = fVarArr;
        this.h = vz0Var.a(new n[0]);
    }

    @Override // com.google.android.exoplayer2.source.f
    public long a(long j, i17 i17Var) {
        f fVar;
        f[] fVarArr = this.g;
        if (fVarArr.length > 0) {
            fVar = fVarArr[0];
        } else {
            fVar = this.a[0];
        }
        return fVar.a(j, i17Var);
    }

    @Override // com.google.android.exoplayer2.source.n.a
    /* renamed from: b */
    public void e(f fVar) {
        ((f.a) ju.e(this.e)).e(this);
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        if (!this.d.isEmpty()) {
            int size = this.d.size();
            for (int i = 0; i < size; i++) {
                ((f) this.d.get(i)).continueLoading(j);
            }
            return false;
        }
        return this.h.continueLoading(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public /* synthetic */ List d(List list) {
        return on4.a(this, list);
    }

    @Override // com.google.android.exoplayer2.source.f
    public void discardBuffer(long j, boolean z) {
        for (f fVar : this.g) {
            fVar.discardBuffer(j, z);
        }
    }

    @Override // com.google.android.exoplayer2.source.f
    public void f(f.a aVar, long j) {
        this.e = aVar;
        Collections.addAll(this.d, this.a);
        for (f fVar : this.a) {
            fVar.f(this, j);
        }
    }

    @Override // com.google.android.exoplayer2.source.f
    public long g(com.google.android.exoplayer2.trackselection.c[] cVarArr, boolean[] zArr, ar6[] ar6VarArr, boolean[] zArr2, long j) {
        ar6 ar6Var;
        int intValue;
        ar6[] ar6VarArr2 = ar6VarArr;
        int[] iArr = new int[cVarArr.length];
        int[] iArr2 = new int[cVarArr.length];
        for (int i = 0; i < cVarArr.length; i++) {
            ar6 ar6Var2 = ar6VarArr2[i];
            if (ar6Var2 == null) {
                intValue = -1;
            } else {
                intValue = ((Integer) this.b.get(ar6Var2)).intValue();
            }
            iArr[i] = intValue;
            iArr2[i] = -1;
            com.google.android.exoplayer2.trackselection.c cVar = cVarArr[i];
            if (cVar != null) {
                TrackGroup trackGroup = cVar.getTrackGroup();
                int i2 = 0;
                while (true) {
                    f[] fVarArr = this.a;
                    if (i2 >= fVarArr.length) {
                        break;
                    } else if (fVarArr[i2].getTrackGroups().b(trackGroup) != -1) {
                        iArr2[i] = i2;
                        break;
                    } else {
                        i2++;
                    }
                }
            }
        }
        this.b.clear();
        int length = cVarArr.length;
        ar6[] ar6VarArr3 = new ar6[length];
        ar6[] ar6VarArr4 = new ar6[cVarArr.length];
        com.google.android.exoplayer2.trackselection.c[] cVarArr2 = new com.google.android.exoplayer2.trackselection.c[cVarArr.length];
        ArrayList arrayList = new ArrayList(this.a.length);
        long j2 = j;
        int i3 = 0;
        while (i3 < this.a.length) {
            for (int i4 = 0; i4 < cVarArr.length; i4++) {
                com.google.android.exoplayer2.trackselection.c cVar2 = null;
                if (iArr[i4] == i3) {
                    ar6Var = ar6VarArr2[i4];
                } else {
                    ar6Var = null;
                }
                ar6VarArr4[i4] = ar6Var;
                if (iArr2[i4] == i3) {
                    cVar2 = cVarArr[i4];
                }
                cVarArr2[i4] = cVar2;
            }
            int i5 = i3;
            com.google.android.exoplayer2.trackselection.c[] cVarArr3 = cVarArr2;
            ArrayList arrayList2 = arrayList;
            long g = this.a[i3].g(cVarArr2, zArr, ar6VarArr4, zArr2, j2);
            if (i5 == 0) {
                j2 = g;
            } else if (g != j2) {
                throw new IllegalStateException("Children enabled at different positions.");
            }
            boolean z = false;
            for (int i6 = 0; i6 < cVarArr.length; i6++) {
                boolean z2 = true;
                if (iArr2[i6] == i5) {
                    ar6VarArr3[i6] = ar6VarArr4[i6];
                    this.b.put((ar6) ju.e(ar6VarArr4[i6]), Integer.valueOf(i5));
                    z = true;
                } else if (iArr[i6] == i5) {
                    if (ar6VarArr4[i6] != null) {
                        z2 = false;
                    }
                    ju.g(z2);
                }
            }
            if (z) {
                arrayList2.add(this.a[i5]);
            }
            i3 = i5 + 1;
            arrayList = arrayList2;
            cVarArr2 = cVarArr3;
            ar6VarArr2 = ar6VarArr;
        }
        ArrayList arrayList3 = arrayList;
        System.arraycopy(ar6VarArr3, 0, ar6VarArr2, 0, length);
        f[] fVarArr2 = new f[arrayList3.size()];
        this.g = fVarArr2;
        arrayList3.toArray(fVarArr2);
        this.h = this.c.a(this.g);
        return j2;
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getBufferedPositionUs() {
        return this.h.getBufferedPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public long getNextLoadPositionUs() {
        return this.h.getNextLoadPositionUs();
    }

    @Override // com.google.android.exoplayer2.source.f
    public TrackGroupArray getTrackGroups() {
        return (TrackGroupArray) ju.e(this.f);
    }

    @Override // com.google.android.exoplayer2.source.f.a
    public void i(f fVar) {
        this.d.remove(fVar);
        if (!this.d.isEmpty()) {
            return;
        }
        int i = 0;
        for (f fVar2 : this.a) {
            i += fVar2.getTrackGroups().a;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[i];
        int i2 = 0;
        for (f fVar3 : this.a) {
            TrackGroupArray trackGroups = fVar3.getTrackGroups();
            int i3 = trackGroups.a;
            int i4 = 0;
            while (i4 < i3) {
                trackGroupArr[i2] = trackGroups.a(i4);
                i4++;
                i2++;
            }
        }
        this.f = new TrackGroupArray(trackGroupArr);
        ((f.a) ju.e(this.e)).i(this);
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        return this.h.isLoading();
    }

    @Override // com.google.android.exoplayer2.source.f
    public void maybeThrowPrepareError() {
        for (f fVar : this.a) {
            fVar.maybeThrowPrepareError();
        }
    }

    @Override // com.google.android.exoplayer2.source.f
    public long readDiscontinuity() {
        f[] fVarArr;
        long readDiscontinuity = this.a[0].readDiscontinuity();
        int i = 1;
        while (true) {
            f[] fVarArr2 = this.a;
            if (i < fVarArr2.length) {
                if (fVarArr2[i].readDiscontinuity() == C.TIME_UNSET) {
                    i++;
                } else {
                    throw new IllegalStateException("Child reported discontinuity.");
                }
            } else {
                if (readDiscontinuity != C.TIME_UNSET) {
                    for (f fVar : this.g) {
                        if (fVar != this.a[0] && fVar.seekToUs(readDiscontinuity) != readDiscontinuity) {
                            throw new IllegalStateException("Unexpected child seekToUs result.");
                        }
                    }
                }
                return readDiscontinuity;
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.f, com.google.android.exoplayer2.source.n
    public void reevaluateBuffer(long j) {
        this.h.reevaluateBuffer(j);
    }

    @Override // com.google.android.exoplayer2.source.f
    public long seekToUs(long j) {
        long seekToUs = this.g[0].seekToUs(j);
        int i = 1;
        while (true) {
            f[] fVarArr = this.g;
            if (i < fVarArr.length) {
                if (fVarArr[i].seekToUs(seekToUs) == seekToUs) {
                    i++;
                } else {
                    throw new IllegalStateException("Unexpected child seekToUs result.");
                }
            } else {
                return seekToUs;
            }
        }
    }
}
