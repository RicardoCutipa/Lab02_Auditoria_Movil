package o;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.FileDataSource;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.wandoujia.mtdownload.dashmpd.download.DashMpdDownloadHelper;
import com.wandoujia.mtdownload.dashmpd.download.DashMpdException;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public final class z62 implements tb1 {
    @Override // o.tb1
    public ob1 a(String str, String str2) {
        mb1 e;
        cr3.f(str, "mpdUrl");
        cr3.f(str2, "localMpdFilePath");
        vb1 vb1Var = vb1.a;
        op7 c = vb1Var.c(str);
        if (DashMpdDownloadHelper.c.c(str2) > 0) {
            e = d(str2);
        } else {
            e = e(str);
        }
        vb1Var.b(c);
        return b(c, e);
    }

    public final ob1 b(op7 op7Var, mb1 mb1Var) {
        String str;
        String uri;
        String str2;
        boolean z;
        String str3;
        ArrayList arrayList = new ArrayList();
        int d = mb1Var.d();
        int i = 0;
        while (true) {
            String str4 = "";
            if (i >= d) {
                break;
            }
            do5 c = mb1Var.c(i);
            cr3.e(c, "manifest.getPeriod(periodIndex)");
            List list = c.c;
            cr3.e(list, "period.adaptationSets");
            int i2 = 10;
            ArrayList arrayList2 = new ArrayList(wu0.t(list, 10));
            Iterator it2 = list.iterator();
            int i3 = 0;
            while (it2.hasNext()) {
                Object next = it2.next();
                int i4 = i3 + 1;
                if (i3 < 0) {
                    vu0.s();
                }
                zc zcVar = (zc) next;
                List list2 = zcVar.c;
                cr3.e(list2, "exoAdapt.representations");
                ArrayList arrayList3 = new ArrayList(wu0.t(list2, i2));
                int i5 = 0;
                for (Object obj : list2) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        vu0.s();
                    }
                    bi6 bi6Var = (bi6) obj;
                    if (op7Var.b() == i && op7Var.a() == i3 && op7Var.c() == i5) {
                        z = true;
                    } else {
                        z = false;
                    }
                    String str5 = bi6Var.b.a;
                    if (str5 == null) {
                        str5 = str4;
                    }
                    cr3.e(str5, "exoRep.format.id ?: \"\"");
                    Format format = bi6Var.b;
                    int i7 = d;
                    int i8 = format.e;
                    String str6 = format.i;
                    if (str6 == null) {
                        str6 = str4;
                        str3 = str6;
                    } else {
                        str3 = str4;
                    }
                    cr3.e(str6, "exoRep.format.sampleMimeType ?: \"\"");
                    String str7 = bi6Var.b.f;
                    Iterator it3 = it2;
                    String str8 = bi6Var.c;
                    cr3.e(str8, "exoRep.baseUrl");
                    int i9 = i4;
                    String str9 = bi6Var.c;
                    cr3.e(str9, "exoRep.baseUrl");
                    cr3.e(bi6Var, "exoRep");
                    arrayList3.add(new yb1(str5, i8, str6, str7, str8, c(str9, bi6Var), z));
                    i5 = i6;
                    d = i7;
                    str4 = str3;
                    it2 = it3;
                    i3 = i3;
                    i4 = i9;
                }
                int i10 = d;
                String str10 = str4;
                Iterator it4 = it2;
                int i11 = i4;
                int i12 = zcVar.a;
                int i13 = zcVar.b;
                if (i13 != 1) {
                    if (i13 != 2) {
                        str2 = "unknown";
                    } else {
                        str2 = "video";
                    }
                } else {
                    str2 = MimeTypes.BASE_TYPE_AUDIO;
                }
                arrayList2.add(new kb1(i12, str2, arrayList3));
                d = i10;
                str4 = str10;
                it2 = it4;
                i3 = i11;
                i2 = 10;
            }
            arrayList.add(new xb1(String.valueOf(i), arrayList2));
            i++;
            d = d;
        }
        Uri uri2 = mb1Var.j;
        if (uri2 == null || (uri = uri2.toString()) == null) {
            str = "";
        } else {
            str = uri;
        }
        return new ob1(str, arrayList);
    }

    public final List c(String str, bi6 bi6Var) {
        ArrayList arrayList = new ArrayList();
        zb1 h = bi6Var.h();
        if (h == null) {
            return vu0.j();
        }
        int d = h.d(C.TIME_UNSET);
        if (d == 0) {
            return vu0.j();
        }
        rb6 j = bi6Var.j();
        if (j != null) {
            String uri = j.b(str).toString();
            cr3.e(uri, "initUri.resolveUri(baseUrl).toString()");
            arrayList.add(new q17(uri, 0L, 0L, 0L, 0L, true, null, 94, null));
        }
        for (int i = 0; i < d; i++) {
            long j2 = i;
            long timeUs = h.getTimeUs(j2);
            long a = h.a(j2, C.TIME_UNSET);
            rb6 b = h.b(j2);
            cr3.e(b, "segmentIndex.getSegmentUrl(i.toLong())");
            String uri2 = b.b(str).toString();
            cr3.e(uri2, "segmentUri.resolveUri(baseUrl).toString()");
            arrayList.add(new q17(uri2, b.a, b.b, timeUs, a, false, null, 64, null));
        }
        return arrayList;
    }

    public final mb1 d(String str) {
        File file = new File(str);
        if (file.exists()) {
            Object e = com.google.android.exoplayer2.upstream.h.e(new FileDataSource(), new nb1(), new DataSpec(Uri.fromFile(file)), 4);
            cr3.e(e, "load(\n      fileDataSour…DATA_TYPE_MANIFEST,\n    )");
            return (mb1) e;
        }
        throw new DashMpdException(1, "MPD file not found: " + str);
    }

    public final mb1 e(String str) {
        Uri parse = Uri.parse(str);
        cr3.e(parse, "parse(this)");
        nb1 nb1Var = new nb1();
        HttpDataSource createDataSource = new com.google.android.exoplayer2.upstream.e("dash-mpd").createDataSource();
        DataSpec dataSpec = new DataSpec(parse);
        createDataSource.a(dataSpec);
        mb1 parse2 = nb1Var.parse(parse, new uc1(createDataSource, dataSpec));
        cr3.e(parse2, "parser.parse(manifestUri, inputStream)");
        return parse2;
    }
}
