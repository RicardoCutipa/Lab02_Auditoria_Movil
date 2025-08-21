package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
/* loaded from: classes2.dex */
public abstract class ac1 {
    public static jo0 a(com.google.android.exoplayer2.upstream.a aVar, int i, bi6 bi6Var) {
        ho0 b = b(aVar, i, bi6Var, true);
        if (b == null) {
            return null;
        }
        return (jo0) b.b();
    }

    public static ho0 b(com.google.android.exoplayer2.upstream.a aVar, int i, bi6 bi6Var, boolean z) {
        rb6 j = bi6Var.j();
        if (j == null) {
            return null;
        }
        ho0 d = d(i, bi6Var.b);
        if (z) {
            rb6 i2 = bi6Var.i();
            if (i2 == null) {
                return null;
            }
            rb6 a = j.a(i2, bi6Var.c);
            if (a == null) {
                c(aVar, bi6Var, d, j);
                j = i2;
            } else {
                j = a;
            }
        }
        c(aVar, bi6Var, d, j);
        return d;
    }

    public static void c(com.google.android.exoplayer2.upstream.a aVar, bi6 bi6Var, ho0 ho0Var, rb6 rb6Var) {
        new am3(aVar, new DataSpec(rb6Var.b(bi6Var.c), rb6Var.a, rb6Var.b, bi6Var.g()), bi6Var.b, 0, null, ho0Var).load();
    }

    public static ho0 d(int i, Format format) {
        Extractor fragmentedMp4Extractor;
        String str = format.h;
        if (str != null && (str.startsWith(MimeTypes.VIDEO_WEBM) || str.startsWith(MimeTypes.AUDIO_WEBM))) {
            fragmentedMp4Extractor = new MatroskaExtractor();
        } else {
            fragmentedMp4Extractor = new FragmentedMp4Extractor();
        }
        return new ho0(fragmentedMp4Extractor, i, format);
    }
}
