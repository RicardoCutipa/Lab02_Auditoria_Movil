package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import java.util.Map;
/* loaded from: classes3.dex */
public class wr1 {
    public final VideoInfo a;
    public final Format b;
    public final zr1 c;
    public final Map d;

    /* loaded from: classes3.dex */
    public static final class a {
        public VideoInfo a;
        public Format b;
        public zr1 c;
        public Map d;

        public wr1 e() {
            return new wr1(this);
        }

        public a f(zr1 zr1Var) {
            this.c = zr1Var;
            return this;
        }

        public a g(Format format) {
            this.b = format;
            return this;
        }

        public a h(Map map) {
            this.d = map;
            return this;
        }

        public a i(VideoInfo videoInfo) {
            this.a = videoInfo;
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public static class b {
        public static String a = "video_category";
        public static String b = "package_referrer";
        public static String c = "playlist_title";
        public static String d = "playlist_url";
        public static String e = "report_meta";
        public static String f = "scenes";
        public static String g = "download_from";
        public static String h = "is_batch_download";
        public static String i = "is_fast_download";
        public static String j = "is_playlist_batch_download";
        public static String k = "report_data";
    }

    public zr1 a() {
        return this.c;
    }

    public Format b() {
        return this.b;
    }

    public Map c() {
        return this.d;
    }

    public VideoInfo d() {
        return this.a;
    }

    public wr1(a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        this.d = aVar.d;
    }
}
