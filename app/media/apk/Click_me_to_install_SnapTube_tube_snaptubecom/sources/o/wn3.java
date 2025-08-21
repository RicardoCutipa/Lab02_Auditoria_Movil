package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.impl.instagram.InstagramCodec;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class wn3 {
    public static Format b(List list) {
        ArrayList arrayList = new ArrayList(Arrays.asList(InstagramCodec.values()));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (((bd7) it2.next()).getId() <= InstagramCodec.CLASSIC_MP3.getId()) {
                it2.remove();
            }
        }
        return e(list, arrayList);
    }

    public static Format c(List list, String str) {
        Format b;
        if (list != null && !list.isEmpty() && str != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                Format format = (Format) it2.next();
                if (h08.a(format.getTag(), str)) {
                    return format;
                }
            }
            if (str.equals(InstagramCodec.CLASSIC_REEL_VIDEO.getTag())) {
                Format d = d(list);
                if (d != null) {
                    return d;
                }
            } else if (str.equals(InstagramCodec.CLASSIC_MP3.getTag()) && (b = b(list)) != null) {
                return b;
            }
            InstagramCodec a = bn3.a(str);
            if (a != null) {
                Iterator it3 = list.iterator();
                while (it3.hasNext()) {
                    Format format2 = (Format) it3.next();
                    if (format2.getMime().equals(a.getMime())) {
                        return format2;
                    }
                }
            }
            return (Format) list.get(list.size() - 1);
        }
        return null;
    }

    public static Format d(List list) {
        ArrayList arrayList = new ArrayList(Arrays.asList(InstagramCodec.values()));
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            bd7 bd7Var = (bd7) it2.next();
            if (bd7Var.getId() > InstagramCodec.INS_1080P.getId() || bd7Var == InstagramCodec.CLASSIC_REEL_VIDEO) {
                it2.remove();
            }
        }
        return e(list, arrayList);
    }

    public static Format e(List list, List list2) {
        Collections.sort(list2, new Comparator() { // from class: o.vn3
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int g;
                g = wn3.g((bd7) obj, (bd7) obj2);
                return g;
            }
        });
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            bd7 bd7Var = (bd7) it2.next();
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                Format format = (Format) it3.next();
                if (format.getTag().equals(bd7Var.getTag())) {
                    return format;
                }
            }
        }
        return null;
    }

    public static boolean f(String str) {
        return yb8.d(str, "instagram.com", "ig.me");
    }

    public static /* synthetic */ int g(bd7 bd7Var, bd7 bd7Var2) {
        return bd7Var2.getId() - bd7Var.getId();
    }
}
