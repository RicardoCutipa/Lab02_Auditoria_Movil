package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.search.plugin.log.SearchError;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.search.SearchResult;
import com.wandoujia.em.common.proto.Channel;
import com.wandoujia.em.common.proto.Picture;
import com.wandoujia.em.common.proto.Thumbnail;
import com.wandoujia.em.common.proto.Video;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import o.nh7;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class s28 {
    public final boolean a(int i, JSONObject jSONObject, String str) {
        if (i != 2483) {
            if (!jSONObject.has("data")) {
                if (!jSONObject.has("data")) {
                    if (!jSONObject.has("block_code")) {
                        return false;
                    }
                    SearchError searchError = SearchError.SERVER_ERROR;
                    throw new SearchException(searchError, "keyWord:" + str + " code:" + i + " " + jSONObject);
                }
                SearchError searchError2 = SearchError.SERVER_ERROR;
                throw new SearchException(searchError2, "keyWord:" + str + " code:" + i + " " + jSONObject);
            }
            return false;
        }
        SearchError searchError3 = SearchError.NO_LOGIN_ERROR;
        throw new SearchException(searchError3, "keyWord:" + str + " need login " + jSONObject);
    }

    public final String b(int i, String str) {
        String str2;
        if (i > 0) {
            zp7 zp7Var = zp7.a;
            String quantityString = PhoenixApplication.y().getResources().getQuantityString(R.plurals.view_count, i);
            cr3.e(quantityString, "getAppContext().resource…iew_count, followerCount)");
            str2 = String.format(quantityString, Arrays.copyOf(new Object[]{em8.a(i)}, 1));
            cr3.e(str2, "format(...)");
        } else {
            str2 = "";
        }
        if (str2.length() != 0) {
            if (str.length() == 0) {
                return str2;
            }
            zp7 zp7Var2 = zp7.a;
            String format = String.format("%s ｜ %s", Arrays.copyOf(new Object[]{str, str2}, 2));
            cr3.e(format, "format(...)");
            return format;
        }
        return str;
    }

    public final String c(String str) {
        String a = nh7.d.h.a();
        return a + "/@" + str;
    }

    public final String d(JSONObject jSONObject, String str) {
        String optString = jSONObject.optString("sec_uid");
        if (optString != null && optString.length() != 0) {
            str = optString;
        }
        cr3.e(str, "secUid");
        return c(str);
    }

    public final String e(String str, String str2) {
        String a = nh7.d.h.a();
        return a + "/@" + str + "/video/" + str2;
    }

    public final String f(JSONObject jSONObject) {
        JSONArray jSONArray;
        JSONObject optJSONObject = jSONObject.optJSONObject("avatar_thumb");
        String str = null;
        if (optJSONObject != null) {
            jSONArray = optJSONObject.optJSONArray("url_list");
        } else {
            jSONArray = null;
        }
        if (jSONArray != null) {
            if (jSONArray.length() <= 0) {
                str = "";
            } else {
                str = jSONArray.optString(0);
            }
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final List g(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        JSONArray optJSONArray = jSONObject.optJSONArray("user_list");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                Channel channel = new Channel();
                JSONObject optJSONObject = optJSONArray.optJSONObject(i).optJSONObject("user_info");
                if (optJSONObject != null) {
                    cr3.e(optJSONObject, "userInfoObject");
                    String optString = optJSONObject.optString("unique_id");
                    channel.setChannelId(optJSONObject.optString("uid"));
                    channel.setTitle(optString);
                    int optInt = optJSONObject.optInt("follower_count");
                    String optString2 = optJSONObject.optString("nickname");
                    cr3.e(optString2, "it.optString(\"nickname\")");
                    channel.setVideoCountText(b(optInt, optString2));
                    cr3.e(optString, "userName");
                    channel.setUrl(d(optJSONObject, optString));
                    Picture picture = new Picture();
                    picture.setSmallsList(uu0.d(f(optJSONObject)));
                    channel.setPicture(picture);
                }
                if (pc1.c(channel)) {
                    arrayList.add(channel);
                }
            }
        }
        return arrayList;
    }

    public final SearchResult h(JSONObject jSONObject) {
        SearchResult.a aVar = new SearchResult.a();
        k(aVar, jSONObject);
        JSONArray optJSONArray = jSONObject.optJSONArray("data");
        if (optJSONArray != null) {
            int length = optJSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                int optInt = optJSONObject.optInt("type", -1);
                if (optInt != 1) {
                    if (optInt == 4) {
                        cr3.e(optJSONObject, "detailObject");
                        for (Channel channel : g(optJSONObject)) {
                            aVar.f(SearchResult.entityBuilder().c(channel).b());
                        }
                    }
                } else {
                    cr3.e(optJSONObject, "detailObject");
                    Video j = j(optJSONObject);
                    if (j != null) {
                        aVar.f(SearchResult.entityBuilder().o(j).b());
                    }
                }
            }
        }
        SearchResult g = aVar.g();
        cr3.e(g, "searchResultBuilder.build()");
        return g;
    }

    public final SearchResult i(String str, String str2) {
        cr3.f(str2, "jsonStr");
        JSONObject jSONObject = new JSONObject(str2);
        if (!a(jSONObject.optInt("status_code"), jSONObject, str)) {
            return h(jSONObject);
        }
        SearchResult searchResult = SearchResult.EMPTY;
        cr3.e(searchResult, "{\n      SearchResult.EMPTY\n    }");
        return searchResult;
    }

    public final Video j(JSONObject jSONObject) {
        JSONObject optJSONObject;
        Long l;
        String str;
        Video video = new Video();
        JSONObject optJSONObject2 = jSONObject.optJSONObject("item");
        if (optJSONObject2 != null) {
            video.setTitle(optJSONObject2.optString(CampaignEx.JSON_KEY_DESC));
            JSONObject optJSONObject3 = optJSONObject2.optJSONObject("video");
            if (optJSONObject3 != null) {
                cr3.e(optJSONObject3, "videoData");
                video.setDownloadUrl(optJSONObject3.optString("downloadAddr"));
                String optString = optJSONObject3.optString("originCover");
                Thumbnail thumbnail = new Thumbnail();
                thumbnail.setUrl(optString);
                video.setThumbnail(thumbnail);
                Picture picture = new Picture();
                picture.setMiddlesList(uu0.d(optString));
                video.setPictures(picture);
            }
            if (optJSONObject2.optJSONObject("stats") != null) {
                l = Long.valueOf(optJSONObject.optInt("playCount"));
            } else {
                l = null;
            }
            video.setPlayCount(l);
            JSONObject optJSONObject4 = optJSONObject2.optJSONObject("author");
            if (optJSONObject4 != null) {
                cr3.e(optJSONObject4, "authorData");
                str = optJSONObject4.optString("uniqueId");
            } else {
                str = null;
            }
            if (str == null) {
                str = "";
            }
            String optString2 = optJSONObject2.optString("id");
            cr3.e(optString2, "itemObject.optString(\"id\")");
            video.setClickUrl(e(str, optString2));
        }
        if (!pc1.m(video)) {
            return null;
        }
        return video;
    }

    public final void k(SearchResult.a aVar, JSONObject jSONObject) {
        String str;
        int optInt = jSONObject.optInt("has_more");
        JSONObject jSONObject2 = new JSONObject();
        if (optInt == 1) {
            str = String.valueOf(jSONObject.optInt("cursor"));
        } else {
            str = "-1";
        }
        jSONObject2.put("offset", str);
        jSONObject2.put("search_id", l(jSONObject));
        aVar.m(jSONObject2.toString());
    }

    public final String l(JSONObject jSONObject) {
        String str;
        JSONObject optJSONObject = jSONObject.optJSONObject("log_pb");
        String str2 = null;
        if (optJSONObject != null) {
            str = optJSONObject.optString("impr_id");
        } else {
            str = null;
        }
        if (str == null || str.length() == 0) {
            JSONObject optJSONObject2 = jSONObject.optJSONObject("extra");
            if (optJSONObject2 != null) {
                str2 = optJSONObject2.optString("logid");
            }
            return str2;
        }
        return str;
    }
}
