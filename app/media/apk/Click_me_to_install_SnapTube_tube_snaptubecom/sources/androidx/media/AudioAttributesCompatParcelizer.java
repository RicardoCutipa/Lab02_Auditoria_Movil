package androidx.media;

import androidx.annotation.RestrictTo;
import o.pl8;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(pl8 pl8Var) {
        AudioAttributesCompat audioAttributesCompat = new AudioAttributesCompat();
        audioAttributesCompat.a = (AudioAttributesImpl) pl8Var.v(audioAttributesCompat.a, 1);
        return audioAttributesCompat;
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, pl8 pl8Var) {
        pl8Var.x(false, false);
        pl8Var.M(audioAttributesCompat.a, 1);
    }
}
