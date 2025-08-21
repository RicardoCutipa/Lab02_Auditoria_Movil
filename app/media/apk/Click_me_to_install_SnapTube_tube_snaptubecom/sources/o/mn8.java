package o;

import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.os.Build;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.snaptube.imageloader.media.MediaFirstFrameModel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Objects;
import o.qc1;
/* loaded from: classes3.dex */
public class mn8 implements qc1 {
    public final MediaFirstFrameModel a;

    public mn8(MediaFirstFrameModel mediaFirstFrameModel) {
        this.a = mediaFirstFrameModel;
    }

    @Override // o.qc1
    public Class a() {
        return InputStream.class;
    }

    public final Bitmap c(MediaMetadataRetriever mediaMetadataRetriever) {
        Bitmap scaledFrameAtTime;
        if (Build.VERSION.SDK_INT < 27) {
            return null;
        }
        try {
            String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
            Objects.requireNonNull(extractMetadata);
            int parseInt = Integer.parseInt(extractMetadata);
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            Objects.requireNonNull(extractMetadata2);
            int parseInt2 = Integer.parseInt(extractMetadata2);
            float b = DownsampleStrategy.d.b(parseInt, parseInt2, 500, 500);
            scaledFrameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(-1L, 2, Math.round(parseInt * b), Math.round(b * parseInt2));
            return scaledFrameAtTime;
        } catch (Throwable th) {
            if (Log.isLoggable("VideoFirstFrameFetcher", 6)) {
                Log.e("VideoFirstFrameFetcher", "Retrieve scaled bitmap failed. message: " + th.getMessage());
                th.printStackTrace();
            }
            return null;
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:32:0x00a1 -> B:39:0x00cd). Please submit an issue!!! */
    @Override // o.qc1
    public void d(Priority priority, qc1.a aVar) {
        rm2 rm2Var = new rm2();
        try {
            try {
                try {
                    rm2Var.setDataSource(this.a.d());
                    byte[] embeddedPicture = rm2Var.getEmbeddedPicture();
                    if (embeddedPicture != null) {
                        if (Log.isLoggable("VideoFirstFrameFetcher", 3)) {
                            Log.d("VideoFirstFrameFetcher", "Retriever embedded picture");
                        }
                        aVar.f(new ByteArrayInputStream(embeddedPicture));
                        try {
                            rm2Var.release();
                            return;
                        } catch (IOException e) {
                            e.printStackTrace();
                            return;
                        }
                    }
                    Bitmap c = c(rm2Var);
                    if (c == null) {
                        c = rm2Var.getFrameAtTime(-1L);
                    }
                    if (c != null && !c.isRecycled()) {
                        if (Log.isLoggable("VideoFirstFrameFetcher", 3)) {
                            Log.d("VideoFirstFrameFetcher", "Retrieve frame bitmap. size: " + Math.round(c.getByteCount() / 1024.0f) + "KB");
                        }
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        c.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        aVar.f(new ByteArrayInputStream(byteArrayOutputStream.toByteArray()));
                    } else {
                        aVar.c(new Exception("load video cover fail"));
                    }
                    rm2Var.release();
                } catch (Throwable th) {
                    try {
                        rm2Var.release();
                    } catch (IOException e2) {
                        e2.printStackTrace();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                if (Log.isLoggable("VideoFirstFrameFetcher", 6)) {
                    Log.e("VideoFirstFrameFetcher", "Retrieve scaled bitmap failed. message: " + e3.getMessage());
                    e3.printStackTrace();
                }
                aVar.c(e3);
                rm2Var.release();
            }
        } catch (IOException e4) {
            e4.printStackTrace();
        }
    }

    @Override // o.qc1
    public DataSource e() {
        return DataSource.LOCAL;
    }

    @Override // o.qc1
    public void b() {
    }

    @Override // o.qc1
    public void cancel() {
    }
}
