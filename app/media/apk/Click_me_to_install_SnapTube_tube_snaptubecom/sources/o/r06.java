package o;

import android.content.Context;
import android.util.Pair;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.LocalVideoEpisodeInfo;
import com.snaptube.premium.model.NetVideoInfo;
import com.snaptube.premium.model.VideoType;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/* loaded from: classes4.dex */
public class r06 {
    public static List a(LocalVideoAlbumInfo localVideoAlbumInfo, NetVideoInfo netVideoInfo) {
        if (VideoType.getVideoType(netVideoInfo.getType()) == VideoType.MOVIE) {
            return b(localVideoAlbumInfo, netVideoInfo);
        }
        return Collections.emptyList();
    }

    public static List b(LocalVideoAlbumInfo localVideoAlbumInfo, NetVideoInfo netVideoInfo) {
        ArrayList arrayList = new ArrayList();
        Context y = PhoenixApplication.y();
        if (localVideoAlbumInfo != null) {
            List<LocalVideoEpisodeInfo> videoList = localVideoAlbumInfo.getVideoList();
            if (videoList != null && !videoList.isEmpty()) {
                String filePath = videoList.get(0).getFilePath();
                arrayList.add(new Pair(y.getString(R.string.detail_video_size), d(y, localVideoAlbumInfo)));
                arrayList.add(new Pair(y.getString(R.string.detail_video_duration), e08.q(localVideoAlbumInfo.getNetVideoInfo().getDuration() * 1000)));
                arrayList.add(new Pair(y.getString(R.string.detail_video_type), di2.C(filePath).toUpperCase()));
            } else {
                return arrayList;
            }
        }
        StringBuilder sb = new StringBuilder();
        if (netVideoInfo.getProviderNames() != null && !netVideoInfo.getProviderNames().isEmpty()) {
            for (int i = 0; i < netVideoInfo.getProviderNames().size(); i++) {
                sb.append(netVideoInfo.getProviderNames().get(i));
                if (i != netVideoInfo.getProviderNames().size() - 1) {
                    sb.append(',');
                }
            }
        } else {
            sb.append(y.getString(R.string.unknown));
        }
        arrayList.add(new Pair(y.getString(R.string.detail_video_source), sb.toString()));
        return arrayList;
    }

    public static yn8 c(LocalVideoAlbumInfo localVideoAlbumInfo, NetVideoInfo netVideoInfo) {
        return new yn8(netVideoInfo.getCover().getS(), netVideoInfo.getTitle(), a(localVideoAlbumInfo, netVideoInfo), localVideoAlbumInfo, netVideoInfo);
    }

    public static String d(Context context, LocalVideoAlbumInfo localVideoAlbumInfo) {
        if (localVideoAlbumInfo.getVideoList() != null && !localVideoAlbumInfo.getVideoList().isEmpty()) {
            return e08.m(new File(localVideoAlbumInfo.getVideoList().get(0).getFilePath()).length());
        }
        return context.getString(R.string.unknown);
    }
}
