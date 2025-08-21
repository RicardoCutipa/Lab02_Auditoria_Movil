package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.DownloadPartInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class tq1 {
    public static DownloadInfo a(String str, String str2, String str3, String str4) {
        if (h08.b(str)) {
            return null;
        }
        String k = gz8.k(str);
        DownloadInfo c = c(k.toUpperCase(), k, str3, str, 0L);
        c.setTag(str4);
        c.setThumbnail(str2);
        return c;
    }

    public static DownloadInfo b(String str, String str2, String str3, bd7 bd7Var) {
        if (h08.b(str)) {
            return null;
        }
        DownloadInfo e = e(bd7Var.getAlias(), str3, str2, Collections.singletonList(str), 0L);
        e.setTag(bd7Var.getTag());
        e.setMime(bd7Var.getMime());
        return e;
    }

    public static DownloadInfo c(String str, String str2, String str3, String str4, long j) {
        return e(str, str2, str3, Collections.singletonList(str4), j);
    }

    public static DownloadInfo d(String str, String str2, String str3, String str4, long j, String str5) {
        return f(str, str2, str3, Collections.singletonList(str4), j, str5);
    }

    public static DownloadInfo e(String str, String str2, String str3, List list, long j) {
        return f(str, str2, str3, list, j, null);
    }

    public static DownloadInfo f(String str, String str2, String str3, List list, long j, String str4) {
        DownloadPartInfo downloadPartInfo = new DownloadPartInfo(l(str3, str4), list, j);
        DownloadInfo downloadInfo = new DownloadInfo(str, str2);
        downloadInfo.setSize(j);
        downloadInfo.setPartList(Collections.singletonList(downloadPartInfo));
        return downloadInfo;
    }

    public static DownloadInfo g(String str, String str2) {
        String k = gz8.k(str);
        return e(k.toUpperCase(), k, str2, Collections.singletonList(str), 0L);
    }

    public static DownloadInfo h(String str, String str2, String str3, String str4) {
        return e(str, str2, str4, Collections.singletonList(str3), 0L);
    }

    public static List i(String str, String str2, String str3, List list, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(e(str, str2, str3, list, j));
        return arrayList;
    }

    public static DownloadInfo j(JSONObject jSONObject, String str) {
        String optString = jSONObject.optString(Format.Fields.DOWNLOAD_URL);
        if (optString != null && str != null) {
            String optString2 = jSONObject.optString(Format.Fields.ALIAS);
            String optString3 = jSONObject.optString(Format.Fields.EXT);
            String optString4 = jSONObject.optString(Format.Fields.TAG);
            String optString5 = jSONObject.optString(Format.Fields.CODEC);
            String optString6 = jSONObject.optString(Format.Fields.SIZE);
            String optString7 = jSONObject.optString(Format.Fields.THUMBNAIL);
            String optString8 = jSONObject.optString(Format.Fields.MIME);
            DownloadInfo c = c(optString2, optString3, str, optString, 0L);
            c.setTag(optString4);
            c.setMime(optString8);
            c.setCodec(Integer.valueOf(com.snaptube.video.videoextractor.impl.facebook.b.o(optString5)));
            c.setCodecStandard(com.snaptube.video.videoextractor.impl.facebook.b.p(optString5));
            c.setSize(mc5.a(optString6));
            c.setThumbnail(optString7);
            return c;
        }
        return null;
    }

    public static String k(DownloadInfo downloadInfo) {
        DownloadPartInfo downloadPartInfo;
        if (downloadInfo == null) {
            return null;
        }
        List<DownloadPartInfo> partList = downloadInfo.getPartList();
        if (su0.d(partList) || (downloadPartInfo = partList.get(0)) == null) {
            return null;
        }
        List<String> urlList = downloadPartInfo.getUrlList();
        if (su0.d(urlList)) {
            return null;
        }
        return urlList.get(0);
    }

    public static Map l(String str, String str2) {
        HashMap hashMap = new HashMap();
        if (oq7.i(str)) {
            hashMap.put(HttpHeader.KEY_REFERER, str);
        }
        if (oq7.i(str2)) {
            hashMap.put("User-Agent", str2);
        }
        return hashMap;
    }

    public static String m(DownloadInfo downloadInfo, int i) {
        return n(downloadInfo.getAlias(), downloadInfo.getFormatExt(), i);
    }

    public static String n(String str, String str2, int i) {
        return String.format("%s:%s:%d", str, str2, Integer.valueOf(i));
    }

    public static boolean o(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.getPartList() != null && !downloadInfo.getPartList().isEmpty()) {
            return true;
        }
        return false;
    }

    public static void p(Map map) {
        map.put("useGetForVideoSize", Boolean.TRUE);
    }

    public static void q(DownloadInfo downloadInfo, bd7 bd7Var) {
        if (downloadInfo != null && bd7Var != null) {
            downloadInfo.setAlias(bd7Var.getAlias());
            downloadInfo.setTag(bd7Var.getTag());
            downloadInfo.setMime(bd7Var.getMime());
        }
    }
}
