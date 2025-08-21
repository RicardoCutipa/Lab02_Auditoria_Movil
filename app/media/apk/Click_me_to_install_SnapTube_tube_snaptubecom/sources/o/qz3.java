package o;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import com.mbridge.msdk.foundation.download.core.DownloadCommon;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Locale;
/* loaded from: classes4.dex */
public class qz3 {
    public static String[] a = {"en", "ar", "az", "bg", "bs", "bn", DownloadCommon.DOWNLOAD_REPORT_CANCEL, "cs", DownloadCommon.DOWNLOAD_REPORT_DOWNLOAD_ERROR, "el", "es", "fil", "fr", "gu", "hi", "hu", "iw", "in", "it", "ka", "km", "kn", "ko", "ku", "lo", "ml", "mn", "mr", "ms", "my", "nl", "pa", "pl", "pt", "ro", "ru", "sq", "sr", "sv", "ta", "te", "th", "tr", "uk", "ur", "uz", "vi", "zh"};
    public static final Locale b = new Locale("en");

    public static String a() {
        String youTubeExLanguageCode = GlobalConfig.getYouTubeExLanguageCode();
        if (TextUtils.isEmpty(youTubeExLanguageCode)) {
            youTubeExLanguageCode = GlobalConfig.getYouTubeLanguageCode();
        }
        if (!TextUtils.isEmpty(youTubeExLanguageCode)) {
            return youTubeExLanguageCode;
        }
        return Locale.getDefault().getLanguage();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.Locale b(java.lang.String r4) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r4)
            if (r0 == 0) goto Lb
            java.util.Locale r4 = java.util.Locale.getDefault()
            goto L39
        Lb:
            java.lang.String r0 = "-"
            boolean r1 = r4.contains(r0)
            if (r1 == 0) goto L30
            java.lang.String[] r0 = r4.split(r0)
            int r1 = r0.length
            r2 = 2
            if (r1 != r2) goto L30
            r1 = 0
            r2 = r0[r1]
            boolean r2 = android.text.TextUtils.isEmpty(r2)
            if (r2 != 0) goto L30
            java.util.Locale r2 = new java.util.Locale
            r1 = r0[r1]
            r3 = 1
            r0 = r0[r3]
            r2.<init>(r1, r0)
            r0 = r2
            goto L31
        L30:
            r0 = 0
        L31:
            if (r0 != 0) goto L38
            java.util.Locale r0 = new java.util.Locale
            r0.<init>(r4)
        L38:
            r4 = r0
        L39:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: o.qz3.b(java.lang.String):java.util.Locale");
    }

    public static String c() {
        LocaleList locales;
        boolean isEmpty;
        LocaleList locales2;
        Locale locale;
        if (Build.VERSION.SDK_INT >= 24) {
            locales = Resources.getSystem().getConfiguration().getLocales();
            isEmpty = locales.isEmpty();
            if (!isEmpty) {
                locales2 = Resources.getSystem().getConfiguration().getLocales();
                locale = locales2.get(0);
                return locale.getLanguage();
            }
        }
        return Resources.getSystem().getConfiguration().locale.getLanguage();
    }

    public static Locale d() {
        Locale locale = Resources.getSystem().getConfiguration().locale;
        if (!g(locale.getLanguage())) {
            return b;
        }
        return locale;
    }

    public static Bitmap e(String str) {
        Bitmap createBitmap = Bitmap.createBitmap(100, 100, Bitmap.Config.ALPHA_8);
        if (createBitmap == null) {
            return null;
        }
        Canvas canvas = new Canvas(createBitmap);
        Paint paint = new Paint(1);
        paint.setColor(-16776961);
        paint.setTextSize(80.0f);
        Rect rect = new Rect();
        paint.getTextBounds(str, 0, str.length(), rect);
        canvas.drawText(str, (createBitmap.getWidth() - rect.width()) / 2, (createBitmap.getHeight() + rect.height()) / 2, paint);
        return createBitmap;
    }

    public static boolean f(String str, String str2) {
        if (!TextUtils.equals(str, str2)) {
            Bitmap e = e(str);
            Bitmap e2 = e(str2);
            if (e == null || e2 == null) {
                return true;
            }
            boolean sameAs = true ^ e.sameAs(e2);
            e.recycle();
            e2.recycle();
            return sameAs;
        }
        throw new IllegalArgumentException("str1 should not equals to str2");
    }

    public static boolean g(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        for (String str2 : a) {
            if (str2.equals(lowerCase)) {
                return true;
            }
        }
        return false;
    }
}
