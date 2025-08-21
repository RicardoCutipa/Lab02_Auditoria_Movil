package o;

import com.google.android.exoplayer2.offline.Download;
import com.google.android.exoplayer2.offline.DownloadManager;
import java.util.Comparator;
/* loaded from: classes2.dex */
public final /* synthetic */ class fr1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return DownloadManager.c.a((Download) obj, (Download) obj2);
    }
}
