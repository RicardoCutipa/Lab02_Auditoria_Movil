package o;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.dayuwuxian.clean.util.AppUtil;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.extractor.a;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.wandoujia.base.config.GlobalConfig;
import io.intercom.android.sdk.models.Part;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import o.kg8;
import o.wu;
/* loaded from: classes3.dex */
public final class xp2 {
    public static final xp2 a = new xp2();

    /* loaded from: classes3.dex */
    public static final class a extends wu.c {
        public final /* synthetic */ List a;
        public final /* synthetic */ cz4 b;

        public a(List list, cz4 cz4Var) {
            this.a = list;
            this.b = cz4Var;
        }

        @Override // o.wu.c
        /* renamed from: c */
        public void b(ql5 ql5Var) {
            cr3.f(ql5Var, "pair");
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                Format format = (Format) this.a.get(i);
                if (TextUtils.equals(format.getDownloadUrl(), (CharSequence) ql5Var.a) && format.getSize() <= 0 && ql5Var.b != null && !MediaUtil.l(format.getTag())) {
                    List list = this.a;
                    cr3.e(format, "iFormat");
                    Object obj = ql5Var.b;
                    cr3.c(obj);
                    list.set(i, na2.a(format, ((Number) obj).longValue()));
                }
            }
            cz4 cz4Var = this.b;
            cz4Var.m(cz4Var.f());
        }
    }

    public static final int A(Format format) {
        if (format == null) {
            return -1;
        }
        if (q(format)) {
            return 1;
        }
        if (v(format)) {
            return 2;
        }
        if (!r(format)) {
            return -1;
        }
        return 3;
    }

    public static final int C(Format format) {
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        return a.D(format, A(format));
    }

    public static final void H(Bundle bundle) {
        List list;
        if (bundle != null) {
            list = cn0.o(bundle);
        } else {
            list = null;
        }
        if (list != null && (!list.isEmpty())) {
            Config.a6((String) list.get(0));
        }
    }

    public static /* synthetic */ List b(xp2 xp2Var, List list, List list2, boolean z, boolean z2, int i, Object obj) {
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        return xp2Var.a(list, list2, z, z2);
    }

    public static final rx.c f(String str, String str2) {
        if (!PhoenixApplication.N().e(str)) {
            q48.l(GlobalConfig.getAppContext(), R.string.file_download_fail);
            rx.c A = rx.c.A();
            cr3.e(A, "empty()");
            return A;
        } else if (TextUtils.isEmpty(str)) {
            rx.c A2 = rx.c.A();
            cr3.e(A2, "empty()");
            return A2;
        } else {
            rx.c W = PhoenixApplication.N().r(new a.C0405a(str, str2).b("EXTRACT_FROM_ASYNC").a()).x0(pu6.d()).W(yh.c());
            cr3.e(W, "getVideoUrlExtractor()\n …dSchedulers.mainThread())");
            return W;
        }
    }

    public static final boolean q(Format format) {
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        if (MediaUtil.s(format.getMime()) != MediaUtil.MediaType.AUDIO && !MediaUtil.f.contains(format.getExt())) {
            return false;
        }
        return true;
    }

    public static final boolean r(Format format) {
        String lowerCase;
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        if (MediaUtil.s(format.getMime()) != MediaUtil.MediaType.IMAGE) {
            Set set = MediaUtil.g;
            if (format.getExt() == null) {
                lowerCase = null;
            } else {
                String ext = format.getExt();
                cr3.e(ext, "format.ext");
                Locale locale = Locale.getDefault();
                cr3.e(locale, "getDefault()");
                lowerCase = ext.toLowerCase(locale);
                cr3.e(lowerCase, "toLowerCase(...)");
            }
            if (!set.contains(lowerCase)) {
                return false;
            }
        }
        return true;
    }

    public static final boolean s(Format format) {
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        if (q(format)) {
            String ext = format.getExt();
            cr3.e(ext, "format.ext");
            String lowerCase = ext.toLowerCase(Locale.ROOT);
            cr3.e(lowerCase, "toLowerCase(...)");
            if (TextUtils.equals(lowerCase, "m4a")) {
                return true;
            }
        }
        return false;
    }

    public static final boolean t(Format format) {
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        if (q(format)) {
            String ext = format.getExt();
            cr3.e(ext, "format.ext");
            String lowerCase = ext.toLowerCase(Locale.ROOT);
            cr3.e(lowerCase, "toLowerCase(...)");
            if (TextUtils.equals(lowerCase, "mp3")) {
                return true;
            }
        }
        return false;
    }

    public static final boolean u(Format format) {
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        if (v(format)) {
            String ext = format.getExt();
            cr3.e(ext, "format.ext");
            String lowerCase = ext.toLowerCase(Locale.ROOT);
            cr3.e(lowerCase, "toLowerCase(...)");
            if (TextUtils.equals(lowerCase, DownloadInfo.EXT_MP4)) {
                return true;
            }
        }
        return false;
    }

    public static final boolean v(Format format) {
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        if (MediaUtil.s(format.getMime()) != MediaUtil.MediaType.VIDEO && !MediaUtil.e.contains(format.getExt())) {
            return false;
        }
        return true;
    }

    public final Integer B(String str) {
        List j;
        boolean z;
        cr3.f(str, "aliasOrigin");
        Locale locale = Locale.getDefault();
        cr3.e(locale, "getDefault()");
        String lowerCase = str.toLowerCase(locale);
        cr3.e(lowerCase, "toLowerCase(...)");
        String str2 = TtmlNode.TAG_P;
        if (!StringsKt__StringsKt.R(lowerCase, TtmlNode.TAG_P, false, 2, null)) {
            str2 = CampaignEx.JSON_KEY_AD_K;
            if (!StringsKt__StringsKt.R(lowerCase, CampaignEx.JSON_KEY_AD_K, false, 2, null)) {
                if (TextUtils.isDigitsOnly(lowerCase)) {
                    str2 = lowerCase;
                } else {
                    str2 = null;
                }
            }
        }
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        cr3.c(str2);
        List<String> split = new Regex(str2).split(lowerCase, 0);
        if (!split.isEmpty()) {
            ListIterator<String> listIterator = split.listIterator(split.size());
            while (listIterator.hasPrevious()) {
                if (listIterator.previous().length() != 0) {
                    j = CollectionsKt___CollectionsKt.C0(split, listIterator.nextIndex() + 1);
                    break;
                }
            }
        }
        j = vu0.j();
        String[] strArr = (String[]) j.toArray(new String[0]);
        if (strArr.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!(!z) || !TextUtils.isDigitsOnly(strArr[0])) {
            return null;
        }
        return Integer.valueOf(lc5.c(strArr[0]));
    }

    public final int D(Format format, int i) {
        if (i != -1 && i != 3) {
            if (i == 1) {
                if (t(format)) {
                    return 2;
                }
                if (!s(format)) {
                    return -1;
                }
                return 1;
            } else if (wq7.x(format.getAlias(), "hd", true)) {
                return 5;
            } else {
                if (wq7.x(format.getAlias(), "sd", true)) {
                    return 6;
                }
                String alias = format.getAlias();
                cr3.e(alias, "format.alias");
                Integer B = B(alias);
                if (B != null) {
                    if (B.intValue() < 720) {
                        return 3;
                    }
                    return 4;
                }
            }
        }
        return -1;
    }

    public final String E(String str) {
        String replace;
        if (TextUtils.isEmpty(str) || str == null || (replace = new Regex(".$").replace(str, "")) == null) {
            return "";
        }
        return replace;
    }

    public final kg8.b F(VideoInfo videoInfo, kg8.b bVar, cz4 cz4Var) {
        cr3.f(videoInfo, "source");
        cr3.f(cz4Var, "videoInfoLiveData");
        if (yn0.a.c(videoInfo)) {
            return bVar;
        }
        if (bVar != null) {
            bVar.c();
        }
        List<Format> formats = videoInfo.getFormats();
        if (formats == null) {
            return bVar;
        }
        ArrayList arrayList = new ArrayList();
        for (Format format : formats) {
            cr3.e(format, SnaptubeAdModel.KEY_FORMAT);
            if (x(format)) {
                String downloadUrl = format.getDownloadUrl();
                cr3.e(downloadUrl, "format.downloadUrl");
                arrayList.add(downloadUrl);
            }
        }
        if (arrayList.size() <= 0) {
            return bVar;
        }
        kg8.b bVar2 = new kg8.b(arrayList, formats.get(0).getHeaders(), new a(formats, cz4Var));
        PhoenixApplication.B().M().b(bVar2);
        return bVar2;
    }

    public final Pair G(String str, int i, String str2) {
        Object obj;
        String str3 = null;
        if (!dd2.i(str)) {
            return null;
        }
        if (i != 1) {
            if (i != 2) {
                Integer B = B(str2);
                if (B != null) {
                    if (B.intValue() <= 180) {
                        return ca8.a(AppUtil.L(R.string.video_144p_description), AppUtil.L(R.string.video_144p_label));
                    }
                    if (B.intValue() <= 270) {
                        return ca8.a(AppUtil.L(R.string.video_240p_description), null);
                    }
                    if (B.intValue() <= 640) {
                        return ca8.a(AppUtil.L(R.string.video_480p_description), null);
                    }
                    if (B.intValue() <= 720) {
                        return ca8.a(AppUtil.L(R.string.video_720p_description), null);
                    }
                    if (B.intValue() <= 1080) {
                        return ca8.a(AppUtil.L(R.string.video_1080p_description), null);
                    }
                    return ca8.a(AppUtil.L(R.string.video_2K_description), null);
                }
                Iterator it2 = kotlin.collections.d.j(ca8.a("144p", ca8.a(Integer.valueOf((int) R.string.video_144p_description), Integer.valueOf((int) R.string.video_144p_label))), ca8.a("180p", ca8.a(Integer.valueOf((int) R.string.video_144p_description), Integer.valueOf((int) R.string.video_144p_label))), ca8.a("240p", ca8.a(Integer.valueOf((int) R.string.video_240p_description), null)), ca8.a("270p", ca8.a(Integer.valueOf((int) R.string.video_240p_description), null)), ca8.a("360p", ca8.a(Integer.valueOf((int) R.string.video_360p_description), null)), ca8.a("480p", ca8.a(Integer.valueOf((int) R.string.video_480p_description), null)), ca8.a("540p", ca8.a(Integer.valueOf((int) R.string.video_480p_description), null)), ca8.a("640p", ca8.a(Integer.valueOf((int) R.string.video_480p_description), null)), ca8.a("720p", ca8.a(Integer.valueOf((int) R.string.video_720p_description), null)), ca8.a("1080p", ca8.a(Integer.valueOf((int) R.string.video_1080p_description), null)), ca8.a("1444p", ca8.a(Integer.valueOf((int) R.string.video_2K_description), null))).entrySet().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        String lowerCase = str2.toLowerCase(Locale.ROOT);
                        cr3.e(lowerCase, "toLowerCase(...)");
                        if (StringsKt__StringsKt.R(lowerCase, (CharSequence) ((Map.Entry) obj).getKey(), false, 2, null)) {
                            break;
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                Map.Entry entry = (Map.Entry) obj;
                if (entry == null) {
                    return null;
                }
                Pair pair = (Pair) entry.getValue();
                int intValue = ((Number) pair.component1()).intValue();
                Integer num = (Integer) pair.component2();
                String L = AppUtil.L(intValue);
                if (num != null) {
                    str3 = AppUtil.L(num.intValue());
                }
                return ca8.a(L, str3);
            }
            return ca8.a(AppUtil.L(R.string.music_classic_160k_description), null);
        }
        return ca8.a(AppUtil.L(R.string.music_fast_128k_description), null);
    }

    public final Pair I(String str, List list, boolean z) {
        cr3.f(list, "dataList");
        ArrayList<FormatViewModel> arrayList = new ArrayList();
        for (Object obj : list) {
            if (!r(((FormatViewModel) obj).b())) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (FormatViewModel formatViewModel : arrayList) {
            if (q(formatViewModel.b())) {
                arrayList2.add(formatViewModel);
            } else if (v(formatViewModel.b())) {
                arrayList3.add(formatViewModel);
            }
        }
        if (arrayList.size() < 4) {
            List b = b(this, arrayList2, arrayList3, false, false, 12, null);
            return new Pair(b, b);
        }
        List a2 = a(arrayList2, arrayList3, false, z);
        zp2 l = cc7.a.l(str);
        g(arrayList2, l);
        h(str, arrayList3, l);
        return new Pair(b(this, arrayList2, arrayList3, false, z, 4, null), a2);
    }

    public final List a(List list, List list2, boolean z, boolean z2) {
        ArrayList arrayList = new ArrayList();
        if (!list.isEmpty()) {
            arrayList.add(new ej0(R.drawable.ic_music, R.string.audio));
            arrayList.addAll(list);
        }
        if (!list2.isEmpty()) {
            arrayList.add(new ej0(R.drawable.ic_video, R.string.video));
            arrayList.addAll(list2);
        }
        if (!z) {
            if (!z2) {
                arrayList.add(new zd7());
            }
            arrayList.add(new uf6());
        }
        return arrayList;
    }

    public final int c(Format format, Format format2) {
        String str;
        String str2 = null;
        if (format != null) {
            str = format.getAlias();
        } else {
            str = null;
        }
        int c = lc5.c(E(str));
        if (format2 != null) {
            str2 = format2.getAlias();
        }
        return c - lc5.c(E(str2));
    }

    public final int d(Format format, Format format2) {
        String alias;
        String alias2;
        if (cr3.a(format, format2)) {
            return 0;
        }
        if (w(format) && w(format2)) {
            return c(format, format2);
        }
        if (!w(format) && !w(format2)) {
            if (format == null || (alias = format.getAlias()) == null || !TextUtils.isDigitsOnly(alias) || format2 == null || (alias2 = format2.getAlias()) == null || !TextUtils.isDigitsOnly(alias2)) {
                return 0;
            }
            return lc5.c(format.getAlias()) - lc5.c(format2.getAlias());
        } else if (!w(format)) {
            return 0;
        } else {
            return -1;
        }
    }

    public final double e(long j) {
        double d;
        if (((float) j) > 0.0f) {
            d = j / 60;
        } else {
            d = 0.0d;
        }
        return d * 0.94f * 1048576.0f;
    }

    public final void g(List list, zp2 zp2Var) {
        FormatViewModel formatViewModel;
        Object obj;
        if (list.size() > 2) {
            FormatViewModel j = j(list, zp2Var);
            FormatViewModel i = i(list, zp2Var);
            Iterator it2 = list.iterator();
            while (true) {
                formatViewModel = null;
                if (it2.hasNext()) {
                    obj = it2.next();
                    if (C(((FormatViewModel) obj).b()) == -1) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            FormatViewModel formatViewModel2 = (FormatViewModel) obj;
            if (j == null && i == null) {
                list.subList(0, 2);
            } else if (j == null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!cr3.a((FormatViewModel) obj2, i)) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next = it3.next();
                    if (C(((FormatViewModel) next).b()) == 2) {
                        formatViewModel = next;
                        break;
                    }
                }
                FormatViewModel formatViewModel3 = (FormatViewModel) formatViewModel;
                if (formatViewModel3 != null) {
                    int d0 = CollectionsKt___CollectionsKt.d0(list, i);
                    int indexOf = list.indexOf(formatViewModel3);
                    list.clear();
                    if (d0 < indexOf) {
                        cr3.c(i);
                        list.add(i);
                        list.add(formatViewModel3);
                        return;
                    }
                    list.add(formatViewModel3);
                    cr3.c(i);
                    list.add(i);
                } else if (formatViewModel2 != null) {
                    list.clear();
                    cr3.c(i);
                    list.add(i);
                    list.add(formatViewModel2);
                } else {
                    list.subList(0, 2);
                }
            } else if (i == null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    if (!cr3.a((FormatViewModel) obj3, j)) {
                        arrayList2.add(obj3);
                    }
                }
                Iterator it4 = arrayList2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next2 = it4.next();
                    if (C(((FormatViewModel) next2).b()) == 1) {
                        formatViewModel = next2;
                        break;
                    }
                }
                FormatViewModel formatViewModel4 = formatViewModel;
                if (formatViewModel4 != null) {
                    int indexOf2 = list.indexOf(j);
                    int indexOf3 = list.indexOf(formatViewModel4);
                    list.clear();
                    if (indexOf2 < indexOf3) {
                        list.add(j);
                        list.add(formatViewModel4);
                        return;
                    }
                    list.add(formatViewModel4);
                    list.add(j);
                } else if (formatViewModel2 != null) {
                    list.clear();
                    list.add(j);
                    list.add(formatViewModel2);
                } else {
                    list.subList(0, 2);
                }
            } else {
                list.clear();
                list.add(j);
                list.add(i);
            }
        }
    }

    public final void h(String str, List list, zp2 zp2Var) {
        FormatViewModel formatViewModel;
        Object obj;
        if (list.size() > 2) {
            FormatViewModel k = k(str, list, zp2Var);
            FormatViewModel l = l(list, zp2Var);
            Iterator it2 = list.iterator();
            while (true) {
                formatViewModel = null;
                if (it2.hasNext()) {
                    obj = it2.next();
                    if (C(((FormatViewModel) obj).b()) == -1) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            FormatViewModel formatViewModel2 = (FormatViewModel) obj;
            if (k == null && l == null) {
                list.subList(0, 2);
            } else if (k == null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : list) {
                    if (!cr3.a((FormatViewModel) obj2, l)) {
                        arrayList.add(obj2);
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (true) {
                    if (!it3.hasNext()) {
                        break;
                    }
                    Object next = it3.next();
                    if (C(((FormatViewModel) next).b()) == 4) {
                        formatViewModel = next;
                        break;
                    }
                }
                FormatViewModel formatViewModel3 = (FormatViewModel) formatViewModel;
                if (formatViewModel3 != null) {
                    int d0 = CollectionsKt___CollectionsKt.d0(list, l);
                    int indexOf = list.indexOf(formatViewModel3);
                    list.clear();
                    if (d0 < indexOf) {
                        cr3.c(l);
                        list.add(l);
                        list.add(formatViewModel3);
                        return;
                    }
                    list.add(formatViewModel3);
                    cr3.c(l);
                    list.add(l);
                } else if (formatViewModel2 != null) {
                    list.clear();
                    cr3.c(l);
                    list.add(l);
                    list.add(formatViewModel2);
                } else {
                    list.subList(0, 2);
                }
            } else if (l == null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj3 : list) {
                    if (!cr3.a((FormatViewModel) obj3, k)) {
                        arrayList2.add(obj3);
                    }
                }
                Iterator it4 = arrayList2.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    Object next2 = it4.next();
                    if (C(((FormatViewModel) next2).b()) == 3) {
                        formatViewModel = next2;
                        break;
                    }
                }
                FormatViewModel formatViewModel4 = formatViewModel;
                if (formatViewModel4 != null) {
                    int indexOf2 = list.indexOf(k);
                    int indexOf3 = list.indexOf(formatViewModel4);
                    list.clear();
                    if (indexOf2 < indexOf3) {
                        list.add(k);
                        list.add(formatViewModel4);
                        return;
                    }
                    list.add(formatViewModel4);
                    list.add(k);
                } else if (formatViewModel2 != null) {
                    list.clear();
                    list.add(k);
                    list.add(formatViewModel2);
                } else {
                    list.subList(0, 2);
                }
            } else {
                list.clear();
                list.add(k);
                list.add(l);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0065 A[EDGE_INSN: B:56:0x0065->B:27:0x0065 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel i(java.util.List r12, o.zp2 r13) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.xp2.i(java.util.List, o.zp2):com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:46:0x004e A[EDGE_INSN: B:46:0x004e->B:18:0x004e ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel j(java.util.List r12, o.zp2 r13) {
        /*
            r11 = this;
            r0 = 2
            java.lang.String r1 = "it.format.alias"
            java.lang.String r2 = "toLowerCase(...)"
            r3 = 0
            r4 = 1
            r5 = 0
            if (r13 == 0) goto L51
            int r6 = r13.h()
            if (r6 != r4) goto L51
            java.util.Iterator r6 = r12.iterator()
        L14:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L4d
            java.lang.Object r7 = r6.next()
            r8 = r7
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r8 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r8
            java.lang.String r9 = r13.a()
            if (r9 == 0) goto L49
            java.util.Locale r10 = java.util.Locale.ROOT
            java.lang.String r9 = r9.toLowerCase(r10)
            o.cr3.e(r9, r2)
            if (r9 == 0) goto L49
            com.snaptube.extractor.pluginlib.models.Format r8 = r8.b()
            java.lang.String r8 = r8.getAlias()
            o.cr3.e(r8, r1)
            java.lang.String r8 = r8.toLowerCase(r10)
            o.cr3.e(r8, r2)
            boolean r8 = o.wq7.M(r8, r9, r3, r0, r5)
            goto L4a
        L49:
            r8 = 0
        L4a:
            if (r8 == 0) goto L14
            goto L4e
        L4d:
            r7 = r5
        L4e:
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r7 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r7
            goto La8
        L51:
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            java.util.Iterator r6 = r12.iterator()
        L5a:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L76
            java.lang.Object r7 = r6.next()
            r8 = r7
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r8 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r8
            com.snaptube.extractor.pluginlib.models.Format r8 = r8.b()
            boolean r8 = t(r8)
            r8 = r8 ^ r4
            if (r8 == 0) goto L5a
            r13.add(r7)
            goto L5a
        L76:
            java.util.Iterator r13 = r13.iterator()
        L7a:
            boolean r6 = r13.hasNext()
            if (r6 == 0) goto La4
            java.lang.Object r6 = r13.next()
            r7 = r6
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r7 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r7
            com.snaptube.extractor.pluginlib.models.Format r7 = r7.b()
            java.lang.String r7 = r7.getAlias()
            o.cr3.e(r7, r1)
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r8)
            o.cr3.e(r7, r2)
            java.lang.String r8 = "128k"
            boolean r7 = o.wq7.M(r7, r8, r3, r0, r5)
            if (r7 == 0) goto L7a
            goto La5
        La4:
            r6 = r5
        La5:
            r7 = r6
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r7 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r7
        La8:
            if (r7 != 0) goto Lce
            java.util.Iterator r12 = r12.iterator()
        Lae:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto Lcb
            java.lang.Object r13 = r12.next()
            r0 = r13
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r0 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r0
            com.snaptube.extractor.pluginlib.models.Format r0 = r0.b()
            int r0 = C(r0)
            if (r0 != r4) goto Lc7
            r0 = 1
            goto Lc8
        Lc7:
            r0 = 0
        Lc8:
            if (r0 == 0) goto Lae
            r5 = r13
        Lcb:
            r7 = r5
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r7 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r7
        Lce:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o.xp2.j(java.util.List, o.zp2):com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x004e A[EDGE_INSN: B:53:0x004e->B:18:0x004e ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel k(java.lang.String r11, java.util.List r12, o.zp2 r13) {
        /*
            r10 = this;
            r0 = 3
            r1 = 2
            java.lang.String r2 = "it.format.alias"
            java.lang.String r3 = "toLowerCase(...)"
            r4 = 0
            r5 = 0
            if (r13 == 0) goto L51
            int r6 = r13.h()
            if (r6 != r0) goto L51
            java.util.Iterator r11 = r12.iterator()
        L14:
            boolean r6 = r11.hasNext()
            if (r6 == 0) goto L4d
            java.lang.Object r6 = r11.next()
            r7 = r6
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r7 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r7
            java.lang.String r8 = r13.a()
            if (r8 == 0) goto L49
            java.util.Locale r9 = java.util.Locale.ROOT
            java.lang.String r8 = r8.toLowerCase(r9)
            o.cr3.e(r8, r3)
            if (r8 == 0) goto L49
            com.snaptube.extractor.pluginlib.models.Format r7 = r7.b()
            java.lang.String r7 = r7.getAlias()
            o.cr3.e(r7, r2)
            java.lang.String r7 = r7.toLowerCase(r9)
            o.cr3.e(r7, r3)
            boolean r7 = o.wq7.M(r7, r8, r4, r1, r5)
            goto L4a
        L49:
            r7 = 0
        L4a:
            if (r7 == 0) goto L14
            goto L4e
        L4d:
            r6 = r5
        L4e:
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r6 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r6
            goto L8b
        L51:
            boolean r11 = o.dd2.i(r11)
            if (r11 == 0) goto L5a
            java.lang.String r11 = "480p"
            goto L5c
        L5a:
            java.lang.String r11 = "360p"
        L5c:
            java.util.Iterator r13 = r12.iterator()
        L60:
            boolean r6 = r13.hasNext()
            if (r6 == 0) goto L88
            java.lang.Object r6 = r13.next()
            r7 = r6
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r7 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r7
            com.snaptube.extractor.pluginlib.models.Format r7 = r7.b()
            java.lang.String r7 = r7.getAlias()
            o.cr3.e(r7, r2)
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r8)
            o.cr3.e(r7, r3)
            boolean r7 = o.wq7.M(r7, r11, r4, r1, r5)
            if (r7 == 0) goto L60
            goto L89
        L88:
            r6 = r5
        L89:
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r6 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r6
        L8b:
            if (r6 != 0) goto Le9
            java.util.Iterator r11 = r12.iterator()
        L91:
            boolean r13 = r11.hasNext()
            if (r13 == 0) goto Lbb
            java.lang.Object r13 = r11.next()
            r6 = r13
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r6 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r6
            com.snaptube.extractor.pluginlib.models.Format r6 = r6.b()
            java.lang.String r6 = r6.getAlias()
            o.cr3.e(r6, r2)
            java.util.Locale r7 = java.util.Locale.ROOT
            java.lang.String r6 = r6.toLowerCase(r7)
            o.cr3.e(r6, r3)
            java.lang.String r7 = "540p"
            boolean r6 = o.wq7.M(r6, r7, r4, r1, r5)
            if (r6 == 0) goto L91
            goto Lbc
        Lbb:
            r13 = r5
        Lbc:
            r6 = r13
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r6 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r6
            if (r6 != 0) goto Le9
            int r11 = r12.size()
            java.util.ListIterator r11 = r12.listIterator(r11)
        Lc9:
            boolean r12 = r11.hasPrevious()
            if (r12 == 0) goto Le6
            java.lang.Object r12 = r11.previous()
            r13 = r12
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r13 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r13
            com.snaptube.extractor.pluginlib.models.Format r13 = r13.b()
            int r13 = C(r13)
            if (r13 != r0) goto Le2
            r13 = 1
            goto Le3
        Le2:
            r13 = 0
        Le3:
            if (r13 == 0) goto Lc9
            r5 = r12
        Le6:
            r6 = r5
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r6 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r6
        Le9:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: o.xp2.k(java.lang.String, java.util.List, o.zp2):com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0065 A[EDGE_INSN: B:48:0x0065->B:27:0x0065 ?: BREAK  , SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel l(java.util.List r12, o.zp2 r13) {
        /*
            r11 = this;
            java.lang.String r0 = "it.format.alias"
            r1 = 4
            java.lang.String r2 = "toLowerCase(...)"
            r3 = 2
            r4 = 0
            r5 = 0
            if (r13 == 0) goto L11
            int r6 = r13.h()
            if (r6 != r1) goto L11
            goto L27
        L11:
            if (r13 == 0) goto L68
            java.lang.Integer r6 = r13.f()
            if (r6 != 0) goto L1a
            goto L68
        L1a:
            int r6 = r6.intValue()
            if (r6 != r3) goto L68
            int r6 = r13.h()
            r7 = -1
            if (r6 != r7) goto L68
        L27:
            java.util.Iterator r6 = r12.iterator()
        L2b:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L64
            java.lang.Object r7 = r6.next()
            r8 = r7
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r8 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r8
            java.lang.String r9 = r13.a()
            if (r9 == 0) goto L60
            java.util.Locale r10 = java.util.Locale.ROOT
            java.lang.String r9 = r9.toLowerCase(r10)
            o.cr3.e(r9, r2)
            if (r9 == 0) goto L60
            com.snaptube.extractor.pluginlib.models.Format r8 = r8.b()
            java.lang.String r8 = r8.getAlias()
            o.cr3.e(r8, r0)
            java.lang.String r8 = r8.toLowerCase(r10)
            o.cr3.e(r8, r2)
            boolean r8 = o.wq7.M(r8, r9, r4, r3, r5)
            goto L61
        L60:
            r8 = 0
        L61:
            if (r8 == 0) goto L2b
            goto L65
        L64:
            r7 = r5
        L65:
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r7 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r7
            goto L9a
        L68:
            java.util.Iterator r13 = r12.iterator()
        L6c:
            boolean r6 = r13.hasNext()
            if (r6 == 0) goto L96
            java.lang.Object r6 = r13.next()
            r7 = r6
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r7 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r7
            com.snaptube.extractor.pluginlib.models.Format r7 = r7.b()
            java.lang.String r7 = r7.getAlias()
            o.cr3.e(r7, r0)
            java.util.Locale r8 = java.util.Locale.ROOT
            java.lang.String r7 = r7.toLowerCase(r8)
            o.cr3.e(r7, r2)
            java.lang.String r8 = "720p"
            boolean r7 = o.wq7.M(r7, r8, r4, r3, r5)
            if (r7 == 0) goto L6c
            goto L97
        L96:
            r6 = r5
        L97:
            r7 = r6
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r7 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r7
        L9a:
            if (r7 != 0) goto Lc0
            java.util.Iterator r12 = r12.iterator()
        La0:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto Lbd
            java.lang.Object r13 = r12.next()
            r0 = r13
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r0 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r0
            com.snaptube.extractor.pluginlib.models.Format r0 = r0.b()
            int r0 = C(r0)
            if (r0 != r1) goto Lb9
            r0 = 1
            goto Lba
        Lb9:
            r0 = 0
        Lba:
            if (r0 == 0) goto La0
            r5 = r13
        Lbd:
            r7 = r5
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel r7 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel) r7
        Lc0:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: o.xp2.l(java.util.List, o.zp2):com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel");
    }

    public final String m(String str) {
        if (!StringsKt__StringsKt.R(str, "story", false, 2, null) && !StringsKt__StringsKt.R(str, "stories", false, 2, null)) {
            if (StringsKt__StringsKt.R(str, "reel", false, 2, null)) {
                String string = GlobalConfig.getAppContext().getString(R.string.reels);
                cr3.e(string, "{\n      GlobalConfig.get…ase.R.string.reels)\n    }");
                return string;
            } else if (StringsKt__StringsKt.R(str, Part.POST_MESSAGE_STYLE, false, 2, null)) {
                String string2 = GlobalConfig.getAppContext().getString(R.string.post);
                cr3.e(string2, "{\n      GlobalConfig.get…base.R.string.post)\n    }");
                return string2;
            } else if (!StringsKt__StringsKt.R(str, "video", false, 2, null) && !StringsKt__StringsKt.R(str, "shorts", false, 2, null) && !StringsKt__StringsKt.R(str, "watch", false, 2, null)) {
                return "";
            } else {
                String string3 = GlobalConfig.getAppContext().getString(R.string.video);
                cr3.e(string3, "{\n      GlobalConfig.get…ase.R.string.video)\n    }");
                return string3;
            }
        }
        String string4 = GlobalConfig.getAppContext().getString(R.string.story);
        cr3.e(string4, "{\n      GlobalConfig.get…ase.R.string.story)\n    }");
        return string4;
    }

    public final String n(String str) {
        if (!StringsKt__StringsKt.R(str, "share/p", false, 2, null) && !StringsKt__StringsKt.R(str, "share/r", false, 2, null)) {
            if (!StringsKt__StringsKt.R(str, "story", false, 2, null) && !StringsKt__StringsKt.R(str, "stories", false, 2, null)) {
                if (StringsKt__StringsKt.R(str, "share/v", false, 2, null)) {
                    String string = GlobalConfig.getAppContext().getString(R.string.video);
                    cr3.e(string, "{\n      GlobalConfig.get…ase.R.string.video)\n    }");
                    return string;
                }
                String string2 = GlobalConfig.getAppContext().getString(R.string.post);
                cr3.e(string2, "{\n      GlobalConfig.get…base.R.string.post)\n    }");
                return string2;
            }
            String string3 = GlobalConfig.getAppContext().getString(R.string.story);
            cr3.e(string3, "{\n      GlobalConfig.get…ase.R.string.story)\n    }");
            return string3;
        }
        String string4 = GlobalConfig.getAppContext().getString(R.string.post);
        cr3.e(string4, "{\n      GlobalConfig.get…base.R.string.post)\n    }");
        return string4;
    }

    public final String o(String str) {
        String path;
        if (str != null && (path = Uri.parse(str).getPath()) != null) {
            xp2 xp2Var = a;
            cr3.e(path, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            String m = xp2Var.m(path);
            if (m.length() == 0 && dd2.i(str)) {
                m = xp2Var.n(path);
            }
            if (m.length() > 0) {
                zp7 zp7Var = zp7.a;
                String string = GlobalConfig.getAppContext().getString(R.string.you_copied);
                cr3.e(string, "getAppContext().getStrin…base.R.string.you_copied)");
                String format = String.format(string, Arrays.copyOf(new Object[]{m}, 1));
                cr3.e(format, "format(...)");
                return format;
            }
        }
        String string2 = GlobalConfig.getAppContext().getString(R.string.link_you_copied);
        cr3.e(string2, "getAppContext().getStrin…R.string.link_you_copied)");
        return string2;
    }

    public final boolean p(List list) {
        Object obj;
        cr3.f(list, "formats");
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((Format) obj).isImage()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        if (obj != null) {
            return true;
        }
        return false;
    }

    public final boolean w(Format format) {
        if (format == null) {
            return false;
        }
        String alias = format.getAlias();
        cr3.e(alias, "it.alias");
        Locale locale = Locale.ROOT;
        String lowerCase = alias.toLowerCase(locale);
        cr3.e(lowerCase, "toLowerCase(...)");
        if (!wq7.w(lowerCase, CampaignEx.JSON_KEY_AD_K, false, 2, null)) {
            String alias2 = format.getAlias();
            cr3.e(alias2, "it.alias");
            String lowerCase2 = alias2.toLowerCase(locale);
            cr3.e(lowerCase2, "toLowerCase(...)");
            if (!wq7.w(lowerCase2, TtmlNode.TAG_P, false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    public final boolean x(Format format) {
        if (format.getSize() <= 0 && !ag4.l(format.getDownloadUrl()) && !tc8.d(format.getDownloadUrl()) && !wb1.c(format.getDownloadUrl()) && !TextUtils.isEmpty(format.getDownloadUrl()) && !MediaUtil.l(format.getTag())) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0117  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final o.zp2 y(com.snaptube.extractor.pluginlib.models.Format r36, java.lang.String r37) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.xp2.y(com.snaptube.extractor.pluginlib.models.Format, java.lang.String):o.zp2");
    }

    public final String z(int i) {
        if (i == 1) {
            return "Fast";
        }
        if (i != 2) {
            if (i == 3) {
                return "Fast";
            }
            if (i != 4) {
                return "Other";
            }
            return "High Quality";
        }
        return "Classic";
    }
}
