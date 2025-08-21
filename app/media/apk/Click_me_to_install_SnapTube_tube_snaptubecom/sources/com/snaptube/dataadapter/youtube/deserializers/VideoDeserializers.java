package com.snaptube.dataadapter.youtube.deserializers;

import com.google.gson.JsonParseException;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.dataadapter.model.Author;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.Menu;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.PageType;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.Playlist;
import com.snaptube.dataadapter.model.ReelWatchEndpoint;
import com.snaptube.dataadapter.model.Shorts;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.model.Video;
import com.snaptube.dataadapter.model.VideoActions;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.Endpoints;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import net.pubnative.library.request.PubnativeAsset;
import o.av3;
import o.c03;
import o.nv3;
import o.ou3;
import o.yu3;
import o.zu3;
/* loaded from: classes3.dex */
public class VideoDeserializers {
    public static final String LIVE_BADGE_STYLE = "BADGE_STYLE_TYPE_LIVE_NOW";
    private static final String[] STYLE_LIVES = {"LIVE", "UPCOMING"};

    /* loaded from: classes3.dex */
    public static class ShortsDeserializer implements zu3 {
        private ShortsDeserializer() {
        }

        @Override // o.zu3
        public Shorts deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
            nv3 g = av3Var.g();
            return Shorts.builder().entityId(YouTubeJsonUtil.getString(g.v("entityId"))).title(YouTubeJsonUtil.getString(JsonUtil.find(g, "overlayMetadata", "primaryText", "content"))).viewCountText(YouTubeJsonUtil.getString(JsonUtil.find(g, "overlayMetadata", "secondaryText", "content"))).thumbnails(YouTubeJsonUtil.parseThumbnail(g.v(Format.Fields.THUMBNAIL), yu3Var)).reelWatchEndpoint((ReelWatchEndpoint) yu3Var.a(JsonUtil.find(g, "onTap", "innertubeCommand", "reelWatchEndpoint"), ReelWatchEndpoint.class)).build();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Playlist buildLockupPlaylist(av3 av3Var, yu3 yu3Var) {
        Author author;
        nv3 x = av3Var.g().x("lockupViewModel");
        String k = x.v("contentId").k();
        if (!TextUtils.isEmpty(k)) {
            nv3 findObject = JsonUtil.findObject(x, TtmlNode.TAG_METADATA, "lockupMetadataViewModel");
            String string = YouTubeJsonUtil.getString(JsonUtil.find(findObject, "title", "content"));
            av3 find = JsonUtil.find(x, "contentImage", "collectionThumbnailViewModel", "primaryThumbnail", "thumbnailViewModel");
            if (find == null) {
                find = JsonUtil.find(x, "contentImage", "thumbnailViewModel");
            }
            String string2 = YouTubeJsonUtil.getString(JsonUtil.find(find, "overlays", "thumbnailOverlayBadgeViewModel", "thumbnailBadges", "thumbnailBadgeViewModel", "icon", "sources", "clientResource", "imageName"));
            NavigationEndpoint playlist = Endpoints.playlist(k);
            if ("MIX".equals(string2)) {
                String string3 = YouTubeJsonUtil.getString(JsonUtil.find(x, "rendererContext", "commandContext", "onTap", "innertubeCommand", "watchEndpoint", IntentUtil.KEY_SNAPTUBE_VIDEO_ID));
                if (!TextUtils.isEmpty(string3)) {
                    playlist = Endpoints.watch(string3, k);
                } else {
                    throw new JsonParseException("can`t find mix videoId");
                }
            }
            List<Thumbnail> parseThumbnail = YouTubeJsonUtil.parseThumbnail(JsonUtil.find(find, AppearanceType.IMAGE), yu3Var);
            filterLargeSizeThumbnail(parseThumbnail);
            String string4 = YouTubeJsonUtil.getString(JsonUtil.find(find, "overlays", "thumbnailOverlayBadgeViewModel", "thumbnailBadges", "thumbnailBadgeViewModel", "text"));
            String string5 = YouTubeJsonUtil.getString(JsonUtil.find(findObject, TtmlNode.TAG_METADATA, "contentMetadataViewModel", "metadataRows", "metadataParts", "text"));
            if (!TextUtils.isEmpty(string5)) {
                author = Author.builder().name(string5).build();
            } else {
                author = null;
            }
            return Playlist.builder().playlistId(k).totalVideos(YouTubeJsonUtil.parseNumber(string4).intValue()).thumbnails(parseThumbnail).author(author).description(string5).updateTime(string5).detailEndpoint(playlist).playAllEndpoint(playlist).title(string).updateTime(string5).build();
        }
        throw new JsonParseException("can`t find playlist contentId");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Video buildLockupVideo(av3 av3Var, yu3 yu3Var) {
        Author author;
        nv3 x = av3Var.g().x("lockupViewModel");
        String k = x.v("contentId").k();
        if (!TextUtils.isEmpty(k)) {
            nv3 findObject = JsonUtil.findObject(x, TtmlNode.TAG_METADATA, "lockupMetadataViewModel");
            String string = YouTubeJsonUtil.getString(JsonUtil.find(findObject, "title", "content"));
            av3 find = JsonUtil.find(x, "contentImage", "thumbnailViewModel");
            if (find == null) {
                find = JsonUtil.find(x, "contentImage", "collectionThumbnailViewModel", "primaryThumbnail", "thumbnailViewModel");
            }
            List<Thumbnail> parseThumbnail = YouTubeJsonUtil.parseThumbnail(JsonUtil.find(find, AppearanceType.IMAGE), yu3Var);
            filterLargeSizeThumbnail(parseThumbnail);
            av3 find2 = JsonUtil.find(find, "overlays", "thumbnailOverlayBadgeViewModel", "thumbnailBadges", "thumbnailBadgeViewModel", "text");
            if (find2 == null) {
                find2 = JsonUtil.find(find, "overlays", "thumbnailBottomOverlayViewModel", "badges", "thumbnailBadgeViewModel", "text");
            }
            String string2 = YouTubeJsonUtil.getString(find2);
            boolean equals = "THUMBNAIL_OVERLAY_BADGE_STYLE_LIVE".equals(YouTubeJsonUtil.getString(JsonUtil.find(find, "overlays", "thumbnailOverlayBadgeViewModel", "thumbnailBadges", "thumbnailBadgeViewModel", "badgeStyle")));
            String string3 = YouTubeJsonUtil.getString(JsonUtil.find(findObject, TtmlNode.TAG_METADATA, "contentMetadataViewModel", "metadataRows", "metadataParts", "text"));
            List<Thumbnail> findAvatar = findAvatar(findObject, yu3Var);
            if (!TextUtils.isEmpty(string3)) {
                author = Author.builder().name(string3).avatar(findAvatar).navigationEndpoint((NavigationEndpoint) yu3Var.a(JsonUtil.find(findObject, AppearanceType.IMAGE, "decoratedAvatarViewModel", "rendererContext", "commandContext", "onTap", "innertubeCommand"), NavigationEndpoint.class)).build();
            } else {
                author = null;
            }
            return Video.builder().videoId(k).title(string).author(author).live(equals).durationText(string2).channelThumbnails(findAvatar).navigationEndpoint(Endpoints.watch(k)).thumbnails(parseThumbnail).build();
        }
        throw new JsonParseException("can`t find video contentId");
    }

    private static void filterLargeSizeThumbnail(List<Thumbnail> list) {
        if (list != null && !list.isEmpty()) {
            Iterator<Thumbnail> it2 = list.iterator();
            int size = list.size();
            while (it2.hasNext()) {
                if (it2.next().getWidth() > 800 && size > 1) {
                    it2.remove();
                    size--;
                }
            }
        }
    }

    private static List<Thumbnail> findAvatar(nv3 nv3Var, yu3 yu3Var) {
        return YouTubeJsonUtil.parseThumbnail(JsonUtil.find(nv3Var, AppearanceType.IMAGE, "decoratedAvatarViewModel", "avatar", "avatarViewModel", AppearanceType.IMAGE), yu3Var);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static av3 getThumbnailNode(nv3 nv3Var) {
        av3 v = nv3Var.v(Format.Fields.THUMBNAIL);
        if (v == null) {
            v = nv3Var.v("thumbnail_info");
        }
        if (v == null) {
            v = JsonUtil.find(nv3Var, "thumbnailRenderer", "playlistVideoThumbnailRenderer", Format.Fields.THUMBNAIL);
        }
        if (v == null) {
            return JsonUtil.find(nv3Var, "thumbnailRenderer", "playlistCustomThumbnailRenderer", Format.Fields.THUMBNAIL);
        }
        return v;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isLiveStyle(String str) {
        if (str != null && !str.isEmpty()) {
            for (String str2 : STYLE_LIVES) {
                if (str2.equals(str)) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<Button> parseButtons(av3 av3Var, yu3 yu3Var) {
        ou3 w;
        if (av3Var == null) {
            return null;
        }
        if (av3Var.n()) {
            nv3 x = av3Var.g().x("menuRenderer");
            if (x == null || (w = x.w("topLevelButtons")) == null) {
                return null;
            }
            ou3 parseLikeDislikeButton = parseLikeDislikeButton(w);
            if (parseLikeDislikeButton != null) {
                w.q(parseLikeDislikeButton);
            }
            return YouTubeJsonUtil.parseList(yu3Var, w, (String) null, Button.class);
        } else if (av3Var.l()) {
            return YouTubeJsonUtil.parseList(yu3Var, av3Var.f(), (String) null, Button.class);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<Thumbnail> parseChannelThumbnail(av3 av3Var, yu3 yu3Var) {
        ou3 findArray = JsonUtil.findArray(av3Var, "channelThumbnailWithLinkRenderer", Format.Fields.THUMBNAIL, "thumbnails");
        if (findArray == null) {
            findArray = JsonUtil.findArray(av3Var, "thumbnails");
        }
        if (findArray == null) {
            return null;
        }
        return YouTubeJsonUtil.parseList(yu3Var, findArray, (String) null, Thumbnail.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:5:0x000a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static o.ou3 parseLikeDislikeButton(o.ou3 r4) {
        /*
            java.util.Iterator r4 = r4.iterator()
        L4:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r0 = r4.next()
            o.av3 r0 = (o.av3) r0
            o.nv3 r0 = r0.g()
            java.lang.String r1 = "segmentedLikeDislikeButtonRenderer"
            boolean r2 = r0.z(r1)
            java.lang.String r3 = "segmentedLikeDislikeButtonViewModel"
            if (r2 != 0) goto L24
            boolean r2 = r0.z(r3)
            if (r2 == 0) goto L4
        L24:
            java.lang.String[] r1 = new java.lang.String[]{r1, r3}
            o.av3 r0 = com.snaptube.dataadapter.youtube.YouTubeJsonUtil.anyChild(r0, r1)
            o.nv3 r0 = r0.g()
            if (r0 != 0) goto L33
            goto L78
        L33:
            o.ou3 r1 = new o.ou3
            r1.<init>()
            java.lang.String r2 = "likeButton"
            boolean r3 = r0.z(r2)
            if (r3 == 0) goto L47
            o.av3 r2 = r0.v(r2)
            r1.p(r2)
        L47:
            java.lang.String r2 = "dislikeButton"
            boolean r3 = r0.z(r2)
            if (r3 == 0) goto L56
            o.av3 r2 = r0.v(r2)
            r1.p(r2)
        L56:
            java.lang.String r2 = "likeButtonViewModel"
            boolean r3 = r0.z(r2)
            if (r3 == 0) goto L65
            o.av3 r2 = r0.v(r2)
            r1.p(r2)
        L65:
            java.lang.String r2 = "dislikeButtonViewModel"
            boolean r3 = r0.z(r2)
            if (r3 == 0) goto L74
            o.av3 r0 = r0.v(r2)
            r1.p(r0)
        L74:
            r4.remove()
            goto L79
        L78:
            r1 = 0
        L79:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.dataadapter.youtube.deserializers.VideoDeserializers.parseLikeDislikeButton(o.ou3):o.ou3");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static List<Menu> parseMenus(av3 av3Var, yu3 yu3Var) {
        nv3 x;
        ou3 w;
        if (av3Var == null || !av3Var.n() || (x = av3Var.g().x("menuRenderer")) == null || (w = x.w("items")) == null) {
            return null;
        }
        return YouTubeJsonUtil.parseList(yu3Var, w, "menuServiceItemRenderer", Menu.class);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Playlist parsePlaylistForMobile(yu3 yu3Var, nv3 nv3Var, nv3 nv3Var2) {
        List emptyList;
        nv3 findObject = JsonUtil.findObject(nv3Var, "contents", "tabs", "sectionListRenderer", "itemSectionRenderer", "playlistVideoListRenderer");
        Continuation continuation = null;
        if (findObject != null) {
            emptyList = YouTubeJsonUtil.parseList(yu3Var, YouTubeJsonUtil.getJsonArrayOrNull(findObject, "contents"), "playlistVideoRenderer", Video.class);
            av3 v = findObject.v("continuations");
            if (v != null) {
                continuation = (Continuation) yu3Var.a(v, Continuation.class);
            }
        } else {
            emptyList = Collections.emptyList();
        }
        nv3 findObject2 = JsonUtil.findObject(nv3Var2, "playlistHeaderBanner", Format.Fields.THUMBNAIL);
        String string = YouTubeJsonUtil.getString(nv3Var2.v("numVideosText"));
        String string2 = YouTubeJsonUtil.getString(nv3Var2.v("playlistId"));
        return Playlist.builder().title(YouTubeJsonUtil.getString(nv3Var2.v("title"))).totalVideosText(string).totalVideos(YouTubeJsonUtil.parseNumber(string).intValue()).totalViewsText(YouTubeJsonUtil.getString(nv3Var2.v("viewCountText"))).playlistId(string2).videos(PagedList.create(emptyList, continuation)).playAllEndpoint((NavigationEndpoint) yu3Var.a(nv3Var2.v("playEndpoint"), NavigationEndpoint.class)).detailEndpoint(Endpoints.playlistWithMobile(string2)).description(YouTubeJsonUtil.getString(nv3Var2.v("descriptionText"))).thumbnails(parseChannelThumbnail(findObject2, yu3Var)).build();
    }

    private static zu3 playlistJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.VideoDeserializers.2
            @Override // o.zu3
            public Playlist deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                ArrayList arrayList;
                Author build;
                int i;
                nv3 g = av3Var.g();
                if (g.z("lockupViewModel")) {
                    return VideoDeserializers.buildLockupPlaylist(av3Var, yu3Var);
                }
                nv3 findObject = JsonUtil.findObject(g, "sidebar", "playlistSidebarPrimaryInfoRenderer");
                nv3 findObject2 = JsonUtil.findObject(g, "sidebar", "playlistSidebarSecondaryInfoRenderer");
                nv3 findObject3 = JsonUtil.findObject(g, "header", "playlistHeaderRenderer");
                boolean z = true;
                if (findObject != null) {
                    ou3 findArray = JsonUtil.findArray(findObject, "stats");
                    nv3 findObject4 = JsonUtil.findObject(findObject2, "videoOwnerRenderer");
                    String string = YouTubeJsonUtil.getString(findObject.v("title"));
                    if (string == null || string.length() == 0) {
                        string = YouTubeJsonUtil.getString(JsonUtil.findObject(findObject, "titleForm", "inlineFormRenderer", "textDisplayed"));
                    }
                    Playlist.PlaylistBuilder author = Playlist.builder().title(string).thumbnails(YouTubeJsonUtil.parseThumbnail(JsonUtil.find(findObject, "thumbnailRenderer", Format.Fields.THUMBNAIL), yu3Var)).description(YouTubeJsonUtil.getString(findObject2 != null ? findObject2.v(PubnativeAsset.DESCRIPTION) : null)).author((Author) yu3Var.a(findObject4, Author.class));
                    if (findArray != null) {
                        if (findArray.size() == 3) {
                            String string2 = YouTubeJsonUtil.getString(findArray.r(0));
                            String string3 = YouTubeJsonUtil.getString(findArray.r(1));
                            author.totalVideosText(string2).totalVideos(YouTubeJsonUtil.parseNumber(string2).intValue()).totalViewsText(string3).totalViews(YouTubeJsonUtil.parseNumber(string3).longValue()).updateTime(YouTubeJsonUtil.getString(findArray.r(2)));
                        } else if (findArray.size() == 2) {
                            String string4 = YouTubeJsonUtil.getString(findArray.r(0));
                            author.totalVideosText(string4).totalVideos(YouTubeJsonUtil.parseNumber(string4).intValue()).updateTime(YouTubeJsonUtil.getString(findArray.r(1)));
                        }
                    }
                    nv3 findObject5 = JsonUtil.findObject(g, "playlistVideoListRenderer");
                    if (findObject5 == null) {
                        findObject5 = JsonUtil.findObject(g, "richGridRenderer");
                    }
                    if (findObject5 != null) {
                        author.videos(YouTubeJsonUtil.parseVideoList(findObject5, yu3Var));
                    }
                    av3 anyChild = YouTubeJsonUtil.anyChild(g, "navigationEndpoint", "endpoint");
                    if (anyChild != null) {
                        author.playAllEndpoint((NavigationEndpoint) yu3Var.a(anyChild, NavigationEndpoint.class));
                    }
                    return author.build();
                } else if (findObject3 != null) {
                    return VideoDeserializers.parsePlaylistForMobile(yu3Var, g, findObject3);
                } else {
                    if (g.z("title")) {
                        Integer valueOf = g.z("currentIndex") ? Integer.valueOf(g.v("currentIndex").e()) : null;
                        if (g.z("contents")) {
                            ou3 w = g.w("contents");
                            arrayList = new ArrayList();
                            for (int i2 = 0; i2 < w.size(); i2++) {
                                nv3 x = w.r(i2).g().x("playlistPanelVideoRenderer");
                                if (x != null) {
                                    arrayList.add((Video) yu3Var.a(x, Video.class));
                                }
                            }
                        } else {
                            arrayList = null;
                        }
                        av3 v = g.v("videoCountText");
                        if (v == null) {
                            v = g.v("totalVideosText");
                        }
                        if (v == null) {
                            v = JsonUtil.find(g, "thumbnailOverlays", "playlistThumbnailOverlayRenderer");
                        }
                        if (v == null) {
                            v = g.v("video_count_short");
                        } else {
                            z = false;
                        }
                        av3 v2 = g.v("videoCountShortText");
                        if (v2 == null) {
                            v2 = JsonUtil.find(g, "thumbnailOverlays", "thumbnailOverlaySidePanelRenderer");
                        }
                        av3 thumbnailNode = VideoDeserializers.getThumbnailNode(g);
                        if (g.z("owner")) {
                            build = Author.builder().name(YouTubeJsonUtil.getString(g.v("owner"))).build();
                        } else if (g.z("longBylineText")) {
                            build = Author.builder().name(YouTubeJsonUtil.getString(g.v("longBylineText"))).navigationEndpoint((NavigationEndpoint) yu3Var.a(JsonUtil.find(g.v("longBylineText"), "navigationEndpoint"), NavigationEndpoint.class)).build();
                        } else {
                            build = Author.builder().name(YouTubeJsonUtil.getString(g.v("bylineText"))).navigationEndpoint((NavigationEndpoint) yu3Var.a(JsonUtil.find(g.v("bylineText"), "navigationEndpoint"), NavigationEndpoint.class)).build();
                        }
                        NavigationEndpoint navigationEndpoint = (NavigationEndpoint) yu3Var.a(g.v("navigationEndpoint"), NavigationEndpoint.class);
                        String string5 = YouTubeJsonUtil.getString(g.v("playlistId"));
                        if (string5 == null) {
                            string5 = YouTubeJsonUtil.getString(g.v("playlist_id"));
                        }
                        NavigationEndpoint playlist = !TextUtils.isEmpty(string5) ? Endpoints.playlist(string5) : navigationEndpoint;
                        String string6 = YouTubeJsonUtil.getString(g.v("publishedTimeText"));
                        if (TextUtils.isEmpty(string6)) {
                            string6 = YouTubeJsonUtil.getString(g.v(PubnativeAsset.DESCRIPTION));
                        }
                        if (z) {
                            i = 0;
                        } else {
                            av3 v3 = g.v("totalVideosText");
                            if (v3 == null) {
                                v3 = v;
                            }
                            i = YouTubeJsonUtil.parseNumber(YouTubeJsonUtil.getString(v3)).intValue();
                        }
                        return Playlist.builder().title(YouTubeJsonUtil.getString(g.v("title"))).totalVideosText(YouTubeJsonUtil.getString(v)).videoCountShortText(YouTubeJsonUtil.getString(v2)).totalVideos(i).playAllEndpoint(navigationEndpoint).updateTime(string6).author(build).thumbnails(YouTubeJsonUtil.parseThumbnail(thumbnailNode, yu3Var)).detailEndpoint(playlist).videos(new PagedList<>(arrayList, null)).selectedVideoIndex(valueOf).shareUrl(YouTubeJsonUtil.getString(g.v("shareUrl"))).playlistId(string5).description(YouTubeJsonUtil.getString(g.v(PubnativeAsset.DESCRIPTION))).build();
                    }
                    return null;
                }
            }
        };
    }

    public static void register(c03 c03Var) {
        c03Var.c(Video.class, videoJsonDeserializer()).c(Playlist.class, playlistJsonDeserializer()).c(VideoActions.class, videoActionsJsonDeserializer()).c(Shorts.class, new ShortsDeserializer());
    }

    private static zu3 videoActionsJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.VideoDeserializers.3
            @Override // o.zu3
            public VideoActions deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                if (av3Var == null || !av3Var.n()) {
                    return null;
                }
                return VideoActions.builder().menus(YouTubeJsonUtil.nonNulls(VideoDeserializers.parseMenus(av3Var, yu3Var))).buttons(YouTubeJsonUtil.nonNulls(VideoDeserializers.parseButtons(av3Var, yu3Var))).build();
            }
        };
    }

    public static zu3 videoJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.VideoDeserializers.1
            @Override // o.zu3
            public Video deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                NavigationEndpoint build;
                nv3 g = av3Var.g();
                if (g.z("lockupViewModel")) {
                    return VideoDeserializers.buildLockupVideo(av3Var, yu3Var);
                }
                ou3 w = g.w("badges");
                HashSet hashSet = new HashSet();
                boolean z = false;
                for (int i = 0; w != null && i < w.size(); i++) {
                    av3 find = JsonUtil.find(w.r(i), TtmlNode.TAG_STYLE);
                    if (find != null) {
                        hashSet.add(find.k());
                    }
                }
                String string = YouTubeJsonUtil.getString(g.v(IntentUtil.KEY_SNAPTUBE_VIDEO_ID));
                av3 v = g.v("navigationEndpoint");
                if (v != null) {
                    build = ((NavigationEndpoint) yu3Var.a(v, NavigationEndpoint.class)).withType(PageType.WATCH);
                } else {
                    NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
                    build = builder.url(JsonUtil.absUrl("https://www.youtube.com", "/watch?v=" + string)).type(PageType.WATCH).build();
                }
                String string2 = YouTubeJsonUtil.getString(JsonUtil.find(g, "thumbnailOverlays", "thumbnailOverlayTimeStatusRenderer"));
                av3 find2 = JsonUtil.find(g, "thumbnailOverlayTimeStatusRenderer");
                String string3 = find2 != null ? YouTubeJsonUtil.getString(find2.g().v(TtmlNode.TAG_STYLE)) : null;
                String string4 = YouTubeJsonUtil.getString(JsonUtil.find(g, "viewCountText"));
                String string5 = YouTubeJsonUtil.getString(JsonUtil.find(g, "shortViewCountText"));
                av3 find3 = JsonUtil.find(g, "ownerWithThumbnail");
                if (find3 == null) {
                    find3 = JsonUtil.find(g, "shortBylineText", "runs");
                }
                String string6 = YouTubeJsonUtil.getString(g.v("title"));
                if (TextUtils.isEmpty(string6)) {
                    string6 = YouTubeJsonUtil.getString(g.v("headline"));
                }
                av3 v2 = g.v("channelThumbnailSupportedRenderers");
                if (v2 == null) {
                    v2 = g.v("channelThumbnail");
                }
                return Video.builder().menus(YouTubeJsonUtil.nonNulls(VideoDeserializers.parseMenus(g.v("menu"), yu3Var))).topLevelButtons(YouTubeJsonUtil.nonNulls(VideoDeserializers.parseButtons(g.v("videoActions"), yu3Var))).overlayButtons(YouTubeJsonUtil.nonNulls(VideoDeserializers.parseButtons(g.v("thumbnailOverlays"), yu3Var))).videoId(string).title(string6).thumbnails(YouTubeJsonUtil.parseThumbnail(g.x(Format.Fields.THUMBNAIL), yu3Var)).richThumbnails(YouTubeJsonUtil.parseThumbnail(JsonUtil.find(g, "richThumbnail", "thumbnails"), yu3Var)).live((hashSet.contains(VideoDeserializers.LIVE_BADGE_STYLE) || VideoDeserializers.isLiveStyle(string3)) ? true : true).navigationEndpoint(build).views(YouTubeJsonUtil.parseNumber(string4).longValue()).viewsTextLong(string4).viewsTextShort(string5).duration(YouTubeJsonUtil.parseDuration(string2).longValue()).durationText(string2).publishTime(YouTubeJsonUtil.getString(g.v("publishedTimeText"))).author((Author) yu3Var.a(find3, Author.class)).channelThumbnails(VideoDeserializers.parseChannelThumbnail(v2, yu3Var)).build();
            }
        };
    }
}
