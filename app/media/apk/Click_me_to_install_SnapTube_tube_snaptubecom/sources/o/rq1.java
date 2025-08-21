package o;

import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.util.Comparator;
/* loaded from: classes4.dex */
public class rq1 implements Comparator {
    @Override // java.util.Comparator
    /* renamed from: a */
    public int compare(DownloadInfo downloadInfo, DownloadInfo downloadInfo2) {
        return b(downloadInfo.getAlias(), downloadInfo2.getAlias());
    }

    public final int b(String str, String str2) {
        if (h08.b(str) && !h08.b(str2)) {
            return -1;
        }
        if (h08.b(str2)) {
            return 1;
        }
        return str.compareTo(str2);
    }
}
