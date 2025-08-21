package o;

import android.media.MediaMetadataRetriever;
import android.os.Build;
import com.beaglebuddy.id3.enums.PictureType;
import com.beaglebuddy.id3.pojo.AttachedPicture;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.snaptube.imageloader.media.MediaFirstFrameModel;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import o.qc1;
/* loaded from: classes3.dex */
public class lv implements qc1 {
    public final MediaFirstFrameModel a;
    public MediaMetadataRetriever b;

    public lv(MediaFirstFrameModel mediaFirstFrameModel) {
        this.a = mediaFirstFrameModel;
    }

    public static boolean c(String str) {
        if (str != null && str.equalsIgnoreCase("mp3")) {
            return true;
        }
        return false;
    }

    @Override // o.qc1
    public Class a() {
        return InputStream.class;
    }

    @Override // o.qc1
    public void d(Priority priority, qc1.a aVar) {
        byte[] embeddedPicture;
        rm2 rm2Var = new rm2();
        this.b = rm2Var;
        try {
            try {
                try {
                    if (Build.VERSION.SDK_INT >= 23) {
                        rm2Var.setDataSource(new to6(this.a.d()));
                        embeddedPicture = this.b.getEmbeddedPicture();
                    } else if (b46.d(this.a.d()) && c(qj7.a(this.a.d()))) {
                        vg4 vg4Var = new vg4(new so6(this.a.d()));
                        AttachedPicture picture = vg4Var.getPicture(PictureType.FRONT_COVER);
                        if (picture == null) {
                            picture = vg4Var.getPicture(PictureType.OTHER);
                        }
                        if (picture != null) {
                            embeddedPicture = picture.getImage();
                        } else {
                            embeddedPicture = null;
                        }
                    } else {
                        this.b.setDataSource(this.a.d());
                        embeddedPicture = this.b.getEmbeddedPicture();
                    }
                    if (embeddedPicture != null) {
                        aVar.f(new ByteArrayInputStream(embeddedPicture));
                    } else {
                        aVar.c(new Exception("load audio cover fail"));
                    }
                    MediaMetadataRetriever mediaMetadataRetriever = this.b;
                    if (mediaMetadataRetriever != null) {
                        mediaMetadataRetriever.release();
                    }
                } catch (IOException e) {
                    e.printStackTrace();
                }
            } catch (Exception e2) {
                e2.printStackTrace();
                aVar.c(e2);
                MediaMetadataRetriever mediaMetadataRetriever2 = this.b;
                if (mediaMetadataRetriever2 != null) {
                    mediaMetadataRetriever2.release();
                }
            }
        } catch (Throwable th) {
            MediaMetadataRetriever mediaMetadataRetriever3 = this.b;
            if (mediaMetadataRetriever3 != null) {
                try {
                    mediaMetadataRetriever3.release();
                } catch (IOException e3) {
                    e3.printStackTrace();
                }
            }
            throw th;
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
