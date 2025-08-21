package o;

import android.content.Intent;
import android.net.Uri;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
/* loaded from: classes3.dex */
public class p79 {
    public static Intent a(String str) {
        return b("/list/youtube/history", "https://www.youtube.com/feed/history", "me_history", str);
    }

    public static Intent b(String str, String str2, String str3, String str4) {
        Uri.Builder appendQueryParameter = Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath(str).appendQueryParameter("url", str2);
        Intent intent = new Intent();
        intent.setData(appendQueryParameter.build());
        intent.putExtra(IntentUtil.POS, str3);
        intent.putExtra("title", str4);
        return intent;
    }

    public static Intent c(String str) {
        return b("/list/youtube/me/playlist", "https://www.youtube.com/me/playlist", "me_playlist", str);
    }

    public static Intent d(String str) {
        return b("/list/youtube/watchlater", "https://www.youtube.com/playlist?list=WL", "me_watchlater", str);
    }
}
