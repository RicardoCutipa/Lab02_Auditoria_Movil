package o;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.search.SearchResult;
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
import com.wandoujia.em.common.proto.RichHeader;
import com.wandoujia.em.common.proto.SearchRecommend;
import com.wandoujia.em.common.proto.Shelf;
import com.wandoujia.em.common.proto.SingleHeroMix;
import com.wandoujia.em.common.proto.Video;
import com.wandoujia.em.common.proto.VideoEpisode;
import com.youtube.proto.AlbumV3;
import com.youtube.proto.BrowseEndpoint;
import com.youtube.proto.ButtonRenderer;
import com.youtube.proto.ChannelContainer;
import com.youtube.proto.ChannelV3;
import com.youtube.proto.CollageHeroImage;
import com.youtube.proto.ContentItem;
import com.youtube.proto.HeroVideoRenderer;
import com.youtube.proto.HorizontalCardListRenderer;
import com.youtube.proto.HorizontalCardRenderer;
import com.youtube.proto.Image;
import com.youtube.proto.NavigationEndpoint;
import com.youtube.proto.NavigationEndpointContainer;
import com.youtube.proto.RichHeaderRenderer;
import com.youtube.proto.RunsRichText;
import com.youtube.proto.SearchRefinementCardRenderer;
import com.youtube.proto.ShelfRenderer;
import com.youtube.proto.SimpleText;
import com.youtube.proto.SingleHeroImage;
import com.youtube.proto.SubscribeButton;
import com.youtube.proto.Thumbnail;
import com.youtube.proto.VerticalListRenderer;
import com.youtube.proto.WatchCardCompatRenderer;
import com.youtube.proto.WatchCardMeta;
import com.youtube.proto.WatchCardRenderer;
import com.youtube.proto.WatchEndpoint;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public class w89 {
    public static String a(String str) {
        String[] split;
        if (TextUtils.isEmpty(str) || (split = str.split("·")) == null || split.length != 3) {
            return "youtube";
        }
        String str2 = split[0];
        if (TextUtils.isEmpty(str2)) {
            return "youtube";
        }
        return str2.trim();
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.startsWith("//")) {
            return "https:" + str;
        }
        return str;
    }

    public static String c(RunsRichText runsRichText) {
        if (runsRichText == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (SimpleText simpleText : runsRichText.text) {
            sb.append(simpleText.text);
        }
        return sb.toString();
    }

    public static String d(ShelfRenderer shelfRenderer) {
        try {
            return shelfRenderer.title.textContainer.text;
        } catch (NullPointerException e) {
            e.printStackTrace();
            return null;
        }
    }

    public static WatchEndpoint e(NavigationEndpoint navigationEndpoint) {
        NavigationEndpoint.WatchEndpointContainer1 watchEndpointContainer1;
        WatchEndpoint watchEndpoint = navigationEndpoint.watchEndpoint;
        if (watchEndpoint == null && (watchEndpointContainer1 = navigationEndpoint.watchEndpointContainer1) != null) {
            return watchEndpointContainer1.watchEndpointContainer2.watchEndpoint;
        }
        return watchEndpoint;
    }

    public static void f(ArrayList arrayList, AlbumV3 albumV3) {
        Album2 album2 = new Album2();
        album2.setTitle(albumV3.title.textContainer.text);
        album2.setThumbnail(u(albumV3.thumbnail));
        String str = albumV3.searchEndpoint.watchPlaylistEndpoint.playlistId;
        album2.setPlaylistId(str);
        album2.setUrl(ib9.a(str));
        if (pc1.a(album2)) {
            arrayList.add(album2);
        }
    }

    public static int g(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (gb9.j(str)) {
                return 6178;
            }
            return 6179;
        }
        return 11644;
    }

    public static void h(List list, ChannelV3 channelV3) {
        String str;
        List<ButtonRenderer.NextEndpointContainer1.NextEndpointContainer2.NextEndpointContainer3> list2;
        Channel channel = new Channel();
        channel.setTitle(channelV3.title.textContainer.text);
        RunsRichText runsRichText = channelV3.videoCountText;
        channel.setVideoCount(0);
        channel.setVideoCountText(c(runsRichText));
        channel.setSubscriberCountText(c(channelV3.subscriberCountText));
        channel.setPicture(u(channelV3.thumbnail));
        channel.setAuthor(channelV3.byline.textContainer.text);
        SubscribeButton subscribeButton = channelV3.subscribeButton;
        if (subscribeButton != null && (list2 = subscribeButton.buttonRenderer.container.navigationEndPoint.container) != null && list2.size() > 0) {
            str = list2.get(0).container.endpoint.container.nextEndpoint.clickTrackingParams;
        } else {
            str = "";
        }
        BrowseEndpoint browseEndpoint = channelV3.endpoint.browseEndpoint;
        String str2 = browseEndpoint.canonicalBaseUrl;
        String str3 = browseEndpoint.browseId;
        channel.setChannelId(ib9.c(str2, str, str3));
        channel.setUrl(ib9.d(str3));
        com.wandoujia.em.common.proto.SubscribeButton subscribeButton2 = new com.wandoujia.em.common.proto.SubscribeButton();
        subscribeButton2.setEnabled(Boolean.FALSE);
        channel.setSubscribeButton(subscribeButton2);
        if (pc1.c(channel)) {
            list.add(new SearchResult.Entity.a().c(channel).b());
        }
    }

    public static void i(List list, ChannelContainer channelContainer) {
        String str;
        ChannelContainer.ChannelV4 channelV4 = channelContainer.channel;
        if (channelV4 != null && channelV4.endpointContainer != null) {
            Channel channel = new Channel();
            channel.setTitle(channelContainer.channel.name);
            channel.setVideoCount(0);
            channel.setVideoCountText(channelContainer.channel.videosCount);
            channel.setSubscriberCountText(channelContainer.channel.subscribers);
            channel.setPicture(u(channelContainer.channel.thumbnail));
            channel.setAuthor(channelContainer.channel.byline);
            ChannelContainer.ChannelV4 channelV42 = channelContainer.channel;
            ChannelContainer.ChannelV4.subscriptionContainer subscriptioncontainer = channelV42.subscription;
            if (subscriptioncontainer != null) {
                str = subscriptioncontainer.trackParams;
            } else {
                str = "";
            }
            BrowseEndpoint browseEndpoint = channelV42.endpointContainer.endPoint.browseEndpoint;
            String str2 = browseEndpoint.canonicalBaseUrl;
            String str3 = browseEndpoint.browseId;
            channel.setChannelId(ib9.c(str2, str, str3));
            channel.setUrl(ib9.d(str3));
            com.wandoujia.em.common.proto.SubscribeButton subscribeButton = new com.wandoujia.em.common.proto.SubscribeButton();
            subscribeButton.setEnabled(Boolean.FALSE);
            channel.setSubscribeButton(subscribeButton);
            if (pc1.c(channel)) {
                list.add(new SearchResult.Entity.a().c(channel).b());
            }
        }
    }

    public static void j(List list, HeroVideoRenderer heroVideoRenderer) {
        WatchEndpoint e = e(heroVideoRenderer.navigationEndpoint);
        if (e == null) {
            return;
        }
        String str = heroVideoRenderer.actionTextContainer.actionText.title.textContainer.text;
        String str2 = e.videoId;
        String str3 = e.playlistId;
        String g = ib9.g(str2, str3);
        SingleHeroImage singleHeroImage = heroVideoRenderer.heroImageContainer.singleHeroImage;
        if (singleHeroImage != null) {
            SingleHeroMix singleHeroMix = new SingleHeroMix();
            singleHeroMix.setCallToActionButton(str);
            singleHeroMix.setVideoId(str2);
            singleHeroMix.setPlaylistId(str3);
            singleHeroMix.setUrl(g);
            singleHeroMix.setThumbnail(u(singleHeroImage.leftThumbnail));
            if (pc1.l(singleHeroMix)) {
                list.add(new SearchResult.Entity.a().n(singleHeroMix).b());
            }
        }
        CollageHeroImage collageHeroImage = heroVideoRenderer.heroImageContainer.collageHeroImage;
        if (collageHeroImage != null) {
            HeroMix heroMix = new HeroMix();
            heroMix.setCallToActionButton(str);
            heroMix.setVideoId(str2);
            heroMix.setPlaylistId(str3);
            heroMix.setUrl(g);
            heroMix.setLeftThumbnail(u(collageHeroImage.leftThumbnail));
            heroMix.setTopRightThumbnail(u(collageHeroImage.topRightThumbnail));
            heroMix.setBottomRightThumbnail(u(collageHeroImage.bottomRightThumbnail));
            if (pc1.d(heroMix)) {
                list.add(new SearchResult.Entity.a().e(heroMix).b());
            }
        }
    }

    public static void k(List list, ContentItem contentItem) {
        HorizontalCardListRenderer horizontalCardListRenderer = contentItem.horizontalListRenderer;
        if (horizontalCardListRenderer.albumRenderer.size() <= 0) {
            return;
        }
        String c = c(horizontalCardListRenderer.headerRenderer.header.title);
        HorizontalCardRenderer horizontalCardRenderer = horizontalCardListRenderer.albumRenderer.get(0);
        if (horizontalCardRenderer.album != null) {
            AlbumList2 albumList2 = new AlbumList2();
            albumList2.setTitle(c);
            ArrayList arrayList = new ArrayList();
            for (HorizontalCardRenderer horizontalCardRenderer2 : horizontalCardListRenderer.albumRenderer) {
                f(arrayList, horizontalCardRenderer2.album);
            }
            if (arrayList.size() > 0) {
                albumList2.setItemsList(arrayList);
                list.add(new SearchResult.Entity.a().a(albumList2).b());
            }
        }
        if (horizontalCardRenderer.searchRefinementRenderer != null) {
            HorizontalList horizontalList = new HorizontalList();
            horizontalList.setTitle(c);
            ArrayList arrayList2 = new ArrayList();
            for (HorizontalCardRenderer horizontalCardRenderer3 : horizontalCardListRenderer.albumRenderer) {
                p(arrayList2, horizontalCardRenderer3.searchRefinementRenderer);
            }
            if (arrayList2.size() > 0) {
                horizontalList.setCardsList(arrayList2);
                list.add(new SearchResult.Entity.a().f(horizontalList).b());
            }
        }
    }

    public static void l(List list, WatchCardCompatRenderer watchCardCompatRenderer) {
        String str;
        String str2;
        NavigationEndpoint navigationEndpoint;
        WatchCardRenderer watchCardRenderer = watchCardCompatRenderer.container.renderer;
        Mix mix = new Mix();
        mix.setTitle(watchCardRenderer.titleRenderer.title);
        mix.setPicture(u(watchCardRenderer.coverRenderer.thumbnail));
        mix.setVideoCountText(watchCardRenderer.coverRenderer.videoCountText);
        NavigationEndpointContainer navigationEndpointContainer = watchCardRenderer.endpointContainer;
        if (navigationEndpointContainer != null && (navigationEndpoint = navigationEndpointContainer.endPoint) != null) {
            WatchEndpoint e = e(navigationEndpoint);
            str = e.videoId;
            str2 = e.playlistId;
        } else if (!TextUtils.isEmpty(watchCardRenderer.mixWatchEndPointUrl)) {
            Uri parse = Uri.parse(watchCardRenderer.mixWatchEndPointUrl);
            str = parse.getQueryParameter("v");
            str2 = parse.getQueryParameter("list");
        } else {
            str = null;
            str2 = null;
        }
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            mix.setPlaylistId(str2);
            mix.setVideoId(str);
            mix.setUrl(watchCardRenderer.mixWatchEndPointUrl);
            mix.setSubtitle(watchCardRenderer.titleRenderer.byline);
            if (pc1.f(mix)) {
                list.add(new SearchResult.Entity.a().g(mix).b());
            }
        }
    }

    public static void m(List list, WatchCardCompatRenderer watchCardCompatRenderer) {
        WatchCardRenderer watchCardRenderer = watchCardCompatRenderer.container.renderer;
        PlayList playList = new PlayList();
        playList.setTitle(watchCardRenderer.titleRenderer.title);
        playList.setPicture(u(watchCardRenderer.coverRenderer.thumbnail));
        playList.setVideoCount(Integer.valueOf((int) com.snaptube.premium.search.plugin.b.b(watchCardRenderer.coverRenderer.videoCountText)));
        playList.setAuthor(watchCardRenderer.titleRenderer.byline);
        playList.setPlayListId(watchCardRenderer.mixWatchEndPointUrl);
        if (pc1.g(playList)) {
            list.add(new SearchResult.Entity.a().h(playList).b());
        }
    }

    public static void n(List list, RichHeaderRenderer richHeaderRenderer) {
        PlaylistRichHeader playlistRichHeader = new PlaylistRichHeader();
        playlistRichHeader.setTitle(richHeaderRenderer.title.textContainer.text);
        playlistRichHeader.setUrl(ib9.e(richHeaderRenderer.navigationEndpoint.browseEndpoint.canonicalBaseUrl));
        list.add(new SearchResult.Entity.a().j(playlistRichHeader).b());
    }

    public static void o(List list, RichHeaderRenderer richHeaderRenderer) {
        RichHeader richHeader = new RichHeader();
        richHeader.setAvatar(u(richHeaderRenderer.avatar));
        richHeader.setTitle(richHeaderRenderer.title.textContainer.text);
        String str = richHeaderRenderer.navigationEndpoint.browseEndpoint.canonicalBaseUrl;
        if (TextUtils.isEmpty(str)) {
            richHeader.setUrl(ib9.e(ib9.b(richHeaderRenderer.navigationEndpoint.browseEndpoint.browseId)));
        } else {
            richHeader.setUrl(ib9.e(str));
        }
        com.wandoujia.em.common.proto.SubscribeButton subscribeButton = new com.wandoujia.em.common.proto.SubscribeButton();
        subscribeButton.setEnabled(Boolean.FALSE);
        richHeader.setSubscribeButton(subscribeButton);
        if (pc1.i(richHeader)) {
            list.add(new SearchResult.Entity.a().l(richHeader).b());
        }
    }

    public static void p(ArrayList arrayList, SearchRefinementCardRenderer searchRefinementCardRenderer) {
        SearchRecommend searchRecommend = new SearchRecommend();
        searchRecommend.setThumbnail(u(searchRefinementCardRenderer.thumbnail));
        String str = searchRefinementCardRenderer.query.textContainer.text;
        searchRecommend.setQuery(str);
        searchRecommend.setUrl(ib9.h(str, searchRefinementCardRenderer.Endpoint.searchEndpoint.params));
        if (pc1.j(searchRecommend)) {
            arrayList.add(searchRecommend);
        }
    }

    public static void q(List list, ShelfRenderer shelfRenderer) {
        VerticalListRenderer verticalListRenderer = shelfRenderer.content.verticalListRenderer;
        if (verticalListRenderer == null) {
            return;
        }
        List<ContentItem> list2 = verticalListRenderer.item;
        ArrayList arrayList = new ArrayList();
        for (ContentItem contentItem : list2) {
            ContentItem.WatchCardSectionRenderer watchCardSectionRenderer = contentItem.videoContainer;
            if (watchCardSectionRenderer != null) {
                Video r = r(watchCardSectionRenderer.container.container.container.container.video);
                if (pc1.m(r)) {
                    arrayList.add(r);
                }
            }
        }
        if (arrayList.size() > 0) {
            String d = d(shelfRenderer);
            if (!TextUtils.isEmpty(d)) {
                Shelf shelf = new Shelf();
                shelf.setTitle(d);
                shelf.setItemsList(arrayList);
                list.add(new SearchResult.Entity.a().m(shelf).b());
                return;
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                list.add(new SearchResult.Entity.a().o((Video) it2.next()).b());
            }
        }
    }

    public static Video r(WatchCardCompatRenderer watchCardCompatRenderer) {
        String str;
        Video video = new Video();
        if (watchCardCompatRenderer == null) {
            return video;
        }
        WatchEndpoint e = e(watchCardCompatRenderer.container.endpointContainer.endPoint);
        if (e != null) {
            str = e.videoId;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = gb9.s(watchCardCompatRenderer.container.renderer.mixWatchEndPointUrl);
        }
        if (!TextUtils.isEmpty(str)) {
            WatchCardRenderer watchCardRenderer = watchCardCompatRenderer.container.renderer;
            video.setTitle(watchCardRenderer.titleRenderer.title);
            video.setDetailParam("independent-search");
            String i = ib9.i(str);
            video.setDownloadUrl(i);
            video.setTotalEpisodesNum(1);
            video.setPictures(u(watchCardRenderer.coverRenderer.thumbnail));
            video.setPlayCount(0L);
            PlayInfo playInfo = new PlayInfo();
            playInfo.setProvider(a(watchCardRenderer.titleRenderer.subTitle));
            playInfo.setUrlsList(Collections.singletonList(i));
            VideoEpisode videoEpisode = new VideoEpisode();
            videoEpisode.setTitle(video.getTitle());
            if (!TextUtils.isEmpty(watchCardRenderer.coverRenderer.lengthShortText)) {
                videoEpisode.setDuration(watchCardRenderer.coverRenderer.lengthShortText);
            } else {
                videoEpisode.setDuration(watchCardRenderer.coverRenderer.lengthLongText);
            }
            videoEpisode.setEpisodeNum(1);
            videoEpisode.setPlayInfosList(Collections.singletonList(playInfo));
            video.setVideoEpisodesList(Collections.singletonList(videoEpisode));
        }
        return video;
    }

    public static void s(List list, WatchCardCompatRenderer watchCardCompatRenderer) {
        Video r = r(watchCardCompatRenderer);
        if (pc1.m(r)) {
            list.add(new SearchResult.Entity.a().o(r).b());
        }
    }

    public static void t(List list, WatchCardCompatRenderer watchCardCompatRenderer) {
        int g;
        if (watchCardCompatRenderer == null) {
            return;
        }
        WatchCardMeta watchCardMeta = watchCardCompatRenderer.meta;
        if (watchCardMeta != null) {
            g = watchCardMeta.type.intValue();
        } else {
            g = g(watchCardCompatRenderer.container.renderer.mixWatchEndPointUrl);
        }
        if (g != 6178) {
            if (g != 6179) {
                s(list, watchCardCompatRenderer);
                return;
            } else {
                l(list, watchCardCompatRenderer);
                return;
            }
        }
        m(list, watchCardCompatRenderer);
    }

    public static Picture u(Thumbnail thumbnail) {
        if (thumbnail == null) {
            return null;
        }
        Picture picture = new Picture();
        List<Image> list = thumbnail.images;
        if (list.size() > 0) {
            picture.setSmallsList(Collections.singletonList(b(list.get(0).icon)));
        }
        if (list.size() > 1) {
            picture.setMiddlesList(Collections.singletonList(b(list.get(1).icon)));
        }
        if (list.size() > 2) {
            picture.setLargesList(Collections.singletonList(b(list.get(2).icon)));
        }
        return picture;
    }
}
