package o;

import android.util.Log;
import com.bumptech.glide.load.EncodeStrategy;
import java.io.File;
import java.io.IOException;
/* loaded from: classes.dex */
public class kx2 implements rj6 {
    @Override // o.rj6
    public EncodeStrategy a(pj5 pj5Var) {
        return EncodeStrategy.SOURCE;
    }

    @Override // o.h32
    /* renamed from: c */
    public boolean b(jj6 jj6Var, File file, pj5 pj5Var) {
        try {
            se0.f(((ix2) jj6Var.get()).c(), file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("GifEncoder", 5)) {
                Log.w("GifEncoder", "Failed to encode GIF drawable data", e);
            }
            return false;
        }
    }
}
