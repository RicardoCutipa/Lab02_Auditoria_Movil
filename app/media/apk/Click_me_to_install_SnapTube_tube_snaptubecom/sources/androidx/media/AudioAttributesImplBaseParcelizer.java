package androidx.media;

import androidx.annotation.RestrictTo;
import o.pl8;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class AudioAttributesImplBaseParcelizer {
    public static AudioAttributesImplBase read(pl8 pl8Var) {
        AudioAttributesImplBase audioAttributesImplBase = new AudioAttributesImplBase();
        audioAttributesImplBase.a = pl8Var.p(audioAttributesImplBase.a, 1);
        audioAttributesImplBase.b = pl8Var.p(audioAttributesImplBase.b, 2);
        audioAttributesImplBase.c = pl8Var.p(audioAttributesImplBase.c, 3);
        audioAttributesImplBase.d = pl8Var.p(audioAttributesImplBase.d, 4);
        return audioAttributesImplBase;
    }

    public static void write(AudioAttributesImplBase audioAttributesImplBase, pl8 pl8Var) {
        pl8Var.x(false, false);
        pl8Var.F(audioAttributesImplBase.a, 1);
        pl8Var.F(audioAttributesImplBase.b, 2);
        pl8Var.F(audioAttributesImplBase.c, 3);
        pl8Var.F(audioAttributesImplBase.d, 4);
    }
}
