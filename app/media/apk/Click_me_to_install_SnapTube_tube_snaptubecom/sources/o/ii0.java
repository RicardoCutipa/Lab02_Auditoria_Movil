package o;

import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.R;
/* loaded from: classes4.dex */
public class ii0 {

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DownloadInfo.ContentType.values().length];
            a = iArr;
            try {
                iArr[DownloadInfo.ContentType.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DownloadInfo.ContentType.PATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public static String a(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Integer) {
            return c(((Integer) obj).intValue());
        }
        return "";
    }

    public static String b(DownloadInfo.ContentType contentType) {
        int i = a.a[contentType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return c(R.drawable.placeholder_icon);
            }
            return c(R.drawable.icon);
        }
        return c(R.drawable.ic_placeholder_apk);
    }

    public static String c(int i) {
        return "drawable://" + i;
    }

    public static boolean d(String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("drawable://")) {
            return true;
        }
        return false;
    }

    public static int e(String str) {
        if (!d(str)) {
            return 0;
        }
        return lc5.d(str.substring(11), 0);
    }
}
