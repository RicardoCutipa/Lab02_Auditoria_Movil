package o;

import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
/* loaded from: classes.dex */
public class oe0 implements h32 {
    @Override // o.h32
    /* renamed from: c */
    public boolean b(ByteBuffer byteBuffer, File file, pj5 pj5Var) {
        try {
            se0.f(byteBuffer, file);
            return true;
        } catch (IOException e) {
            if (Log.isLoggable("ByteBufferEncoder", 3)) {
                Log.d("ByteBufferEncoder", "Failed to write data", e);
            }
            return false;
        }
    }
}
