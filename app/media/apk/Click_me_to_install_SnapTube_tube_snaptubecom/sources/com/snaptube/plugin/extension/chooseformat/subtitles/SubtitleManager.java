package com.snaptube.plugin.extension.chooseformat.subtitles;

import com.phoenix.download.DownloadInfo;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.subtitle.Subtitle;
import com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleManager;
import com.snaptube.plugin.extension.chooseformat.subtitles.b;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.dd8;
import o.di2;
import o.mg4;
import o.pu2;
import o.pu6;
import o.q99;
import o.rz3;
import o.ui2;
import o.vu0;
import o.vu2;
import o.wq7;
import org.jetbrains.annotations.NotNull;
import rx.c;
/* loaded from: classes3.dex */
public final class SubtitleManager {
    public static final SubtitleManager a = new SubtitleManager();
    public static final String b = "SnapTube Video" + File.separator + "subtitle and CC";
    public static Set c;

    public static final List A(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    public static final void e(String str) {
        cr3.f(str, "videoFilePath");
        File l = di2.l(str);
        SubtitleManager subtitleManager = a;
        cr3.e(l, "videoFile");
        subtitleManager.c(subtitleManager.o(l));
        subtitleManager.d(ui2.h(l));
    }

    public static final List g(List list, boolean z) {
        if (list != null && !list.isEmpty()) {
            Set set = c;
            if (set == null) {
                set = a.m();
            }
            if (set == null) {
                if (!z) {
                    ProductionEnv.d("SubtitleManager", "findSelectedSubtitle >> 没有选择过字幕，非影视视频不默认选择字幕");
                    return vu0.j();
                }
                List l = a.l(list);
                int size = l.size();
                ProductionEnv.d("SubtitleManager", "findSelectedSubtitle >> 没有选择过字幕，影视视频匹配兜底语言结果" + size);
                return l;
            } else if (set.isEmpty()) {
                ProductionEnv.d("SubtitleManager", "findSelectedSubtitle >> 取消了字幕，不选择字幕");
                return vu0.j();
            } else {
                return a.h(list, set, new ArrayList());
            }
        }
        return vu0.j();
    }

    public static final boolean q(String str) {
        String[] list;
        cr3.f(str, "videoFilePath");
        if (str.length() == 0) {
            return false;
        }
        File file = new File(str);
        String h = ui2.h(file);
        File o2 = a.o(file);
        if (o2.isDirectory() && (list = o2.list()) != null) {
            for (String str2 : list) {
                SubtitleManager subtitleManager = a;
                cr3.e(str2, "it");
                if (subtitleManager.t(str2) && StringsKt__StringsKt.R(str2, h, false, 2, null)) {
                    return true;
                }
            }
        }
        return false;
    }

    public static final boolean s(TaskInfo taskInfo) {
        if (taskInfo == null || !taskInfo.f0) {
            return true;
        }
        return Config.b3();
    }

    public static final List u(List list, String str, Map map) {
        ArrayList arrayList = new ArrayList();
        SubtitleManager subtitleManager = a;
        subtitleManager.c(new File(subtitleManager.i(str)));
        subtitleManager.d(str);
        ArrayList<Subtitle> arrayList2 = new ArrayList();
        for (Object obj : list) {
            String i = ((Subtitle) obj).i();
            if (i != null) {
                cr3.e(i, "url");
                if (i.length() > 0) {
                    arrayList2.add(obj);
                }
            }
        }
        for (Subtitle subtitle : arrayList2) {
            TaskInfo k = a.k(subtitle, str, map);
            TaskInfo R = TaskInfoDBUtils.R(k);
            if (R != null) {
                TaskInfoDBUtils.m0(R.a);
                String str2 = k.k;
                ProductionEnv.d("SubtitleManager", "syncDelete>> " + str2);
            }
            TaskInfoDBUtils.j(k, null);
            arrayList.add(k);
            String d = subtitle.d();
            String str3 = k.k;
            ProductionEnv.d("SubtitleManager", "downloadSubtitles>> " + d + ", title:" + str3);
        }
        return arrayList;
    }

    public static final void z(VideoInfo videoInfo, Format format, TaskInfo taskInfo) {
        String str;
        final String u;
        cr3.f(videoInfo, "videoInfo");
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        if (!s(taskInfo)) {
            ProductionEnv.d("SubtitleManager", "not need download subtitles");
            return;
        }
        List<Subtitle> subtitles = videoInfo.getSubtitles();
        String title = videoInfo.getTitle();
        if (subtitles != null && !subtitles.isEmpty()) {
            if (!videoInfo.isYoutube()) {
                ProductionEnv.d("SubtitleManager", title + " is not youtube video");
                return;
            } else if (!format.isVideo()) {
                ProductionEnv.d("SubtitleManager", title + " format is not video");
                return;
            } else {
                if (taskInfo != null) {
                    str = taskInfo.i();
                } else {
                    str = null;
                }
                if (str != null && str.length() != 0) {
                    u = ui2.h(new File(str));
                } else {
                    u = q99.u(title, videoInfo.getSource());
                }
                if (u != null && u.length() != 0) {
                    boolean c2 = com.snaptube.premium.extractor.data.a.c(videoInfo, format);
                    List g = g(subtitles, c2);
                    final HashMap hashMap = new HashMap();
                    hashMap.put("is_drama_series", Boolean.valueOf(c2));
                    String source = videoInfo.getSource();
                    cr3.e(source, "videoInfo.source");
                    hashMap.put("content_url", source);
                    hashMap.put("subtitle_count", Integer.valueOf(g.size()));
                    if (taskInfo != null) {
                        taskInfo.L("is_drama_series", Boolean.valueOf(c2));
                    }
                    if (taskInfo != null) {
                        taskInfo.L("subtitle_count", Integer.valueOf(g.size()));
                    }
                    c O = c.O(g);
                    final vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleManager$tryDownloadSelectSubtitles$1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(1);
                        }

                        @Override // o.vu2
                        public final List<TaskInfo> invoke(List<? extends Subtitle> list) {
                            List<TaskInfo> u2;
                            cr3.e(list, "it");
                            String str2 = u;
                            cr3.e(str2, "downloadTitle");
                            u2 = SubtitleManager.u(list, str2, hashMap);
                            return u2;
                        }
                    };
                    c x0 = O.S(new pu2() { // from class: o.ls7
                        @Override // o.pu2
                        public final Object call(Object obj) {
                            List A;
                            A = SubtitleManager.A(vu2.this, obj);
                            return A;
                        }
                    }).x0(pu6.d());
                    cr3.e(x0, "downloadTitle = if (task…scribeOn(Schedulers.io())");
                    ObservableKt.i(x0, new vu2() { // from class: com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleManager$tryDownloadSelectSubtitles$2
                        @Override // o.vu2
                        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                            invoke((List) obj);
                            return dd8.a;
                        }

                        public final void invoke(List<? extends TaskInfo> list) {
                            ProductionEnv.d("SubtitleManager", "tryDownloadSelectSubtitles>> complete");
                        }
                    });
                    return;
                }
                ProductionEnv.d("SubtitleManager", title + " downloadTitle is empty");
                return;
            }
        }
        ProductionEnv.d("SubtitleManager", title + " has no subtitles");
    }

    public final void c(File file) {
        if (!file.isDirectory()) {
            return;
        }
        String absolutePath = file.getAbsolutePath();
        ProductionEnv.d("SubtitleManager", "deleteFolder>> " + absolutePath);
        di2.q(file);
    }

    public final void d(String str) {
        int i = 0;
        List<TaskInfo> G0 = TaskInfoDBUtils.G0(0, 10);
        cr3.e(G0, "syncQueryLimitSubtitleTasks(start, count)");
        while (!G0.isEmpty()) {
            int size = G0.size();
            ProductionEnv.d("SubtitleManager", "syncQueryLimitSubtitleTasks>> " + size);
            ArrayList arrayList = new ArrayList();
            for (TaskInfo taskInfo : G0) {
                b.a aVar = b.a;
                String str2 = taskInfo.k;
                cr3.e(str2, "it.title");
                if (cr3.a(aVar.c(str2), str)) {
                    arrayList.add(Long.valueOf(taskInfo.a));
                }
            }
            int size2 = arrayList.size();
            ProductionEnv.d("SubtitleManager", "deleteSubtitleDatabaseForVideoTitle>> " + size2);
            if (!arrayList.isEmpty()) {
                long[] K0 = CollectionsKt___CollectionsKt.K0(arrayList);
                TaskInfoDBUtils.m0(Arrays.copyOf(K0, K0.length));
            }
            i += 10;
            G0 = TaskInfoDBUtils.G0(i, 10);
            cr3.e(G0, "syncQueryLimitSubtitleTasks(start, count)");
        }
    }

    public final String f(List list) {
        List l;
        List list2;
        String i0;
        if (list != null) {
            if (!(!list.isEmpty())) {
                list = null;
            }
            if (list != null && (l = a.l(list)) != null) {
                if (!l.isEmpty()) {
                    list2 = l;
                } else {
                    list2 = null;
                }
                if (list2 != null && (i0 = CollectionsKt___CollectionsKt.i0(list2, "/", null, null, 0, null, new vu2() { // from class: com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleManager$findAutoDownloadLanguageSubtitle$4
                    @Override // o.vu2
                    @NotNull
                    public final CharSequence invoke(@NotNull Subtitle subtitle) {
                        cr3.f(subtitle, "it");
                        String d = subtitle.d();
                        cr3.e(d, "it.label");
                        return d;
                    }
                }, 30, null)) != null) {
                    return i0;
                }
            }
        }
        return "";
    }

    public final List h(List list, Set set, List list2) {
        cr3.f(list, "subtitlesList");
        cr3.f(set, "selectLabel");
        cr3.f(list2, "resultList");
        Set N0 = CollectionsKt___CollectionsKt.N0(set);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Subtitle subtitle = (Subtitle) it2.next();
            String b2 = b.a.b(subtitle);
            if (N0.contains(b2)) {
                list2.add(subtitle);
                N0.remove(b2);
            }
        }
        if ((!list2.isEmpty()) && list2.size() == set.size()) {
            int size = list2.size();
            ProductionEnv.d("SubtitleManager", "findSelectedSubtitle >> 选择过字幕，匹配字幕名称 " + size);
            return list2;
        }
        List l = l(list);
        int size2 = l.size();
        ProductionEnv.d("SubtitleManager", "findSelectedSubtitle >> 选择过字幕，兜底匹配 " + size2);
        return l;
    }

    public final String i(String str) {
        String K = Config.K();
        String str2 = File.separator;
        String str3 = b;
        return K + str2 + str3 + str2 + str;
    }

    public final String j(String str, String str2) {
        String i = i(str);
        String str3 = File.separator;
        return i + str3 + str2 + ".srt";
    }

    public final TaskInfo k(Subtitle subtitle, String str, Map map) {
        String a2 = b.a.a(subtitle, str);
        String j = j(str, a2);
        TaskInfo taskInfo = new TaskInfo(TaskInfo.TaskType.TASK_SUBTITLE);
        taskInfo.k = a2;
        taskInfo.P(j);
        taskInfo.i = TaskInfo.TaskStatus.PENDING;
        taskInfo.x = false;
        taskInfo.w = mg4.d(j);
        taskInfo.r = DownloadInfo.ContentType.SUBTITLE;
        taskInfo.B = TaskInfo.ContentType.SUBTITLE;
        taskInfo.f487o = n(subtitle);
        taskInfo.V = "subtitle";
        HashMap hashMap = new HashMap();
        hashMap.putAll(map);
        hashMap.put("subtitle_lang", subtitle.e());
        taskInfo.R(hashMap);
        return taskInfo;
    }

    public final List l(List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Subtitle subtitle = (Subtitle) it2.next();
            if (r(subtitle)) {
                arrayList.add(subtitle);
                break;
            }
        }
        return arrayList;
    }

    public final Set m() {
        return GlobalConfig.getGenericSharedPrefs().getStringSet("key_subtitles_selected", null);
    }

    public final String n(Subtitle subtitle) {
        String i = subtitle.i();
        if (i != null) {
            return wq7.G(i, "&fmt=ttml", "&fmt=srt", false, 4, null);
        }
        return null;
    }

    public final File o(File file) {
        File parentFile = file.getParentFile();
        String str = File.separator;
        String h = ui2.h(file);
        return new File(parentFile, "subtitle and CC" + str + h);
    }

    public final Set p() {
        return c;
    }

    public final boolean r(Subtitle subtitle) {
        return cr3.a(rz3.e(), subtitle.e());
    }

    public final boolean t(String str) {
        if (!wq7.w(str, ".ttml", false, 2, null) && !wq7.w(str, ".srt", false, 2, null)) {
            return false;
        }
        return true;
    }

    public final void v(String str, String str2) {
        cr3.f(str, "oldVideoPath");
        cr3.f(str2, "newVideoPath");
        File file = new File(str);
        File o2 = o(file);
        if (!o2.isDirectory()) {
            return;
        }
        File file2 = new File(str2);
        File o3 = o(file2);
        if (o2.renameTo(o3)) {
            String[] list = o3.list();
            if (list != null) {
                int length = list.length;
                boolean z = false;
                int i = 0;
                while (i < length) {
                    String str3 = list[i];
                    SubtitleManager subtitleManager = a;
                    cr3.e(str3, "it");
                    if (subtitleManager.t(str3) && StringsKt__StringsKt.R(str3, ui2.h(file), z, 2, null)) {
                        File file3 = new File(o3, wq7.G(str3, ui2.h(file), ui2.h(file2), false, 4, null));
                        if (!new File(o3, str3).renameTo(file3)) {
                            ProductionEnv.errorLog("SubtitleManager", "renameSubtitles file error, old file:" + str3 + ", new file:" + file3);
                        }
                    }
                    i++;
                    z = false;
                }
                return;
            }
            return;
        }
        ProductionEnv.errorLog("SubtitleManager", "renameSubtitles folder error, old folder:" + o2 + ", new folder:" + o3);
    }

    public final void w(Set set) {
        GlobalConfig.getGenericSharedPrefs().edit().putStringSet("key_subtitles_selected", set).apply();
    }

    public final void x(Format format) {
        Set set;
        cr3.f(format, SnaptubeAdModel.KEY_FORMAT);
        if (format.isVideo() && (set = c) != null) {
            w(set);
        }
    }

    public final void y(Set set) {
        c = set;
    }
}
