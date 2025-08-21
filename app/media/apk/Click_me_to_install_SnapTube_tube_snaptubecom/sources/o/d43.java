package o;

import android.net.Uri;
import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.hls.FullSegmentEncryptionKeyCache;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
/* loaded from: classes2.dex */
public class d43 {
    public final f43 a;
    public final com.google.android.exoplayer2.upstream.a b;
    public final com.google.android.exoplayer2.upstream.a c;
    public final p38 d;
    public final Uri[] e;
    public final Format[] f;
    public final HlsPlaylistTracker g;
    public final TrackGroup h;
    public final List i;
    public boolean k;
    public IOException m;
    public Uri n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f544o;
    public com.google.android.exoplayer2.trackselection.c p;
    public boolean r;
    public final FullSegmentEncryptionKeyCache j = new FullSegmentEncryptionKeyCache(4);
    public byte[] l = ni8.f;
    public long q = C.TIME_UNSET;

    /* loaded from: classes2.dex */
    public static final class a extends jc1 {
        public byte[] k;

        public a(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, Format format, int i, Object obj, byte[] bArr) {
            super(aVar, dataSpec, 3, format, i, obj, bArr);
        }

        @Override // o.jc1
        public void e(byte[] bArr, int i) {
            this.k = Arrays.copyOf(bArr, i);
        }

        public byte[] h() {
            return this.k;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public go0 a;
        public boolean b;
        public Uri c;

        public b() {
            a();
        }

        public void a() {
            this.a = null;
            this.b = false;
            this.c = null;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends l50 {
        public final HlsMediaPlaylist e;
        public final long f;

        public c(HlsMediaPlaylist hlsMediaPlaylist, long j, int i) {
            super(i, hlsMediaPlaylist.f208o.size() - 1);
            this.e = hlsMediaPlaylist;
            this.f = j;
        }
    }

    /* loaded from: classes2.dex */
    public static final class d extends m70 {
        public int g;

        public d(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.g = c(trackGroup.a(0));
        }

        @Override // com.google.android.exoplayer2.trackselection.c
        public void b(long j, long j2, long j3, List list, vk4[] vk4VarArr) {
            long elapsedRealtime = SystemClock.elapsedRealtime();
            if (!d(this.g, elapsedRealtime)) {
                return;
            }
            for (int i = this.b - 1; i >= 0; i--) {
                if (!d(i, elapsedRealtime)) {
                    this.g = i;
                    return;
                }
            }
            throw new IllegalStateException();
        }

        @Override // com.google.android.exoplayer2.trackselection.c
        public int getSelectedIndex() {
            return this.g;
        }

        @Override // com.google.android.exoplayer2.trackselection.c
        public Object getSelectionData() {
            return null;
        }

        @Override // com.google.android.exoplayer2.trackselection.c
        public int getSelectionReason() {
            return 0;
        }
    }

    public d43(f43 f43Var, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, Format[] formatArr, e43 e43Var, r78 r78Var, p38 p38Var, List list) {
        this.a = f43Var;
        this.g = hlsPlaylistTracker;
        this.e = uriArr;
        this.f = formatArr;
        this.d = p38Var;
        this.i = list;
        com.google.android.exoplayer2.upstream.a a2 = e43Var.a(1);
        this.b = a2;
        if (r78Var != null) {
            a2.b(r78Var);
        }
        this.c = e43Var.a(3);
        this.h = new TrackGroup(formatArr);
        int[] iArr = new int[uriArr.length];
        for (int i = 0; i < uriArr.length; i++) {
            iArr[i] = i;
        }
        this.p = new d(this.h, iArr);
    }

    public static Uri c(HlsMediaPlaylist hlsMediaPlaylist, HlsMediaPlaylist.a aVar) {
        String str;
        if (aVar != null && (str = aVar.h) != null) {
            return nf8.d(hlsMediaPlaylist.a, str);
        }
        return null;
    }

    public vk4[] a(h43 h43Var, long j) {
        int b2;
        boolean z;
        if (h43Var == null) {
            b2 = -1;
        } else {
            b2 = this.h.b(h43Var.c);
        }
        int length = this.p.length();
        vk4[] vk4VarArr = new vk4[length];
        for (int i = 0; i < length; i++) {
            int indexInTrackGroup = this.p.getIndexInTrackGroup(i);
            Uri uri = this.e[indexInTrackGroup];
            if (!this.g.j(uri)) {
                vk4VarArr[i] = vk4.a;
            } else {
                HlsMediaPlaylist n = this.g.n(uri, false);
                ju.e(n);
                long d2 = n.f - this.g.d();
                if (indexInTrackGroup != b2) {
                    z = true;
                } else {
                    z = false;
                }
                long b3 = b(h43Var, z, n, d2, j);
                long j2 = n.i;
                if (b3 < j2) {
                    vk4VarArr[i] = vk4.a;
                } else {
                    vk4VarArr[i] = new c(n, d2, (int) (b3 - j2));
                }
            }
        }
        return vk4VarArr;
    }

    public final long b(h43 h43Var, boolean z, HlsMediaPlaylist hlsMediaPlaylist, long j, long j2) {
        boolean z2;
        long h;
        long j3;
        if (h43Var != null && !z) {
            return h43Var.e();
        }
        long j4 = hlsMediaPlaylist.p + j;
        if (h43Var != null && !this.f544o) {
            j2 = h43Var.f;
        }
        if (!hlsMediaPlaylist.l && j2 >= j4) {
            h = hlsMediaPlaylist.i;
            j3 = hlsMediaPlaylist.f208o.size();
        } else {
            List list = hlsMediaPlaylist.f208o;
            Long valueOf = Long.valueOf(j2 - j);
            if (this.g.k() && h43Var != null) {
                z2 = false;
            } else {
                z2 = true;
            }
            h = ni8.h(list, valueOf, true, z2);
            j3 = hlsMediaPlaylist.i;
        }
        return h + j3;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void d(long r29, long r31, java.util.List r33, boolean r34, o.d43.b r35) {
        /*
            Method dump skipped, instructions count: 387
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.d43.d(long, long, java.util.List, boolean, o.d43$b):void");
    }

    public TrackGroup e() {
        return this.h;
    }

    public com.google.android.exoplayer2.trackselection.c f() {
        return this.p;
    }

    public boolean g(go0 go0Var, long j) {
        com.google.android.exoplayer2.trackselection.c cVar = this.p;
        return cVar.blacklist(cVar.indexOf(this.h.b(go0Var.c)), j);
    }

    public final go0 h(Uri uri, int i) {
        if (uri == null) {
            return null;
        }
        byte[] c2 = this.j.c(uri);
        if (c2 != null) {
            this.j.b(uri, c2);
            return null;
        }
        return new a(this.c, new DataSpec(uri, 0L, -1L, null, 1), this.f[i], this.p.getSelectionReason(), this.p.getSelectionData(), this.l);
    }

    public void i() {
        IOException iOException = this.m;
        if (iOException == null) {
            Uri uri = this.n;
            if (uri != null && this.r) {
                this.g.c(uri);
                return;
            }
            return;
        }
        throw iOException;
    }

    public void j(go0 go0Var) {
        if (go0Var instanceof a) {
            a aVar = (a) go0Var;
            this.l = aVar.f();
            this.j.b(aVar.a.a, (byte[]) ju.e(aVar.h()));
        }
    }

    public boolean k(Uri uri, long j) {
        int indexOf;
        int i = 0;
        while (true) {
            Uri[] uriArr = this.e;
            if (i < uriArr.length) {
                if (uriArr[i].equals(uri)) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i == -1 || (indexOf = this.p.indexOf(i)) == -1) {
            return true;
        }
        this.r = uri.equals(this.n) | this.r;
        if (j != C.TIME_UNSET && !this.p.blacklist(indexOf, j)) {
            return false;
        }
        return true;
    }

    public void l() {
        this.m = null;
    }

    public final long m(long j) {
        long j2 = this.q;
        if (j2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        return j2 - j;
    }

    public void n(boolean z) {
        this.k = z;
    }

    public void o(com.google.android.exoplayer2.trackselection.c cVar) {
        this.p = cVar;
    }

    public final void p(HlsMediaPlaylist hlsMediaPlaylist) {
        long d2;
        if (hlsMediaPlaylist.l) {
            d2 = C.TIME_UNSET;
        } else {
            d2 = hlsMediaPlaylist.d() - this.g.d();
        }
        this.q = d2;
    }
}
