package o;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
/* loaded from: classes3.dex */
public class mw5 {
    public static Intent a(String str, String str2, String str3, int i) {
        Uri.Builder appendQueryParameter = Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath("playlist").appendQueryParameter("url", str);
        Intent intent = new Intent("snaptube.intent.action.SHARE");
        intent.setData(appendQueryParameter.build());
        intent.putExtra(IntentUtil.VIDEO_TITLE, str2);
        intent.putExtra(IntentUtil.POS, str3);
        intent.putExtra("playlist_video_count", String.valueOf(i));
        return intent;
    }

    public static boolean b(String str, String str2) {
        if (!TextUtils.isEmpty(str) && ah5.b()) {
            return true;
        }
        return false;
    }

    public static boolean c(String str) {
        return !TextUtils.isEmpty(str);
    }
}
