package o;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
/* loaded from: classes3.dex */
public class om4 {
    public final YoutubeCodec a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j = "signature";

    public om4(YoutubeCodec youtubeCodec) {
        this.a = youtubeCodec;
    }

    public static om4 a(YoutubeCodec youtubeCodec) {
        return new om4(youtubeCodec);
    }

    public static om4 b(String str, boolean z) {
        try {
            YoutubeCodec e = e(str, z);
            if (e != null) {
                return a(e);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean c(String str, YoutubeCodec youtubeCodec) {
        Context a = ax5.a();
        if (a != null && youtubeCodec != null && youtubeCodec.isNeedNativeMux()) {
            try {
                if (a.getClassLoader().loadClass(YoutubeCodec.class.getName()).getMethod("queryCodec", String.class).invoke(null, str) == null) {
                    return false;
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return true;
    }

    public static boolean d(String str) {
        try {
            if (ax5.a().getClassLoader().loadClass(YoutubeCodec.class.getName()).getMethod("queryCodec", String.class).invoke(null, str) != null) {
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static YoutubeCodec e(String str, boolean z) {
        YoutubeCodec youtubeCodec;
        YoutubeCodec youtubeCodec2;
        YoutubeCodec[] values = YoutubeCodec.values();
        int length = values.length;
        int i = 0;
        while (true) {
            youtubeCodec = null;
            if (i < length) {
                youtubeCodec2 = values[i];
                if (h(youtubeCodec2) && TextUtils.equals(youtubeCodec2.getTag(), str)) {
                    break;
                }
                i++;
            } else {
                youtubeCodec2 = null;
                break;
            }
        }
        if (youtubeCodec2 != null && youtubeCodec2.isNeedNativeMux() && !z) {
            youtubeCodec2 = null;
        }
        if (c(str, youtubeCodec2)) {
            youtubeCodec = youtubeCodec2;
        }
        if (youtubeCodec == null) {
            Log.d("Plugin/Youtube", "format not supported: tag=" + str);
        }
        return youtubeCodec;
    }

    public static boolean h(YoutubeCodec youtubeCodec) {
        boolean z;
        boolean z2;
        if (ax5.a() != null) {
            z = true;
        } else {
            z = false;
        }
        if (youtubeCodec.getMime() != null && youtubeCodec.getMime().contains("webm")) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && z2) {
            return false;
        }
        return true;
    }

    public long f() {
        String str = this.f;
        if (str != null) {
            try {
                return Long.valueOf(str).longValue();
            } catch (Exception unused) {
                return 0L;
            }
        }
        return 0L;
    }

    public String g() {
        return this.a.getTag();
    }

    public String toString() {
        return "MediaItem{codec=" + this.a.getTag() + ", downloadUrl='" + this.c + "', sig='" + this.d + "', type='" + this.e + "', clen='" + this.f + "'}";
    }
}
