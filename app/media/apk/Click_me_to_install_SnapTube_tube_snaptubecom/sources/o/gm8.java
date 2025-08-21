package o;

import android.content.Intent;
import android.net.Uri;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.ReelCommand;
import com.snaptube.dataadapter.model.ReelWatchEndpoint;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.model.Video;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.VideoCardData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class gm8 {
    public static final Thumbnail a(List list) {
        Object obj;
        boolean z;
        cr3.f(list, "<this>");
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : list) {
            String url = ((Thumbnail) obj2).getUrl();
            if (url != null && url.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                arrayList.add(obj2);
            }
        }
        Iterator it2 = arrayList.iterator();
        if (!it2.hasNext()) {
            obj = null;
        } else {
            Object next = it2.next();
            if (!it2.hasNext()) {
                obj = next;
            } else {
                int width = ((Thumbnail) next).getWidth();
                do {
                    Object next2 = it2.next();
                    int width2 = ((Thumbnail) next2).getWidth();
                    if (width < width2) {
                        next = next2;
                        width = width2;
                    }
                } while (it2.hasNext());
                obj = next;
            }
        }
        return (Thumbnail) obj;
    }

    public static final String b(List list) {
        cr3.f(list, "<this>");
        Thumbnail a = a(list);
        if (a != null) {
            return a.getUrl();
        }
        return null;
    }

    public static final String c(String str) {
        cr3.f(str, "id");
        return "https://www.youtube.com/shorts/" + str;
    }

    public static final Intent d(String str, String str2, Thumbnail thumbnail, String str3, String str4) {
        String str5;
        int i;
        int i2;
        cr3.f(str, "url");
        cr3.f(str3, "id");
        cr3.f(str4, IntentUtil.POS);
        Uri.Builder appendQueryParameter = Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath("/shorts").appendQueryParameter("url", str);
        Intent intent = new Intent();
        intent.setData(appendQueryParameter.build());
        intent.putExtra(IntentUtil.VIDEO_TITLE, str2);
        if (thumbnail != null) {
            str5 = thumbnail.getUrl();
        } else {
            str5 = null;
        }
        intent.putExtra(IntentUtil.COVER_URL, str5);
        if (thumbnail != null) {
            i = thumbnail.getWidth();
        } else {
            i = 1080;
        }
        intent.putExtra("width", i);
        if (thumbnail != null) {
            i2 = thumbnail.getHeight();
        } else {
            i2 = 1920;
        }
        intent.putExtra("height", i2);
        intent.putExtra(IntentUtil.POS, str4);
        intent.putExtra("id", str3);
        return intent;
    }

    public static final String e(Video video) {
        String str;
        String str2;
        cr3.f(video, "<this>");
        NavigationEndpoint navigationEndpoint = video.getNavigationEndpoint();
        if (navigationEndpoint != null) {
            str = navigationEndpoint.getUrl();
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            NavigationEndpoint navigationEndpoint2 = video.getNavigationEndpoint();
            if (navigationEndpoint2 != null) {
                str2 = navigationEndpoint2.getUrl();
            } else {
                str2 = null;
            }
            if (gb9.p(str2)) {
                NavigationEndpoint navigationEndpoint3 = video.getNavigationEndpoint();
                if (navigationEndpoint3 == null) {
                    return null;
                }
                return navigationEndpoint3.getUrl();
            }
        }
        String videoId = video.getVideoId();
        if (videoId == null || videoId.length() == 0) {
            return null;
        }
        String videoId2 = video.getVideoId();
        cr3.e(videoId2, IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
        return c(videoId2);
    }

    public static final Card f(ReelCommand reelCommand, String str) {
        String str2;
        Thumbnail thumbnail;
        String str3;
        int i;
        int i2;
        List<Thumbnail> thumbnails;
        cr3.f(reelCommand, "<this>");
        cr3.f(str, IntentUtil.POS);
        ReelWatchEndpoint reelWatchEndpoint = reelCommand.getReelWatchEndpoint();
        String str4 = null;
        if (reelWatchEndpoint != null) {
            str2 = reelWatchEndpoint.getVideoId();
        } else {
            str2 = null;
        }
        if (str2 == null || str2.length() == 0) {
            return null;
        }
        VideoDetailInfo videoDetailInfo = new VideoDetailInfo();
        videoDetailInfo.b = str2;
        String c = c(str2);
        videoDetailInfo.n = c;
        ReelWatchEndpoint reelWatchEndpoint2 = reelCommand.getReelWatchEndpoint();
        if (reelWatchEndpoint2 != null && (thumbnails = reelWatchEndpoint2.getThumbnails()) != null) {
            thumbnail = a(thumbnails);
        } else {
            thumbnail = null;
        }
        if (thumbnail != null) {
            str3 = thumbnail.getUrl();
        } else {
            str3 = null;
        }
        videoDetailInfo.q = str3;
        ei0 a = ei0.x().z(new VideoCardData(videoDetailInfo)).a(d(c, null, thumbnail, str2, str).toUri(1));
        if (thumbnail != null) {
            str4 = thumbnail.getUrl();
        }
        ei0 g = a.g(20002, str4);
        if (thumbnail != null) {
            i = thumbnail.getWidth();
        } else {
            i = 1080;
        }
        ei0 e = g.e(10006, i);
        if (thumbnail != null) {
            i2 = thumbnail.getHeight();
        } else {
            i2 = 1920;
        }
        return e.e(10007, i2).w(1503).k();
    }

    public static final Card g(Video video, String str) {
        Thumbnail thumbnail;
        cr3.f(video, "<this>");
        cr3.f(str, IntentUtil.POS);
        String e = e(video);
        String str2 = null;
        if (e == null || e.length() == 0) {
            return null;
        }
        String e2 = e(video);
        cr3.c(e2);
        String title = video.getTitle();
        List<Thumbnail> thumbnails = video.getThumbnails();
        if (thumbnails != null) {
            thumbnail = a(thumbnails);
        } else {
            thumbnail = null;
        }
        String videoId = video.getVideoId();
        cr3.e(videoId, IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
        ei0 g = ei0.x().a(d(e2, title, thumbnail, videoId, str).toUri(1)).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, video.getTitle()).g(20041, video.getViewsTextLong()).g(20058, video.getVideoId());
        List<Thumbnail> thumbnails2 = video.getThumbnails();
        if (thumbnails2 != null) {
            str2 = b(thumbnails2);
        }
        return g.g(20002, str2).w(1208).k();
    }
}
