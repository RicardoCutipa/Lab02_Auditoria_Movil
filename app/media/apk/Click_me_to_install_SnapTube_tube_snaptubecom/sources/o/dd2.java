package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.impl.facebook.FacebookCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public class dd2 {
    public static Format b(List list, String str) {
        String str2 = "mp3";
        if (!str.contains("mp3")) {
            str2 = DownloadInfo.EXT_MP4;
            if (!str.contains(DownloadInfo.EXT_MP4)) {
                str2 = "m4a";
            }
        }
        Iterator it2 = list.iterator();
        Format format = null;
        while (it2.hasNext()) {
            Format format2 = (Format) it2.next();
            String tag = format2.getTag();
            if (!h08.b(tag) && g(tag)) {
                if (format == null) {
                    format = format2;
                }
                if (tag.contains(str2)) {
                    return format2;
                }
            }
        }
        return format;
    }

    public static Format c(List list, String str) {
        if (list != null && !list.isEmpty() && str != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Format format = (Format) it2.next();
                if (h08.a(format.getTag(), str)) {
                    return format;
                }
            }
            Format e = e(list, str);
            if (e != null) {
                return e;
            }
            return (Format) list.get(list.size() - 1);
        }
        return null;
    }

    public static Format d(List list, int i, boolean z) {
        Iterator it2 = list.iterator();
        Format format = null;
        int i2 = Integer.MAX_VALUE;
        while (it2.hasNext()) {
            Format format2 = (Format) it2.next();
            int m = m(format2.getTag());
            if (m != 0 && ((z && m < i) || (!z && m > i))) {
                int abs = Math.abs(i - m);
                if (abs < i2) {
                    format = format2;
                    i2 = abs;
                }
            }
        }
        return format;
    }

    public static Format e(List list, String str) {
        if (g(str)) {
            return b(list, str);
        }
        boolean z = true;
        if (!str.equals(FacebookCodec.FBVideo.FB_SD.getTag()) && !str.equals(FacebookCodec.FBVideo.FB_SD_480P.getTag()) && m(str) >= 720) {
            z = false;
        }
        return d(list, 720, z);
    }

    public static boolean f(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            if (FacebookCodec.d(((Format) it2.next()).getTag())) {
                return true;
            }
        }
        return false;
    }

    public static boolean g(String str) {
        for (FacebookCodec.FBAudio fBAudio : FacebookCodec.FBAudio.values()) {
            if (h08.a(fBAudio.getTag(), str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean h(String str) {
        if (h08.b(str)) {
            return false;
        }
        if (!str.contains("facebook.com") && !str.contains("fb.watch")) {
            return false;
        }
        return true;
    }

    public static boolean i(String str) {
        if (h08.b(str)) {
            return false;
        }
        if (!yb8.d(str, "facebook.com", "fb.watch") && !str.equals("www.facebook.com")) {
            return false;
        }
        return true;
    }

    public static boolean j(String str) {
        return FacebookCodec.FBAudio.MP4_TO_MP3.getTag().equals(str);
    }

    public static boolean k(String str) {
        return FacebookCodec.FBAudio.VIDEO_TO_MP4.getTag().equals(str);
    }

    public static /* synthetic */ int l(Format format, Format format2) {
        if (h08.b(format.getTag())) {
            return 1;
        }
        if (h08.b(format2.getTag()) || h08.b(format.getAlias())) {
            return -1;
        }
        if (h08.b(format2.getAlias())) {
            return 1;
        }
        try {
            return Integer.parseInt(format.getAlias().replaceAll("[^0-9]", "")) - Integer.parseInt(format2.getAlias().replaceAll("[^0-9]", ""));
        } catch (Exception unused) {
            return format.getAlias().compareTo(format2.getAlias());
        }
    }

    public static int m(String str) {
        if (str != null && !str.isEmpty()) {
            Matcher matcher = Pattern.compile("(\\d+)(?=[pk])", 2).matcher(str);
            if (matcher.find()) {
                try {
                    return Integer.parseInt(matcher.group(1));
                } catch (NumberFormatException unused) {
                }
            }
        }
        return 0;
    }

    public static void n(List list) {
        Collections.sort(list, new Comparator() { // from class: o.cd2
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int l;
                l = dd2.l((Format) obj, (Format) obj2);
                return l;
            }
        });
    }
}
