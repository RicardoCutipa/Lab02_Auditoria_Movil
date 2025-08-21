package com.snaptube.dataadapter.youtube;

import com.snaptube.dataadapter.model.CommandType;
import o.nv3;
/* loaded from: classes3.dex */
public class CommandTypeResolver {
    public static CommandType resolve(nv3 nv3Var) {
        if (nv3Var.z("subscribeEndpoint")) {
            return CommandType.SUBSCRIBE;
        }
        if (nv3Var.z("unsubscribeEndpoint")) {
            return CommandType.UNSUBSCRIBE;
        }
        if (nv3Var.z("playlistEditEndpoint")) {
            return resolvePlaylistAction(nv3Var.x("playlistEditEndpoint"));
        }
        if (nv3Var.z("likeEndpoint")) {
            return resolveLikeAction(nv3Var.x("likeEndpoint"));
        }
        if (nv3Var.z("feedbackEndpoint")) {
            return CommandType.FEEDBACK;
        }
        return CommandType.OTHER;
    }

    private static CommandType resolveLikeAction(nv3 nv3Var) {
        String k = nv3Var.v("status").k();
        if (k != null) {
            char c = 65535;
            switch (k.hashCode()) {
                case -1905342203:
                    if (k.equals("DISLIKE")) {
                        c = 0;
                        break;
                    }
                    break;
                case -682307436:
                    if (k.equals("INDIFFERENT")) {
                        c = 1;
                        break;
                    }
                    break;
                case 2336663:
                    if (k.equals("LIKE")) {
                        c = 2;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return CommandType.LIKE_DISLIKE;
                case 1:
                    return CommandType.LIKE_INDIFFERENT;
                case 2:
                    return CommandType.LIKE_LIKE;
            }
        }
        return CommandType.OTHER;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.snaptube.dataadapter.model.CommandType resolvePlaylistAction(o.nv3 r2) {
        /*
            java.lang.String r0 = "playlistId"
            o.av3 r0 = r2.v(r0)
            java.lang.String r0 = com.snaptube.dataadapter.youtube.YouTubeJsonUtil.getString(r0)
            java.lang.String r1 = "WL"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L5a
            java.lang.String r0 = "actions"
            boolean r1 = r2.z(r0)
            if (r1 == 0) goto L5a
            o.ou3 r2 = r2.w(r0)
            java.util.Iterator r2 = r2.iterator()
        L22:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L5a
            java.lang.Object r0 = r2.next()
            o.av3 r0 = (o.av3) r0
            o.nv3 r0 = r0.g()
            java.lang.String r1 = "action"
            o.av3 r0 = r0.v(r1)
            java.lang.String r0 = com.snaptube.dataadapter.youtube.YouTubeJsonUtil.getString(r0)
            java.lang.String r1 = "ACTION_ADD_VIDEO"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L47
            com.snaptube.dataadapter.model.CommandType r2 = com.snaptube.dataadapter.model.CommandType.ADD_TO_WATCH_LATER
            return r2
        L47:
            java.lang.String r1 = "ACTION_REMOVE_VIDEO_BY_VIDEO_ID"
            boolean r1 = r1.equals(r0)
            if (r1 != 0) goto L57
            java.lang.String r1 = "ACTION_REMOVE_VIDEO"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L22
        L57:
            com.snaptube.dataadapter.model.CommandType r2 = com.snaptube.dataadapter.model.CommandType.REMOVE_FROM_WATCH_LATER
            return r2
        L5a:
            com.snaptube.dataadapter.model.CommandType r2 = com.snaptube.dataadapter.model.CommandType.OTHER
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.dataadapter.youtube.CommandTypeResolver.resolvePlaylistAction(o.nv3):com.snaptube.dataadapter.model.CommandType");
    }
}
