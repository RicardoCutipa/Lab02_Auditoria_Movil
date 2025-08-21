package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.search.model.PlaylistInfo;
import com.snaptube.search.SearchResult;
import com.snaptube.search.view.SearchResultListFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.proto.Picture;
import com.wandoujia.em.common.proto.PlayInfo;
import com.wandoujia.em.common.proto.Video;
import com.wandoujia.em.common.proto.VideoEpisode;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.th3;
import o.wf3;
/* loaded from: classes4.dex */
public final class k07 implements wf3 {
    public static final a e = new a(null);
    public final SearchResultListFragment a;
    public final String b;
    public final String c;
    public final kd6 d;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Intent a(Video video, String str, String str2) {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(67108864);
            intent.putExtra("auto_download", false);
            intent.putExtra(IntentUtil.COVER_URL, e(video));
            intent.putExtra(IntentUtil.POS, str2);
            String g = g(video);
            intent.setData(Uri.parse("https://www.snaptubeapp.com/watch?").buildUpon().appendQueryParameter("url", g).appendQueryParameter("query", str).appendQueryParameter(IntentUtil.KEY_SNAPTUBE_VIDEO_ID, hb9.k(g)).build());
            intent.putExtra(IntentUtil.VIDEO_TITLE, video.getTitle());
            Long playCount = video.getPlayCount();
            cr3.e(playCount, "video.playCount");
            intent.putExtra("play_count", playCount.longValue());
            return intent;
        }

        public final Card b(SearchResult.Entity entity, String str, String str2, String str3, String str4) {
            String str5;
            cr3.f(entity, "entity");
            cr3.f(str2, "url");
            cr3.f(str4, IntentUtil.POS);
            ArrayList arrayList = new ArrayList();
            PlaylistInfo playlistInfo = entity.getPlaylistInfo();
            arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(playlistInfo.getTitle()).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20024).stringValue(playlistInfo.getAuthor()).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20039).stringValue(playlistInfo.getNumVideosText()).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20037).stringValue(playlistInfo.getViewCountText()).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20002).stringValue(str3).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(30006).action(str).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(10).intValue(Integer.valueOf((int) R.drawable.ic_playlist_video)).build());
            if (mw5.c(str2)) {
                Intent a = mw5.a(str2, playlistInfo.getTitle(), str4, j(playlistInfo.getNumVideosText()));
                cr3.e(a, "buildPlayListShareIntent…Number(pi.numVideosText))");
                str5 = yp3.a(a);
            } else {
                str5 = null;
            }
            arrayList.add(new CardAnnotation.Builder().annotationId(30008).action(str5).build());
            Card build = new Card.Builder().cardId(1175).annotation(arrayList).build();
            cr3.e(build, "Builder()\n            .c…ons)\n            .build()");
            return build;
        }

        public final Card c(SearchResult.Entity entity, String str, String str2, String str3, String str4, String str5) {
            cr3.f(entity, "entity");
            return d(entity, str, str2, str3, str4, str5, 9);
        }

        public final Card d(SearchResult.Entity entity, String str, String str2, String str3, String str4, String str5, int i) {
            String valueOf;
            Intent intent;
            ArrayList arrayList = new ArrayList();
            Video video = entity.getVideo();
            arrayList.add(new CardAnnotation.Builder().annotationId(20002).stringValue(e(video)).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20004).stringValue(f(video)).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(video.getTitle()).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20008).stringValue(i(video)).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20003).stringValue(h(video)).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20131).stringValue(h(video)).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20018).stringValue(video.getDownloadUrl()).build());
            CardAnnotation.Builder annotationId = new CardAnnotation.Builder().annotationId(9);
            if (video.getId() == null) {
                valueOf = "";
            } else {
                valueOf = String.valueOf(video.getId());
            }
            arrayList.add(annotationId.stringValue(valueOf).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(str).build());
            arrayList.add(new CardAnnotation.Builder().annotationId(20052).stringValue(str2).build());
            cr3.e(video, "v");
            Intent a = a(video, str, str3);
            if (str4 != null && str4.length() != 0) {
                a.putExtra("playlistUrl", str4);
            }
            if (str5 != null && str5.length() != 0) {
                a.putExtra("playlistTitle", str5);
            }
            if (!hb9.B(g(video)) || hb9.p(PhoenixApplication.y())) {
                if (ah5.b()) {
                    String stringExtra = a.getStringExtra(IntentUtil.POS);
                    intent = new Intent("snaptube.intent.action.DOWNLOAD");
                    intent.putExtra(IntentUtil.POS, stringExtra);
                    intent.setData(Uri.parse(SearchResultListFragment.u5(a)));
                } else {
                    intent = new Intent(a);
                    intent.putExtra("auto_download", true);
                }
                arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE)).action(SearchResultListFragment.u5(intent)).build());
            }
            Card build = new Card.Builder().cardId(Integer.valueOf(i)).annotation(arrayList).action(SearchResultListFragment.u5(a)).build();
            cr3.e(build, "Builder()\n              …                 .build()");
            return build;
        }

        public final String e(Video video) {
            String str;
            Picture pictures;
            List<String> smallsList;
            Picture pictures2;
            List<String> middlesList;
            Picture pictures3;
            List<String> largesList;
            String str2;
            if (video == null || (pictures3 = video.getPictures()) == null || (largesList = pictures3.getLargesList()) == null || (str2 = (String) CollectionsKt___CollectionsKt.a0(largesList)) == null) {
                if (video != null && (pictures2 = video.getPictures()) != null && (middlesList = pictures2.getMiddlesList()) != null) {
                    str = (String) CollectionsKt___CollectionsKt.a0(middlesList);
                } else {
                    str = null;
                }
                if (str == null) {
                    if (video == null || (pictures = video.getPictures()) == null || (smallsList = pictures.getSmallsList()) == null) {
                        return null;
                    }
                    return (String) CollectionsKt___CollectionsKt.a0(smallsList);
                }
                return str;
            }
            return str2;
        }

        public final String f(Video video) {
            String duration;
            if (video == null || video.getVideoEpisodesList() == null || video.getVideoEpisodesList().get(0) == null || (duration = video.getVideoEpisodesList().get(0).getDuration()) == null) {
                return "";
            }
            return duration;
        }

        public final String g(Video video) {
            VideoEpisode videoEpisode;
            List<PlayInfo> playInfosList;
            PlayInfo playInfo;
            List<String> urlsList;
            String str;
            List<VideoEpisode> videoEpisodesList = video.getVideoEpisodesList();
            if (videoEpisodesList == null || (videoEpisode = (VideoEpisode) CollectionsKt___CollectionsKt.a0(videoEpisodesList)) == null || (playInfosList = videoEpisode.getPlayInfosList()) == null || (playInfo = (PlayInfo) CollectionsKt___CollectionsKt.a0(playInfosList)) == null || (urlsList = playInfo.getUrlsList()) == null || (str = (String) CollectionsKt___CollectionsKt.a0(urlsList)) == null) {
                return "";
            }
            return str;
        }

        public final String h(Video video) {
            String provider;
            if (video == null || video.getVideoEpisodesList() == null || video.getVideoEpisodesList().get(0) == null || video.getVideoEpisodesList().get(0).getPlayInfosList() == null || (provider = video.getVideoEpisodesList().get(0).getPlayInfosList().get(0).getProvider()) == null) {
                return "";
            }
            return provider;
        }

        public final String i(Video video) {
            long longValue;
            if (video == null) {
                return "";
            }
            Long playCount = video.getPlayCount();
            if (playCount == null) {
                longValue = 0;
            } else {
                longValue = playCount.longValue();
            }
            if (longValue == 0) {
                return "";
            }
            zp7 zp7Var = zp7.a;
            String quantityString = PhoenixApplication.y().getResources().getQuantityString(R.plurals.view_count, (int) longValue);
            cr3.e(quantityString, "getAppContext().resource…, videoPlayCount.toInt())");
            String format = String.format(quantityString, Arrays.copyOf(new Object[]{em8.a(longValue)}, 1));
            cr3.e(format, "format(...)");
            return format;
        }

        public final int j(String str) {
            if (str != null && str.length() != 0) {
                return (int) YouTubeJsonUtil.parseNumber(str).longValue();
            }
            return 0;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public k07(SearchResultListFragment searchResultListFragment, String str, String str2) {
        cr3.f(searchResultListFragment, "fragment");
        cr3.f(str, "query");
        cr3.f(str2, "from");
        this.a = searchResultListFragment;
        this.b = str;
        this.c = str2;
        this.d = kd6.a(searchResultListFragment, 1, str);
    }

    @Override // o.wf3
    public RecyclerView.LayoutManager a(Context context) {
        return wf3.a.d(this, context);
    }

    @Override // o.wf3
    public Card b(SearchResult.Entity entity) {
        cr3.f(entity, "entity");
        return e.c(entity, this.b, "search_all", this.c, "", "");
    }

    @Override // o.wf3
    public void c(View view, RecyclerView recyclerView, RecyclerView.Adapter adapter) {
        wf3.a.a(this, view, recyclerView, adapter);
    }

    @Override // o.wf3
    public rx.c e(th3 th3Var, String str, String str2, String str3) {
        cr3.f(th3Var, "engine");
        rx.c c = th3.a.c(th3Var, "videos", this.b, str2, str, str3, this.c, null);
        cr3.e(c, "query(\n          engine,…ion, from, null\n        )");
        return c;
    }

    @Override // o.wf3
    public void f(List list, boolean z, boolean z2, int i) {
        cr3.f(list, "cards");
        this.d.c(list, z, z2, i);
    }

    @Override // o.wf3
    public List g(List list, boolean z) {
        return wf3.a.b(this, list, z);
    }

    @Override // o.wf3
    public void d(boolean z) {
    }
}
