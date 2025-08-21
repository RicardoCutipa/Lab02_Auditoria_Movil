package o;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.util.Pair;
import java.io.IOException;
/* loaded from: classes5.dex */
public class mp4 {

    /* loaded from: classes5.dex */
    public static class a extends MediaMetadataRetriever {
        public boolean a;

        @Override // android.media.MediaMetadataRetriever
        public void finalize() {
            if (!this.a) {
                super.release();
            }
        }

        @Override // android.media.MediaMetadataRetriever
        public void release() {
            try {
                super.release();
                this.a = true;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }

        public a() {
            this.a = false;
        }
    }

    public static Pair a(Context context, Uri uri) {
        long j;
        a aVar = new a();
        long j2 = 0;
        try {
            aVar.setDataSource(nn5.b(context, uri));
            String extractMetadata = aVar.extractMetadata(18);
            String extractMetadata2 = aVar.extractMetadata(19);
            j = Long.valueOf(extractMetadata).longValue();
            try {
                j2 = Long.valueOf(extractMetadata2).longValue();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            j = 0;
        }
        aVar.release();
        return new Pair(Long.valueOf(j), Long.valueOf(j2));
    }

    public static boolean b(long j, long j2, long j3) {
        if (j > 0 && (j2 < j || j3 < j)) {
            return true;
        }
        return false;
    }
}
