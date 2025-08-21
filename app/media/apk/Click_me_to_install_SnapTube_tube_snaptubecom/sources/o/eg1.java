package o;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.ts.DefaultTsPayloadReaderFactory;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import o.f43;
/* loaded from: classes2.dex */
public final class eg1 implements f43 {
    public final int b;
    public final boolean c;

    public eg1() {
        this(0, true);
    }

    public static f43.a b(Extractor extractor) {
        boolean z;
        if (!(extractor instanceof AdtsExtractor) && !(extractor instanceof com.google.android.exoplayer2.extractor.ts.a) && !(extractor instanceof com.google.android.exoplayer2.extractor.ts.c) && !(extractor instanceof Mp3Extractor)) {
            z = false;
        } else {
            z = true;
        }
        return new f43.a(extractor, z, h(extractor));
    }

    public static f43.a c(Extractor extractor, Format format, o38 o38Var) {
        if (extractor instanceof h09) {
            return b(new h09(format.A, o38Var));
        }
        if (extractor instanceof AdtsExtractor) {
            return b(new AdtsExtractor());
        }
        if (extractor instanceof com.google.android.exoplayer2.extractor.ts.a) {
            return b(new com.google.android.exoplayer2.extractor.ts.a());
        }
        if (extractor instanceof com.google.android.exoplayer2.extractor.ts.c) {
            return b(new com.google.android.exoplayer2.extractor.ts.c());
        }
        if (extractor instanceof Mp3Extractor) {
            return b(new Mp3Extractor());
        }
        return null;
    }

    public static FragmentedMp4Extractor e(o38 o38Var, Format format, List list) {
        int i;
        if (g(format)) {
            i = 4;
        } else {
            i = 0;
        }
        if (list == null) {
            list = Collections.emptyList();
        }
        return new FragmentedMp4Extractor(i, o38Var, null, list);
    }

    public static TsExtractor f(int i, boolean z, Format format, List list, o38 o38Var) {
        int i2 = i | 16;
        if (list != null) {
            i2 = i | 48;
        } else if (z) {
            list = Collections.singletonList(Format.I(null, MimeTypes.APPLICATION_CEA608, 0, null));
        } else {
            list = Collections.emptyList();
        }
        String str = format.f;
        if (!TextUtils.isEmpty(str)) {
            if (!MimeTypes.AUDIO_AAC.equals(ys4.b(str))) {
                i2 |= 2;
            }
            if (!MimeTypes.VIDEO_H264.equals(ys4.k(str))) {
                i2 |= 4;
            }
        }
        return new TsExtractor(2, o38Var, new DefaultTsPayloadReaderFactory(i2, list));
    }

    public static boolean g(Format format) {
        Metadata metadata = format.g;
        if (metadata == null) {
            return false;
        }
        for (int i = 0; i < metadata.d(); i++) {
            Metadata.Entry c = metadata.c(i);
            if (c instanceof HlsTrackMetadataEntry) {
                return !((HlsTrackMetadataEntry) c).c.isEmpty();
            }
        }
        return false;
    }

    public static boolean h(Extractor extractor) {
        if (!(extractor instanceof TsExtractor) && !(extractor instanceof FragmentedMp4Extractor)) {
            return false;
        }
        return true;
    }

    public static boolean i(Extractor extractor, mb2 mb2Var) {
        try {
            boolean a = extractor.a(mb2Var);
            mb2Var.resetPeekPosition();
            return a;
        } catch (EOFException unused) {
            mb2Var.resetPeekPosition();
            return false;
        } catch (Throwable th) {
            mb2Var.resetPeekPosition();
            throw th;
        }
    }

    @Override // o.f43
    public f43.a a(Extractor extractor, Uri uri, Format format, List list, o38 o38Var, Map map, mb2 mb2Var) {
        if (extractor != null) {
            if (h(extractor)) {
                return b(extractor);
            }
            if (c(extractor, format, o38Var) == null) {
                throw new IllegalArgumentException("Unexpected previousExtractor type: " + extractor.getClass().getSimpleName());
            }
        }
        Extractor d = d(uri, format, list, o38Var);
        mb2Var.resetPeekPosition();
        if (i(d, mb2Var)) {
            return b(d);
        }
        if (!(d instanceof h09)) {
            h09 h09Var = new h09(format.A, o38Var);
            if (i(h09Var, mb2Var)) {
                return b(h09Var);
            }
        }
        if (!(d instanceof AdtsExtractor)) {
            AdtsExtractor adtsExtractor = new AdtsExtractor();
            if (i(adtsExtractor, mb2Var)) {
                return b(adtsExtractor);
            }
        }
        if (!(d instanceof com.google.android.exoplayer2.extractor.ts.a)) {
            com.google.android.exoplayer2.extractor.ts.a aVar = new com.google.android.exoplayer2.extractor.ts.a();
            if (i(aVar, mb2Var)) {
                return b(aVar);
            }
        }
        if (!(d instanceof com.google.android.exoplayer2.extractor.ts.c)) {
            com.google.android.exoplayer2.extractor.ts.c cVar = new com.google.android.exoplayer2.extractor.ts.c();
            if (i(cVar, mb2Var)) {
                return b(cVar);
            }
        }
        if (!(d instanceof Mp3Extractor)) {
            Mp3Extractor mp3Extractor = new Mp3Extractor(0, 0L);
            if (i(mp3Extractor, mb2Var)) {
                return b(mp3Extractor);
            }
        }
        if (!(d instanceof FragmentedMp4Extractor)) {
            FragmentedMp4Extractor e = e(o38Var, format, list);
            if (i(e, mb2Var)) {
                return b(e);
            }
        }
        if (!(d instanceof TsExtractor)) {
            TsExtractor f = f(this.b, this.c, format, list, o38Var);
            if (i(f, mb2Var)) {
                return b(f);
            }
        }
        return b(d);
    }

    public final Extractor d(Uri uri, Format format, List list, o38 o38Var) {
        String lastPathSegment = uri.getLastPathSegment();
        if (lastPathSegment == null) {
            lastPathSegment = "";
        }
        if (!MimeTypes.TEXT_VTT.equals(format.i) && !lastPathSegment.endsWith(".webvtt") && !lastPathSegment.endsWith(".vtt")) {
            if (lastPathSegment.endsWith(".aac")) {
                return new AdtsExtractor();
            }
            if (!lastPathSegment.endsWith(".ac3") && !lastPathSegment.endsWith(".ec3")) {
                if (lastPathSegment.endsWith(".ac4")) {
                    return new com.google.android.exoplayer2.extractor.ts.c();
                }
                if (lastPathSegment.endsWith(".mp3")) {
                    return new Mp3Extractor(0, 0L);
                }
                if (!lastPathSegment.endsWith(".mp4") && !lastPathSegment.startsWith(".m4", lastPathSegment.length() - 4) && !lastPathSegment.startsWith(".mp4", lastPathSegment.length() - 5) && !lastPathSegment.startsWith(".cmf", lastPathSegment.length() - 5)) {
                    return f(this.b, this.c, format, list, o38Var);
                }
                return e(o38Var, format, list);
            }
            return new com.google.android.exoplayer2.extractor.ts.a();
        }
        return new h09(format.A, o38Var);
    }

    public eg1(int i, boolean z) {
        this.b = i;
        this.c = z;
    }
}
