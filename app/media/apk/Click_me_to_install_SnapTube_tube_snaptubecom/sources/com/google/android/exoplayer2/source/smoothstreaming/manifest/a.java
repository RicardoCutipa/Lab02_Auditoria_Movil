package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.offline.StreamKey;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import o.ju;
import o.nf8;
import o.ni8;
import o.p68;
/* loaded from: classes2.dex */
public class a implements FilterableManifest {
    public final int a;
    public final int b;
    public final int c;
    public final boolean d;
    public final C0222a e;
    public final b[] f;
    public final long g;
    public final long h;

    /* renamed from: com.google.android.exoplayer2.source.smoothstreaming.manifest.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0222a {
        public final UUID a;
        public final byte[] b;
        public final p68[] c;

        public C0222a(UUID uuid, byte[] bArr, p68[] p68VarArr) {
            this.a = uuid;
            this.b = bArr;
            this.c = p68VarArr;
        }
    }

    public a(int i, int i2, long j, long j2, long j3, int i3, boolean z, C0222a c0222a, b[] bVarArr) {
        this(i, i2, j2 == 0 ? -9223372036854775807L : ni8.E0(j2, 1000000L, j), j3 != 0 ? ni8.E0(j3, 1000000L, j) : C.TIME_UNSET, i3, z, c0222a, bVarArr);
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* renamed from: a */
    public final a copy(List list) {
        ArrayList arrayList = new ArrayList(list);
        Collections.sort(arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        b bVar = null;
        int i = 0;
        while (i < arrayList.size()) {
            StreamKey streamKey = (StreamKey) arrayList.get(i);
            b bVar2 = this.f[streamKey.groupIndex];
            if (bVar2 != bVar && bVar != null) {
                arrayList2.add(bVar.b((Format[]) arrayList3.toArray(new Format[0])));
                arrayList3.clear();
            }
            arrayList3.add(bVar2.j[streamKey.trackIndex]);
            i++;
            bVar = bVar2;
        }
        if (bVar != null) {
            arrayList2.add(bVar.b((Format[]) arrayList3.toArray(new Format[0])));
        }
        return new a(this.a, this.b, this.g, this.h, this.c, this.d, this.e, (b[]) arrayList2.toArray(new b[0]));
    }

    /* loaded from: classes2.dex */
    public static class b {
        public final int a;
        public final String b;
        public final long c;
        public final String d;
        public final int e;
        public final int f;
        public final int g;
        public final int h;
        public final String i;
        public final Format[] j;
        public final int k;
        public final String l;
        public final String m;
        public final List n;

        /* renamed from: o  reason: collision with root package name */
        public final long[] f216o;
        public final long p;

        public b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List list, long j2) {
            this(str, str2, i, str3, j, str4, i2, i3, i4, i5, str5, formatArr, list, ni8.F0(list, 1000000L, j), ni8.E0(j2, 1000000L, j));
        }

        public Uri a(int i, int i2) {
            boolean z;
            boolean z2;
            boolean z3 = false;
            if (this.j != null) {
                z = true;
            } else {
                z = false;
            }
            ju.g(z);
            if (this.n != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            ju.g(z2);
            if (i2 < this.n.size()) {
                z3 = true;
            }
            ju.g(z3);
            String num = Integer.toString(this.j[i].e);
            String l = ((Long) this.n.get(i2)).toString();
            return nf8.d(this.l, this.m.replace("{bitrate}", num).replace("{Bitrate}", num).replace("{start time}", l).replace("{start_time}", l));
        }

        public b b(Format[] formatArr) {
            return new b(this.l, this.m, this.a, this.b, this.c, this.d, this.e, this.f, this.g, this.h, this.i, formatArr, this.n, this.f216o, this.p);
        }

        public long c(int i) {
            if (i == this.k - 1) {
                return this.p;
            }
            long[] jArr = this.f216o;
            return jArr[i + 1] - jArr[i];
        }

        public int d(long j) {
            return ni8.i(this.f216o, j, true, true);
        }

        public long e(int i) {
            return this.f216o[i];
        }

        public b(String str, String str2, int i, String str3, long j, String str4, int i2, int i3, int i4, int i5, String str5, Format[] formatArr, List list, long[] jArr, long j2) {
            this.l = str;
            this.m = str2;
            this.a = i;
            this.b = str3;
            this.c = j;
            this.d = str4;
            this.e = i2;
            this.f = i3;
            this.g = i4;
            this.h = i5;
            this.i = str5;
            this.j = formatArr;
            this.n = list;
            this.f216o = jArr;
            this.p = j2;
            this.k = list.size();
        }
    }

    public a(int i, int i2, long j, long j2, int i3, boolean z, C0222a c0222a, b[] bVarArr) {
        this.a = i;
        this.b = i2;
        this.g = j;
        this.h = j2;
        this.c = i3;
        this.d = z;
        this.e = c0222a;
        this.f = bVarArr;
    }
}
