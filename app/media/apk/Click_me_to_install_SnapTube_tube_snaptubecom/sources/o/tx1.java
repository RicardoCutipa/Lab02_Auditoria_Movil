package o;

import android.content.Context;
import android.text.TextUtils;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.model.ClipInfo;
import com.wandoujia.download.model.DownloadUrlInfo;
import java.io.IOException;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import org.apache.http.Header;
/* loaded from: classes4.dex */
public abstract class tx1 {

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(DownloadUrlInfo downloadUrlInfo, DownloadUrlInfo downloadUrlInfo2) {
            if (downloadUrlInfo.getWeight() < downloadUrlInfo2.getWeight()) {
                return 1;
            }
            return -1;
        }
    }

    public static String a(DownloadUrlInfo downloadUrlInfo) {
        int i;
        String url = downloadUrlInfo.getUrl();
        if (downloadUrlInfo.getType() == 2 && downloadUrlInfo.getClipinfo() != null && !downloadUrlInfo.getClipinfo().isEmpty()) {
            int size = downloadUrlInfo.getClipinfo().size();
            if (size > 0) {
                i = new Random().nextInt(size);
            } else {
                i = 0;
            }
            String b = b(GlobalConfig.getAppContext(), downloadUrlInfo.getUrl());
            if (TextUtils.isEmpty(b)) {
                return url;
            }
            ClipInfo clipInfo = downloadUrlInfo.getClipinfo().get(i);
            if (clipInfo == null) {
                return url;
            }
            return d(b, clipInfo.getStart(), clipInfo.getEnd());
        }
        return url;
    }

    public static String b(Context context, String str) {
        try {
            return r73.c(str);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static long c(DownloadUrlInfo downloadUrlInfo) {
        try {
            Header firstHeader = r73.d(a(downloadUrlInfo)).getFirstHeader("Content-Length");
            if (firstHeader != null && !TextUtils.isEmpty(firstHeader.getValue())) {
                return lc5.f(firstHeader.getValue(), -1L);
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return -1L;
    }

    public static String d(String str, String str2, String str3) {
        int indexOf;
        int length;
        int indexOf2;
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3) || (indexOf = str.indexOf(str2)) == -1 || (indexOf2 = str.indexOf(str3, (length = indexOf + str2.length()))) == -1 || indexOf2 <= length) {
            return "";
        }
        return str.substring(length, indexOf2);
    }

    public static void e(List list) {
        Collections.sort(list, new a());
    }
}
