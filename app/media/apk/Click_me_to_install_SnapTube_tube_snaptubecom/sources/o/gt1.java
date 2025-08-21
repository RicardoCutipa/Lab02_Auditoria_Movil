package o;

import android.app.ActivityManager;
import android.content.Context;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.download.model.segments.DownloadBlockInfo;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public class gt1 {
    public static int a(Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        if (activityManager != null) {
            return activityManager.getMemoryClass();
        }
        return 0;
    }

    public static boolean b(DownloadBlockInfo downloadBlockInfo) {
        if (downloadBlockInfo.getCurrentSize() + downloadBlockInfo.getStartPos() == downloadBlockInfo.getEndPos() + 1) {
            return true;
        }
        return false;
    }

    public static boolean c(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            return false;
        }
        try {
            return Pattern.matches(str2, str);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
            return false;
        }
    }
}
