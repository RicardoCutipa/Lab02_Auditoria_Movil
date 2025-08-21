package o;

import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.youtube.proto.Image;
import com.youtube.proto.ImageList;
import com.youtube.proto.MediaContainer;
import com.youtube.proto.MediaInfo;
import com.youtube.proto.MetaInfo;
import com.youtube.proto.PlayerResponse;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes3.dex */
public class v89 {
    public static nm4 a(String str, String str2) {
        long currentTimeMillis = System.currentTimeMillis();
        try {
            return b(str);
        } catch (Throwable th) {
            d78.m(hb9.f(str), "youtube", "youtubeapi", System.currentTimeMillis() - currentTimeMillis, str2, th);
            return null;
        }
    }

    public static nm4 b(String str) {
        List<Image> list;
        cl h = cl.h();
        h.k(ax5.a());
        PlayerResponse n = h.n(str);
        nm4 nm4Var = new nm4();
        nm4Var.b = str;
        nm4Var.a = hb9.f(str);
        MetaInfo metaInfo = n.metaInfo;
        if (metaInfo != null) {
            if (metaInfo.detail.size() > 2) {
                nm4Var.l = metaInfo.detail.get(2);
            }
            nm4Var.f = metaInfo.length.intValue();
            nm4Var.c = metaInfo.title;
            ImageList imageList = metaInfo.thumbnails;
            if (imageList != null && (list = imageList.images) != null && list.size() > 0) {
                nm4Var.d = metaInfo.thumbnails.images.get(0).icon;
            }
        }
        LinkedList linkedList = new LinkedList();
        nm4Var.i = linkedList;
        MediaContainer mediaContainer = n.media;
        if (mediaContainer != null) {
            d(linkedList, mediaContainer.mediaInfo);
            d(nm4Var.i, n.media.mediaInfo2);
            if (nm4Var.i.isEmpty()) {
                throw new ExtractException(12, "failed to get videos for " + str);
            }
        }
        return nm4Var;
    }

    public static om4 c(MediaInfo mediaInfo) {
        om4 b = om4.b(String.valueOf(mediaInfo.tag), true);
        if (b != null) {
            b.c = mediaInfo.url;
        }
        return b;
    }

    public static void d(List list, List list2) {
        if (list != null && list2 != null) {
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                om4 c = c((MediaInfo) it2.next());
                if (c != null) {
                    list.add(c);
                }
            }
        }
    }
}
