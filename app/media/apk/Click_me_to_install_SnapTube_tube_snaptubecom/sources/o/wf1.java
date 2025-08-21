package o;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.amr.AmrExtractor;
import com.google.android.exoplayer2.extractor.flac.FlacExtractor;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp3.Mp3Extractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import com.google.android.exoplayer2.extractor.ts.AdtsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.snaptube.extractor.pluginlib.common.AvailabilityChecker;
import java.lang.reflect.Constructor;
/* loaded from: classes2.dex */
public final class wf1 implements ac2 {
    public static final Constructor j;
    public boolean a;
    public int b;
    public int c;
    public int d;
    public int e;
    public int f;
    public int g;
    public int h = 1;
    public int i;

    static {
        Constructor constructor = null;
        try {
            if (Boolean.TRUE.equals(Class.forName("com.google.android.exoplayer2.ext.flac.FlacLibrary").getMethod(AvailabilityChecker.METHOD_IS_AVAILABLE, null).invoke(null, null))) {
                constructor = Class.forName("com.google.android.exoplayer2.ext.flac.FlacExtractor").asSubclass(Extractor.class).getConstructor(null);
            }
        } catch (ClassNotFoundException unused) {
        } catch (Exception e) {
            throw new RuntimeException("Error instantiating FLAC extension", e);
        }
        j = constructor;
    }

    public synchronized wf1 a(int i) {
        this.i = i;
        return this;
    }

    @Override // o.ac2
    public synchronized Extractor[] createExtractors() {
        Extractor[] extractorArr;
        extractorArr = new Extractor[14];
        extractorArr[0] = new MatroskaExtractor(this.d);
        extractorArr[1] = new FragmentedMp4Extractor(this.f);
        extractorArr[2] = new Mp4Extractor(this.e);
        extractorArr[3] = new Mp3Extractor(this.g | (this.a ? 1 : 0));
        extractorArr[4] = new AdtsExtractor(this.b | (this.a ? 1 : 0));
        extractorArr[5] = new com.google.android.exoplayer2.extractor.ts.a();
        extractorArr[6] = new TsExtractor(this.h, this.i);
        extractorArr[7] = new to2();
        extractorArr[8] = new yd5();
        extractorArr[9] = new com.google.android.exoplayer2.extractor.ts.p();
        extractorArr[10] = new vx8();
        extractorArr[11] = new AmrExtractor(this.c | (this.a ? 1 : 0));
        extractorArr[12] = new com.google.android.exoplayer2.extractor.ts.c();
        Constructor constructor = j;
        if (constructor != null) {
            try {
                extractorArr[13] = (Extractor) constructor.newInstance(null);
            } catch (Exception e) {
                throw new IllegalStateException("Unexpected error creating FLAC extractor", e);
            }
        } else {
            extractorArr[13] = new FlacExtractor();
        }
        return extractorArr;
    }
}
