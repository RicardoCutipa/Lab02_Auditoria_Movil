package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.ThirdPartyVideo;
import com.snaptube.exoplayer.impl.VideoCreator;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes3.dex */
public class vp3 {
    public static void a(Uri.Builder builder, String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        builder.appendQueryParameter(str, str2);
    }

    public static Intent b(Context context, Class cls, String str) {
        Intent intent = new Intent("phoenix.intent.action.EXPLORE_NAVIGATE");
        intent.setClass(context, cls);
        intent.setData(Uri.parse("https://snaptubeapp.com"));
        intent.putExtra("tab_category_of_home", str);
        return intent;
    }

    public static Intent c(VideoDetailInfo videoDetailInfo) {
        return d(videoDetailInfo, "/detail");
    }

    public static Intent d(VideoDetailInfo videoDetailInfo, String str) {
        Intent intent = new Intent("android.intent.action.VIEW");
        Uri.Builder buildUpon = Uri.parse("https://snaptubeapp.com" + str).buildUpon();
        a(buildUpon, "url", videoDetailInfo.n);
        a(buildUpon, IntentUtil.KEY_SNAPTUBE_VIDEO_ID, videoDetailInfo.b);
        a(buildUpon, "snaplistId", videoDetailInfo.c);
        a(buildUpon, "specialId", videoDetailInfo.c);
        a(buildUpon, "creatorId", videoDetailInfo.f);
        a(buildUpon, "feedSourceId", videoDetailInfo.e);
        a(buildUpon, IntentUtil.SERVER_TAG, videoDetailInfo.h);
        a(buildUpon, "refer_url", videoDetailInfo.O);
        a(buildUpon, "query", videoDetailInfo.P);
        a(buildUpon, "query_from", videoDetailInfo.Q);
        a(buildUpon, "playlistUrl", videoDetailInfo.R);
        a(buildUpon, "title", videoDetailInfo.S);
        a(buildUpon, "card_pos", videoDetailInfo.T);
        a(buildUpon, IntentUtil.POS, videoDetailInfo.g);
        intent.setData(buildUpon.build());
        intent.putExtra("url", buildUpon.build().toString());
        intent.putExtra(IntentUtil.VIDEO_TITLE, videoDetailInfo.l);
        intent.putExtra("play_count", videoDetailInfo.y);
        intent.putExtra("comment_count", videoDetailInfo.A);
        intent.putExtra("author", videoDetailInfo.k);
        intent.putExtra(IntentUtil.DURATION, videoDetailInfo.p);
        intent.putExtra(IntentUtil.COVER_URL, videoDetailInfo.q);
        intent.putExtra("creatorId", videoDetailInfo.f);
        intent.putExtra("user_id", videoDetailInfo.J);
        intent.putExtra(IntentUtil.POS, videoDetailInfo.g);
        intent.putExtra("report_meta", videoDetailInfo.r);
        intent.putExtra("start_position", videoDetailInfo.M);
        intent.putExtra("end_position", videoDetailInfo.N);
        intent.putExtra("width", videoDetailInfo.w);
        intent.putExtra("height", videoDetailInfo.x);
        intent.putExtra("title_hot_tag", videoDetailInfo.f375o);
        intent.putExtra("from_tag", videoDetailInfo.s);
        intent.putExtra("category", videoDetailInfo.i);
        intent.putExtra("download_count", videoDetailInfo.C);
        intent.putExtra("share_count", videoDetailInfo.B);
        intent.putExtra("love_count", videoDetailInfo.z);
        intent.putExtra("video_factory_mark", videoDetailInfo.t);
        intent.putExtra("key.canDelete", videoDetailInfo.f0);
        ThirdPartyVideo thirdPartyVideo = videoDetailInfo.X;
        if (thirdPartyVideo != null) {
            intent.putExtra("third_party_video", d03.h(thirdPartyVideo));
        }
        List list = videoDetailInfo.Y;
        if (list != null) {
            intent.putExtra("formats", d03.h(list));
        }
        LinkedList linkedList = videoDetailInfo.w0;
        if (linkedList != null) {
            intent.putExtra("external_activities", d03.h(linkedList));
        }
        VideoCreator videoCreator = videoDetailInfo.H;
        if (videoCreator != null) {
            intent.putExtra("user.nickname", videoCreator.c());
            intent.putExtra("user.avatar", videoDetailInfo.H.a());
        }
        return intent;
    }
}
