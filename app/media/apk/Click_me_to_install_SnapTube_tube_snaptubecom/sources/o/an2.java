package o;

import android.support.v4.media.session.PlaybackStateCompat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.flac.VorbisComment;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes2.dex */
public final class an2 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final a k;
    public final Metadata l;

    /* loaded from: classes2.dex */
    public static class a {
        public final long[] a;
        public final long[] b;

        public a(long[] jArr, long[] jArr2) {
            this.a = jArr;
            this.b = jArr2;
        }
    }

    public an2(byte[] bArr, int i) {
        dm5 dm5Var = new dm5(bArr);
        dm5Var.o(i * 8);
        this.a = dm5Var.h(16);
        this.b = dm5Var.h(16);
        this.c = dm5Var.h(24);
        this.d = dm5Var.h(24);
        int h = dm5Var.h(20);
        this.e = h;
        this.f = l(h);
        this.g = dm5Var.h(3) + 1;
        int h2 = dm5Var.h(5) + 1;
        this.h = h2;
        this.i = g(h2);
        this.j = dm5Var.j(36);
        this.k = null;
        this.l = null;
    }

    public static Metadata a(List list, List list2) {
        if (list.isEmpty() && list2.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            String str = (String) list.get(i);
            String[] K0 = ni8.K0(str, "=");
            if (K0.length != 2) {
                ga4.i("FlacStreamMetadata", "Failed to parse Vorbis comment: " + str);
            } else {
                arrayList.add(new VorbisComment(K0[0], K0[1]));
            }
        }
        arrayList.addAll(list2);
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    public static int g(int i) {
        if (i != 8) {
            if (i != 12) {
                if (i != 16) {
                    if (i != 20) {
                        if (i != 24) {
                            return -1;
                        }
                        return 6;
                    }
                    return 5;
                }
                return 4;
            }
            return 2;
        }
        return 1;
    }

    public static int l(int i) {
        switch (i) {
            case 8000:
                return 4;
            case 16000:
                return 5;
            case 22050:
                return 6;
            case 24000:
                return 7;
            case 32000:
                return 8;
            case 44100:
                return 9;
            case 48000:
                return 10;
            case 88200:
                return 1;
            case 96000:
                return 11;
            case 176400:
                return 2;
            case 192000:
                return 3;
            default:
                return -1;
        }
    }

    public an2 b(List list) {
        return new an2(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, j(a(Collections.emptyList(), list)));
    }

    public an2 c(a aVar) {
        return new an2(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, aVar, this.l);
    }

    public an2 d(List list) {
        return new an2(this.a, this.b, this.c, this.d, this.e, this.g, this.h, this.j, this.k, j(a(list, Collections.emptyList())));
    }

    public long e() {
        long j;
        long j2;
        long j3;
        int i = this.d;
        if (i > 0) {
            j2 = (i + this.c) / 2;
            j3 = 1;
        } else {
            int i2 = this.a;
            if (i2 == this.b && i2 > 0) {
                j = i2;
            } else {
                j = PlaybackStateCompat.ACTION_SKIP_TO_QUEUE_ITEM;
            }
            j2 = ((j * this.g) * this.h) / 8;
            j3 = 64;
        }
        return j2 + j3;
    }

    public int f() {
        return this.h * this.e * this.g;
    }

    public long h() {
        long j = this.j;
        if (j == 0) {
            return C.TIME_UNSET;
        }
        return (j * 1000000) / this.e;
    }

    public Format i(byte[] bArr, Metadata metadata) {
        Metadata metadata2;
        int i;
        bArr[4] = Byte.MIN_VALUE;
        int i2 = this.d;
        if (i2 > 0) {
            i = i2;
            metadata2 = metadata;
        } else {
            metadata2 = metadata;
            i = -1;
        }
        return Format.z(null, MimeTypes.AUDIO_FLAC, null, f(), i, this.g, this.e, -1, 0, 0, Collections.singletonList(bArr), null, 0, null, j(metadata2));
    }

    public Metadata j(Metadata metadata) {
        Metadata metadata2 = this.l;
        if (metadata2 != null) {
            return metadata2.b(metadata);
        }
        return metadata;
    }

    public long k(long j) {
        return ni8.s((j * this.e) / 1000000, 0L, this.j - 1);
    }

    public an2(int i, int i2, int i3, int i4, int i5, int i6, int i7, long j, a aVar, Metadata metadata) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = l(i5);
        this.g = i6;
        this.h = i7;
        this.i = g(i7);
        this.j = j;
        this.k = aVar;
        this.l = metadata;
    }
}
