package o;

import com.snaptube.video.videoextractor.impl.instagram.InstagramCodec;
/* loaded from: classes4.dex */
public class bn3 {
    public static InstagramCodec a(String str) {
        InstagramCodec[] values;
        for (InstagramCodec instagramCodec : InstagramCodec.values()) {
            if (instagramCodec.getTag().equals(str)) {
                return instagramCodec;
            }
        }
        return null;
    }

    public static String b(String str) {
        if (!h08.b(str) && !str.startsWith("ig_dash_")) {
            return "ig_dash_" + str;
        }
        return str;
    }
}
