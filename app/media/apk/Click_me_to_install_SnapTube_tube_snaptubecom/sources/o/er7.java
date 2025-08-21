package o;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.p;
import com.google.android.exoplayer2.upstream.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.io.IOException;
/* loaded from: classes3.dex */
public class er7 {
    public static com.google.android.exoplayer2.source.g a(a.InterfaceC0227a interfaceC0227a, String str) {
        String str2 = di2.M(str) + File.separator + di2.E(str) + ".vtt";
        File file = new File(str2);
        if (TextUtils.isEmpty(str2) || !file.exists()) {
            return null;
        }
        String b = b(file);
        if ("invalid_vtt".equals(b)) {
            return null;
        }
        return new p.b(interfaceC0227a).a(Uri.fromFile(file), Format.I(null, MimeTypes.TEXT_VTT, 1, b), C.TIME_UNSET);
    }

    public static String b(File file) {
        try {
            ud0 d = se5.d(se5.k(file));
            if (!"WEBVTT".equalsIgnoreCase(d.readUtf8Line())) {
                return "invalid_vtt";
            }
            for (int i = 1; i < 5; i++) {
                String readUtf8Line = d.readUtf8Line();
                if (readUtf8Line == null) {
                    return "invalid_vtt";
                }
                if (readUtf8Line.startsWith("Language:")) {
                    String[] split = readUtf8Line.split(":");
                    if (split.length > 2) {
                        return split[1].trim();
                    }
                }
            }
            return "en";
        } catch (IOException e) {
            ProductionEnv.throwExceptForDebugging(e);
            return "invalid_vtt";
        }
    }
}
