package com.google.android.exoplayer2.source.hls.playlist;

import com.google.android.exoplayer2.drm.DrmInitData;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collections;
import java.util.List;
import o.j43;
/* loaded from: classes2.dex */
public final class HlsMediaPlaylist extends j43 {
    public final int d;
    public final long e;
    public final long f;
    public final boolean g;
    public final int h;
    public final long i;
    public final int j;
    public final long k;
    public final boolean l;
    public final boolean m;
    public final DrmInitData n;

    /* renamed from: o  reason: collision with root package name */
    public final List f208o;
    public final long p;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface PlaylistType {
    }

    /* loaded from: classes2.dex */
    public static final class a implements Comparable {
        public final String a;
        public final a b;
        public final long c;
        public final String d;
        public final int e;
        public final long f;
        public final DrmInitData g;
        public final String h;
        public final String i;
        public final long j;
        public final long k;
        public final boolean l;

        public a(String str, long j, long j2, String str2, String str3) {
            this(str, null, "", 0L, -1, C.TIME_UNSET, null, str2, str3, j, j2, false);
        }

        @Override // java.lang.Comparable
        /* renamed from: a */
        public int compareTo(Long l) {
            if (this.f > l.longValue()) {
                return 1;
            }
            if (this.f < l.longValue()) {
                return -1;
            }
            return 0;
        }

        public a(String str, a aVar, String str2, long j, int i, long j2, DrmInitData drmInitData, String str3, String str4, long j3, long j4, boolean z) {
            this.a = str;
            this.b = aVar;
            this.d = str2;
            this.c = j;
            this.e = i;
            this.f = j2;
            this.g = drmInitData;
            this.h = str3;
            this.i = str4;
            this.j = j3;
            this.k = j4;
            this.l = z;
        }
    }

    public HlsMediaPlaylist(int i, String str, List list, long j, long j2, boolean z, int i2, long j3, int i3, long j4, boolean z2, boolean z3, boolean z4, DrmInitData drmInitData, List list2) {
        super(str, list, z2);
        long j5;
        this.d = i;
        this.f = j2;
        this.g = z;
        this.h = i2;
        this.i = j3;
        this.j = i3;
        this.k = j4;
        this.l = z3;
        this.m = z4;
        this.n = drmInitData;
        this.f208o = Collections.unmodifiableList(list2);
        if (!list2.isEmpty()) {
            a aVar = (a) list2.get(list2.size() - 1);
            this.p = aVar.f + aVar.c;
        } else {
            this.p = 0L;
        }
        if (j == C.TIME_UNSET) {
            j5 = -9223372036854775807L;
        } else if (j >= 0) {
            j5 = j;
        } else {
            j5 = this.p + j;
        }
        this.e = j5;
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* renamed from: a */
    public HlsMediaPlaylist copy(List list) {
        return this;
    }

    public HlsMediaPlaylist b(long j, int i) {
        return new HlsMediaPlaylist(this.d, this.a, this.b, this.e, j, true, i, this.i, this.j, this.k, this.c, this.l, this.m, this.n, this.f208o);
    }

    public HlsMediaPlaylist c() {
        if (this.l) {
            return this;
        }
        return new HlsMediaPlaylist(this.d, this.a, this.b, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.c, true, this.m, this.n, this.f208o);
    }

    public long d() {
        return this.f + this.p;
    }

    public boolean e(HlsMediaPlaylist hlsMediaPlaylist) {
        if (hlsMediaPlaylist == null) {
            return true;
        }
        long j = this.i;
        long j2 = hlsMediaPlaylist.i;
        if (j > j2) {
            return true;
        }
        if (j < j2) {
            return false;
        }
        int size = this.f208o.size();
        int size2 = hlsMediaPlaylist.f208o.size();
        if (size > size2) {
            return true;
        }
        if (size == size2 && this.l && !hlsMediaPlaylist.l) {
            return true;
        }
        return false;
    }
}
