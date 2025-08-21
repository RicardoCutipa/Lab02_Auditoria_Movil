package o;

import android.net.Uri;
import java.util.List;
/* loaded from: classes2.dex */
public interface so4 {
    so4 a(List list);

    so4 b(com.google.android.exoplayer2.drm.a aVar);

    com.google.android.exoplayer2.source.g createMediaSource(Uri uri);

    int[] getSupportedTypes();
}
