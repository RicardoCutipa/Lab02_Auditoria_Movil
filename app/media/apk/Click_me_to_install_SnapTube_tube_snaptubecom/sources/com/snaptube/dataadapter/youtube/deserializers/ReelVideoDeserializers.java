package com.snaptube.dataadapter.youtube.deserializers;

import com.google.gson.JsonParseException;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.ReelCommand;
import com.snaptube.dataadapter.model.ReelWatchEndpoint;
import com.snaptube.dataadapter.model.ReelWatchInfo;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.model.WebCommandMetadata;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.lang.reflect.Type;
import java.util.List;
import o.av3;
import o.c03;
import o.nv3;
import o.ou3;
import o.yu3;
import o.zu3;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes3.dex */
public class ReelVideoDeserializers {

    /* loaded from: classes3.dex */
    public static class ReelCommandDeserializer implements zu3 {
        private ReelCommandDeserializer() {
        }

        @Override // o.zu3
        public ReelCommand deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
            nv3 g = av3Var.g();
            if (g.z("command")) {
                g = g.x("command");
            }
            return ReelCommand.builder().reelWatchEndpoint((ReelWatchEndpoint) yu3Var.a(JsonUtil.find(g, "reelWatchEndpoint"), ReelWatchEndpoint.class)).webCommandMetadata((WebCommandMetadata) yu3Var.a(JsonUtil.find(g, "commandMetadata", "webCommandMetadata"), WebCommandMetadata.class)).build();
        }
    }

    /* loaded from: classes3.dex */
    public static class ReelWatchEndpointDeserializer implements zu3 {
        private ReelWatchEndpointDeserializer() {
        }

        @Override // o.zu3
        public ReelWatchEndpoint deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
            nv3 g = av3Var.g();
            return ReelWatchEndpoint.builder().params(YouTubeJsonUtil.getString(g.v(SnapAdConstants.KEY_PARAMS))).videoId(YouTubeJsonUtil.getString(g.v(IntentUtil.KEY_SNAPTUBE_VIDEO_ID))).playerParams(YouTubeJsonUtil.getString(g.v("playerParams"))).thumbnails(YouTubeJsonUtil.parseThumbnail(g.v(Format.Fields.THUMBNAIL), yu3Var)).build();
        }
    }

    /* loaded from: classes3.dex */
    public static class ReelWatchInfoDeserializer implements zu3 {
        private ReelWatchInfoDeserializer() {
        }

        @Override // o.zu3
        public ReelWatchInfo deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
            av3 av3Var2;
            nv3 findObject = JsonUtil.findObject(av3Var, "overlay", "reelPlayerOverlayRenderer", "reelPlayerHeaderSupportedRenderers", "reelPlayerHeaderRenderer");
            if (findObject == null) {
                findObject = JsonUtil.findObject(av3Var, "navigationEndpoint", "reelWatchEndpoint", "overlay", "reelPlayerOverlayRenderer", "reelPlayerHeaderSupportedRenderers", "reelPlayerHeaderRenderer");
            }
            if (findObject != null) {
                NavigationEndpoint navigationEndpoint = (NavigationEndpoint) yu3Var.a(findObject.v("channelNavigationEndpoint"), NavigationEndpoint.class);
                ReelWatchEndpoint reelWatchEndpoint = (ReelWatchEndpoint) yu3Var.a(JsonUtil.find(av3Var, "replacementEndpoint", "reelWatchEndpoint"), ReelWatchEndpoint.class);
                List<Thumbnail> parseThumbnail = YouTubeJsonUtil.parseThumbnail(findObject.v("channelThumbnail"), yu3Var);
                ou3 findArray = JsonUtil.findArray(av3Var, "engagementPanels");
                if (findArray == null || findArray.size() < 2) {
                    av3Var2 = null;
                } else {
                    av3Var2 = JsonUtil.find(findArray.r(1), "engagementPanelSectionListRenderer", "content", "structuredDescriptionContentRenderer", "items", "videoDescriptionHeaderRenderer");
                    if (av3Var2 != null) {
                        if (navigationEndpoint == null) {
                            navigationEndpoint = (NavigationEndpoint) yu3Var.a(JsonUtil.find(av3Var2, "channelNavigationEndpoint"), NavigationEndpoint.class);
                        }
                        if (parseThumbnail == null || parseThumbnail.isEmpty()) {
                            parseThumbnail = YouTubeJsonUtil.parseThumbnail(JsonUtil.find(av3Var2, "channelThumbnail"), yu3Var);
                        }
                    }
                }
                av3 v = findObject.v("reelTitleText");
                if (v == null) {
                    v = JsonUtil.find(findObject, "accessibility", "accessibilityData", "label");
                }
                return ReelWatchInfo.builder().channelNavigation(navigationEndpoint).channelThumbnail(parseThumbnail).title(YouTubeJsonUtil.getString(v)).reelWatchEndpoint(reelWatchEndpoint).sequenceContinuation(YouTubeJsonUtil.getString(JsonUtil.find(av3Var, "sequenceContinuation"))).channelTitle(YouTubeJsonUtil.getString(JsonUtil.find(av3Var2, "channel"))).build();
            }
            throw new IllegalArgumentException(av3Var.toString());
        }
    }

    public static void register(c03 c03Var) {
        c03Var.c(ReelWatchEndpoint.class, new ReelWatchEndpointDeserializer());
        c03Var.c(ReelWatchInfo.class, new ReelWatchInfoDeserializer());
        c03Var.c(ReelCommand.class, new ReelCommandDeserializer());
    }
}
