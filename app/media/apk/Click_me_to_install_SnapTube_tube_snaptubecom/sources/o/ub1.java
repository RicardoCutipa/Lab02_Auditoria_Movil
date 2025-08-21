package o;

import android.net.Uri;
import com.snaptube.extractor.pluginlib.models.Format;
/* loaded from: classes3.dex */
public final class ub1 {
    public static final ub1 a = new ub1();

    public static final boolean c(Uri uri) {
        cr3.f(uri, "uri");
        return cr3.a(uri.getQueryParameter("is_dash_url"), "1");
    }

    public final String a(String str, int i, int i2, int i3) {
        cr3.f(str, "mpdUrl");
        String builder = Uri.parse(str).buildUpon().appendQueryParameter("is_dash_url", "1").appendQueryParameter("steam_key_period_index", String.valueOf(i)).appendQueryParameter("steam_key_group_index", String.valueOf(i2)).appendQueryParameter("steam_key_track_index", String.valueOf(i3)).toString();
        cr3.e(builder, "parse(mpdUrl)\n      .bui…ring())\n      .toString()");
        return builder;
    }

    public final String b(String str) {
        cr3.f(str, Format.Fields.DOWNLOAD_URL);
        String builder = Uri.parse(str).buildUpon().appendQueryParameter("is_ffmpeg_merge", "1").toString();
        cr3.e(builder, "parse(downloadUrl)\n     …ALUE_1)\n      .toString()");
        return builder;
    }
}
