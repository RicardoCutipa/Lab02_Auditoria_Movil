package com.snaptube.dataadapter.youtube;

import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.google.gson.reflect.TypeToken;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.IconType;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.ReelCommand;
import com.snaptube.dataadapter.model.Shorts;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.model.Video;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import o.av3;
import o.b03;
import o.nv3;
import o.ou3;
import o.yu3;
/* loaded from: classes3.dex */
public class YouTubeJsonUtil {
    private static final Pattern NUMBER_WITH_TEXT_POSTFIX_PATTERN = Pattern.compile("([\\d,.]+)");

    public static av3 anyChild(nv3 nv3Var, String... strArr) {
        if (nv3Var == null) {
            return null;
        }
        for (String str : strArr) {
            av3 v = nv3Var.v(str);
            if (v != null) {
                return v;
            }
        }
        return null;
    }

    public static List<av3> filterVideoElements(ou3 ou3Var) {
        av3 av3Var;
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < ou3Var.size(); i++) {
            nv3 g = ou3Var.r(i).g();
            if (g.z(IntentUtil.KEY_SNAPTUBE_VIDEO_ID)) {
                av3Var = g;
            } else {
                Iterator it2 = g.u().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Map.Entry entry = (Map.Entry) it2.next();
                        if (((av3) entry.getValue()).n() && ((av3) entry.getValue()).g().z(IntentUtil.KEY_SNAPTUBE_VIDEO_ID)) {
                            av3Var = (av3) entry.getValue();
                            break;
                        }
                    } else {
                        av3Var = null;
                        break;
                    }
                }
            }
            if (av3Var == null) {
                av3Var = transformSubscriptionVideoElement(g);
            }
            if (av3Var == null) {
                av3Var = transformShotsVideoElement(g);
            }
            if (av3Var != null) {
                arrayList.add(av3Var);
            }
        }
        return arrayList;
    }

    @Nullable
    public static nv3 findFirstNodeByChildKeyValue(av3 av3Var, @Nonnull String str, @Nonnull String str2) {
        if (av3Var == null) {
            return null;
        }
        if (av3Var.l()) {
            Iterator it2 = av3Var.f().iterator();
            while (it2.hasNext()) {
                nv3 findFirstNodeByChildKeyValue = findFirstNodeByChildKeyValue((av3) it2.next(), str, str2);
                if (findFirstNodeByChildKeyValue != null) {
                    return findFirstNodeByChildKeyValue;
                }
            }
        } else if (av3Var.n()) {
            nv3 g = av3Var.g();
            Set<Map.Entry> u = g.u();
            for (Map.Entry entry : u) {
                if (((String) entry.getKey()).equals(str) && ((av3) entry.getValue()).o() && ((av3) entry.getValue()).k().equals(str2)) {
                    return g;
                }
            }
            for (Map.Entry entry2 : u) {
                if (((av3) entry2.getValue()).l() || ((av3) entry2.getValue()).n()) {
                    nv3 findFirstNodeByChildKeyValue2 = findFirstNodeByChildKeyValue((av3) entry2.getValue(), str, str2);
                    if (findFirstNodeByChildKeyValue2 != null) {
                        return findFirstNodeByChildKeyValue2;
                    }
                }
            }
        }
        return null;
    }

    public static boolean getBoolean(av3 av3Var) {
        if (av3Var == null || !av3Var.o()) {
            return false;
        }
        return av3Var.a();
    }

    public static ou3 getJsonArrayOrNull(nv3 nv3Var, String str) {
        av3 v = nv3Var.v(str);
        if (v == null || !v.l()) {
            return null;
        }
        return v.f();
    }

    public static String getString(av3 av3Var) {
        if (av3Var == null) {
            return null;
        }
        if (av3Var.o()) {
            return av3Var.k();
        }
        if (av3Var.n()) {
            nv3 g = av3Var.g();
            if (g.z("simpleText")) {
                return g.v("simpleText").k();
            }
            if (g.z("text")) {
                return getString(g.v("text"));
            }
            if (g.z("content")) {
                return getString(g.v("content"));
            }
            if (g.z("runs")) {
                ou3 w = g.w("runs");
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < w.size(); i++) {
                    if (w.r(i).g().z("text")) {
                        if (sb.length() > 0) {
                            sb.append(' ');
                        }
                        sb.append(w.r(i).g().v("text").k());
                    }
                }
                return sb.toString();
            }
            return "";
        }
        throw new IllegalArgumentException("Cannot get string from element");
    }

    public static String getSubString(av3 av3Var, int i, int i2) {
        String string = getString(av3Var);
        if (string != null && !string.isEmpty() && i2 <= string.length() && i >= 0 && i2 - i >= 0) {
            return string.substring(i, i2);
        }
        return string;
    }

    private static boolean isShortsEle(av3 av3Var) {
        String string = getString(JsonUtil.find(av3Var, "entityId"));
        if (!TextUtils.isEmpty(string) && string.startsWith("shorts-shelf-item")) {
            return true;
        }
        return false;
    }

    public static <T> List<T> nonNulls(List<T> list) {
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (T t : list) {
            if (t != null) {
                arrayList.add(t);
            }
        }
        return arrayList;
    }

    public static String optString(av3 av3Var) {
        String str;
        try {
            str = getString(av3Var);
        } catch (Exception unused) {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static Continuation parseContinuationFromArray(ou3 ou3Var, b03 b03Var) {
        nv3 findObject;
        if (ou3Var == null || ou3Var.size() == 0 || (findObject = JsonUtil.findObject(ou3Var.r(ou3Var.size() - 1), "continuationItemRenderer")) == null) {
            return null;
        }
        return (Continuation) b03Var.n(findObject, Continuation.class);
    }

    public static Long parseDuration(String str) {
        String[] split;
        long j = 0;
        if (str != null) {
            long j2 = 0;
            for (int i = 0; i < str.split(":").length; i++) {
                try {
                    j2 = (j2 * 60) + Integer.parseInt(split[i]);
                } catch (NumberFormatException unused) {
                }
            }
            j = j2;
        }
        return Long.valueOf(j);
    }

    public static IconType parseIconType(av3 av3Var) {
        if (av3Var == null) {
            return IconType.NONE;
        }
        if (av3Var.n()) {
            String string = getString(anyChild(av3Var.g(), "sprite_name", "iconType", "iconName"));
            if (string == null) {
                string = "";
            }
            String upperCase = string.toUpperCase();
            upperCase.hashCode();
            char c = 65535;
            switch (upperCase.hashCode()) {
                case -1905342203:
                    if (upperCase.equals("DISLIKE")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1348905963:
                    if (upperCase.equals("DISMISSAL")) {
                        c = 1;
                        break;
                    }
                    break;
                case -34833700:
                    if (upperCase.equals("WATCH_LATER")) {
                        c = 2;
                        break;
                    }
                    break;
                case 2336663:
                    if (upperCase.equals("LIKE")) {
                        c = 3;
                        break;
                    }
                    break;
                case 491339378:
                    if (upperCase.equals("UPLOADS")) {
                        c = 4;
                        break;
                    }
                    break;
                case 1858061540:
                    if (upperCase.equals("WATCH_HISTORY")) {
                        c = 5;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    return IconType.DISLIKE;
                case 1:
                    return IconType.DISMISSAL;
                case 2:
                    return IconType.WATCH_LATER;
                case 3:
                    return IconType.LIKE;
                case 4:
                    return IconType.UPLOADS;
                case 5:
                    return IconType.WATCH_HISTORY;
            }
        }
        return IconType.UNKNOWN;
    }

    public static <T> List<T> parseList(yu3 yu3Var, ou3 ou3Var, String str, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        if (ou3Var == null) {
            return arrayList;
        }
        for (int i = 0; i < ou3Var.size(); i++) {
            av3 r = ou3Var.r(i);
            if (str != null) {
                r = JsonUtil.find(r, str);
            }
            Object a = yu3Var.a(r, cls);
            if (a != null) {
                arrayList.add(a);
            }
        }
        return arrayList;
    }

    public static <T> List<T> parseListUnCatch(b03 b03Var, ou3 ou3Var, String str, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        if (ou3Var == null) {
            return arrayList;
        }
        for (int i = 0; i < ou3Var.size(); i++) {
            av3 r = ou3Var.r(i);
            if (str != null) {
                r = JsonUtil.find(r, str);
            }
            Object n = b03Var.n(r, cls);
            if (n != null) {
                arrayList.add(n);
            }
        }
        return arrayList;
    }

    public static Long parseNumber(String str) {
        if (str == null) {
            return 0L;
        }
        Matcher matcher = NUMBER_WITH_TEXT_POSTFIX_PATTERN.matcher(str);
        if (!matcher.find()) {
            return 0L;
        }
        return Long.valueOf(Long.parseLong(matcher.group(1).replaceAll("[^\\d]", "")));
    }

    public static PagedList<ReelCommand> parseShortSequence(nv3 nv3Var, b03 b03Var) {
        ou3 w = nv3Var.w(RemoteConfigConstants$ResponseFieldKey.ENTRIES);
        if (w != null && w.size() != 0) {
            return new PagedList<>((List) b03Var.o(w, new TypeToken<List<ReelCommand>>() { // from class: com.snaptube.dataadapter.youtube.YouTubeJsonUtil.1
            }.getType()), (Continuation) b03Var.n(nv3Var, Continuation.class));
        }
        return PagedList.empty();
    }

    public static List<Thumbnail> parseThumbnail(av3 av3Var, yu3 yu3Var) {
        ou3 ou3Var = null;
        if (av3Var == null || av3Var.m()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (av3Var.l()) {
            ou3Var = av3Var.f();
        } else if (av3Var.n()) {
            nv3 g = av3Var.g();
            if (g.z("thumbnails")) {
                ou3Var = g.w("thumbnails");
            } else if (g.z("sources")) {
                ou3Var = g.w("sources");
            } else {
                Thumbnail thumbnail = (Thumbnail) yu3Var.a(g, Thumbnail.class);
                if (thumbnail == null) {
                    return Collections.emptyList();
                }
                return Collections.singletonList(thumbnail);
            }
        }
        if (ou3Var != null) {
            for (int i = 0; i < ou3Var.size(); i++) {
                arrayList.add((Thumbnail) yu3Var.a(ou3Var.r(i), Thumbnail.class));
            }
            return arrayList;
        }
        String simpleName = av3Var.getClass().getSimpleName();
        throw new IllegalArgumentException("cannot get thumbnail from " + simpleName);
    }

    public static PagedList<Video> parseVideoList(nv3 nv3Var, yu3 yu3Var) {
        Video video;
        if (nv3Var == null) {
            return PagedList.empty();
        }
        Continuation continuation = (Continuation) yu3Var.a(nv3Var.v("continuations"), Continuation.class);
        if (!nv3Var.z("contents")) {
            return PagedList.empty();
        }
        ou3 w = nv3Var.w("contents");
        List<av3> filterVideoElements = filterVideoElements(w);
        ArrayList arrayList = new ArrayList(filterVideoElements.size());
        for (av3 av3Var : filterVideoElements) {
            if (isShortsEle(av3Var)) {
                video = shorts2Video((Shorts) yu3Var.a(av3Var, Shorts.class));
            } else {
                video = (Video) yu3Var.a(av3Var, Video.class);
            }
            if (video != null) {
                arrayList.add(video);
            }
        }
        if (continuation == null) {
            continuation = (Continuation) yu3Var.a(JsonUtil.findObject(w, "continuationItemRenderer"), Continuation.class);
        }
        return new PagedList<>(arrayList, continuation);
    }

    private static Video shorts2Video(Shorts shorts) {
        if (shorts == null) {
            return null;
        }
        String videoId = shorts.getReelWatchEndpoint().getVideoId();
        if (TextUtils.isEmpty(videoId)) {
            return null;
        }
        return Video.builder().thumbnails(shorts.getThumbnails()).title(shorts.getTitle()).viewsTextShort(shorts.getViewCountText()).navigationEndpoint(Endpoints.shorts(videoId)).videoId(videoId).build();
    }

    private static nv3 transformShotsVideoElement(av3 av3Var) {
        nv3 findObject = JsonUtil.findObject(av3Var, "richItemRenderer", "content", "reelItemRenderer");
        if (findObject == null) {
            return JsonUtil.findObject(av3Var, "richItemRenderer", "content", "shortsLockupViewModel");
        }
        return findObject;
    }

    public static nv3 transformSubscriptionVideoElement(av3 av3Var) {
        nv3 g;
        nv3 findObject = JsonUtil.findObject(av3Var, "itemSectionRenderer", "videoWithContextRenderer");
        if (findObject != null) {
            return findObject;
        }
        nv3 findObject2 = JsonUtil.findObject(av3Var, "shelfRenderer");
        nv3 findObject3 = JsonUtil.findObject(findObject2, "videoRenderer");
        if (findObject3 != null && findObject2 != null) {
            nv3 nv3Var = new nv3();
            ou3 findArray = JsonUtil.findArray(findObject3, "ownerText", "runs");
            if (findArray == null) {
                g = findObject2.x("title");
            } else {
                g = findArray.r(0).g();
            }
            nv3Var.p(Format.Fields.THUMBNAIL, JsonUtil.find(findObject3, "channelThumbnail"));
            nv3Var.p("title", g);
            findObject3.p("ownerWithThumbnail", nv3Var);
        }
        return findObject3;
    }

    public static ou3 getJsonArrayOrNull(av3 av3Var) {
        if (av3Var == null || !av3Var.l()) {
            return null;
        }
        return av3Var.f();
    }

    public static <T> List<T> parseList(b03 b03Var, ou3 ou3Var, String str, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        if (ou3Var == null) {
            return arrayList;
        }
        for (int i = 0; i < ou3Var.size(); i++) {
            av3 r = ou3Var.r(i);
            if (str != null) {
                r = JsonUtil.find(r, str);
            }
            try {
                Object n = b03Var.n(r, cls);
                if (n != null) {
                    arrayList.add(n);
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return arrayList;
    }

    public static PagedList<Video> parseVideoList(nv3 nv3Var, b03 b03Var) {
        Continuation continuation = (Continuation) b03Var.n(nv3Var.v("continuations"), Continuation.class);
        ou3 w = nv3Var.w("contents");
        if (w == null) {
            return PagedList.empty();
        }
        if (continuation == null) {
            continuation = parseContinuationFromArray(w, b03Var);
        }
        List<av3> filterVideoElements = filterVideoElements(w);
        ArrayList arrayList = new ArrayList(filterVideoElements.size());
        for (av3 av3Var : filterVideoElements) {
            arrayList.add((Video) b03Var.n(av3Var, Video.class));
        }
        return new PagedList<>(arrayList, continuation);
    }
}
