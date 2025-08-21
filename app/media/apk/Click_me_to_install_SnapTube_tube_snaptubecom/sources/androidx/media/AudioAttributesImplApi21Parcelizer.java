package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import o.pl8;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class AudioAttributesImplApi21Parcelizer {
    public static AudioAttributesImplApi21 read(pl8 pl8Var) {
        AudioAttributesImplApi21 audioAttributesImplApi21 = new AudioAttributesImplApi21();
        audioAttributesImplApi21.a = (AudioAttributes) pl8Var.r(audioAttributesImplApi21.a, 1);
        audioAttributesImplApi21.b = pl8Var.p(audioAttributesImplApi21.b, 2);
        return audioAttributesImplApi21;
    }

    public static void write(AudioAttributesImplApi21 audioAttributesImplApi21, pl8 pl8Var) {
        pl8Var.x(false, false);
        pl8Var.H(audioAttributesImplApi21.a, 1);
        pl8Var.F(audioAttributesImplApi21.b, 2);
    }
}
