package o;

import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mp4.Mp4Extractor;
import kotlin.Pair;
/* loaded from: classes3.dex */
public final class nm2 implements ac2 {
    public final ac2 a;

    public nm2() {
        wf1 wf1Var = new wf1();
        this.a = wf1Var;
        wf1Var.a(9);
    }

    @Override // o.ac2
    public Extractor[] createExtractors() {
        Pair pair;
        Extractor[] createExtractors = this.a.createExtractors();
        cr3.e(createExtractors, "extractors");
        int length = createExtractors.length;
        int i = 0;
        while (true) {
            if (i < length) {
                Extractor extractor = createExtractors[i];
                if (extractor instanceof Mp4Extractor) {
                    pair = new Pair(Integer.valueOf(i), extractor);
                    break;
                }
                i++;
            } else {
                pair = null;
                break;
            }
        }
        if (pair == null) {
            return createExtractors;
        }
        createExtractors[((Number) pair.component1()).intValue()] = createExtractors[0];
        createExtractors[0] = (Extractor) pair.component2();
        return createExtractors;
    }
}
