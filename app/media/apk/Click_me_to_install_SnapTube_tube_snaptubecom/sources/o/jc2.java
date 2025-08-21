package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Pattern;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class jc2 extends v30 {
    public static final Pattern[] e = {com.snaptube.video.videoextractor.impl.g.G, com.snaptube.video.videoextractor.impl.g.i, com.snaptube.video.videoextractor.impl.g.x, Pattern.compile("(?:.*#!)?/share/[\\w-]{16}(?:/.*|\\?.*)?")};

    @Override // o.v30
    public void a(PageContext pageContext) {
        if (!h(pageContext.i())) {
            return;
        }
        throw new ExtractException(15, "Unsupported url");
    }

    @Override // o.j47
    public int c() {
        return 2;
    }

    @Override // o.v30
    public void e(StringBuilder sb) {
        sb.append("&web=fdownloader.net&v=v2&w=");
    }

    @Override // o.v30
    public VideoInfo f(String str, String str2) {
        Document parse = Jsoup.parse(new JSONObject(str).getString("data"));
        Elements select = parse.select("a[href]");
        ArrayList arrayList = new ArrayList();
        Iterator<Element> it2 = select.iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            String attr = next.attr("title");
            String attr2 = next.attr("href");
            if (!h08.b(attr) && !h08.b(attr2)) {
                if (attr.contains("HD")) {
                    arrayList.add(com.snaptube.video.videoextractor.impl.facebook.b.e(attr2, str2));
                } else if (attr.contains("SD")) {
                    arrayList.add(com.snaptube.video.videoextractor.impl.facebook.b.f(attr2, str2));
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setDownloadInfoList(arrayList);
        videoInfo.setThumbnail(uw3.d(parse, "img", "src"));
        videoInfo.setTitle(str2);
        return videoInfo;
    }

    @Override // o.v30
    public String g() {
        return "https://fdownloader.net/";
    }

    @Override // o.ba2
    public String getType() {
        return "fb_fdownloader_extract";
    }

    public final boolean h(String str) {
        String i = zb8.i(str);
        if (h08.b(i)) {
            return true;
        }
        for (Pattern pattern : e) {
            if (pattern.matcher(i).matches()) {
                return true;
            }
        }
        return false;
    }
}
