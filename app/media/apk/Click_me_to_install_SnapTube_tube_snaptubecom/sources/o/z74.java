package o;

import com.snaptube.video.videoextractor.model.DownloadInfo;
/* loaded from: classes4.dex */
public class z74 {
    public static final String[] a = {DownloadInfo.EXT_MP4, "mp3", "m4a", "flv"};

    public static String a(String str) {
        String D = di2.D(str);
        if (D != null) {
            int indexOf = D.indexOf(95);
            if (indexOf > -1) {
                return D.substring(0, indexOf);
            }
            return D;
        }
        return "";
    }
}
