package io.intercom.android.sdk.api;

import android.content.ContentResolver;
import android.net.Uri;
import android.support.v4.media.session.PlaybackStateCompat;
import com.intercom.input.gallery.GalleryImage;
import io.intercom.android.sdk.conversation.UploadProgressListener;
import java.io.IOException;
import o.bi7;
import o.fi6;
import o.fp4;
import o.se5;
import o.si8;
import o.td0;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class ProgressRequestBody extends fi6 {
    private static final int SEGMENT_SIZE = 2048;
    private static final int SMOOTH_END_MIN_VALUE = 90;
    private final ContentResolver contentResolver;
    private final fp4 contentType;
    private final GalleryImage image;
    private final UploadProgressListener listener;

    public ProgressRequestBody(fp4 fp4Var, GalleryImage galleryImage, ContentResolver contentResolver, UploadProgressListener uploadProgressListener) {
        this.contentType = fp4Var;
        this.image = galleryImage;
        this.contentResolver = contentResolver;
        this.listener = uploadProgressListener;
    }

    private byte calculateProgress(long j, int i) {
        if (i <= 0) {
            return (byte) 100;
        }
        return (byte) ((j * 100) / i);
    }

    @Override // o.fi6
    public long contentLength() {
        return this.image.getFileSize();
    }

    @Override // o.fi6
    public fp4 contentType() {
        return this.contentType;
    }

    @Override // o.fi6
    public void writeTo(td0 td0Var) throws IOException {
        Uri uri = this.image.getUri();
        if (uri != Uri.EMPTY) {
            int fileSize = this.image.getFileSize();
            bi7 bi7Var = null;
            try {
                bi7Var = se5.l(this.contentResolver.openInputStream(uri));
                boolean z = false;
                long j = 0;
                while (true) {
                    long read = bi7Var.read(td0Var.buffer(), PlaybackStateCompat.ACTION_PLAY_FROM_SEARCH);
                    if (read != -1) {
                        j += read;
                        td0Var.flush();
                        byte calculateProgress = calculateProgress(j, fileSize);
                        if (calculateProgress >= 90) {
                            if (!z) {
                                this.listener.uploadSmoothEnd();
                                z = true;
                            }
                        } else {
                            this.listener.uploadNotice(calculateProgress);
                        }
                    } else {
                        si8.m(bi7Var);
                        return;
                    }
                }
            } catch (Throwable th) {
                si8.m(bi7Var);
                throw th;
            }
        }
    }
}
