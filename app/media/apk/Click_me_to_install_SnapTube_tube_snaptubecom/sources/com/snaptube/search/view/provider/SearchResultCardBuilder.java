package com.snaptube.search.view.provider;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.search.SearchConst$SearchType;
import com.snaptube.premium.search.SearchConst$YoutubeContentType;
import com.snaptube.search.view.SearchResultListFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.proto.Album2;
import com.wandoujia.em.common.proto.AlbumList2;
import com.wandoujia.em.common.proto.Channel;
import com.wandoujia.em.common.proto.HeroMix;
import com.wandoujia.em.common.proto.HorizontalList;
import com.wandoujia.em.common.proto.Mix;
import com.wandoujia.em.common.proto.Picture;
import com.wandoujia.em.common.proto.PlayInfo;
import com.wandoujia.em.common.proto.PlayList;
import com.wandoujia.em.common.proto.PlaylistRichHeader;
import com.wandoujia.em.common.proto.ReelShelf;
import com.wandoujia.em.common.proto.RichHeader;
import com.wandoujia.em.common.proto.SearchRecommend;
import com.wandoujia.em.common.proto.Shelf;
import com.wandoujia.em.common.proto.SingleHeroMix;
import com.wandoujia.em.common.proto.SubscribeButton;
import com.wandoujia.em.common.proto.Video;
import com.wandoujia.em.common.proto.VideoEpisode;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.VideoCardData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt__StringsKt;
import o.ah5;
import o.b03;
import o.cr3;
import o.dq7;
import o.e08;
import o.ei0;
import o.em8;
import o.gb9;
import o.gf;
import o.gm8;
import o.hb9;
import o.nf1;
import o.wq7;
import o.zp7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class SearchResultCardBuilder {
    public static final a h = new a(null);
    public final Context a;
    public final String b;
    public final String c;
    public final String d;
    public final Card e = new Card.Builder().cardId(-1).build();
    public final b03 f = new b03();
    public final List g = gf.a.a();

    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0006HÆ\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/snaptube/search/view/provider/SearchResultCardBuilder$AdultSite;", "Ljava/io/Serializable;", "title", "", "url", "drawable", "", "(Ljava/lang/String;Ljava/lang/String;I)V", "getDrawable", "()I", "getTitle", "()Ljava/lang/String;", "getUrl", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class AdultSite implements Serializable {
        private final int drawable;
        @NotNull
        private final String title;
        @NotNull
        private final String url;

        public AdultSite(@NotNull String str, @NotNull String str2, int i) {
            cr3.f(str, "title");
            cr3.f(str2, "url");
            this.title = str;
            this.url = str2;
            this.drawable = i;
        }

        public static /* synthetic */ AdultSite copy$default(AdultSite adultSite, String str, String str2, int i, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = adultSite.title;
            }
            if ((i2 & 2) != 0) {
                str2 = adultSite.url;
            }
            if ((i2 & 4) != 0) {
                i = adultSite.drawable;
            }
            return adultSite.copy(str, str2, i);
        }

        @NotNull
        public final String component1() {
            return this.title;
        }

        @NotNull
        public final String component2() {
            return this.url;
        }

        public final int component3() {
            return this.drawable;
        }

        @NotNull
        public final AdultSite copy(@NotNull String str, @NotNull String str2, int i) {
            cr3.f(str, "title");
            cr3.f(str2, "url");
            return new AdultSite(str, str2, i);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AdultSite) {
                AdultSite adultSite = (AdultSite) obj;
                return cr3.a(this.title, adultSite.title) && cr3.a(this.url, adultSite.url) && this.drawable == adultSite.drawable;
            }
            return false;
        }

        public final int getDrawable() {
            return this.drawable;
        }

        @NotNull
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.url.hashCode()) * 31) + this.drawable;
        }

        @NotNull
        public String toString() {
            String str = this.title;
            String str2 = this.url;
            int i = this.drawable;
            return "AdultSite(title=" + str + ", url=" + str2 + ", drawable=" + i + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final String a(Picture picture) {
            List<String> list;
            String str;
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
            if (list != null) {
                str = (String) CollectionsKt___CollectionsKt.a0(list);
            } else {
                str = null;
            }
            if (str != null && StringsKt__StringsKt.R(str, "ytimg.com", false, 2, null)) {
                return StringsKt__StringsKt.U0(str, "?", null, 2, null);
            }
            return str;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public SearchResultCardBuilder(Context context, String str, String str2, String str3) {
        this.a = context;
        this.b = str;
        this.c = str2;
        this.d = str3;
    }

    public static /* synthetic */ Card w(SearchResultCardBuilder searchResultCardBuilder, Video video, String str, String str2, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = null;
        }
        if ((i2 & 8) != 0) {
            i = 9;
        }
        return searchResultCardBuilder.v(video, str, str2, i);
    }

    public final String A(PlayList playList, String str) {
        String uri = new Intent(str, Uri.parse("https://snaptubeapp.com").buildUpon().path("/list/youtube/playlist").appendQueryParameter("url", playList.getPlayListId()).build()).toUri(1);
        cr3.e(uri, "Intent(action, uri).toUr…Intent.URI_INTENT_SCHEME)");
        return uri;
    }

    public final String B(Video video) {
        if (video != null && video.getVideoEpisodesList() != null && video.getVideoEpisodesList().get(0) != null && video.getVideoEpisodesList().get(0).getPlayInfosList() != null) {
            String provider = video.getVideoEpisodesList().get(0).getPlayInfosList().get(0).getProvider();
            cr3.e(provider, "{\n      v.videoEpisodesL…fosList[0].provider\n    }");
            return provider;
        }
        return "";
    }

    public final String C(PlayList playList) {
        String videoKeyUrl;
        String str;
        if (TextUtils.isEmpty(playList.getVideoKeyUrl())) {
            videoKeyUrl = playList.getPlayListId();
            str = "p.playListId";
        } else {
            videoKeyUrl = playList.getVideoKeyUrl();
            str = "p.videoKeyUrl";
        }
        cr3.e(videoKeyUrl, str);
        return videoKeyUrl;
    }

    public final String D(Video video) {
        long longValue;
        String str = "";
        if (video == null) {
            return "";
        }
        String x = x(video);
        Long playCount = video.getPlayCount();
        if (playCount == null) {
            longValue = 0;
        } else {
            longValue = playCount.longValue();
        }
        if (longValue != 0) {
            zp7 zp7Var = zp7.a;
            String quantityString = PhoenixApplication.y().getResources().getQuantityString(R.plurals.view_count, (int) longValue);
            cr3.e(quantityString, "getAppContext().resource…, videoPlayCount.toInt())");
            str = String.format(quantityString, Arrays.copyOf(new Object[]{em8.a(longValue)}, 1));
            cr3.e(str, "format(...)");
        }
        if (str.length() != 0) {
            if (x.length() == 0) {
                return str;
            }
            zp7 zp7Var2 = zp7.a;
            String format = String.format("%s · %s", Arrays.copyOf(new Object[]{x, str}, 2));
            cr3.e(format, "format(...)");
            return format;
        }
        return x;
    }

    public final int E(SubscribeButton subscribeButton) {
        if (subscribeButton != null) {
            return cr3.a(subscribeButton.getSubscribed(), Boolean.TRUE) ? 1 : 0;
        }
        return 0;
    }

    public final String F(PlayList playList) {
        return "";
    }

    public final String G(Object obj) {
        if (obj != null) {
            return this.f.x(obj);
        }
        return "";
    }

    public final Intent a(String str, String str2, int i, String str3) {
        Intent intent = new Intent(str3);
        intent.setData(Uri.parse("https://snaptubeapp.com").buildUpon().path("/list/youtube/playlist").appendQueryParameter("url", str).build());
        intent.putExtra("title", str2);
        intent.putExtra("phoenix.intent.extra.CONTENT_TYPE", SearchConst$YoutubeContentType.PLAYLIST.getTypeName());
        intent.putExtra("phoenix.intent.extra.SEARCH_QUERY", this.b);
        intent.putExtra("query_from", this.c);
        intent.putExtra(IntentUtil.POS, this.d);
        intent.putExtra("list_size", i);
        return intent;
    }

    public final Intent b(String str, String str2, String str3) {
        Intent intent = new Intent("snaptube.intent.action.OPEN_WEBVIEW");
        intent.setData(Uri.parse(str));
        intent.putExtra(IntentUtil.POS, str2);
        intent.putExtra("title", str3);
        return intent;
    }

    public final Card c(String str, String str2, int i, String str3) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(str).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20018).stringValue(str2).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(10).intValue(Integer.valueOf(i)).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        Card build = new Card.Builder().cardId(2042).annotation(arrayList).action(SearchResultListFragment.u5(b(str2, str3, str))).build();
        cr3.e(build, "Builder()\n      .cardId(…, title)))\n      .build()");
        return build;
    }

    public final Card d(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        List<AdultSite> arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (AdultSite adultSite : this.g) {
            if (wq7.x(adultSite.getTitle(), str, true)) {
                arrayList.add(adultSite);
            } else {
                arrayList2.add(adultSite);
            }
        }
        if (!arrayList.isEmpty()) {
            arrayList.addAll(arrayList2);
        }
        if (arrayList.isEmpty()) {
            String string = PhoenixApplication.B().getString(R.string.porn_text);
            cr3.e(string, "getInstance().getString(R.string.porn_text)");
            String e = e08.e(str);
            if (new Regex("\\b" + e + "\\b", RegexOption.IGNORE_CASE).containsMatchIn(string)) {
                arrayList = this.g;
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList3 = new ArrayList();
        for (AdultSite adultSite2 : arrayList) {
            arrayList3.add(c(adultSite2.getTitle(), adultSite2.getUrl(), adultSite2.getDrawable(), this.d));
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(new CardAnnotation.Builder().annotationId(20005).stringValue(PhoenixApplication.B().getString(R.string.browser_planb)).build());
        arrayList4.add(new CardAnnotation.Builder().annotationId(20051).stringValue(str).build());
        return new Card.Builder().cardId(2041).annotation(arrayList4).subcard(arrayList3).build();
    }

    public final Card e(Album2 album2) {
        String url;
        Intent intent;
        Intent intent2;
        String playlistId;
        if (album2 == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        String url2 = album2.getUrl();
        if (url2 != null && url2.length() != 0 && (playlistId = album2.getPlaylistId()) != null && playlistId.length() != 0) {
            url = Uri.parse(album2.getUrl()).buildUpon().query(null).appendQueryParameter("list", album2.getPlaylistId()).toString();
        } else {
            url = album2.getUrl();
        }
        String title = album2.getTitle();
        String y = y(album2.getThumbnail());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(title).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20002).stringValue(y).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        if (hb9.p(PhoenixApplication.y())) {
            Intent a2 = a(url, title, 0, "snaptube.intent.action.DOWNLOAD_ALL");
            arrayList.add(new CardAnnotation.Builder().annotationId(30006).action(SearchResultListFragment.u5(a2)).build());
            Intent a3 = a(url, title, 0, "snaptube.intent.action.LISTEN_ALL");
            arrayList.add(new CardAnnotation.Builder().annotationId(30010).action(SearchResultListFragment.u5(a3)).build());
            intent = a2;
            intent2 = a3;
        } else {
            intent = null;
            intent2 = null;
        }
        Intent q = q(url, title, h.a(album2.getThumbnail()), intent, intent2);
        if (q != null) {
            q.putExtra("playlistUrl", url);
        }
        if (q != null) {
            q.putExtra(IntentUtil.COVER_URL, y);
        }
        Card build = new Card.Builder().cardId(2031).annotation(arrayList).action(SearchResultListFragment.u5(q)).build();
        cr3.e(build, "Builder()\n      .cardId(…i(intent))\n      .build()");
        return build;
    }

    public final Card f(AlbumList2 albumList2) {
        if (albumList2 == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(20005).stringValue(albumList2.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        ArrayList arrayList2 = new ArrayList();
        List<Album2> itemsList = albumList2.getItemsList();
        if (itemsList != null && !itemsList.isEmpty()) {
            List<Album2> itemsList2 = albumList2.getItemsList();
            cr3.c(itemsList2);
            for (Album2 album2 : itemsList2) {
                arrayList2.add(e(album2));
            }
        }
        Card build = new Card.Builder().cardId(2030).annotation(arrayList).subcard(arrayList2).build();
        cr3.e(build, "Builder()\n      .cardId(…(subCards)\n      .build()");
        return build;
    }

    public final Card g(HorizontalList horizontalList) {
        if (horizontalList == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(20005).stringValue(horizontalList.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        ArrayList arrayList2 = new ArrayList();
        List<SearchRecommend> cardsList = horizontalList.getCardsList();
        if (cardsList != null && !cardsList.isEmpty()) {
            List<SearchRecommend> cardsList2 = horizontalList.getCardsList();
            cr3.c(cardsList2);
            for (SearchRecommend searchRecommend : cardsList2) {
                arrayList2.add(h(searchRecommend));
            }
        }
        Card build = new Card.Builder().cardId(2036).annotation(arrayList).subcard(arrayList2).build();
        cr3.e(build, "Builder()\n      .cardId(…(subCards)\n      .build()");
        return build;
    }

    public final Card h(SearchRecommend searchRecommend) {
        if (searchRecommend == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        searchRecommend.getUrl();
        String query = searchRecommend.getQuery();
        String a2 = h.a(searchRecommend.getThumbnail());
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(query).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20002).stringValue(a2).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(query).build());
        Context context = this.a;
        String typeKey = SearchConst$SearchType.VIDEO.getTypeKey();
        String str = this.d;
        Card build = new Card.Builder().cardId(2037).annotation(arrayList).action(SearchResultListFragment.u5(NavigationManager.p(context, query, query, typeKey, str, null, str, null))).build();
        cr3.e(build, "Builder()\n      .cardId(…i(intent))\n      .build()");
        return build;
    }

    public final Intent i(Video video, String str, String str2, String str3, String str4) {
        String str5;
        Integer num;
        int intValue;
        int intValue2;
        if (gb9.i(video.getDownloadUrl())) {
            Thumbnail.ThumbnailBuilder builder = Thumbnail.builder();
            com.wandoujia.em.common.proto.Thumbnail thumbnail = video.getThumbnail();
            Integer num2 = null;
            if (thumbnail != null) {
                str5 = thumbnail.getUrl();
            } else {
                str5 = null;
            }
            Thumbnail.ThumbnailBuilder url = builder.url(str5);
            com.wandoujia.em.common.proto.Thumbnail thumbnail2 = video.getThumbnail();
            if (thumbnail2 != null) {
                num = thumbnail2.getWidth();
            } else {
                num = null;
            }
            if (num == null) {
                intValue = 1080;
            } else {
                intValue = num.intValue();
            }
            Thumbnail.ThumbnailBuilder width = url.width(intValue);
            com.wandoujia.em.common.proto.Thumbnail thumbnail3 = video.getThumbnail();
            if (thumbnail3 != null) {
                num2 = thumbnail3.getHeight();
            }
            if (num2 == null) {
                intValue2 = 1920;
            } else {
                intValue2 = num2.intValue();
            }
            Thumbnail build = width.height(intValue2).build();
            String title = video.getTitle();
            String f = gb9.f(str4);
            cr3.e(f, "getYoutubeIdFromUrl(pageUrl)");
            if (str2 == null) {
                str2 = "";
            }
            Intent d = gm8.d(str4, title, build, f, str2);
            d.putExtra("query", str);
            d.putExtra("query_from", this.c);
            return d;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.addFlags(67108864);
        intent.putExtra("auto_download", false);
        intent.putExtra(IntentUtil.COVER_URL, h.a(video.getPictures()));
        intent.putExtra(IntentUtil.POS, str2);
        intent.setData(Uri.parse("https://www.snaptubeapp.com/watch?").buildUpon().appendQueryParameter("url", str4).appendQueryParameter("query", str).appendQueryParameter("query_from", this.c).build());
        intent.putExtra(IntentUtil.VIDEO_TITLE, video.getTitle());
        Long playCount = video.getPlayCount();
        cr3.e(playCount, "video.playCount");
        intent.putExtra("play_count", playCount.longValue());
        intent.putExtra("subtitle", str3);
        return intent;
    }

    public final Card j(Channel channel) {
        if (channel == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(channel.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20026).stringValue(h.a(channel.getPicture())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20008).stringValue(channel.getSubscriberCountText()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20036).stringValue(channel.getVideoCountText()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20040).intValue(Integer.valueOf(E(channel.getSubscribeButton()))).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20055).stringValue(G(channel.getSubscribeButton())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20024).stringValue(G(channel.getAuthor())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20059).stringValue(G(channel.getUrl())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        Card build = new Card.Builder().cardId(2034).annotation(arrayList).action(SearchResultListFragment.u5(l(channel.getUrl(), this.d, channel.getTitle()))).build();
        cr3.e(build, "Builder()\n      .cardId(…i(intent))\n      .build()");
        return build;
    }

    public final Card k(RichHeader richHeader) {
        if (richHeader == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(20026).stringValue(h.a(richHeader.getAvatar())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(richHeader.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20008).stringValue(richHeader.getSubtitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20040).intValue(Integer.valueOf(E(richHeader.getSubscribeButton()))).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20055).stringValue(G(richHeader.getSubscribeButton())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20024).stringValue(G(richHeader.getTitle())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20059).stringValue(G(richHeader.getUrl())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        Card build = new Card.Builder().cardId(2033).annotation(arrayList).action(SearchResultListFragment.u5(l(richHeader.getUrl(), this.d, richHeader.getTitle()))).build();
        cr3.e(build, "Builder()\n      .cardId(…i(intent))\n      .build()");
        return build;
    }

    public final Intent l(String str, String str2, String str3) {
        Intent intent = new Intent();
        if (str != null && !wq7.w(str, "/featured", false, 2, null)) {
            str = str + "/featured";
        }
        intent.setData(Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath("/tab/youtube/channel").appendQueryParameter("url", str).build());
        intent.putExtra(IntentUtil.POS, str2);
        intent.putExtra("title", str3);
        return intent;
    }

    public final Card m(HeroMix heroMix) {
        if (heroMix == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(heroMix.getCallToActionButton()).build());
        CardAnnotation.Builder annotationId = new CardAnnotation.Builder().annotationId(20098);
        a aVar = h;
        arrayList.add(annotationId.stringValue(aVar.a(heroMix.getLeftThumbnail())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20099).stringValue(aVar.a(heroMix.getTopRightThumbnail())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20100).stringValue(aVar.a(heroMix.getBottomRightThumbnail())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        String url = heroMix.getUrl();
        String callToActionButton = heroMix.getCallToActionButton();
        String a2 = aVar.a(heroMix.getLeftThumbnail());
        Intent o2 = o(url, callToActionButton, heroMix.getVideoId(), "youtube_search_all_hero_mix");
        if (o2 != null) {
            o2.putExtra("playlistUrl", url);
        }
        if (o2 != null) {
            o2.putExtra(IntentUtil.COVER_URL, a2);
        }
        Card k = ei0.x().w(2032).a(SearchResultListFragment.u5(o2)).j(arrayList).k();
        cr3.e(k, "builder.build()");
        return k;
    }

    public final Card n(Mix mix) {
        if (mix == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        String url = mix.getUrl();
        String title = mix.getTitle();
        String videoCountText = mix.getVideoCountText();
        String a2 = h.a(mix.getPicture());
        String subtitle = mix.getSubtitle();
        Intent o2 = o(url, title, mix.getVideoId(), this.d);
        if (o2 != null) {
            o2.putExtra("playlistUrl", url);
        }
        if (o2 != null) {
            o2.putExtra(IntentUtil.COVER_URL, a2);
        }
        ei0 g = ei0.x().w(2035).a(SearchResultListFragment.u5(o2)).g(Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE, title).g(20002, a2).g(20036, videoCountText).g(20003, subtitle).e(10, R.drawable.ic_playlist_video).g(20051, this.b).g(20105, this.c);
        if (hb9.p(PhoenixApplication.y())) {
            g.c(30006, SearchResultListFragment.u5(a(url, title, 0, "snaptube.intent.action.DOWNLOAD_ALL")));
        }
        Card k = g.k();
        cr3.e(k, "builder.build()");
        return k;
    }

    public final Intent o(String str, String str2, String str3, String str4) {
        Uri.Builder appendQueryParameter = Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath("watch").appendQueryParameter("url", str);
        if (!TextUtils.isEmpty(str3)) {
            appendQueryParameter.appendQueryParameter(IntentUtil.KEY_SNAPTUBE_VIDEO_ID, str3);
        }
        Intent intent = new Intent();
        intent.setData(appendQueryParameter.build());
        intent.putExtra(IntentUtil.VIDEO_TITLE, str2);
        intent.putExtra(IntentUtil.POS, str4);
        intent.putExtra(IntentUtil.SERVER_TAG, str4);
        return intent;
    }

    public final Card p(PlayList playList) {
        String str;
        Intent intent;
        Intent intent2;
        if (playList == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        CardAnnotation.Builder annotationId = new CardAnnotation.Builder().annotationId(20002);
        a aVar = h;
        arrayList.add(annotationId.stringValue(aVar.a(playList.getPicture())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(playList.getTitle()).build());
        CardAnnotation.Builder annotationId2 = new CardAnnotation.Builder().annotationId(20036);
        Integer videoCount = playList.getVideoCount();
        if (videoCount != null) {
            str = String.valueOf(videoCount);
        } else {
            str = null;
        }
        arrayList.add(annotationId2.stringValue(str).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20008).stringValue(F(playList)).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(10).intValue(Integer.valueOf((int) R.drawable.ic_playlist_video)).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20003).stringValue(playList.getAuthor()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20018).stringValue(C(playList)).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(30008).action(A(playList, "snaptube.intent.action.SHARE")).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        if (hb9.p(PhoenixApplication.y())) {
            String playListId = playList.getPlayListId();
            String title = playList.getTitle();
            Integer videoCount2 = playList.getVideoCount();
            cr3.e(videoCount2, "playlist.videoCount");
            Intent a2 = a(playListId, title, videoCount2.intValue(), "snaptube.intent.action.DOWNLOAD_ALL");
            arrayList.add(new CardAnnotation.Builder().annotationId(30006).action(SearchResultListFragment.u5(a2)).build());
            String playListId2 = playList.getPlayListId();
            String title2 = playList.getTitle();
            Integer videoCount3 = playList.getVideoCount();
            cr3.e(videoCount3, "playlist.videoCount");
            Intent a3 = a(playListId2, title2, videoCount3.intValue(), "snaptube.intent.action.LISTEN_ALL");
            arrayList.add(new CardAnnotation.Builder().annotationId(30010).action(SearchResultListFragment.u5(a3)).build());
            intent2 = a3;
            intent = a2;
        } else {
            intent = null;
            intent2 = null;
        }
        Card build = new Card.Builder().cardId(10).annotation(arrayList).action(SearchResultListFragment.u5(q(playList.getPlayListId(), playList.getTitle(), aVar.a(playList.getPicture()), intent, intent2))).build();
        cr3.e(build, "Builder()\n      .cardId(…i(intent))\n      .build()");
        return build;
    }

    public final Intent q(String str, String str2, String str3, Intent intent, Intent intent2) {
        Intent intent3 = new Intent("snaptube.intent.action.SEARCH");
        intent3.addFlags(67108864);
        intent3.setData(Uri.parse("https://www.snaptubeapp.com").buildUpon().path("list/youtube/playlist").appendQueryParameter("url", str).build());
        intent3.putExtra("title", str2);
        intent3.putExtra("phoenix.intent.extra.CONTENT_TYPE", SearchConst$YoutubeContentType.PLAYLIST.getTypeName());
        intent3.putExtra("phoenix.intent.extra.SEARCH_QUERY", this.b);
        intent3.putExtra("query_from", this.c);
        intent3.putExtra(IntentUtil.POS, this.d);
        if (str3 != null && str3.length() != 0) {
            intent3.putExtra("phoenix.intent.extra.COVER", str3);
        }
        if (intent != null) {
            intent3.putExtra("snaptube.intent.action.DOWNLOAD_ALL", intent.toUri(1));
        }
        if (intent2 != null) {
            intent3.putExtra("snaptube.intent.action.LISTEN_ALL", intent2.toUri(1));
        }
        return intent3;
    }

    public final Card r(PlaylistRichHeader playlistRichHeader) {
        String videoCountText;
        Intent intent;
        Intent intent2;
        if (playlistRichHeader == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(playlistRichHeader.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(10).intValue(Integer.valueOf((int) R.drawable.ic_playlist_video)).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20002).stringValue(y(playlistRichHeader.getThumbnail())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20003).stringValue(playlistRichHeader.getSubtitle()).build());
        String videoCountText2 = playlistRichHeader.getVideoCountText();
        cr3.e(videoCountText2, "playlistRichHeader.videoCountText");
        if (dq7.b(videoCountText2) >= 10) {
            videoCountText = "10+";
        } else {
            videoCountText = playlistRichHeader.getVideoCountText();
        }
        arrayList.add(new CardAnnotation.Builder().annotationId(20036).stringValue(videoCountText).build());
        if (hb9.p(PhoenixApplication.y())) {
            Intent a2 = a(playlistRichHeader.getUrl(), playlistRichHeader.getTitle(), 0, "snaptube.intent.action.DOWNLOAD_ALL");
            arrayList.add(new CardAnnotation.Builder().annotationId(30006).action(SearchResultListFragment.u5(a2)).build());
            Intent a3 = a(playlistRichHeader.getUrl(), playlistRichHeader.getTitle(), 0, "snaptube.intent.action.LISTEN_ALL");
            arrayList.add(new CardAnnotation.Builder().annotationId(30010).action(SearchResultListFragment.u5(a3)).build());
            intent = a2;
            intent2 = a3;
        } else {
            intent = null;
            intent2 = null;
        }
        Card build = new Card.Builder().cardId(2039).annotation(arrayList).action(SearchResultListFragment.u5(q(playlistRichHeader.getUrl(), playlistRichHeader.getTitle(), null, intent, intent2))).build();
        cr3.e(build, "Builder()\n      .cardId(…i(intent))\n      .build()");
        return build;
    }

    public final Card s(ReelShelf reelShelf, String str) {
        if (reelShelf == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(reelShelf.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        ArrayList arrayList2 = new ArrayList();
        List<Video> itemsList = reelShelf.getItemsList();
        if (itemsList != null && !itemsList.isEmpty()) {
            List<Video> itemsList2 = reelShelf.getItemsList();
            cr3.c(itemsList2);
            for (Video video : itemsList2) {
                arrayList2.add(v(video, str, reelShelf.getTitle(), 1209));
            }
        }
        Card build = new Card.Builder().cardId(2044).annotation(arrayList).subcard(arrayList2).build();
        cr3.e(build, "Builder()\n      .cardId(…(subCards)\n      .build()");
        return build;
    }

    public final Card t(Shelf shelf, String str) {
        if (shelf == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(shelf.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        ArrayList arrayList2 = new ArrayList();
        List<Video> itemsList = shelf.getItemsList();
        if (itemsList != null && !itemsList.isEmpty()) {
            List<Video> itemsList2 = shelf.getItemsList();
            cr3.c(itemsList2);
            for (Video video : itemsList2) {
                arrayList2.add(w(this, video, str, shelf.getTitle(), 0, 8, null));
            }
        }
        Card build = new Card.Builder().cardId(2029).annotation(arrayList).subcard(arrayList2).build();
        cr3.e(build, "Builder()\n      .cardId(…(subCards)\n      .build()");
        return build;
    }

    public final Card u(SingleHeroMix singleHeroMix) {
        if (singleHeroMix == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(singleHeroMix.getCallToActionButton()).build());
        CardAnnotation.Builder annotationId = new CardAnnotation.Builder().annotationId(20002);
        a aVar = h;
        arrayList.add(annotationId.stringValue(aVar.a(singleHeroMix.getThumbnail())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20135).stringValue(y(singleHeroMix.getThumbnail())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        String url = singleHeroMix.getUrl();
        String callToActionButton = singleHeroMix.getCallToActionButton();
        String a2 = aVar.a(singleHeroMix.getThumbnail());
        Intent o2 = o(url, callToActionButton, singleHeroMix.getVideoId(), "youtube_search_all_hero_mix");
        if (o2 != null) {
            o2.putExtra("playlistUrl", url);
        }
        if (o2 != null) {
            o2.putExtra(IntentUtil.COVER_URL, a2);
        }
        Card k = ei0.x().w(2038).a(SearchResultListFragment.u5(o2)).j(arrayList).k();
        cr3.e(k, "builder.build()");
        return k;
    }

    public final Card v(Video video, String str, String str2, int i) {
        String z;
        Intent intent;
        String a2;
        if (video == null) {
            Card card = this.e;
            cr3.e(card, "emptyCard");
            return card;
        }
        ArrayList arrayList = new ArrayList();
        CardAnnotation.Builder annotationId = new CardAnnotation.Builder().annotationId(20002);
        a aVar = h;
        arrayList.add(annotationId.stringValue(aVar.a(video.getPictures())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20004).stringValue(x(video)).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)).stringValue(video.getTitle()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20008).stringValue(D(video)).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20003).stringValue(B(video)).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20131).stringValue(B(video)).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20018).stringValue(video.getDownloadUrl()).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(9).stringValue(video.getId() == null ? "" : String.valueOf(video.getId())).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20051).stringValue(this.b).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20105).stringValue(this.c).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20052).stringValue(str).build());
        arrayList.add(new CardAnnotation.Builder().annotationId(20102).longValue(video.getPlayCount()).build());
        if (gb9.i(video.getDownloadUrl())) {
            z = video.getDownloadUrl();
        } else {
            z = z(video);
        }
        VideoCardData videoCardData = null;
        if (i == 1209) {
            arrayList.add(new CardAnnotation.Builder().annotationId(20041).stringValue(video.getViewCountText()).build());
            CardAnnotation.Builder annotationId2 = new CardAnnotation.Builder().annotationId(20002);
            com.wandoujia.em.common.proto.Thumbnail thumbnail = video.getThumbnail();
            if (thumbnail == null || (a2 = thumbnail.getUrl()) == null) {
                a2 = aVar.a(video.getPictures());
            }
            arrayList.add(annotationId2.stringValue(a2).build());
            CardAnnotation.Builder annotationId3 = new CardAnnotation.Builder().annotationId(10006);
            com.wandoujia.em.common.proto.Thumbnail thumbnail2 = video.getThumbnail();
            Integer width = thumbnail2 != null ? thumbnail2.getWidth() : null;
            arrayList.add(annotationId3.intValue(Integer.valueOf(width == null ? 1080 : width.intValue())).build());
            CardAnnotation.Builder annotationId4 = new CardAnnotation.Builder().annotationId(10007);
            com.wandoujia.em.common.proto.Thumbnail thumbnail3 = video.getThumbnail();
            Integer height = thumbnail3 != null ? thumbnail3.getHeight() : null;
            arrayList.add(annotationId4.intValue(Integer.valueOf(height == null ? 1920 : height.intValue())).build());
            VideoDetailInfo videoDetailInfo = new VideoDetailInfo();
            com.wandoujia.em.common.proto.Thumbnail thumbnail4 = video.getThumbnail();
            videoDetailInfo.q = thumbnail4 != null ? thumbnail4.getUrl() : null;
            videoDetailInfo.l = video.getTitle();
            videoDetailInfo.b = hb9.H(video.getDownloadUrl());
            videoDetailInfo.n = video.getDownloadUrl();
            videoDetailInfo.P = this.b;
            videoDetailInfo.Q = this.c;
            videoCardData = new VideoCardData(videoDetailInfo);
        }
        VideoCardData videoCardData2 = videoCardData;
        String str3 = this.b;
        String str4 = this.d;
        cr3.e(z, "pageUrl");
        Intent i2 = i(video, str3, str4, str2, z);
        if (!hb9.B(z) || hb9.p(PhoenixApplication.y())) {
            if (ah5.b()) {
                String stringExtra = i2.getStringExtra(IntentUtil.POS);
                intent = new Intent("snaptube.intent.action.DOWNLOAD");
                intent.putExtra(IntentUtil.POS, stringExtra);
                intent.setData(Uri.parse(SearchResultListFragment.u5(i2)));
            } else {
                intent = new Intent(i2);
                intent.putExtra("auto_download", true);
            }
            arrayList.add(new CardAnnotation.Builder().annotationId(Integer.valueOf((int) Sdk.SDKError.Reason.AD_PUBLISHER_MISMATCH_VALUE)).action(SearchResultListFragment.u5(intent)).build());
        }
        Card build = new Card.Builder().cardId(Integer.valueOf(i)).setCardData(videoCardData2).annotation(arrayList).action(SearchResultListFragment.u5(i2)).build();
        cr3.e(build, "Builder()\n      .cardId(…rdIntent))\n      .build()");
        return build;
    }

    public final String x(Video video) {
        String str;
        List<VideoEpisode> videoEpisodesList;
        VideoEpisode videoEpisode;
        if (video != null && (videoEpisodesList = video.getVideoEpisodesList()) != null && (videoEpisode = (VideoEpisode) CollectionsKt___CollectionsKt.a0(videoEpisodesList)) != null) {
            str = videoEpisode.getDuration();
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String y(Picture picture) {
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

    public final String z(Video video) {
        List<PlayInfo> playInfosList;
        List<String> urlsList;
        List<VideoEpisode> videoEpisodesList = video.getVideoEpisodesList();
        if (videoEpisodesList != null && !videoEpisodesList.isEmpty() && (playInfosList = video.getVideoEpisodesList().get(0).getPlayInfosList()) != null && !playInfosList.isEmpty() && (urlsList = video.getVideoEpisodesList().get(0).getPlayInfosList().get(0).getUrlsList()) != null && !urlsList.isEmpty()) {
            String str = video.getVideoEpisodesList().get(0).getPlayInfosList().get(0).getUrlsList().get(0);
            cr3.e(str, "{\n      video.videoEpiso…List[0].urlsList[0]\n    }");
            return str;
        }
        return "";
    }
}
