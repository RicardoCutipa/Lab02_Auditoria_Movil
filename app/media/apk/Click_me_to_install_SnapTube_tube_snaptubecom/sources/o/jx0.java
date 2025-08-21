package o;

import com.snaptube.dataadapter.youtube.YouTubeResponseException;
/* loaded from: classes3.dex */
public class jx0 {
    public static void a(String str) {
        if ("getYtbMusicHome".equals(str) && b()) {
            throw new YouTubeResponseException(str + " not support plugin fix on 740");
        }
    }

    public static boolean b() {
        int c = wv7.c(nx5.a());
        if (c > 74000000 && c <= 74103001) {
            return true;
        }
        return false;
    }
}
