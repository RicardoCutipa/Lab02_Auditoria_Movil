package o;

import android.content.Intent;
import android.net.Uri;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.util.FilterAppNameUtils;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public final class im6 {
    public static final im6 a = new im6();

    public static final Uri c(String str, Long l, String str2) {
        String str3 = null;
        if ((str == null || str.length() == 0) && l == null) {
            return null;
        }
        Uri.Builder buildUpon = Uri.parse("/list/tags").buildUpon();
        cr3.e(buildUpon, "parse(Path.LIST_TAGS)\n        .buildUpon()");
        Uri.Builder a2 = kf8.a(buildUpon, "query", str);
        if (l != null) {
            str3 = l.toString();
        }
        return kf8.a(kf8.a(a2, "tagId", str3), "tagName", str2).build();
    }

    public static /* synthetic */ Uri d(String str, Long l, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        return c(str, l, str2);
    }

    public static /* synthetic */ Uri g(im6 im6Var, VideoDetailInfo videoDetailInfo, Uri uri, String str, boolean z, Boolean bool, String str2, int i, Object obj) {
        boolean z2;
        Boolean bool2;
        String str3;
        if ((i & 8) != 0) {
            z2 = false;
        } else {
            z2 = z;
        }
        if ((i & 16) != 0) {
            bool2 = null;
        } else {
            bool2 = bool;
        }
        if ((i & 32) != 0) {
            str3 = null;
        } else {
            str3 = str2;
        }
        return im6Var.f(videoDetailInfo, uri, str, z2, bool2, str3);
    }

    public final Uri a(VideoDetailInfo videoDetailInfo, Uri uri) {
        cr3.f(videoDetailInfo, "video");
        return g(this, videoDetailInfo, uri, "/list/feed/video/similar", false, null, null, 56, null);
    }

    public final Intent b(int i, String str) {
        cr3.f(str, "url");
        nv3 nv3Var = new nv3();
        nv3Var.t("type", "CHANNEL");
        nv3Var.t("url", str);
        String av3Var = nv3Var.toString();
        cr3.e(av3Var, "JsonObject().apply {\n   …l\", url)\n    }.toString()");
        Intent intent = new Intent();
        intent.setData(Uri.parse("https://snaptubeapp.com").buildUpon().path("/list/youtube/channel/featured").appendQueryParameter("url", av3Var).build());
        intent.putExtra("refresh", true);
        intent.putExtra("content_top_padding", i);
        return intent;
    }

    public final Intent e() {
        Intent intent = new Intent();
        intent.setData(Uri.parse("https://snaptubeapp.com").buildUpon().path("/list/search/home").build());
        intent.putExtra("refresh", true);
        return intent;
    }

    public final Uri f(VideoDetailInfo videoDetailInfo, Uri uri, String str, boolean z, Boolean bool, String str2) {
        Map map;
        Map hashMap;
        String str3;
        Object obj;
        String str4 = videoDetailInfo.r;
        String str5 = null;
        if (str4 != null) {
            map = dq7.a(str4);
        } else {
            map = null;
        }
        if (uri == null || (hashMap = kf8.b(uri)) == null) {
            hashMap = new HashMap();
        }
        ez4.a(hashMap, "video_id", videoDetailInfo.b);
        ez4.a(hashMap, IntentUtil.KEY_SNAPTUBE_VIDEO_ID, videoDetailInfo.b);
        ez4.a(hashMap, CampaignEx.JSON_KEY_VIDEO_URL, videoDetailInfo.n);
        ez4.a(hashMap, IntentUtil.VIDEO_TITLE, videoDetailInfo.l);
        if (map != null) {
            str3 = (String) map.get("origin_position");
        } else {
            str3 = null;
        }
        ez4.a(hashMap, "origin_position", str3);
        String str6 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        if (z) {
            obj = "1";
        } else {
            obj = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        }
        ez4.a(hashMap, "is_from_download", obj);
        FilterAppNameUtils filterAppNameUtils = FilterAppNameUtils.a;
        ez4.a(hashMap, "filterAppName", filterAppNameUtils.e());
        ez4.a(hashMap, "filterGuideApp", filterAppNameUtils.g());
        ez4.a(hashMap, "appActiveData", filterAppNameUtils.d());
        if (map != null) {
            str5 = (String) map.get("server_tag");
        }
        ez4.a(hashMap, IntentUtil.SERVER_TAG, str5);
        ez4.a(hashMap, "scene", str2);
        if (bool != null) {
            if (bool.booleanValue()) {
                str6 = "1";
            }
            ez4.a(hashMap, "splitScene", str6);
        }
        Uri.Builder buildUpon = Uri.parse("https://snaptubeapp.com").buildUpon();
        cr3.e(buildUpon, "parse(MixedListConst.INT…L_URL_PREFIX).buildUpon()");
        buildUpon.path(str);
        for (Map.Entry entry : hashMap.entrySet()) {
            kf8.a(buildUpon, (String) entry.getKey(), (String) entry.getValue());
        }
        Uri build = buildUpon.build();
        cr3.e(build, "builder.build()");
        return build;
    }

    public final Intent h(int i) {
        Intent intent = new Intent();
        intent.putExtra("refresh", true);
        intent.putExtra("content_top_padding", i);
        intent.putExtra("show_list_divider", false);
        return intent;
    }

    public final Intent i(int i) {
        Intent intent = new Intent();
        intent.setData(Uri.parse("https://snaptubeapp.com").buildUpon().path("/list/youtube/home").build());
        intent.putExtra("refresh", true);
        intent.putExtra("content_top_padding", i);
        return intent;
    }
}
