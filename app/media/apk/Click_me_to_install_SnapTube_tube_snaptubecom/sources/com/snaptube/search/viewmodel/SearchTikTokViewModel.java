package com.snaptube.search.viewmodel;

import android.content.Intent;
import android.net.Uri;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.configs.Config;
import com.snaptube.search.SearchResult;
import com.snaptube.search.api.tiktok.TiktokSearch;
import com.snaptube.search.viewmodel.SearchTikTokViewModel;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.proto.Channel;
import com.wandoujia.em.common.proto.Picture;
import com.wandoujia.em.common.proto.Thumbnail;
import com.wandoujia.em.common.proto.Video;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.gt8;
import o.k07;
import o.pu2;
import o.rz3;
import o.vu2;
import o.yp3;
import org.json.JSONObject;
import rx.c;
/* loaded from: classes4.dex */
public final class SearchTikTokViewModel extends gt8 {
    public final TiktokSearch a = new TiktokSearch();
    public String b = "";
    public final String c = V();

    /* JADX INFO: Access modifiers changed from: private */
    public static final ListPageResponse Z(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (ListPageResponse) vu2Var.invoke(obj);
    }

    public final Card N(Channel channel) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(channel.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20026).stringValue(T(channel.getPicture())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20036).stringValue(channel.getVideoCountText()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20024).stringValue(channel.getAuthor()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20059).stringValue(channel.getUrl()).build());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(channel.getUrl()));
        intent.putExtra(IntentUtil.POS, "search_tiktok");
        Card build = new Card.Builder().cardId(2047).annotation(arrayList).action(yp3.a(intent)).build();
        cr3.e(build, "Builder()\n      .cardId(…t.toUri())\n      .build()");
        return build;
    }

    public final Card S(Video video, String str) {
        String T;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(video.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20018).stringValue(video.getDownloadUrl()).build());
        CardAnnotation.Builder annotationId = new CardAnnotation.Builder().annotationId(20002);
        Thumbnail thumbnail = video.getThumbnail();
        if (thumbnail == null || (T = thumbnail.getUrl()) == null) {
            T = T(video.getPictures());
        }
        arrayList.add(annotationId.stringValue(T).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20102).longValue(video.getPlayCount()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20136).stringValue(video.getClickUrl()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20008).stringValue(k07.e.i(video)).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20041).stringValue(video.getViewCountText()).build());
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(video.getClickUrl()).buildUpon().appendQueryParameter("url", video.getClickUrl()).appendQueryParameter("query", str).appendQueryParameter("query_from", this.b).build());
        intent.putExtra(IntentUtil.POS, "search");
        intent.putExtra(IntentUtil.VIDEO_TITLE, video.getTitle());
        Long playCount = video.getPlayCount();
        cr3.e(playCount, "video.playCount");
        intent.putExtra("play_count", playCount.longValue());
        Card build = new Card.Builder().cardId(2048).annotation(arrayList).action(yp3.a(intent)).build();
        cr3.e(build, "Builder()\n      .cardId(…t.toUri())\n      .build()");
        return build;
    }

    public final String T(Picture picture) {
        List<String> list;
        if (picture == null || (list = picture.getLargesList()) == null) {
            if (picture != null) {
                list = picture.getMiddlesList();
            } else {
                list = null;
            }
            if (list == null) {
                if (picture != null) {
                    list = picture.getSmallsList();
                } else {
                    list = null;
                }
            }
        }
        if (list == null) {
            return null;
        }
        return (String) CollectionsKt___CollectionsKt.a0(list);
    }

    public final String V() {
        String a = rz3.a();
        cr3.e(a, "language");
        if (!StringsKt__StringsKt.R(a, "-", false, 2, null)) {
            String C = Config.C();
            return a + "-" + C;
        }
        return a;
    }

    public final boolean W(String str) {
        boolean z = false;
        if (str == null) {
            return false;
        }
        String string = new JSONObject(str).getString("offset");
        return !((string == null || string.length() == 0) ? true : true);
    }

    public final c X(final String str, String str2) {
        c d;
        String str3 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
        if (str2 != null && str2.length() != 0) {
            JSONObject jSONObject = new JSONObject(str2);
            TiktokSearch tiktokSearch = this.a;
            String optString = jSONObject.optString("offset");
            if (optString != null) {
                str3 = optString;
            }
            String optString2 = jSONObject.optString("search_id");
            cr3.e(optString2, "jsonObject.optString(Tik…quest.SEARCH_ID_JSON_KEY)");
            d = tiktokSearch.d(str, str3, optString2, this.c);
        } else {
            TiktokSearch tiktokSearch2 = this.a;
            if (str2 == null) {
                str2 = MBridgeConstans.ENDCARD_URL_TYPE_PL;
            }
            d = tiktokSearch2.d(str, str2, "", this.c);
        }
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.search.viewmodel.SearchTikTokViewModel$requestSearch$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public final ListPageResponse invoke(SearchResult searchResult) {
                boolean W;
                Card S;
                Card N;
                ArrayList arrayList = new ArrayList();
                List<SearchResult.Entity> entities = searchResult.getEntities();
                if (entities != null) {
                    SearchTikTokViewModel searchTikTokViewModel = SearchTikTokViewModel.this;
                    String str4 = str;
                    for (SearchResult.Entity entity : entities) {
                        Channel channel = entity.getChannel();
                        if (channel != null) {
                            cr3.e(channel, "channel");
                            N = searchTikTokViewModel.N(channel);
                            arrayList.add(N);
                        }
                        Video video = entity.getVideo();
                        if (video != null) {
                            cr3.e(video, "video");
                            S = searchTikTokViewModel.S(video, str4);
                            arrayList.add(S);
                        }
                    }
                }
                ListPageResponse.Builder clear = new ListPageResponse.Builder().card(arrayList).clear(Boolean.TRUE);
                HashMap hashMap = new HashMap();
                W = SearchTikTokViewModel.this.W(searchResult.getNextOffset());
                hashMap.put("has_next_page", Boolean.valueOf(W));
                return clear.recommendExtra(hashMap).nextOffset(searchResult.getNextOffset()).build();
            }
        };
        c S = d.S(new pu2() { // from class: o.g07
            @Override // o.pu2
            public final Object call(Object obj) {
                ListPageResponse Z;
                Z = SearchTikTokViewModel.Z(vu2.this, obj);
                return Z;
            }
        });
        cr3.e(S, "fun requestSearch(keywor…       .build()\n    }\n  }");
        return S;
    }

    public final void b0(String str) {
        this.b = str;
    }
}
