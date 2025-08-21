package o;

import android.graphics.BitmapFactory;
import android.media.MediaMetadataRetriever;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.wandoujia.base.utils.MediaScanUtil;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes4.dex */
public class lp4 {
    public static Map a;

    /* loaded from: classes4.dex */
    public static class a {
        public String a;
        public int b;
        public int c;
        public int d;

        public a(String str, int i, int i2, int i3) {
            this.a = str;
            this.b = i;
            this.c = i2;
            this.d = i3;
        }
    }

    public static String a(String str) {
        int lastIndexOf;
        if (str != null && str.length() > 0 && (lastIndexOf = str.lastIndexOf(46)) > -1 && lastIndexOf < str.length()) {
            return str.substring(0, lastIndexOf);
        }
        return str;
    }

    public static long b(String str) {
        if (a == null) {
            a = new HashMap();
        }
        Integer num = (Integer) a.get(str);
        if (num != null) {
            return num.intValue();
        }
        File file = new File(str);
        if (!g(file) && !e(file)) {
            return 0L;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(str);
            int parseInt = Integer.parseInt(mediaMetadataRetriever.extractMetadata(9)) / 1000;
            a.put(str, Integer.valueOf(parseInt));
            jn4.u(mediaMetadataRetriever);
            return parseInt;
        } catch (Exception unused) {
            jn4.u(mediaMetadataRetriever);
            return 0L;
        } catch (Throwable th) {
            jn4.u(mediaMetadataRetriever);
            throw th;
        }
    }

    public static a c(File file) {
        int i;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        String str = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        int i2 = -1;
        int i3 = -2;
        try {
            mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
            str = mediaMetadataRetriever.extractMetadata(9);
            String extractMetadata = mediaMetadataRetriever.extractMetadata(18);
            String extractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            String extractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            i2 = Integer.valueOf(extractMetadata).intValue();
            i3 = Integer.valueOf(extractMetadata2).intValue();
            i = Integer.valueOf(extractMetadata3).intValue();
            jn4.u(mediaMetadataRetriever);
        } catch (Exception unused) {
            jn4.u(mediaMetadataRetriever);
            i = 0;
        } catch (Throwable th) {
            jn4.u(mediaMetadataRetriever);
            throw th;
        }
        return new a(str, i2, i3, i);
    }

    public static int d(String str) {
        return MediaScanUtil.d(str);
    }

    public static boolean e(File file) {
        String str;
        if (file == null) {
            return false;
        }
        String b = ws4.b(file.getAbsolutePath());
        if (!TextUtils.isEmpty(b)) {
            str = ws4.d(b);
        } else {
            str = null;
        }
        if (2 != MediaScanUtil.c(str)) {
            return false;
        }
        return true;
    }

    public static boolean f(File file) {
        BitmapFactory.Options options;
        if (file == null) {
            return false;
        }
        try {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeFile(file.getAbsolutePath(), options);
        } catch (Exception unused) {
        }
        if (options.outWidth <= 0) {
            return false;
        }
        return true;
    }

    public static boolean g(File file) {
        String str;
        if (file == null) {
            return false;
        }
        String b = ws4.b(file.getAbsolutePath());
        if (!TextUtils.isEmpty(b)) {
            str = ws4.d(b);
        } else {
            str = null;
        }
        if (1 != MediaScanUtil.c(str)) {
            return false;
        }
        return true;
    }
}
