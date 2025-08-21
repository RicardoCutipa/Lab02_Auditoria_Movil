package o;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.support.v4.media.MediaDescriptionCompat;
import android.support.v4.media.MediaMetadataCompat;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public abstract class yl4 {
    public static final String a(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ALBUM);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final String b(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ARTIST);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final String c(MediaDescriptionCompat mediaDescriptionCompat) {
        cr3.f(mediaDescriptionCompat, "<this>");
        String mediaId = mediaDescriptionCompat.getMediaId();
        if (mediaId == null) {
            Uri mediaUri = mediaDescriptionCompat.getMediaUri();
            if (mediaUri != null) {
                return mediaUri.toString();
            }
            return null;
        }
        return mediaId;
    }

    public static final String d(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        MediaDescriptionCompat t = t(mediaMetadataCompat);
        if (t != null) {
            return c(t);
        }
        return null;
    }

    public static final Bitmap e(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return mediaMetadataCompat.getBitmap(MediaMetadataCompat.METADATA_KEY_DISPLAY_ICON);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final long f(MediaMetadataCompat mediaMetadataCompat) {
        Long l;
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            l = Long.valueOf(mediaMetadataCompat.getLong(MediaMetadataCompat.METADATA_KEY_DURATION));
        } catch (Throwable unused) {
            l = null;
        }
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public static final String g(MediaDescriptionCompat mediaDescriptionCompat) {
        cr3.f(mediaDescriptionCompat, "<this>");
        Bundle extras = mediaDescriptionCompat.getExtras();
        if (extras != null) {
            return extras.getString(MediaMetadataCompat.METADATA_KEY_COMPILATION);
        }
        return null;
    }

    public static final String h(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_COMPILATION);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final Bitmap i(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return mediaMetadataCompat.getBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final String j(MediaMetadataCompat mediaMetadataCompat) {
        String str;
        Uri iconUri;
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            str = mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI);
        } catch (Throwable unused) {
            str = null;
        }
        if (str == null) {
            MediaDescriptionCompat t = t(mediaMetadataCompat);
            if (t == null || (iconUri = t.getIconUri()) == null) {
                return null;
            }
            return iconUri.toString();
        }
        return str;
    }

    public static final String k(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_MEDIA_ID);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final int l(MediaDescriptionCompat mediaDescriptionCompat) {
        cr3.f(mediaDescriptionCompat, "<this>");
        Bundle extras = mediaDescriptionCompat.getExtras();
        if (extras == null) {
            return 0;
        }
        return extras.getInt("MEDIA_EXTRA_MEDIA_TYPE", 0);
    }

    public static final Long m(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return Long.valueOf(mediaMetadataCompat.getLong("com.snaptube.metadata.MEDIA_TYPE"));
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final String n(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_MEDIA_URI);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final String o(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return mediaMetadataCompat.getString("com.snaptube.metadata.PROVIDER_NAME");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final String p(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return mediaMetadataCompat.getString("com.snaptube.metadata.REFERRER_URL");
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final boolean q(MediaMetadataCompat mediaMetadataCompat) {
        Long l;
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            l = Long.valueOf(mediaMetadataCompat.getLong("is_secret"));
        } catch (Throwable unused) {
            l = null;
        }
        if (l != null && l.longValue() == 1) {
            return true;
        }
        return false;
    }

    public static final String r(MediaDescriptionCompat mediaDescriptionCompat) {
        String string;
        cr3.f(mediaDescriptionCompat, "<this>");
        Bundle extras = mediaDescriptionCompat.getExtras();
        if (extras == null || (string = extras.getString("MEDIA_EXTRA_MEDIA_ART_URI")) == null) {
            Uri iconUri = mediaDescriptionCompat.getIconUri();
            if (iconUri != null) {
                return iconUri.toString();
            }
            return null;
        }
        return string;
    }

    public static final String s(MediaMetadataCompat mediaMetadataCompat) {
        cr3.f(mediaMetadataCompat, "<this>");
        try {
            return mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_TITLE);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static final MediaDescriptionCompat t(MediaMetadataCompat mediaMetadataCompat) {
        if (mediaMetadataCompat == null) {
            return null;
        }
        try {
            return mediaMetadataCompat.getDescription();
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", th);
            return null;
        }
    }
}
