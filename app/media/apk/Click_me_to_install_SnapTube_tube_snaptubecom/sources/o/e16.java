package o;

import android.net.Uri;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.MpdItem;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import kotlin.Result;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
/* loaded from: classes3.dex */
public final class e16 {
    public static final e16 a = new e16();

    public static final int g(om4 om4Var, om4 om4Var2) {
        return om4Var.a.getOriginTag() - om4Var2.a.getOriginTag();
    }

    public static final void h(nm4 nm4Var) {
        cr3.f(nm4Var, "mediaInfo");
        if (!n53.k()) {
            return;
        }
        e16 e16Var = a;
        List f = e16Var.f(nm4Var);
        if (f.isEmpty()) {
            f = e16Var.e(nm4Var);
        }
        if (!f.isEmpty()) {
            nm4Var.i = f;
        }
    }

    public final void b(int i, int i2) {
        if (i != 0 && i2 != 0) {
            if (Math.abs(i - i2) <= Math.min(i * 0.01f, 60.0f)) {
                return;
            }
            throw new ExtractException(27, i + " != " + i2);
        }
    }

    public final List c(String str) {
        List<om4> m = vu0.m(om4.b(String.valueOf(YoutubeCodec.M4A_MOCK_WITH_MP4.getOriginTag()), false), om4.b(String.valueOf(YoutubeCodec.MP3_MOCK_128K_WITH_MP4.getOriginTag()), false));
        ArrayList arrayList = new ArrayList(wu0.t(m, 10));
        for (om4 om4Var : m) {
            om4Var.c = str;
            arrayList.add(om4Var);
        }
        return arrayList;
    }

    public final String d(String str) {
        List a2;
        String str2;
        if (str == null) {
            return "";
        }
        String path = Uri.parse(str).getPath();
        Regex regex = new Regex("/itag/(\\d+)");
        if (path == null) {
            path = "";
        }
        qi4 find$default = Regex.find$default(regex, path, 0, 2, null);
        if (find$default == null || (a2 = find$default.a()) == null || (str2 = (String) a2.get(1)) == null) {
            return "";
        }
        return str2;
    }

    public final List e(nm4 nm4Var) {
        String str = nm4Var.u;
        if (str != null && str.length() != 0) {
            List<MpdItem> d = wg4.d(str);
            if (d.isEmpty()) {
                return vu0.j();
            }
            int i = nm4Var.z;
            cr3.e(d, "dashMpdList");
            b(i, (int) ((MpdItem) CollectionsKt___CollectionsKt.X(d)).c());
            ArrayList arrayList = new ArrayList();
            for (MpdItem mpdItem : d) {
                om4 b = om4.b(a.d(mpdItem.j()), true);
                if (b != null) {
                    cr3.e(b, "createMediaItem(tag, true)");
                    ub1 ub1Var = ub1.a;
                    cr3.e(str, "mpdUrl");
                    b.c = ub1Var.a(str, mpdItem.g(), mpdItem.d(), mpdItem.i());
                } else {
                    b = null;
                }
                if (b != null) {
                    arrayList.add(b);
                }
            }
            return arrayList;
        }
        return vu0.j();
    }

    public final List f(nm4 nm4Var) {
        ArrayList arrayList;
        Object m508constructorimpl;
        String str = nm4Var.v;
        if (!bg4.d(str)) {
            return vu0.j();
        }
        ArrayList arrayList2 = new ArrayList();
        try {
            List<DownloadInfo> f = bg4.f(str);
            Object obj = null;
            if (f != null) {
                arrayList = new ArrayList();
                for (DownloadInfo downloadInfo : f) {
                    om4 b = om4.b(a.d(downloadInfo.getDownloadUrl()), false);
                    if (b != null) {
                        cr3.e(b, "createMediaItem(tag, false)");
                        ub1 ub1Var = ub1.a;
                        String downloadUrl = downloadInfo.getDownloadUrl();
                        cr3.e(downloadUrl, "downloadInfo.downloadUrl");
                        b.c = ub1Var.b(downloadUrl);
                    } else {
                        b = null;
                    }
                    if (b != null) {
                        arrayList.add(b);
                    }
                }
            } else {
                arrayList = null;
            }
            if (arrayList != null && (!arrayList.isEmpty())) {
                try {
                    Result.a aVar = Result.Companion;
                    m508constructorimpl = Result.m508constructorimpl(Double.valueOf(bg4.i(((om4) CollectionsKt___CollectionsKt.X(arrayList)).c)));
                } catch (Throwable th) {
                    Result.a aVar2 = Result.Companion;
                    m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th));
                }
                if (!Result.m513isFailureimpl(m508constructorimpl)) {
                    obj = m508constructorimpl;
                }
                Double d = (Double) obj;
                if (d != null) {
                    a.b(nm4Var.z, (int) d.doubleValue());
                }
                String str2 = ((om4) CollectionsKt___CollectionsKt.p0(arrayList, new Comparator() { // from class: o.d16
                    @Override // java.util.Comparator
                    public final int compare(Object obj2, Object obj3) {
                        int g;
                        g = e16.g((om4) obj2, (om4) obj3);
                        return g;
                    }
                })).c;
                ub1 ub1Var2 = ub1.a;
                cr3.e(str2, "minVideoDownloadUrl");
                String b2 = ub1Var2.b(str2);
                cr3.e(b2, "minVideoDownloadUrl");
                arrayList2.addAll(c(b2));
                arrayList2.addAll(arrayList);
            }
        } catch (ExtractException e) {
            throw e;
        } catch (Exception unused) {
        }
        return arrayList2;
    }
}
