package androidx.media;

import android.media.AudioAttributes;
import androidx.annotation.RestrictTo;
import o.pl8;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class AudioAttributesImplApi26Parcelizer {
    public static AudioAttributesImplApi26 read(pl8 pl8Var) {
        AudioAttributesImplApi26 audioAttributesImplApi26 = new AudioAttributesImplApi26();
        audioAttributesImplApi26.a = (AudioAttributes) pl8Var.r(audioAttributesImplApi26.a, 1);
        audioAttributesImplApi26.b = pl8Var.p(audioAttributesImplApi26.b, 2);
        return audioAttributesImplApi26;
    }

    public static void write(AudioAttributesImplApi26 audioAttributesImplApi26, pl8 pl8Var) {
        pl8Var.x(false, false);
        pl8Var.H(audioAttributesImplApi26.a, 1);
        pl8Var.F(audioAttributesImplApi26.b, 2);
    }
}
