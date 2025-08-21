package o;

import android.content.Context;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
/* loaded from: classes3.dex */
public abstract class b82 {
    public static final String a(String str, Context context) {
        cr3.f(str, "<this>");
        cr3.f(context, "context");
        String a = ab2.a(str, context);
        cr3.e(a, "appendExtractSourceParameter(this, context)");
        return a;
    }

    public static final boolean b(VideoPlayInfo videoPlayInfo) {
        cr3.f(videoPlayInfo, "<this>");
        String str = videoPlayInfo.videoUrl;
        if (str != null && (!wq7.A(str))) {
            return true;
        }
        String str2 = videoPlayInfo.videoDetailInfo.U;
        if (str2 != null && (!wq7.A(str2))) {
            return true;
        }
        return false;
    }
}
