package o;

import android.content.Context;
import com.twmacinta.util.MD5;
import java.io.File;
import java.io.IOException;
/* loaded from: classes3.dex */
public class ij8 {
    public static String a(Context context, String str) {
        try {
            return MD5.n(MD5.o(context, new File(str)));
        } catch (IOException unused) {
            return null;
        }
    }
}
