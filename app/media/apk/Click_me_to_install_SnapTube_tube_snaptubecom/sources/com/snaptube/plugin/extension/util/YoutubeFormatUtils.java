package com.snaptube.plugin.extension.util;

import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.SparseArray;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.extractor.pluginlib.youtube.subtitle.Subtitle;
import com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleManager;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeChooseFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.FormatWrap;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.YoutubeFormatBean;
import com.snaptube.plugin.extension.nonlifecycle.youtubemode.YoutubeSampleFormatTagList;
import com.snaptube.plugin.extension.util.YoutubeFormatUtils;
import com.snaptube.premium.R;
import com.snaptube.premium.extractor.data.a;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.aq2;
import o.cr3;
import o.dq2;
import o.ej0;
import o.g03;
import o.h57;
import o.jv2;
import o.ma8;
import o.qs7;
import o.sp2;
import o.uf6;
import o.wu0;
import o.xp2;
import o.zd7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class YoutubeFormatUtils {
    public static final YoutubeFormatUtils a;
    public static boolean b;
    public static final YoutubeFormatBean c;
    public static final Set d;
    public static final YoutubeSampleFormatTagList e;
    public static final SharedPreferences f;
    public static String g;
    public static YoutubeFormatViewModel h;
    public static YoutubeFormatViewModel i;
    public static YoutubeFormatViewModel j;
    public static final List k;
    public static final List l;
    public static final List m;
    public static final List n;

    /* renamed from: o */
    public static final List f406o;

    static {
        YoutubeFormatViewModel youtubeFormatViewModel;
        YoutubeFormatUtils youtubeFormatUtils = new YoutubeFormatUtils();
        a = youtubeFormatUtils;
        c = new YoutubeFormatBean(1, dq2.g(YoutubeCodec.M4A_128K), R.drawable.ic_music, null, Integer.valueOf((int) R.string.music_fast_128k_description), null, null, 96, null);
        d = h57.i(dq2.g(YoutubeCodec.MP3_50K), dq2.g(YoutubeCodec.MP3_256K), dq2.g(YoutubeCodec.GP3_180P), dq2.g(YoutubeCodec.MP4_540P_VIMEO), dq2.g(YoutubeCodec.MP4_576P_MOBIUSPACE));
        e = new YoutubeSampleFormatTagList(null, null, null, null, 15, null);
        SharedPreferences sharedPreferences = GlobalConfig.getAppContext().getSharedPreferences("safe_box_content_sp", 0);
        f = sharedPreferences;
        String str = "";
        String string = sharedPreferences.getString("key_selected_format_download", "");
        if (string == null) {
            string = "";
        }
        g = string;
        k = new ArrayList();
        YoutubeChooseFormatViewModel.a aVar = YoutubeChooseFormatViewModel.p;
        List f2 = youtubeFormatUtils.f(aVar.e(), aVar.g());
        l = f2;
        List e2 = e(youtubeFormatUtils, aVar.a(), aVar.d(), null, 4, null);
        m = e2;
        f406o = new ArrayList(e2);
        youtubeFormatUtils.c(aVar.c());
        n = youtubeFormatUtils.V(f2, youtubeFormatUtils.E());
        if (youtubeFormatUtils.A()) {
            str = g;
        }
        g = str;
        YoutubeFormatBean b2 = sp2.b(str);
        if (youtubeFormatUtils.A()) {
            youtubeFormatViewModel = sp2.o(b2, g);
        } else {
            youtubeFormatViewModel = null;
        }
        h = youtubeFormatViewModel;
    }

    public static /* synthetic */ List P(YoutubeFormatUtils youtubeFormatUtils, VideoInfo videoInfo, List list, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return youtubeFormatUtils.N(videoInfo, list, z);
    }

    public static /* synthetic */ List W(YoutubeFormatUtils youtubeFormatUtils, VideoInfo videoInfo, List list, boolean z, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            z = false;
        }
        return youtubeFormatUtils.U(videoInfo, list, z);
    }

    public static /* synthetic */ List e(YoutubeFormatUtils youtubeFormatUtils, List list, List list2, VideoInfo videoInfo, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            videoInfo = null;
        }
        return youtubeFormatUtils.d(list, list2, videoInfo);
    }

    public static final int h(jv2 jv2Var, Object obj, Object obj2) {
        cr3.f(jv2Var, "$tmp0");
        return ((Number) jv2Var.invoke(obj, obj2)).intValue();
    }

    public static /* synthetic */ String t(YoutubeFormatUtils youtubeFormatUtils, Integer num, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = "";
        }
        return youtubeFormatUtils.s(num, str);
    }

    public final boolean A() {
        return f.getBoolean("key_remember_my_choice_download", true);
    }

    public final boolean B(YoutubeFormatViewModel youtubeFormatViewModel) {
        YoutubeFormatViewModel youtubeFormatViewModel2 = h;
        if (youtubeFormatViewModel2 == null || youtubeFormatViewModel.w() != youtubeFormatViewModel2.w()) {
            return false;
        }
        return true;
    }

    public final boolean C(String str) {
        if (TextUtils.isEmpty(g) || !A()) {
            return false;
        }
        String str2 = g;
        if (str == null) {
            str = "";
        }
        if (!x(str2, str)) {
            return false;
        }
        return true;
    }

    public final boolean D(aq2 aq2Var) {
        if (aq2Var instanceof YoutubeFormatViewModel) {
            YoutubeFormatBean b2 = sp2.b(((YoutubeFormatViewModel) aq2Var).r());
            if (b2.getQualityType() == 3 || b2.getQualityType() == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final YoutubeSampleFormatTagList E() {
        SharedPreferences sharedPreferences = f;
        YoutubeSampleFormatTagList youtubeSampleFormatTagList = e;
        YoutubeSampleFormatTagList youtubeSampleFormatTagList2 = (YoutubeSampleFormatTagList) g03.a(sharedPreferences.getString("key_youtube_sample_formats_download", g03.e(youtubeSampleFormatTagList)), YoutubeSampleFormatTagList.class);
        cr3.e(youtubeSampleFormatTagList2, "formatTagList");
        return youtubeSampleFormatTagList.refresh(youtubeSampleFormatTagList2);
    }

    public final void F() {
        Object obj;
        boolean z;
        for (YoutubeFormatViewModel youtubeFormatViewModel : k) {
            List list = f406o;
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    obj = it2.next();
                    aq2 aq2Var = (aq2) obj;
                    if (aq2Var instanceof YoutubeFormatViewModel) {
                        z = TextUtils.equals(youtubeFormatViewModel.r(), ((YoutubeFormatViewModel) aq2Var).r());
                        continue;
                    } else {
                        z = false;
                        continue;
                    }
                    if (z) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            ma8.a(list).remove(obj);
        }
        k.clear();
    }

    public final String G(String str) {
        cr3.f(str, "originFormatTag");
        String tag = YoutubeCodec.M4A_128K.getTag();
        cr3.e(tag, "M4A_128K.tag");
        if (x(str, tag)) {
            return "false";
        }
        return "true";
    }

    public final String H() {
        if (A()) {
            return "remember_my_choice_on";
        }
        return "remember_my_choice_off";
    }

    public final String I(Integer num) {
        if (num != null && num.intValue() == 1) {
            return "more_format_choose_view";
        }
        return "format_choose_view";
    }

    public final void J(YoutubeFormatViewModel youtubeFormatViewModel) {
        i = youtubeFormatViewModel;
    }

    public final void K(boolean z) {
        b = z;
    }

    public final void L(YoutubeFormatViewModel youtubeFormatViewModel) {
        j = youtubeFormatViewModel;
    }

    public final boolean M(String str) {
        cr3.f(str, "formatTag");
        return cr3.a(f.getString("key_selected_format_download", ""), str);
    }

    public final List N(VideoInfo videoInfo, List list, boolean z) {
        int i2;
        if (list != null) {
            Map linkedHashMap = new LinkedHashMap();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                aq2 aq2Var = (aq2) it2.next();
                if (aq2Var instanceof FormatViewModel) {
                    a.i((FormatViewModel) aq2Var, linkedHashMap);
                }
            }
            List list2 = f406o;
            list2.clear();
            YoutubeFormatUtils youtubeFormatUtils = a;
            YoutubeChooseFormatViewModel.a aVar = YoutubeChooseFormatViewModel.p;
            list2.addAll(youtubeFormatUtils.d(aVar.a(), aVar.d(), videoInfo));
            ListIterator listIterator = list2.listIterator(list2.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    if (a.D((aq2) listIterator.previous())) {
                        i2 = listIterator.nextIndex();
                        break;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            int i3 = i2 + 1;
            Set keySet = linkedHashMap.keySet();
            List<aq2> list3 = f406o;
            int size = list3.size();
            ProductionEnv.d("YoutubeFormatUtils", "updateAllFormatList - begin formatMap = " + keySet + ", allFormatList size = " + size);
            boolean z2 = false;
            for (aq2 aq2Var2 : list3) {
                if (aq2Var2 instanceof YoutubeFormatViewModel) {
                    YoutubeFormatViewModel youtubeFormatViewModel = (YoutubeFormatViewModel) aq2Var2;
                    String r = youtubeFormatViewModel.r();
                    String k2 = sp2.k(r);
                    if (k2 == null) {
                        k2 = r;
                    }
                    ProductionEnv.d("YoutubeFormatUtils", "updateAllFormatList - formatTag = " + r + ", allIdentityFormat = " + k2);
                    if (linkedHashMap.containsKey(k2)) {
                        ProductionEnv.d("YoutubeFormatUtils", "updateAllFormatList - update by allIdentityFormat = " + k2);
                        Object remove = linkedHashMap.remove(k2);
                        cr3.d(remove, "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel");
                        youtubeFormatViewModel.H((YoutubeFormatViewModel) remove);
                    } else {
                        ProductionEnv.d("YoutubeFormatUtils", "updateAllFormatList - update by updateByNear = " + aq2Var2);
                        a.Q(videoInfo, youtubeFormatViewModel, linkedHashMap);
                    }
                    YoutubeFormatUtils youtubeFormatUtils2 = a;
                    if (!youtubeFormatUtils2.A() && j == null) {
                        youtubeFormatViewModel.F(false);
                    }
                    if (z || j != null) {
                        youtubeFormatViewModel.F(youtubeFormatUtils2.v(youtubeFormatViewModel));
                        if (youtubeFormatViewModel.z()) {
                            z2 = true;
                        }
                    }
                }
            }
            YoutubeFormatUtils youtubeFormatUtils3 = a;
            List list4 = f406o;
            youtubeFormatUtils3.g(list4, i3, linkedHashMap);
            Set keySet2 = linkedHashMap.keySet();
            int size2 = list4.size();
            ProductionEnv.d("YoutubeFormatUtils", "updateAllFormatList - after update formatMap = " + keySet2 + ", allFormatList size = " + size2);
            youtubeFormatUtils3.j(list4);
            if (!z2 && (z || j != null)) {
                youtubeFormatUtils3.Y(list4, Boolean.FALSE);
            }
            if (list4 != null) {
                return list4;
            }
        }
        return f406o;
    }

    public final List O(List list) {
        String str;
        List<aq2> M0 = CollectionsKt___CollectionsKt.M0(list);
        YoutubeFormatViewModel youtubeFormatViewModel = j;
        if (youtubeFormatViewModel == null || (str = youtubeFormatViewModel.r()) == null) {
            str = g;
        }
        boolean z = false;
        for (aq2 aq2Var : M0) {
            if (aq2Var instanceof YoutubeFormatViewModel) {
                YoutubeFormatViewModel youtubeFormatViewModel2 = (YoutubeFormatViewModel) aq2Var;
                if (a.x(youtubeFormatViewModel2.r(), str)) {
                    z = true;
                    youtubeFormatViewModel2.F(true);
                } else {
                    youtubeFormatViewModel2.F(false);
                }
            }
        }
        if (!z) {
            X(M0);
        }
        return M0;
    }

    public final void Q(VideoInfo videoInfo, YoutubeFormatViewModel youtubeFormatViewModel, Map map) {
        Format format;
        String str;
        YoutubeFormatViewModel youtubeFormatViewModel2;
        String str2 = null;
        if (videoInfo != null) {
            format = videoInfo.getClosestFormat(youtubeFormatViewModel.r());
        } else {
            format = null;
        }
        ProductionEnv.d("YoutubeFormatUtils", "updateByNear - targetViewModel = " + youtubeFormatViewModel.r() + ", closestFormat = " + format);
        if (youtubeFormatViewModel.J(videoInfo, format)) {
            return;
        }
        if (format != null) {
            str = format.getTag();
        } else {
            str = null;
        }
        Object obj = map.get(sp2.k(str));
        if (obj instanceof YoutubeFormatViewModel) {
            youtubeFormatViewModel2 = (YoutubeFormatViewModel) obj;
        } else {
            youtubeFormatViewModel2 = null;
        }
        if (youtubeFormatViewModel2 != null) {
            str2 = youtubeFormatViewModel2.r();
        }
        ProductionEnv.d("YoutubeFormatUtils", "updateByNear - closestViewModel = " + str2);
        youtubeFormatViewModel.K(youtubeFormatViewModel2);
    }

    public final boolean R(VideoInfo videoInfo, YoutubeFormatViewModel youtubeFormatViewModel, Map map) {
        List<Format> formats;
        String str;
        Object obj;
        YoutubeFormatViewModel youtubeFormatViewModel2;
        if (videoInfo != null && (formats = videoInfo.getFormats()) != null) {
            Iterator<T> it2 = formats.iterator();
            while (true) {
                str = null;
                if (it2.hasNext()) {
                    obj = it2.next();
                    String tag = ((Format) obj).getTag();
                    cr3.e(tag, "it.tag");
                    if (dq2.s(sp2.j(tag)) == youtubeFormatViewModel.w()) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            Format format = (Format) obj;
            if (format != null) {
                ProductionEnv.d("YoutubeFormatUtils", "updateByNear - targetViewModel = " + youtubeFormatViewModel.r() + ", closestFormat = " + format);
                if (youtubeFormatViewModel.J(videoInfo, format)) {
                    return true;
                }
                Object obj2 = map.get(sp2.k(format.getTag()));
                if (obj2 instanceof YoutubeFormatViewModel) {
                    youtubeFormatViewModel2 = (YoutubeFormatViewModel) obj2;
                } else {
                    youtubeFormatViewModel2 = null;
                }
                if (youtubeFormatViewModel2 != null) {
                    str = youtubeFormatViewModel2.r();
                }
                ProductionEnv.d("YoutubeFormatUtils", "updateByNear - closestViewModel = " + str);
                youtubeFormatViewModel.K(youtubeFormatViewModel2);
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0107 A[EDGE_INSN: B:215:0x0107->B:191:0x0107 ?: BREAK  , SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v8, types: [com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel, com.snaptube.plugin.extension.nonlifecycle.viewmodel.FormatViewModel, T] */
    /* JADX WARN: Type inference failed for: r9v5, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void S(com.snaptube.extractor.pluginlib.models.VideoInfo r8, java.util.Map r9) {
        /*
            Method dump skipped, instructions count: 318
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.plugin.extension.util.YoutubeFormatUtils.S(com.snaptube.extractor.pluginlib.models.VideoInfo, java.util.Map):void");
    }

    public final void T(boolean z) {
        if (!z) {
            g = "";
            h = null;
        }
        f.edit().putBoolean("key_remember_my_choice_download", z).apply();
    }

    public final List U(VideoInfo videoInfo, List list, boolean z) {
        if (list != null) {
            Map linkedHashMap = new LinkedHashMap();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                aq2 aq2Var = (aq2) it2.next();
                if (aq2Var instanceof FormatViewModel) {
                    a.i((FormatViewModel) aq2Var, linkedHashMap);
                }
            }
            List<aq2> list2 = n;
            list2.clear();
            YoutubeFormatUtils youtubeFormatUtils = a;
            YoutubeChooseFormatViewModel.a aVar = YoutubeChooseFormatViewModel.p;
            list2.addAll(youtubeFormatUtils.f(aVar.e(), aVar.g()));
            ArrayList arrayList = new ArrayList();
            for (aq2 aq2Var2 : list2) {
                if (aq2Var2 instanceof YoutubeFormatViewModel) {
                    YoutubeFormatViewModel youtubeFormatViewModel = (YoutubeFormatViewModel) aq2Var2;
                    String r = youtubeFormatViewModel.r();
                    String k2 = sp2.k(r);
                    if (k2 != null) {
                        r = k2;
                    }
                    if (linkedHashMap.containsKey(r)) {
                        Object obj = linkedHashMap.get(r);
                        cr3.d(obj, "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel");
                        youtubeFormatViewModel.H((YoutubeFormatViewModel) obj);
                    } else if (!a.R(videoInfo, youtubeFormatViewModel, linkedHashMap)) {
                        arrayList.add(aq2Var2);
                    }
                    YoutubeFormatUtils youtubeFormatUtils2 = a;
                    if (!youtubeFormatUtils2.A()) {
                        youtubeFormatViewModel.F(false);
                    }
                    if (z) {
                        youtubeFormatViewModel.F(youtubeFormatUtils2.B(youtubeFormatViewModel));
                    }
                }
            }
            List list3 = n;
            list3.removeAll(arrayList);
            YoutubeFormatUtils youtubeFormatUtils3 = a;
            youtubeFormatUtils3.S(videoInfo, linkedHashMap);
            youtubeFormatUtils3.j(list3);
            if (list3 != null) {
                return list3;
            }
        }
        return n;
    }

    public final List V(List list, YoutubeSampleFormatTagList youtubeSampleFormatTagList) {
        Format format;
        SparseArray sparseArray = new SparseArray();
        Iterator<T> it2 = youtubeSampleFormatTagList.getTagList().iterator();
        while (it2.hasNext()) {
            YoutubeFormatBean b2 = sp2.b((String) ((Triple) it2.next()).getFirst());
            YoutubeCodec youtubeCodec = b2.getYoutubeCodec();
            if (youtubeCodec != null) {
                format = new Format.Builder(youtubeCodec).a();
            } else {
                format = null;
            }
            b2.setFormat(format);
            sparseArray.put(b2.getQualityType(), b2);
        }
        List<aq2> M0 = CollectionsKt___CollectionsKt.M0(list);
        for (aq2 aq2Var : M0) {
            if (aq2Var instanceof YoutubeFormatViewModel) {
                YoutubeFormatViewModel youtubeFormatViewModel = (YoutubeFormatViewModel) aq2Var;
                YoutubeFormatBean youtubeFormatBean = (YoutubeFormatBean) sparseArray.get(youtubeFormatViewModel.w());
                if (youtubeFormatBean != null) {
                    cr3.e(youtubeFormatBean, "tempFormatCache[sampleFormat.qualityType]");
                    youtubeFormatViewModel.I(youtubeFormatBean);
                }
                if (a.x(youtubeFormatViewModel.r(), g)) {
                    youtubeFormatViewModel.F(true);
                }
            }
        }
        return M0;
    }

    public final void X(List list) {
        Y(list, Boolean.TRUE);
    }

    public final void Y(List list, Boolean bool) {
        Object obj;
        String r;
        Format closestFormat;
        String str;
        YoutubeFormatViewModel youtubeFormatViewModel;
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                aq2 aq2Var = (aq2) obj;
                if ((aq2Var instanceof YoutubeFormatViewModel) && a.v((YoutubeFormatViewModel) aq2Var)) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        aq2 aq2Var2 = (aq2) obj;
        if (aq2Var2 instanceof YoutubeFormatViewModel) {
            ((YoutubeFormatViewModel) aq2Var2).F(true);
            return;
        }
        VideoInfo videoInfo = new VideoInfo();
        ArrayList<YoutubeFormatViewModel> arrayList = new ArrayList();
        for (Object obj2 : list) {
            if (obj2 instanceof YoutubeFormatViewModel) {
                arrayList.add(obj2);
            }
        }
        ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
        for (YoutubeFormatViewModel youtubeFormatViewModel2 : arrayList) {
            arrayList2.add(youtubeFormatViewModel2.b());
        }
        videoInfo.setFormats(arrayList2, false);
        YoutubeFormatViewModel youtubeFormatViewModel3 = j;
        if (youtubeFormatViewModel3 == null || (r = youtubeFormatViewModel3.r()) == null) {
            YoutubeFormatViewModel youtubeFormatViewModel4 = h;
            if (youtubeFormatViewModel4 != null) {
                r = youtubeFormatViewModel4.r();
            } else {
                return;
            }
        }
        if (TextUtils.isEmpty(r)) {
            closestFormat = null;
        } else {
            closestFormat = videoInfo.getClosestFormat(r);
        }
        ProductionEnv.d("YoutubeFormatUtils", "updateAllFormatList - update by 取临近格式 selectedOriginFormatTag=" + r + ", = closestFormat = " + closestFormat);
        String p = p();
        if (bool != null && (!bool.booleanValue()) && p != null && !y(sp2.j(p)) && closestFormat != null && closestFormat.getSize() == -1 && (youtubeFormatViewModel = h) != null) {
            int i2 = -1;
            if (youtubeFormatViewModel.b().isVideo()) {
                ListIterator listIterator = list.listIterator(list.size());
                while (true) {
                    if (listIterator.hasPrevious()) {
                        if (a.D((aq2) listIterator.previous())) {
                            i2 = listIterator.nextIndex();
                            break;
                        }
                    } else {
                        break;
                    }
                }
                list.add(i2 + 1, youtubeFormatViewModel);
            } else {
                ListIterator listIterator2 = list.listIterator(list.size());
                while (true) {
                    if (listIterator2.hasPrevious()) {
                        if (a.w((aq2) listIterator2.previous())) {
                            i2 = listIterator2.nextIndex();
                            break;
                        }
                    } else {
                        break;
                    }
                }
                list.add(i2 + 1, youtubeFormatViewModel);
            }
            closestFormat = youtubeFormatViewModel.b();
        }
        Iterator it3 = list.iterator();
        while (it3.hasNext()) {
            aq2 aq2Var3 = (aq2) it3.next();
            if (aq2Var3 instanceof YoutubeFormatViewModel) {
                YoutubeFormatViewModel youtubeFormatViewModel5 = (YoutubeFormatViewModel) aq2Var3;
                YoutubeFormatUtils youtubeFormatUtils = a;
                String r2 = youtubeFormatViewModel5.r();
                if (closestFormat != null) {
                    str = closestFormat.getTag();
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                } else {
                    cr3.e(str, "closestFormat?.tag ?: \"\"");
                }
                youtubeFormatViewModel5.F(youtubeFormatUtils.x(r2, str));
            }
        }
    }

    public final void Z(YoutubeFormatViewModel youtubeFormatViewModel) {
        if (!A()) {
            return;
        }
        YoutubeSampleFormatTagList youtubeSampleFormatTagList = e;
        youtubeSampleFormatTagList.update(youtubeFormatViewModel);
        SharedPreferences sharedPreferences = f;
        sharedPreferences.edit().putString("key_youtube_sample_formats_download", g03.e(youtubeSampleFormatTagList)).apply();
        g = youtubeFormatViewModel.r();
        sharedPreferences.edit().putString("key_selected_format_download", g).apply();
    }

    public final boolean a0(int i2, YoutubeFormatViewModel youtubeFormatViewModel) {
        String str;
        cr3.f(youtubeFormatViewModel, "formatViewModel");
        if (!cr3.a(h, youtubeFormatViewModel)) {
            YoutubeFormatViewModel youtubeFormatViewModel2 = h;
            if (youtubeFormatViewModel2 != null) {
                str = youtubeFormatViewModel2.r();
            } else {
                str = null;
            }
            if (!TextUtils.equals(str, youtubeFormatViewModel.r())) {
                h = youtubeFormatViewModel;
                Z(youtubeFormatViewModel);
                YoutubeFormatViewModel youtubeFormatViewModel3 = j;
                if (youtubeFormatViewModel3 == null) {
                    youtubeFormatViewModel3 = youtubeFormatViewModel;
                }
                if (i2 != 0) {
                    if (i2 == 1) {
                        for (aq2 aq2Var : f406o) {
                            if (aq2Var instanceof YoutubeFormatViewModel) {
                                YoutubeFormatViewModel youtubeFormatViewModel4 = (YoutubeFormatViewModel) aq2Var;
                                if (a.x(youtubeFormatViewModel4.r(), youtubeFormatViewModel3.r())) {
                                    youtubeFormatViewModel4.F(true);
                                    youtubeFormatViewModel4.H(youtubeFormatViewModel3);
                                } else {
                                    youtubeFormatViewModel4.F(false);
                                }
                            }
                        }
                    }
                } else {
                    for (aq2 aq2Var2 : n) {
                        if (aq2Var2 instanceof YoutubeFormatViewModel) {
                            YoutubeFormatViewModel youtubeFormatViewModel5 = (YoutubeFormatViewModel) aq2Var2;
                            if (youtubeFormatViewModel5.w() == youtubeFormatViewModel3.w()) {
                                youtubeFormatViewModel5.F(true);
                                youtubeFormatViewModel5.H(youtubeFormatViewModel);
                            } else {
                                youtubeFormatViewModel5.F(false);
                            }
                        }
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void b() {
        for (aq2 aq2Var : f406o) {
            if (aq2Var instanceof YoutubeFormatViewModel) {
                ((YoutubeFormatViewModel) aq2Var).b().setSize(-1L);
            }
        }
    }

    public final void b0(qs7 qs7Var, VideoInfo videoInfo, YoutubeFormatViewModel youtubeFormatViewModel) {
        cr3.f(qs7Var, "subtitlesViewModel");
        cr3.f(youtubeFormatViewModel, "selectedFormatViewModel");
        qs7Var.d(Integer.valueOf(u(videoInfo, youtubeFormatViewModel)));
    }

    public final void c(List list) {
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(sp2.p((FormatWrap) it2.next(), null, 1, null));
        }
    }

    public final List d(List list, List list2, VideoInfo videoInfo) {
        List<Subtitle> list3;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ej0(0, R.string.audio));
        ArrayList arrayList2 = new ArrayList(wu0.t(list, 10));
        Iterator it2 = list.iterator();
        while (true) {
            list3 = null;
            if (!it2.hasNext()) {
                break;
            }
            arrayList2.add(sp2.p((FormatWrap) it2.next(), null, 1, null));
        }
        arrayList.addAll(arrayList2);
        arrayList.add(new ej0(0, R.string.video));
        ArrayList arrayList3 = new ArrayList(wu0.t(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(sp2.p((FormatWrap) it3.next(), null, 1, null));
        }
        arrayList.addAll(arrayList3);
        if (videoInfo != null && !videoInfo.isAllFormatsLoaded()) {
            arrayList.add(new zd7());
        }
        if (videoInfo != null) {
            list3 = videoInfo.getSubtitles();
        }
        YoutubeFormatViewModel youtubeFormatViewModel = j;
        if (youtubeFormatViewModel == null) {
            youtubeFormatViewModel = h;
        }
        arrayList.add(new qs7(list3, Integer.valueOf(u(videoInfo, youtubeFormatViewModel))));
        arrayList.add(new uf6());
        return arrayList;
    }

    public final List f(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ej0(0, R.string.audio));
        ArrayList arrayList2 = new ArrayList(wu0.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(sp2.p((FormatWrap) it2.next(), null, 1, null));
        }
        arrayList.addAll(arrayList2);
        arrayList.add(new ej0(0, R.string.video));
        ArrayList arrayList3 = new ArrayList(wu0.t(list2, 10));
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            arrayList3.add(sp2.p((FormatWrap) it3.next(), null, 1, null));
        }
        arrayList.addAll(arrayList3);
        return arrayList;
    }

    public final List g(List list, int i2, Map map) {
        for (String str : d) {
            map.remove(str);
        }
        if (map.isEmpty()) {
            return list;
        }
        Collection values = map.values();
        final YoutubeFormatUtils$fillExtraFormats$sortedFormatList$1 youtubeFormatUtils$fillExtraFormats$sortedFormatList$1 = new jv2() { // from class: com.snaptube.plugin.extension.util.YoutubeFormatUtils$fillExtraFormats$sortedFormatList$1
            @Override // o.jv2
            @NotNull
            public final Integer invoke(aq2 aq2Var, aq2 aq2Var2) {
                int i3;
                int qualityId;
                int qualityId2;
                if ((aq2Var instanceof YoutubeFormatViewModel) && (aq2Var2 instanceof YoutubeFormatViewModel)) {
                    YoutubeFormatViewModel youtubeFormatViewModel = (YoutubeFormatViewModel) aq2Var;
                    YoutubeCodec C = youtubeFormatViewModel.C();
                    YoutubeFormatViewModel youtubeFormatViewModel2 = (YoutubeFormatViewModel) aq2Var2;
                    YoutubeCodec C2 = youtubeFormatViewModel2.C();
                    if (C == YoutubeCodec.MP3_70K && C == C2) {
                        qualityId = youtubeFormatViewModel.b().getQuality();
                        qualityId2 = youtubeFormatViewModel2.b().getQuality();
                    } else {
                        qualityId = C.getQualityId();
                        qualityId2 = C2.getQualityId();
                    }
                    i3 = qualityId - qualityId2;
                } else {
                    i3 = 0;
                }
                return Integer.valueOf(i3);
            }
        };
        for (aq2 aq2Var : CollectionsKt___CollectionsKt.z0(values, new Comparator() { // from class: o.t99
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int h2;
                h2 = YoutubeFormatUtils.h(jv2.this, obj, obj2);
                return h2;
            }
        })) {
            if (aq2Var instanceof YoutubeFormatViewModel) {
                YoutubeFormatViewModel youtubeFormatViewModel = (YoutubeFormatViewModel) aq2Var;
                if (youtubeFormatViewModel.w() == 3 || youtubeFormatViewModel.w() == 4) {
                    youtubeFormatViewModel.F(false);
                    k.add(aq2Var);
                    list.add(i2, aq2Var);
                    i2++;
                }
            }
        }
        return list;
    }

    public final void i(FormatViewModel formatViewModel, Map map) {
        String k2 = sp2.k(formatViewModel.b().getTag());
        if (k2 == null) {
            k2 = formatViewModel.b().getTag();
        }
        cr3.e(k2, "identityFormat");
        map.put(k2, formatViewModel);
    }

    public final void j(List list) {
        Iterator it2 = list.iterator();
        HashSet hashSet = new HashSet();
        while (it2.hasNext()) {
            aq2 aq2Var = (aq2) it2.next();
            if (aq2Var instanceof FormatViewModel) {
                FormatViewModel formatViewModel = (FormatViewModel) aq2Var;
                String k2 = sp2.k(formatViewModel.b().getTag());
                if (k2 == null) {
                    k2 = formatViewModel.b().getTag();
                }
                if (!hashSet.add(k2)) {
                    it2.remove();
                }
            }
        }
    }

    public final List k() {
        return f406o;
    }

    public final FormatWrap l() {
        YoutubeSampleFormatTagList youtubeSampleFormatTagList = e;
        if (youtubeSampleFormatTagList.isHighQualityFormatChanged()) {
            return sp2.i(youtubeSampleFormatTagList.getVideoHighQuality().getFirst());
        }
        return null;
    }

    public final List m(List list, List list2, List list3, float f2) {
        cr3.f(list3, "sources");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new ej0(0, R.string.audio));
        List<FormatWrap> a2 = YoutubeChooseFormatViewModel.p.a();
        ArrayList arrayList2 = new ArrayList(wu0.t(a2, 10));
        for (FormatWrap formatWrap : a2) {
            arrayList2.add(sp2.l(formatWrap, list, list2, list3, f2));
        }
        arrayList.addAll(arrayList2);
        arrayList.add(new ej0(0, R.string.video));
        List<FormatWrap> d2 = YoutubeChooseFormatViewModel.p.d();
        ArrayList arrayList3 = new ArrayList(wu0.t(d2, 10));
        for (FormatWrap formatWrap2 : d2) {
            arrayList3.add(sp2.l(formatWrap2, list, list2, list3, f2));
        }
        arrayList.addAll(arrayList3);
        FormatWrap l2 = l();
        if (l2 != null) {
            arrayList.add(sp2.l(l2, list, list2, list3, f2));
        }
        arrayList.add(new uf6());
        return O(arrayList);
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00a1, code lost:
        if (r6.intValue() == 2) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List n(java.util.List r6, java.util.List r7, java.util.List r8, float r9, boolean r10) {
        /*
            r5 = this;
            java.lang.String r0 = "sources"
            o.cr3.f(r8, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            o.ej0 r1 = new o.ej0
            r2 = 2131820675(0x7f110083, float:1.9274072E38)
            r3 = 0
            r1.<init>(r3, r2)
            r0.add(r1)
            com.snaptube.plugin.extension.nonlifecycle.youtubemode.YoutubeSampleFormatTagList r1 = com.snaptube.plugin.extension.util.YoutubeFormatUtils.e
            kotlin.Triple r2 = r1.getMusicFast()
            java.lang.Object r2 = r2.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            com.snaptube.plugin.extension.nonlifecycle.youtubemode.FormatWrap r2 = o.sp2.i(r2)
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel$YoutubeBatchFormatViewModel r2 = o.sp2.l(r2, r6, r7, r8, r9)
            r0.add(r2)
            kotlin.Triple r2 = r1.getMusicClassic()
            java.lang.Object r2 = r2.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            com.snaptube.plugin.extension.nonlifecycle.youtubemode.FormatWrap r2 = o.sp2.i(r2)
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel$YoutubeBatchFormatViewModel r2 = o.sp2.l(r2, r6, r7, r8, r9)
            r0.add(r2)
            o.ej0 r2 = new o.ej0
            r4 = 2131822610(0x7f110812, float:1.9277996E38)
            r2.<init>(r3, r4)
            r0.add(r2)
            kotlin.Triple r2 = r1.getVideoFast()
            java.lang.Object r2 = r2.getFirst()
            java.lang.String r2 = (java.lang.String) r2
            com.snaptube.plugin.extension.nonlifecycle.youtubemode.FormatWrap r2 = o.sp2.i(r2)
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel$YoutubeBatchFormatViewModel r2 = o.sp2.l(r2, r6, r7, r8, r9)
            r0.add(r2)
            kotlin.Triple r1 = r1.getVideoHighQuality()
            java.lang.Object r1 = r1.getFirst()
            java.lang.String r1 = (java.lang.String) r1
            com.snaptube.plugin.extension.nonlifecycle.youtubemode.FormatWrap r1 = o.sp2.i(r1)
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel$YoutubeBatchFormatViewModel r6 = o.sp2.l(r1, r6, r7, r8, r9)
            r0.add(r6)
            if (r10 == 0) goto Le8
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel r6 = com.snaptube.plugin.extension.util.YoutubeFormatUtils.j
            boolean r7 = r6 instanceof com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel
            if (r7 != 0) goto L81
            goto Le8
        L81:
            if (r6 == 0) goto L8c
            int r6 = r6.w()
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)
            goto L8d
        L8c:
            r6 = 0
        L8d:
            r7 = 1
            if (r6 != 0) goto L91
            goto L99
        L91:
            int r8 = r6.intValue()
            if (r8 != r7) goto L99
            r9 = 1
            goto Lbc
        L99:
            if (r6 != 0) goto L9c
            goto La4
        L9c:
            int r8 = r6.intValue()
            r9 = 2
            if (r8 != r9) goto La4
            goto Lbc
        La4:
            r9 = 4
            if (r6 != 0) goto La8
            goto Lb0
        La8:
            int r8 = r6.intValue()
            r10 = 3
            if (r8 != r10) goto Lb0
            goto Lbc
        Lb0:
            if (r6 != 0) goto Lb3
            goto Lbb
        Lb3:
            int r6 = r6.intValue()
            if (r6 != r9) goto Lbb
            r9 = 5
            goto Lbc
        Lbb:
            r9 = -1
        Lbc:
            if (r9 >= 0) goto Lbf
            return r0
        Lbf:
            java.util.Iterator r6 = r0.iterator()
        Lc3:
            boolean r8 = r6.hasNext()
            if (r8 == 0) goto Ld9
            java.lang.Object r8 = r6.next()
            o.aq2 r8 = (o.aq2) r8
            boolean r10 = r8 instanceof com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel
            if (r10 == 0) goto Lc3
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel$YoutubeBatchFormatViewModel r8 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel) r8
            r8.F(r3)
            goto Lc3
        Ld9:
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeFormatViewModel r6 = com.snaptube.plugin.extension.util.YoutubeFormatUtils.j
            java.lang.String r8 = "null cannot be cast to non-null type com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel"
            o.cr3.d(r6, r8)
            com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel$YoutubeBatchFormatViewModel r6 = (com.snaptube.plugin.extension.nonlifecycle.viewmodel.YoutubeBatchChooseFormatViewModel.YoutubeBatchFormatViewModel) r6
            r6.F(r7)
            r0.set(r9, r6)
        Le8:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.plugin.extension.util.YoutubeFormatUtils.n(java.util.List, java.util.List, java.util.List, float, boolean):java.util.List");
    }

    public final String o(YoutubeFormatViewModel youtubeFormatViewModel) {
        cr3.f(youtubeFormatViewModel, "formatViewModel");
        return dq2.a(sp2.j(youtubeFormatViewModel.r()));
    }

    public final String p() {
        if (A()) {
            return f.getString("key_selected_format_download", "");
        }
        return null;
    }

    public final List q() {
        return n;
    }

    public final String r(String str) {
        cr3.f(str, "formatTag");
        return dq2.v(sp2.j(str));
    }

    public final String s(Integer num, String str) {
        String str2;
        cr3.f(str, "defString");
        if (num != null) {
            str2 = AppUtil.L(num.intValue());
        } else {
            str2 = null;
        }
        if (str2 != null) {
            return str2;
        }
        return str;
    }

    public final int u(VideoInfo videoInfo, YoutubeFormatViewModel youtubeFormatViewModel) {
        if (youtubeFormatViewModel != null && xp2.q(youtubeFormatViewModel.b())) {
            return 4;
        }
        if (youtubeFormatViewModel == null || videoInfo == null) {
            return 0;
        }
        List<Subtitle> subtitles = videoInfo.getSubtitles();
        if (subtitles != null && !subtitles.isEmpty()) {
            SubtitleManager subtitleManager = SubtitleManager.a;
            Set p = subtitleManager.p();
            if (p == null) {
                p = subtitleManager.m();
            }
            if (p == null) {
                if (!a.c(videoInfo, youtubeFormatViewModel.b())) {
                    return 0;
                }
                return 2;
            } else if (p.isEmpty()) {
                return 0;
            } else {
                return 1;
            }
        }
        return 3;
    }

    public final boolean v(YoutubeFormatViewModel youtubeFormatViewModel) {
        YoutubeFormatViewModel youtubeFormatViewModel2 = j;
        if (youtubeFormatViewModel2 == null && (youtubeFormatViewModel2 = h) == null) {
            return false;
        }
        return x(youtubeFormatViewModel.r(), youtubeFormatViewModel2.r());
    }

    public final boolean w(aq2 aq2Var) {
        if (aq2Var instanceof YoutubeFormatViewModel) {
            YoutubeFormatBean b2 = sp2.b(((YoutubeFormatViewModel) aq2Var).r());
            if (b2.getQualityType() == 1 || b2.getQualityType() == 2) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean x(String str, String str2) {
        cr3.f(str, "oriTag");
        cr3.f(str2, "destTag");
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return TextUtils.equals(sp2.k(str), sp2.k(str2));
        }
        return false;
    }

    public final boolean y(YoutubeCodec youtubeCodec) {
        Object obj;
        cr3.f(youtubeCodec, "rememberYoutubeCodec");
        Iterator it2 = YoutubeChooseFormatViewModel.p.b().iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                FormatWrap formatWrap = (FormatWrap) obj;
                if (cr3.a(dq2.d(formatWrap.getYoutubeCodec().getAlias(), formatWrap.getYoutubeCodec().getRecommendBitrate()), dq2.d(youtubeCodec.getAlias(), youtubeCodec.getRecommendBitrate()))) {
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

    public final boolean z() {
        return b;
    }
}
