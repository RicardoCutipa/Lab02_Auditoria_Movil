package android.support.v4.media;

import androidx.annotation.RestrictTo;
import androidx.media.AudioAttributesCompat;
import o.pl8;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public final class AudioAttributesCompatParcelizer extends androidx.media.AudioAttributesCompatParcelizer {
    public static AudioAttributesCompat read(pl8 pl8Var) {
        return androidx.media.AudioAttributesCompatParcelizer.read(pl8Var);
    }

    public static void write(AudioAttributesCompat audioAttributesCompat, pl8 pl8Var) {
        androidx.media.AudioAttributesCompatParcelizer.write(audioAttributesCompat, pl8Var);
    }
}
