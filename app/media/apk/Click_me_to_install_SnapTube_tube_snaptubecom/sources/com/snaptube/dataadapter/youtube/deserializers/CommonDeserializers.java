package com.snaptube.dataadapter.youtube.deserializers;

import com.google.gson.JsonParseException;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.model.AuthorAbout;
import com.snaptube.dataadapter.model.BrowseEndpoint;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.ConfirmDialog;
import com.snaptube.dataadapter.model.ContentCollection;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.LayoutStyle;
import com.snaptube.dataadapter.model.Menu;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.PageType;
import com.snaptube.dataadapter.model.Playlist;
import com.snaptube.dataadapter.model.ReelWatchEndpoint;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.model.Shorts;
import com.snaptube.dataadapter.model.Tab;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.model.Tracking;
import com.snaptube.dataadapter.model.Video;
import com.snaptube.dataadapter.model.WebCommandMetadata;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.CommandTypeResolver;
import com.snaptube.dataadapter.youtube.Endpoints;
import com.snaptube.dataadapter.youtube.PageTypeResolver;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import o.av3;
import o.c03;
import o.nv3;
import o.ou3;
import o.yu3;
import o.zu3;
/* loaded from: classes3.dex */
public class CommonDeserializers {
    /* JADX INFO: Access modifiers changed from: private */
    public static ContentCollection buildAlbumPlaylistCollection(av3 av3Var, yu3 yu3Var) throws JsonParseException {
        nv3 findObject = JsonUtil.findObject(av3Var, "content", "richShelfRenderer");
        if (findObject == null) {
            findObject = JsonUtil.findObject(av3Var, "contents", "reelShelfRenderer");
        }
        if (findObject != null) {
            ContentCollection.ContentCollectionBuilder builder = ContentCollection.builder();
            builder.title(YouTubeJsonUtil.getString(findObject.v("title")));
            ou3 w = findObject.w("contents");
            for (int i = 0; i < w.size(); i++) {
                av3 find = JsonUtil.find(w.r(i), "richItemRenderer", "content");
                if (find != null) {
                    builder.content(yu3Var.a(find, Playlist.class));
                }
            }
            return builder.type(ContentCollection.ContentType.PLAYLIST).build();
        }
        throw new JsonParseException("shelfRenderer == null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ContentCollection buildChannelAboutMetadataCollection(av3 av3Var, yu3 yu3Var) {
        av3 find = JsonUtil.find(av3Var, "channelAboutFullMetadataRenderer");
        if (find == null) {
            find = JsonUtil.find(av3Var, "channelAboutMetadataRenderer");
        }
        return ContentCollection.builder().content((AuthorAbout) yu3Var.a(find, AuthorAbout.class)).layoutStyle(LayoutStyle.ROW).type(ContentCollection.ContentType.ABOUT_METADATA).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ContentCollection buildCompatRadioCollection(av3 av3Var, yu3 yu3Var) {
        return ContentCollection.builder().layoutStyle(LayoutStyle.ROW).type(ContentCollection.ContentType.PLAYLIST_MIX).content((Playlist) yu3Var.a(JsonUtil.find(av3Var, "compactRadioRenderer"), Playlist.class)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ContentCollection buildFeaturedVideoCollection(av3 av3Var, yu3 yu3Var) {
        return ContentCollection.builder().layoutStyle(LayoutStyle.FEATURED).type(ContentCollection.ContentType.PLAYER).content((Video) yu3Var.a(JsonUtil.find(av3Var, "channelVideoPlayerRenderer"), Video.class)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Button buildLikeOrDislikeButton(nv3 nv3Var, yu3 yu3Var) throws JsonParseException {
        nv3 nv3Var2;
        ServiceEndpoint serviceEndpoint;
        boolean z;
        try {
            nv3 x = YouTubeJsonUtil.anyChild(nv3Var, "dislikeButtonViewModel", "likeButtonViewModel").g().x("toggleButtonViewModel").x("toggleButtonViewModel");
            nv3 x2 = x.x("defaultButtonViewModel");
            nv3 x3 = x2.x("buttonViewModel").x("onTap").x("serialCommand").w("commands").r(1).g().x("innertubeCommand");
            if (x3.z("modalEndpoint")) {
                nv3Var2 = x3.x("modalEndpoint").x("modal").x("modalWithTitleAndButtonRenderer").x("button").x("buttonRenderer");
            } else {
                nv3Var2 = null;
            }
            if (nv3Var2 != null) {
                serviceEndpoint = (ServiceEndpoint) yu3Var.a(JsonUtil.find(nv3Var2, "navigationEndpoint"), ServiceEndpoint.class);
            } else {
                serviceEndpoint = (ServiceEndpoint) yu3Var.a(x3, ServiceEndpoint.class);
            }
            String string = YouTubeJsonUtil.getString(JsonUtil.find(nv3Var, "likeButtonViewModel", "likeStatusEntity", "likeStatus"));
            av3 v = x.v("isTogglingDisabled");
            if (v != null && v.o()) {
                z = v.a();
            } else {
                z = false;
            }
            return Button.builder().isToggleButton(true).disabled(Boolean.valueOf(z)).toggled(Boolean.valueOf("LIKE".equals(string))).iconType(YouTubeJsonUtil.parseIconType(JsonUtil.find(x2, "buttonViewModel"))).defaultServiceEndpoint(serviceEndpoint).build();
        } catch (JsonParseException e) {
            throw e;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ContentCollection buildLockupCollection(av3 av3Var, yu3 yu3Var) {
        if (isVideoLookupViewModel(av3Var)) {
            return ContentCollection.builder().type(ContentCollection.ContentType.VIDEO).content((Video) yu3Var.a(av3Var, Video.class)).build();
        }
        return ContentCollection.builder().layoutStyle(LayoutStyle.ROW).type(ContentCollection.ContentType.PLAYLIST).content((Playlist) yu3Var.a(av3Var, Playlist.class)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ContentCollection buildPlaylistCollection(av3 av3Var, String str, yu3 yu3Var) {
        return ContentCollection.builder().layoutStyle(LayoutStyle.ROW).type(ContentCollection.ContentType.PLAYLIST).content((Playlist) yu3Var.a(JsonUtil.find(av3Var, str), Playlist.class)).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ContentCollection buildShortsCollection(av3 av3Var, yu3 yu3Var) throws JsonParseException {
        nv3 findObject = JsonUtil.findObject(av3Var, "content", "richShelfRenderer");
        if (findObject == null) {
            findObject = JsonUtil.findObject(av3Var, "contents", "reelShelfRenderer");
        }
        if (findObject != null) {
            ContentCollection.ContentCollectionBuilder builder = ContentCollection.builder();
            builder.title(YouTubeJsonUtil.getString(findObject.v("title")));
            ou3 w = findObject.w("contents");
            if (w == null) {
                w = findObject.w("items");
            }
            for (int i = 0; i < w.size(); i++) {
                av3 find = JsonUtil.find(w.r(i), "reelItemRenderer");
                if (find != null) {
                    builder.content(yu3Var.a(find, Video.class));
                } else {
                    av3 find2 = JsonUtil.find(w.r(i), "shortsLockupViewModel");
                    if (find2 != null) {
                        builder.content(shortsToVideo(find2, yu3Var));
                    }
                }
            }
            return builder.type(ContentCollection.ContentType.SHORTS).build();
        }
        throw new JsonParseException("shelfRenderer == null");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static ContentCollection buildVideoCollection(av3 av3Var, yu3 yu3Var, String str) {
        return ContentCollection.builder().layoutStyle(LayoutStyle.ROW).type(ContentCollection.ContentType.VIDEO).content((Video) yu3Var.a(JsonUtil.find(av3Var, str), Video.class)).build();
    }

    private static zu3 buttonJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.7
            /* JADX WARN: Removed duplicated region for block: B:34:0x00df  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00e8  */
            /* JADX WARN: Removed duplicated region for block: B:38:0x0134  */
            @Override // o.zu3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public com.snaptube.dataadapter.model.Button deserialize(o.av3 r10, java.lang.reflect.Type r11, o.yu3 r12) throws com.google.gson.JsonParseException {
                /*
                    Method dump skipped, instructions count: 374
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.AnonymousClass7.deserialize(o.av3, java.lang.reflect.Type, o.yu3):com.snaptube.dataadapter.model.Button");
            }
        };
    }

    private static zu3 confirmDialogJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.8
            @Override // o.zu3
            public ConfirmDialog deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                String str = null;
                if (av3Var == null || !av3Var.n()) {
                    return null;
                }
                nv3 g = av3Var.g();
                if (g.z("dialogMessages")) {
                    StringBuilder sb = new StringBuilder();
                    Iterator it2 = g.w("dialogMessages").iterator();
                    while (it2.hasNext()) {
                        sb.append(YouTubeJsonUtil.getString((av3) it2.next()));
                    }
                    str = sb.toString();
                }
                return ConfirmDialog.builder().title(YouTubeJsonUtil.getString(g.v("title"))).message(str).confirmButtonText(YouTubeJsonUtil.getString(JsonUtil.find(g, "confirmButton", "text"))).cancelButtonText(YouTubeJsonUtil.getString(JsonUtil.find(g, "cancelButton", "text"))).build();
            }
        };
    }

    private static zu3 continuationJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.4
            /* JADX WARN: Removed duplicated region for block: B:58:0x0104 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:59:0x0105  */
            @Override // o.zu3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public com.snaptube.dataadapter.model.Continuation deserialize(o.av3 r8, java.lang.reflect.Type r9, o.yu3 r10) throws com.google.gson.JsonParseException {
                /*
                    Method dump skipped, instructions count: 323
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.AnonymousClass4.deserialize(o.av3, java.lang.reflect.Type, o.yu3):com.snaptube.dataadapter.model.Continuation");
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean hasLockupViewModel(av3 av3Var) {
        if (av3Var.n()) {
            return av3Var.g().z("lockupViewModel");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean isVideoLookupViewModel(av3 av3Var) {
        return "LOCKUP_CONTENT_TYPE_VIDEO".equals(YouTubeJsonUtil.getString(JsonUtil.find(av3Var, "lockupViewModel", "contentType")));
    }

    public static zu3 menuJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.10
            @Override // o.zu3
            public Menu deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                return Menu.builder().text(YouTubeJsonUtil.getString(av3Var.g().v("text"))).trackingParams(av3Var.g().v("trackingParams").k()).serviceEndpoint((ServiceEndpoint) yu3Var.a(av3Var.g().v("serviceEndpoint"), ServiceEndpoint.class)).build();
            }
        };
    }

    private static zu3 navigationEndpointJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.5
            @Override // o.zu3
            public NavigationEndpoint deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 g;
                if (av3Var == null) {
                    return null;
                }
                av3 find = JsonUtil.find(av3Var, "webCommandMetadata");
                if (find == null) {
                    g = av3Var.g();
                } else {
                    g = find.g();
                }
                if (!g.z("url")) {
                    g = JsonUtil.findObject(av3Var, "modal", "button", "navigationEndpoint", "webCommandMetadata");
                }
                if (g == null) {
                    return null;
                }
                String absUrl = JsonUtil.absUrl("https://www.youtube.com", g.v("url").k());
                PageType resolve = PageTypeResolver.resolve(absUrl);
                if (resolve == PageType.UNKNOWN) {
                    resolve = PageTypeResolver.resolveFromWebCommandData(find);
                }
                return NavigationEndpoint.builder().title(YouTubeJsonUtil.getString(JsonUtil.find(av3Var, "title"))).url(absUrl).icon(YouTubeJsonUtil.parseThumbnail(JsonUtil.find(av3Var, "thumbnails"), yu3Var)).clickTrackingParams(YouTubeJsonUtil.getString(JsonUtil.find(av3Var, "clickTrackingParams"))).type(resolve).videoId(YouTubeJsonUtil.getString(JsonUtil.find(av3Var, IntentUtil.KEY_SNAPTUBE_VIDEO_ID))).browseEndpoint(CommonDeserializers.parseBrowseEndpoint(av3Var)).reelWatchEndpoint((ReelWatchEndpoint) yu3Var.a(JsonUtil.find(av3Var, "reelWatchEndpoint"), ReelWatchEndpoint.class)).build();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static BrowseEndpoint parseBrowseEndpoint(av3 av3Var) {
        nv3 findObject;
        if (av3Var == null || (findObject = JsonUtil.findObject(av3Var, "browseEndpoint")) == null) {
            return null;
        }
        String string = YouTubeJsonUtil.getString(JsonUtil.find(findObject, "browseId"));
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        return BrowseEndpoint.builder().browseId(string).params(YouTubeJsonUtil.getString(JsonUtil.find(findObject, SnapAdConstants.KEY_PARAMS))).canonicalBaseUrl(YouTubeJsonUtil.getString(JsonUtil.find(findObject, "canonicalBaseUrl"))).build();
    }

    public static void register(c03 c03Var) {
        c03Var.c(Thumbnail.class, thumbnailJsonDeserializer()).c(ContentCollection.class, videoCollectionJsonDeserializer()).c(Continuation.class, continuationJsonDeserializer()).c(NavigationEndpoint.class, navigationEndpointJsonDeserializer()).c(Tab.class, tabJsonDeserializer()).c(Tracking.class, trackingJsonDeserializer()).c(ServiceEndpoint.class, serviceEndpointJsonDeserializer()).c(Menu.class, menuJsonDeserializer()).c(Button.class, buttonJsonDeserializer()).c(ConfirmDialog.class, confirmDialogJsonDeserializer());
    }

    public static zu3 serviceEndpointJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.9
            @Override // o.zu3
            public ServiceEndpoint deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 g = av3Var.g();
                ServiceEndpoint.ServiceEndpointBuilder builder = ServiceEndpoint.builder();
                builder.clickTrackingParams(YouTubeJsonUtil.getString(g.v("clickTrackingParams"))).webCommandMetadata((WebCommandMetadata) yu3Var.a(JsonUtil.find(g, "webCommandMetadata"), WebCommandMetadata.class)).data(av3Var.toString()).type(CommandTypeResolver.resolve(g));
                return builder.build();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Video shortsToVideo(av3 av3Var, yu3 yu3Var) {
        Shorts shorts = (Shorts) yu3Var.a(av3Var, Shorts.class);
        ReelWatchEndpoint reelWatchEndpoint = shorts.getReelWatchEndpoint();
        return Video.builder().videoId(reelWatchEndpoint.getVideoId()).title(shorts.getTitle()).thumbnails(shorts.getThumbnails()).viewsTextShort(shorts.getViewCountText()).viewsTextLong(shorts.getViewCountText()).navigationEndpoint(Endpoints.shorts(reelWatchEndpoint.getVideoId())).build();
    }

    private static zu3 tabJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.3
            @Override // o.zu3
            public Tab deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 x;
                Tab.TabBuilder endpoint;
                nv3 g = av3Var.g();
                if (g.z("tabRenderer")) {
                    x = g.x("tabRenderer");
                } else if (g.z("expandableTabRenderer")) {
                    x = g.x("expandableTabRenderer");
                } else {
                    throw new JsonParseException(av3Var + " is not a tab");
                }
                if (x.v("endpoint") == null) {
                    endpoint = Tab.builder().selected(x.v("selected").a());
                } else {
                    av3 v = x.v("selected");
                    endpoint = Tab.builder().title(x.v("title").k()).selected(v != null ? v.a() : false).endpoint((NavigationEndpoint) yu3Var.a(x.v("endpoint"), NavigationEndpoint.class));
                }
                ou3 findArray = JsonUtil.findArray(x, "sectionListRenderer", "contents");
                if (findArray == null) {
                    findArray = JsonUtil.findArray(x, "richGridRenderer", "contents");
                }
                if (findArray != null) {
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < findArray.size(); i++) {
                        if (JsonUtil.find(findArray.r(i), "shelfRenderer") != null || JsonUtil.find(findArray.r(i), "gridRenderer") != null || JsonUtil.find(findArray.r(i), "channelAboutFullMetadataRenderer") != null || JsonUtil.find(findArray.r(i), "channelVideoPlayerRenderer") != null || JsonUtil.find(findArray.r(i), "feedEntryRenderer") != null || JsonUtil.find(findArray.r(i), "itemSectionRenderer") != null || JsonUtil.find(findArray.r(i), "richItemRenderer") != null || JsonUtil.find(findArray.r(i), "channelAboutMetadataRenderer") != null) {
                            arrayList.add((ContentCollection) yu3Var.a(findArray.r(i), ContentCollection.class));
                        }
                    }
                    endpoint.contents(arrayList);
                }
                return endpoint.build();
            }
        };
    }

    private static zu3 thumbnailJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.1
            @Override // o.zu3
            public Thumbnail deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 g = av3Var.g();
                if (g.z("thumb_width") && g.z("thumb_height")) {
                    return Thumbnail.builder().url(JsonUtil.absUrl("https://www.youtube.com", g.v("url"))).width(g.v("thumb_width").e()).height(g.v("thumb_height").e()).build();
                }
                return Thumbnail.builder().url(JsonUtil.absUrl("https://www.youtube.com", g.v("url"))).width(JsonUtil.optInt(g.v("width"), JsonUtil.optInt(g.v("thumb_width"), 0)).intValue()).height(JsonUtil.optInt(g.v("height"), JsonUtil.optInt(g.v("thumb_height"), 0)).intValue()).build();
            }
        };
    }

    private static zu3 trackingJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.6
            @Override // o.zu3
            public Tracking deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 g = av3Var.g();
                return Tracking.builder().url(g.v("baseUrl").k()).elapsedMediaTimeSeconds(g.z("elapsedMediaTimeSeconds") ? g.v("elapsedMediaTimeSeconds").i() : 0L).build();
            }
        };
    }

    private static zu3 videoCollectionJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.2
            /* JADX WARN: Removed duplicated region for block: B:157:0x0375  */
            /* JADX WARN: Removed duplicated region for block: B:158:0x0385  */
            /* JADX WARN: Removed duplicated region for block: B:178:0x03fc  */
            /* JADX WARN: Removed duplicated region for block: B:180:0x0401  */
            /* JADX WARN: Removed duplicated region for block: B:35:0x00a8  */
            /* JADX WARN: Removed duplicated region for block: B:89:0x01d4  */
            /* JADX WARN: Removed duplicated region for block: B:91:0x01e5  */
            /* JADX WARN: Removed duplicated region for block: B:93:0x01f4  */
            /* JADX WARN: Removed duplicated region for block: B:95:0x0203  */
            @Override // o.zu3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public com.snaptube.dataadapter.model.ContentCollection deserialize(o.av3 r20, java.lang.reflect.Type r21, o.yu3 r22) throws com.google.gson.JsonParseException {
                /*
                    Method dump skipped, instructions count: 1190
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.snaptube.dataadapter.youtube.deserializers.CommonDeserializers.AnonymousClass2.deserialize(o.av3, java.lang.reflect.Type, o.yu3):com.snaptube.dataadapter.model.ContentCollection");
            }
        };
    }
}
