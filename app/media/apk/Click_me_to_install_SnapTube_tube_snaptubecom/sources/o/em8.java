package o;

import android.content.Context;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import java.util.Formatter;
import java.util.Locale;
/* loaded from: classes4.dex */
public class em8 {
    public static final Context a = PhoenixApplication.y();

    public static String a(long j) {
        if (j <= 0) {
            return "";
        }
        if (j > 1000000) {
            return String.format(a.getString(R.string.youtube_one_million), new Formatter(new StringBuilder(), Locale.getDefault()).format("%.0f", Float.valueOf(((float) j) / 1000000.0f)).toString());
        } else if (j > 1000) {
            return String.format(a.getString(R.string.youtube_one_thound), new Formatter(new StringBuilder(), Locale.getDefault()).format("%.0f", Float.valueOf(((float) j) / 1000.0f)).toString());
        } else {
            return String.format(a.getString(R.string.youtube_count_one_thousand), String.valueOf(j));
        }
    }
}
