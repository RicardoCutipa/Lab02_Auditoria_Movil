package com.snaptube.video.videoextractor.impl.facebook;

import com.snaptube.video.videoextractor.impl.facebook.FacebookCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import o.h08;
import o.kn8;
import o.rq1;
import o.su0;
import o.tq1;
/* loaded from: classes4.dex */
public class c {
    public final DownloadInfo a;
    public final DownloadInfo b;
    public final DownloadInfo c;
    public final DownloadInfo d;
    public final List e;

    /* loaded from: classes4.dex */
    public static class b {
        public DownloadInfo a;
        public DownloadInfo b;
        public DownloadInfo c;
        public DownloadInfo d;
        public List e;

        public c a() {
            return new c(this.a, this.b, this.c, this.e, this.d);
        }

        public b b(DownloadInfo downloadInfo) {
            this.c = downloadInfo;
            return this;
        }

        public b c(List list) {
            this.e = list;
            Collections.sort(list, new rq1());
            return this;
        }

        public b d(DownloadInfo downloadInfo) {
            this.a = downloadInfo;
            return this;
        }

        public b e(DownloadInfo downloadInfo) {
            this.d = downloadInfo;
            return this;
        }

        public b f(DownloadInfo downloadInfo) {
            this.b = downloadInfo;
            return this;
        }
    }

    public static b l() {
        return new b();
    }

    public static c m(DownloadInfo downloadInfo) {
        return l().e(downloadInfo).a();
    }

    public final List a() {
        ArrayList arrayList = new ArrayList();
        if (j()) {
            arrayList.add(this.d);
            return arrayList;
        }
        o(arrayList);
        List p = p();
        if (su0.e(p)) {
            arrayList.addAll(p);
        }
        return arrayList;
    }

    public final DownloadInfo b(String str, FacebookCodec.FBAudio fBAudio, String str2) {
        DownloadInfo h = tq1.h(fBAudio.getAlias(), str2, str, "");
        h.setAlias(fBAudio.getAlias());
        h.setTag(fBAudio.getTag());
        h.setMime(fBAudio.getMime());
        h.setFormatExt(str2);
        return h;
    }

    public final List c() {
        ArrayList arrayList = new ArrayList();
        if (j()) {
            arrayList.add(this.d);
        } else {
            DownloadInfo downloadInfo = this.c;
            if (downloadInfo != null) {
                arrayList.add(downloadInfo);
            }
            if (r()) {
                arrayList.addAll(this.e);
            } else {
                DownloadInfo downloadInfo2 = this.a;
                if (downloadInfo2 != null) {
                    arrayList.add(downloadInfo2);
                }
                DownloadInfo downloadInfo3 = this.b;
                if (downloadInfo3 != null) {
                    arrayList.add(downloadInfo3);
                }
            }
        }
        return arrayList;
    }

    public final void d(List list) {
        int i;
        if (su0.d(list)) {
            return;
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            DownloadInfo downloadInfo = (DownloadInfo) it2.next();
            if (downloadInfo.getCodec() != null) {
                i = downloadInfo.getCodec().intValue();
            } else {
                i = 0;
            }
            if (9 == i) {
                it2.remove();
            }
        }
    }

    public List e() {
        ArrayList arrayList = new ArrayList();
        DownloadInfo downloadInfo = this.c;
        if (downloadInfo != null) {
            arrayList.add(downloadInfo);
        }
        DownloadInfo downloadInfo2 = this.b;
        if (downloadInfo2 != null) {
            arrayList.add(downloadInfo2);
        }
        DownloadInfo downloadInfo3 = this.a;
        if (downloadInfo3 != null) {
            arrayList.add(downloadInfo3);
        }
        List list = this.e;
        if (list != null) {
            arrayList.addAll(list);
        }
        return arrayList;
    }

    public final DownloadInfo f() {
        if (su0.d(this.e)) {
            return null;
        }
        for (DownloadInfo downloadInfo : this.e) {
            if (FacebookCodec.c(downloadInfo.getMime())) {
                return downloadInfo;
            }
        }
        return null;
    }

    public DownloadInfo g() {
        DownloadInfo downloadInfo = this.d;
        if (downloadInfo != null) {
            return downloadInfo;
        }
        DownloadInfo downloadInfo2 = this.a;
        if (downloadInfo2 != null) {
            return downloadInfo2;
        }
        DownloadInfo downloadInfo3 = this.b;
        if (downloadInfo3 != null) {
            return downloadInfo3;
        }
        List list = this.e;
        if (list != null) {
            return (DownloadInfo) list.get(list.size() - 1);
        }
        return null;
    }

    public List h() {
        if (kn8.j().d().h()) {
            return a();
        }
        return c();
    }

    public final DownloadInfo i() {
        DownloadInfo downloadInfo = this.b;
        if (downloadInfo != null) {
            return downloadInfo;
        }
        DownloadInfo downloadInfo2 = this.a;
        if (downloadInfo2 != null) {
            return downloadInfo2;
        }
        if (!su0.d(this.e)) {
            for (DownloadInfo downloadInfo3 : this.e) {
                if (FacebookCodec.g(downloadInfo3.getMime())) {
                    return downloadInfo3;
                }
            }
            return null;
        }
        return null;
    }

    public final boolean j() {
        if (this.d != null) {
            return true;
        }
        return false;
    }

    public boolean k() {
        if (this.a == null && this.b == null && !su0.e(this.e) && this.d == null) {
            return false;
        }
        return true;
    }

    public final int n(String str) {
        if (h08.b(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str.replaceAll("[^0-9]", ""));
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    public final void o(List list) {
        DownloadInfo downloadInfo = this.c;
        if (downloadInfo == null) {
            downloadInfo = f();
        }
        DownloadInfo i = i();
        if (downloadInfo != null) {
            if (FacebookCodec.FBAudio.Mp4.getMime().equals(downloadInfo.getMime())) {
                list.add(downloadInfo);
                list.add(b(downloadInfo.getDownloadUrl(), FacebookCodec.FBAudio.MP4_TO_MP3, "mp3"));
                return;
            } else if (FacebookCodec.FBAudio.MP3.getMime().equals(downloadInfo.getMime())) {
                if (i != null) {
                    list.add(b(downloadInfo.getDownloadUrl(), FacebookCodec.FBAudio.VIDEO_TO_MP4, "m4a"));
                }
                list.add(downloadInfo);
                return;
            }
        }
        if (i != null && FacebookCodec.g(i.getMime())) {
            list.add(b(i.getDownloadUrl(), FacebookCodec.FBAudio.VIDEO_TO_MP4, "m4a"));
            list.add(b(i.getDownloadUrl(), FacebookCodec.FBAudio.VIDEO_TO_MP3, "mp3"));
        }
    }

    public final List p() {
        ArrayList arrayList = new ArrayList();
        if (this.b == null && this.a == null) {
            if (su0.e(this.e)) {
                arrayList.addAll(this.e);
            }
            d(arrayList);
            return arrayList;
        } else if (su0.d(this.e)) {
            DownloadInfo downloadInfo = this.b;
            if (downloadInfo != null) {
                arrayList.add(downloadInfo);
            }
            DownloadInfo downloadInfo2 = this.a;
            if (downloadInfo2 != null) {
                arrayList.add(downloadInfo2);
            }
            return arrayList;
        } else {
            boolean z = false;
            boolean z2 = false;
            for (DownloadInfo downloadInfo3 : this.e) {
                String alias = downloadInfo3.getAlias();
                if (!h08.b(alias)) {
                    int n = n(alias);
                    if (n < 480) {
                        arrayList.add(downloadInfo3);
                    } else if (n == 480) {
                        DownloadInfo downloadInfo4 = this.b;
                        if (downloadInfo4 != null && !z) {
                            arrayList.add(downloadInfo4);
                            z = true;
                        }
                    } else if (n < 720) {
                        DownloadInfo downloadInfo5 = this.b;
                        if (downloadInfo5 != null && !z) {
                            arrayList.add(downloadInfo5);
                            z = true;
                        }
                        arrayList.add(downloadInfo3);
                    } else if (n == 720) {
                        DownloadInfo downloadInfo6 = this.a;
                        if (downloadInfo6 != null && !z2) {
                            arrayList.add(downloadInfo6);
                            z2 = true;
                        }
                    } else {
                        DownloadInfo downloadInfo7 = this.a;
                        if (downloadInfo7 != null && !z2) {
                            arrayList.add(downloadInfo7);
                            z2 = true;
                        }
                        arrayList.add(downloadInfo3);
                    }
                }
            }
            DownloadInfo downloadInfo8 = this.b;
            if (downloadInfo8 != null && !z) {
                arrayList.add(downloadInfo8);
            }
            DownloadInfo downloadInfo9 = this.a;
            if (downloadInfo9 != null && !z2) {
                arrayList.add(downloadInfo9);
            }
            d(arrayList);
            return arrayList;
        }
    }

    public void q(String str) {
        DownloadInfo downloadInfo = this.b;
        if (downloadInfo != null) {
            downloadInfo.setThumbnail(str);
        }
        DownloadInfo downloadInfo2 = this.a;
        if (downloadInfo2 != null) {
            downloadInfo2.setThumbnail(str);
        }
        if (su0.e(this.e)) {
            for (DownloadInfo downloadInfo3 : this.e) {
                downloadInfo3.setThumbnail(str);
            }
        }
    }

    public boolean r() {
        if (kn8.j().d().k() || su0.d(this.e) || this.a != null || this.b != null) {
            return false;
        }
        return true;
    }

    public c(DownloadInfo downloadInfo, DownloadInfo downloadInfo2, DownloadInfo downloadInfo3, List list, DownloadInfo downloadInfo4) {
        this.a = downloadInfo;
        this.b = downloadInfo2;
        this.c = downloadInfo3;
        this.e = list;
        this.d = downloadInfo4;
    }
}
