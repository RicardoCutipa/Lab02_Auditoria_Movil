package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.impl.tiktok.TikTokCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class nd7 {
    public VideoInfo b(PageContext pageContext) {
        String i = pageContext.i();
        try {
            j73 g = g(pageContext, a(i));
            if (g == null) {
                return null;
            }
            VideoInfo e = e(pageContext, g.j(), i);
            if (e != null) {
                c(e, i, g.e());
            }
            if (do8.f(e)) {
                return e;
            }
            throw new ExtractException(6, "videoInfo is not valid");
        } catch (Exception e2) {
            throw new ExtractException(y18.a(e2), e2.getMessage(), e2);
        }
    }

    public void c(VideoInfo videoInfo, String str, List list) {
        if (h08.b(videoInfo.getExtractType())) {
            String d = d();
            if (!h08.b(videoInfo.getParseType())) {
                d = d + "_" + videoInfo.getParseType();
            }
            videoInfo.setExtractType(d);
        }
    }

    public abstract String d();

    public abstract VideoInfo e(PageContext pageContext, String str, String str2);

    public VideoInfo f(q28 q28Var, String str) {
        String str2;
        boolean z;
        DownloadInfo a;
        ArrayList arrayList = new ArrayList(2);
        pa3 d = kn8.j().d();
        if (q28Var.b()) {
            if (d.d()) {
                List d2 = q28Var.d();
                if (su0.e(d2)) {
                    arrayList.addAll(d2);
                    z = true;
                    a = q28Var.a();
                    if (a != null && !d.b()) {
                        a.setThumbnail("https://intranet.thejeu.com/cm4tnsdsx000208x837psk32q");
                    }
                    if (!d.k() || !d.d() || d.b()) {
                        su0.b(arrayList, a);
                    }
                    if (a != null && d.e() && z) {
                        su0.b(arrayList, tq1.b(tq1.k(a), str, DownloadInfo.EXT_MP4, TikTokCodec.PHOTO_VIDEO));
                    }
                    str2 = "photo";
                }
            }
            z = false;
            a = q28Var.a();
            if (a != null) {
                a.setThumbnail("https://intranet.thejeu.com/cm4tnsdsx000208x837psk32q");
            }
            if (!d.k()) {
            }
            su0.b(arrayList, a);
            if (a != null) {
                su0.b(arrayList, tq1.b(tq1.k(a), str, DownloadInfo.EXT_MP4, TikTokCodec.PHOTO_VIDEO));
            }
            str2 = "photo";
        } else {
            su0.b(arrayList, q28Var.h());
            if (d.k()) {
                su0.b(arrayList, q28Var.i());
                su0.b(arrayList, q28Var.c());
            } else if (d.c()) {
                DownloadInfo c = q28Var.c();
                if (c != null) {
                    su0.b(arrayList, c);
                } else {
                    su0.b(arrayList, q28Var.i());
                    str2 = null;
                }
            } else {
                DownloadInfo i = q28Var.i();
                if (i != null) {
                    su0.b(arrayList, i);
                    str2 = null;
                } else {
                    su0.b(arrayList, q28Var.c());
                }
            }
            str2 = "no_wm";
        }
        if (!arrayList.isEmpty()) {
            VideoInfo videoInfo = new VideoInfo();
            videoInfo.setTitle(q28Var.k());
            videoInfo.setDuration(q28Var.g());
            videoInfo.setThumbnail(q28Var.e());
            videoInfo.setAvatar(q28Var.f());
            videoInfo.setArtist(q28Var.j());
            videoInfo.setDownloadInfoList(arrayList);
            videoInfo.setParseType(str2);
            if (q28Var.b()) {
                videoInfo.setMultiMedia(true);
            }
            return videoInfo;
        }
        throw new ExtractException(6, "aweme downloadInfos not found");
    }

    public abstract j73 g(PageContext pageContext, String str);

    public String a(String str) {
        return str;
    }
}
