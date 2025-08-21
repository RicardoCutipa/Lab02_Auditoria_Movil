package com.snaptube.dataadapter.youtube.deserializers;

import com.google.gson.JsonParseException;
import com.snaptube.dataadapter.model.Author;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.Comment;
import com.snaptube.dataadapter.model.CommentSection;
import com.snaptube.dataadapter.model.CommentThread;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.ContinuationModel;
import com.snaptube.dataadapter.model.IconType;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.model.ServiceEndpointSort;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.Preconditions;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import java.lang.reflect.Type;
import o.av3;
import o.c03;
import o.nv3;
import o.ou3;
import o.yu3;
import o.zu3;
/* loaded from: classes3.dex */
public class CommentDeserializers {
    /* JADX INFO: Access modifiers changed from: private */
    public static Button buildReplyButton(nv3 nv3Var, yu3 yu3Var) {
        if (nv3Var == null) {
            return null;
        }
        return Button.builder().text(YouTubeJsonUtil.getString(JsonUtil.find(nv3Var, "text"))).defaultNavigationEndpoint((NavigationEndpoint) yu3Var.a(nv3Var, NavigationEndpoint.class)).defaultServiceEndpoint((ServiceEndpoint) yu3Var.a(JsonUtil.find(nv3Var, "createCommentReplyDialogEndpoint", "dialog", "commentReplyDialogRenderer", "replyButton", "buttonRenderer", "serviceEndpoint"), ServiceEndpoint.class)).build();
    }

    private static zu3 commentJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommentDeserializers.3
            @Override // o.zu3
            public Comment deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                if (av3Var.n()) {
                    nv3 g = av3Var.g();
                    if (g.z("commentRenderer")) {
                        g = g.x("commentRenderer");
                    }
                    Comment.CommentBuilder voteStatus = Comment.builder().commentId(YouTubeJsonUtil.getString(g.v("commentId"))).contentText(YouTubeJsonUtil.getString(g.v("contentText"))).currentUserReplyThumbnail(YouTubeJsonUtil.parseThumbnail(g.v("currentUserReplyThumbnail"), yu3Var)).authorIsChannelOwner(g.v("authorIsChannelOwner").a()).likeCount(CommentDeserializers.parseLikeCount(g)).isLiked(g.v("isLiked").a()).publishedTimeText(YouTubeJsonUtil.getString(g.v("publishedTimeText"))).voteStatus(Comment.VoteStatus.valueOf(g.v("voteStatus").k()));
                    voteStatus.author(Author.builder().name(YouTubeJsonUtil.getString(g.v("authorText"))).avatar(YouTubeJsonUtil.parseThumbnail(g.v("authorThumbnail"), yu3Var)).navigationEndpoint((NavigationEndpoint) yu3Var.a(g.v("authorEndpoint"), NavigationEndpoint.class)).build());
                    ou3 findArray = JsonUtil.findArray(g, "actionMenu", "menuRenderer", "items");
                    nv3 parseReplyButton = CommentDeserializers.parseReplyButton(findArray);
                    nv3 parseButtonByIconType = CommentDeserializers.parseButtonByIconType(findArray, IconType.LIKE);
                    nv3 parseButtonByIconType2 = CommentDeserializers.parseButtonByIconType(findArray, IconType.DISLIKE);
                    if (parseReplyButton != null) {
                        voteStatus.replyButton(CommentDeserializers.buildReplyButton(parseReplyButton, yu3Var));
                    } else {
                        voteStatus.replyButton(Button.builder().build());
                    }
                    voteStatus.dislikeButton((Button) yu3Var.a(parseButtonByIconType2, Button.class)).likeButton((Button) yu3Var.a(parseButtonByIconType, Button.class));
                    return voteStatus.build();
                }
                throw new JsonParseException("comment must be an object");
            }
        };
    }

    private static zu3 commentRepliesJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommentDeserializers.2
            @Override // o.zu3
            public CommentThread.CommentReplies deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 g = av3Var.g();
                if (g.z("commentRepliesRenderer")) {
                    g = g.x("commentRepliesRenderer");
                }
                String optString = YouTubeJsonUtil.optString(g.v("moreText"));
                if (TextUtils.isEmpty(optString)) {
                    optString = YouTubeJsonUtil.optString(JsonUtil.find(g, "viewReplies", "buttonRenderer", "text"));
                }
                av3 v = g.v("continuations");
                if (v == null) {
                    v = JsonUtil.find(g, "continuationItemRenderer");
                }
                ou3 findArray = JsonUtil.findArray(g, "contents");
                if (findArray != null && findArray.size() > 0 && TextUtils.isEmpty(optString)) {
                    String optString2 = YouTubeJsonUtil.optString(JsonUtil.find(findArray.r(0).g(), "continuationItemRenderer", "button", "buttonRenderer", "text"));
                    v = JsonUtil.find(findArray.r(0).g(), "continuationItemRenderer", "button", "buttonRenderer", "command");
                    optString = optString2;
                }
                return CommentThread.CommentReplies.builder().moreText(optString).lessText(YouTubeJsonUtil.optString(g.v("lessText"))).continuation((Continuation) yu3Var.a(v, Continuation.class)).build();
            }
        };
    }

    private static zu3 commentThreadJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommentDeserializers.1
            @Override // o.zu3
            public CommentThread deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 g = av3Var.g();
                if (g.z("commentThreadRenderer")) {
                    g = g.x("commentThreadRenderer");
                }
                av3 v = g.v("comment");
                if (v != null) {
                    return CommentThread.builder().comment((Comment) yu3Var.a(v, Comment.class)).replies((CommentThread.CommentReplies) yu3Var.a(g.v("replies"), CommentThread.CommentReplies.class)).build();
                }
                throw new JsonParseException("comment element not exist");
            }
        };
    }

    private static zu3 createCommentBoxJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommentDeserializers.4
            @Override // o.zu3
            public CommentSection.CreateCommentBox deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 checkObject = Preconditions.checkObject(av3Var, "CreateCommentBox must be JsonObject");
                if (checkObject.z("commentSimpleboxRenderer")) {
                    checkObject = checkObject.x("commentSimpleboxRenderer");
                }
                return CommentSection.CreateCommentBox.builder().authorThumbnail(YouTubeJsonUtil.parseThumbnail(checkObject.v("authorThumbnail"), yu3Var)).placeholderText(YouTubeJsonUtil.getString(checkObject.v("placeholderText"))).submitButton((Button) yu3Var.a(JsonUtil.find(checkObject, "navigationEndpoint", "createCommentDialogEndpoint", "dialog", "commentDialogRenderer", "submitButton"), Button.class)).build();
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static nv3 parseButtonByIconType(ou3 ou3Var, IconType iconType) {
        if (ou3Var == null || ou3Var.size() <= 0) {
            return null;
        }
        for (int i = 0; i < ou3Var.size(); i++) {
            try {
                nv3 g = ou3Var.r(i).g();
                if (YouTubeJsonUtil.parseIconType(JsonUtil.find(g, "toggleMenuServiceItemRenderer", "defaultIcon")) == iconType) {
                    return g;
                }
            } catch (IllegalStateException unused) {
                return null;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static long parseLikeCount(nv3 nv3Var) {
        double parseDouble;
        try {
            av3 v = nv3Var.v("likeCount");
            if (v != null) {
                return v.i();
            }
            av3 v2 = nv3Var.v("voteCount");
            if (v2 == null) {
                return 0L;
            }
            String string = YouTubeJsonUtil.getString(v2);
            if (string.contains("K")) {
                parseDouble = Double.parseDouble(string.replaceAll("K", "")) * 1000.0d;
            } else {
                parseDouble = Double.parseDouble(string);
            }
            return (long) parseDouble;
        } catch (Exception e) {
            e.printStackTrace();
            return 0L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static nv3 parseReplyButton(ou3 ou3Var) {
        if (ou3Var == null || ou3Var.size() <= 0) {
            return null;
        }
        for (int i = 0; i < ou3Var.size(); i++) {
            try {
                if (ou3Var.r(i).g().z("menuNavigationItemRenderer")) {
                    return ou3Var.r(i).g();
                }
            } catch (IllegalStateException unused) {
                return null;
            }
        }
        return null;
    }

    public static void register(c03 c03Var) {
        c03Var.c(CommentThread.class, commentThreadJsonDeserializer()).c(CommentThread.CommentReplies.class, commentRepliesJsonDeserializer()).c(Comment.class, commentJsonDeserializer()).c(CommentSection.CreateCommentBox.class, createCommentBoxJsonDeserializer()).c(CommentSection.SortMenu.class, sortMenuJsonDeserializer());
    }

    private static zu3 sortMenuJsonDeserializer() {
        return new zu3() { // from class: com.snaptube.dataadapter.youtube.deserializers.CommentDeserializers.5
            @Override // o.zu3
            public CommentSection.SortMenu deserialize(av3 av3Var, Type type, yu3 yu3Var) throws JsonParseException {
                nv3 checkObject = Preconditions.checkObject(av3Var, "SortMenu must be JsonObject");
                ServiceEndpointSort serviceEndpointSort = (ServiceEndpointSort) yu3Var.a(checkObject.v("serviceEndpoint"), ServiceEndpointSort.class);
                Continuation continuation = new Continuation();
                continuation.setToken(serviceEndpointSort.getToken());
                continuation.setClickTrackingParams(serviceEndpointSort.getClickTrackingParams());
                continuation.setModel(ContinuationModel.builder().token(serviceEndpointSort.getToken()).webCommandMetadata(serviceEndpointSort.getWebCommandMetadata()).build());
                return CommentSection.SortMenu.builder().text(YouTubeJsonUtil.getString(checkObject.v("title"))).selected(checkObject.y("selected").a()).serviceEndpoint(serviceEndpointSort).continuation(continuation).build();
            }
        };
    }
}
