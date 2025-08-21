package com.snaptube.media;

import android.graphics.Bitmap;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import java.io.File;
import o.fb1;
import o.gk3;
import o.gn6;
import o.jn4;
import o.lc3;
import o.xi6;
/* loaded from: classes3.dex */
public final class MusicArtwork {
    public long a;
    public long b = -1;
    public String c;
    public String d;
    public String e;
    public Bitmap f;
    public Bitmap g;
    public LoadFrom h;

    /* loaded from: classes3.dex */
    public enum LoadFrom {
        FILE_META_DATA,
        ARTWORK_URL,
        THUMBNAIL_URL
    }

    public MusicArtwork(long j) {
        this.a = j;
    }

    public static lc3 a() {
        return ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).j();
    }

    public static Bitmap c(String str, int i, int i2) {
        MediaMetadataCompat k;
        Bitmap bitmap;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        File file = new File(str);
        if (!file.exists() || !file.isFile() || (k = jn4.k(str)) == null || (bitmap = k.getBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART)) == null) {
            return null;
        }
        if (i > 0 && i2 > 0) {
            if (bitmap.getWidth() > i || bitmap.getHeight() > i2) {
                return gk3.k(bitmap, Math.min(bitmap.getWidth(), i), Math.min(bitmap.getHeight(), i2));
            }
            return bitmap;
        }
        return bitmap;
    }

    public static Bitmap d(String str, int i, int i2) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (Bitmap) com.bumptech.glide.a.v(PhoenixApplication.y()).c().Q0(str).a(((xi6) xi6.w0().d0(i, i2)).e0(R.drawable.bg_layer)).V0().get();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static MusicArtwork e(long j, int i, int i2) {
        MusicArtwork musicArtwork = new MusicArtwork(j);
        IMediaFile iMediaFile = (IMediaFile) gn6.e(a().g(j));
        musicArtwork.a = iMediaFile.getId();
        musicArtwork.c = iMediaFile.z();
        musicArtwork.d = iMediaFile.U();
        musicArtwork.e = iMediaFile.L();
        Bitmap c = c(musicArtwork.c, i, i2);
        if (!TextUtils.isEmpty(musicArtwork.c)) {
            musicArtwork.b = new File(musicArtwork.c).lastModified();
        }
        if (c != null) {
            musicArtwork.h = LoadFrom.FILE_META_DATA;
        } else {
            c = d(musicArtwork.d, i, i2);
            if (c != null) {
                musicArtwork.h = LoadFrom.ARTWORK_URL;
            } else {
                c = d(musicArtwork.e, i, i2);
                if (c != null) {
                    musicArtwork.h = LoadFrom.THUMBNAIL_URL;
                }
            }
        }
        if (c != null) {
            musicArtwork.g = c;
            musicArtwork.f = gk3.m(c);
        }
        return musicArtwork;
    }

    public Bitmap b() {
        return this.g;
    }
}
