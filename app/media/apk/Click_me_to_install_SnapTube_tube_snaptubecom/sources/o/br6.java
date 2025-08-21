package o;

import com.snaptube.video.videoextractor.impl.instagram.InstagramCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class br6 extends v30 {
    @Override // o.j47
    public int c() {
        return 1;
    }

    @Override // o.v30
    public void e(StringBuilder sb) {
        sb.append("&t=media&v=v2&share=true");
    }

    @Override // o.v30
    public VideoInfo f(String str, String str2) {
        boolean z;
        DownloadInfo b;
        Element next;
        Elements select = Jsoup.parse(new JSONObject(str).getString("data")).select("li");
        ArrayList arrayList = new ArrayList();
        Iterator<Element> it2 = select.iterator();
        boolean z2 = false;
        int i = 0;
        while (true) {
            String str3 = null;
            if (!it2.hasNext()) {
                break;
            }
            Element next2 = it2.next();
            Elements select2 = next2.select("a");
            if (select2 != null && !select2.isEmpty()) {
                Iterator<Element> it3 = select2.iterator();
                Element element = null;
                Element element2 = null;
                while (true) {
                    z = false;
                    while (it3.hasNext()) {
                        next = it3.next();
                        String attr = next.attr("title");
                        if (!h08.b(attr)) {
                            if (attr.contains("Video")) {
                                break;
                            } else if (attr.contains("Image")) {
                                element = next;
                                z = true;
                            } else if (attr.contains("Thumbnail")) {
                                element2 = next;
                            }
                        }
                    }
                    element = next;
                }
                if (element != null) {
                    String attr2 = element.attr("href");
                    if (!h08.b(attr2)) {
                        if (z) {
                            b = tq1.c("JPG", "jpg", str2, attr2, 0L);
                        } else {
                            b = tq1.b(attr2, str2, DownloadInfo.EXT_MP4, InstagramCodec.CLASSIC_REEL_VIDEO);
                        }
                        i++;
                        b.setTag(tq1.m(b, i));
                        Elements select3 = next2.select("img");
                        if (select3 != null && !select3.isEmpty()) {
                            str3 = select3.get(0).attr("data-src");
                            if (!h(str3)) {
                                str3 = select3.get(0).attr("src");
                            }
                        }
                        if (!h(str3) && element2 != null) {
                            str3 = element2.attr("href");
                        }
                        b.setThumbnail(str3);
                        arrayList.add(b);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setThumbnail(((DownloadInfo) arrayList.get(0)).getThumbnail());
        videoInfo.setDownloadInfoList(arrayList);
        if (arrayList.size() > 1) {
            z2 = true;
        }
        videoInfo.setMultiMedia(z2);
        videoInfo.setTitle(str2);
        return videoInfo;
    }

    @Override // o.v30
    public String g() {
        return "https://savethevideo.app/";
    }

    @Override // o.ba2
    public String getType() {
        return "extract_save_insta";
    }

    public final boolean h(String str) {
        if (!h08.b(str) && str.startsWith("http")) {
            return true;
        }
        return false;
    }
}
