package com.snaptube.premium.helper;

import android.os.Environment;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.download.DownloadInfo;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.history.DownloadHistoryHelper;
import com.snaptube.premium.reyclerbin.MediaBakProvider;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.premium.whatsapp.WhatsAppStatusHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import o.cr3;
import o.dd8;
import o.di2;
import o.e44;
import o.lk4;
import o.no5;
import o.pm4;
import o.qr7;
import o.rh2;
import o.tm6;
import o.tu2;
import o.wq7;
import o.wu0;
import o.y23;
/* loaded from: classes4.dex */
public final class DownloadRestoreHelper {
    public static final DownloadRestoreHelper a = new DownloadRestoreHelper();
    public static final String[] b = {"Download/snaptube/download/SnapTube Video", "Download/snaptube/download/SnapTube Audio", "snaptube/download/SnapTube Audio", "snaptube/download/SnapTube Video"};
    public static final String[] c = {"Download/snaptube/download/SnapTube Video", "snaptube/download/SnapTube Video"};
    public static final String[] d = {"Download/snaptube/download/SnapTube Image", "snaptube/download/SnapTube Image"};
    public static final int e = TaskInfo.ContentType.IMAGE.ordinal();
    public static qr7 f;

    public static /* synthetic */ lk4 c(DownloadRestoreHelper downloadRestoreHelper, IMediaFile iMediaFile, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return downloadRestoreHelper.b(iMediaFile, z);
    }

    public static /* synthetic */ lk4 j(DownloadRestoreHelper downloadRestoreHelper, String str, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        return downloadRestoreHelper.i(str, z);
    }

    public static final void n(ArrayList arrayList, List list) {
        List<IMediaFile> k;
        if (!list.isEmpty() && (k = pm4.k(list)) != null) {
            ArrayList arrayList2 = new ArrayList(wu0.t(k, 10));
            for (IMediaFile iMediaFile : k) {
                arrayList2.add(c(a, iMediaFile, false, 2, null));
            }
            arrayList.addAll(arrayList2);
        }
    }

    public static final synchronized void o() {
        synchronized (DownloadRestoreHelper.class) {
            if (!no5.c()) {
                return;
            }
            if (Config.J2()) {
                return;
            }
            qr7 qr7Var = f;
            if (qr7Var != null && !qr7Var.isUnsubscribed()) {
                return;
            }
            f = a.p();
        }
    }

    public final lk4 b(IMediaFile iMediaFile, boolean z) {
        String L;
        String f0;
        long duration;
        String y0;
        DownloadHistoryHelper downloadHistoryHelper = DownloadHistoryHelper.a;
        String z2 = iMediaFile.z();
        cr3.e(z2, "mediaFile.path");
        y23 e2 = downloadHistoryHelper.e(z2);
        if (e2 == null || (L = e2.a()) == null) {
            L = iMediaFile.L();
        }
        String str = L;
        String z3 = iMediaFile.z();
        int mediaType = iMediaFile.getMediaType();
        if (e2 == null || (f0 = e2.c()) == null) {
            f0 = iMediaFile.f0();
        }
        String str2 = f0;
        if (e2 != null) {
            duration = e2.d();
        } else {
            duration = iMediaFile.getDuration();
        }
        long j = duration;
        if (e2 == null || (y0 = e2.g()) == null) {
            y0 = iMediaFile.y0();
        }
        String str3 = y0;
        String title = iMediaFile.getTitle();
        long v0 = iMediaFile.v0();
        long time = iMediaFile.A().getTime();
        cr3.e(z3, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        lk4 lk4Var = new lk4(z3, str3, j, title, v0, str2, mediaType, str, time);
        ProductionEnv.debugLog("DownloadRestoreScanner", "scan ==> " + lk4Var);
        a.k(lk4Var, z);
        return lk4Var;
    }

    public final DownloadInfo.ContentType d(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return DownloadInfo.ContentType.UNKNOWN;
                }
                return DownloadInfo.ContentType.VIDEO;
            }
            return DownloadInfo.ContentType.AUDIO;
        }
        return DownloadInfo.ContentType.IMAGE;
    }

    public final TaskInfo.ContentType e(int i) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return TaskInfo.ContentType.UNKNOWN;
                }
                return TaskInfo.ContentType.VIDEO;
            }
            return TaskInfo.ContentType.AUDIO;
        }
        return TaskInfo.ContentType.IMAGE;
    }

    public final String[] f() {
        return d;
    }

    public final String[] g() {
        return b;
    }

    public final String[] h() {
        return c;
    }

    public final lk4 i(String str, boolean z) {
        String b2;
        String str2;
        String g;
        String c2;
        y23 e2 = DownloadHistoryHelper.a.e(str);
        File file = new File(str);
        if (z) {
            b2 = LockManager.a.F(str);
        } else {
            b2 = rh2.b(str);
        }
        String str3 = b2;
        String str4 = "";
        if (e2 == null || (c2 = e2.c()) == null) {
            str2 = "";
        } else {
            str2 = c2;
        }
        if (e2 != null && (g = e2.g()) != null) {
            str4 = g;
        }
        lk4 lk4Var = new lk4(str, str4, 0L, str3, file.length(), str2, 1, str, file.lastModified());
        ProductionEnv.debugLog("DownloadRestoreScanner", "scan ==> " + lk4Var);
        a.k(lk4Var, z);
        return lk4Var;
    }

    public final void k(lk4 lk4Var, boolean z) {
        TaskInfo taskInfo;
        int f2 = lk4Var.f();
        if (f2 != 1) {
            if (f2 != 2) {
                if (f2 != 3) {
                    taskInfo = null;
                } else {
                    taskInfo = new TaskInfo(TaskInfo.TaskType.TASK_VIDEO);
                }
            } else {
                taskInfo = new TaskInfo(TaskInfo.TaskType.TASK_WEBM_MP3);
            }
        } else {
            taskInfo = new TaskInfo(TaskInfo.TaskType.TASK_VIDEO);
        }
        if (taskInfo != null && TaskInfoDBUtils.v0(lk4Var.g()) == null) {
            if (z) {
                String G = LockManager.a.G(lk4Var.g());
                if (G != null && !wq7.A(G)) {
                    taskInfo.M = G;
                } else {
                    return;
                }
            }
            if (WhatsAppStatusHelper.a.l(lk4Var.h())) {
                taskInfo.w = WhatsAppStatusHelper.b(lk4Var.h());
            }
            taskInfo.Q(lk4Var.h());
            taskInfo.P(lk4Var.g());
            DownloadRestoreHelper downloadRestoreHelper = a;
            taskInfo.B = downloadRestoreHelper.e(lk4Var.f());
            taskInfo.r = downloadRestoreHelper.d(lk4Var.f());
            taskInfo.i = TaskInfo.TaskStatus.FINISH;
            taskInfo.d = lk4Var.d();
            taskInfo.p = lk4Var.e();
            taskInfo.l = lk4Var.i();
            taskInfo.s = lk4Var.c();
            taskInfo.m = lk4Var.b() / 1000;
            taskInfo.t = false;
            taskInfo.k = lk4Var.j();
            taskInfo.c = 100;
            taskInfo.G = z;
            TaskInfoDBUtils.t0(taskInfo);
        }
    }

    public final List l(File file) {
        File[] listFiles;
        ArrayList arrayList = new ArrayList();
        if (file.exists() && file.isDirectory() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                arrayList.add(file2.getAbsolutePath());
            }
        }
        return arrayList;
    }

    public final void m() {
        Integer num;
        String lowerCase;
        lk4 b2;
        ProductionEnv.debugLog("DownloadRestoreScanner", "==> scan start");
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        arrayList.addAll(DownloadHistoryHelper.f());
        for (String str : b) {
            arrayList.addAll(a.l(new File(externalStorageDirectory, str)));
        }
        ProductionEnv.debugLog("DownloadRestoreScanner", "mediaPathList >>" + arrayList.size());
        if (arrayList.size() > 100) {
            for (List list : e44.a(arrayList, 100)) {
                cr3.e(list, "subPathList");
                n(arrayList2, list);
            }
        } else {
            n(arrayList2, arrayList);
        }
        ProductionEnv.debugLog("DownloadRestoreScanner", "mediaBakList >>" + arrayList2.size());
        List<IMediaFile> i = pm4.i();
        if (i != null) {
            num = Integer.valueOf(i.size());
        } else {
            num = null;
        }
        ProductionEnv.debugLog("DownloadRestoreScanner", "lockMediaFiles >>" + num);
        if (i != null) {
            ArrayList arrayList3 = new ArrayList(wu0.t(i, 10));
            for (IMediaFile iMediaFile : i) {
                if (iMediaFile.getMediaType() == 1) {
                    DownloadRestoreHelper downloadRestoreHelper = a;
                    String z = iMediaFile.z();
                    cr3.e(z, "it.path");
                    b2 = downloadRestoreHelper.i(z, true);
                } else {
                    DownloadRestoreHelper downloadRestoreHelper2 = a;
                    cr3.e(iMediaFile, "it");
                    b2 = downloadRestoreHelper2.b(iMediaFile, true);
                }
                arrayList3.add(b2);
            }
        }
        for (String str2 : d) {
            List l = a.l(new File(externalStorageDirectory, str2));
            ArrayList<String> arrayList4 = new ArrayList();
            for (Object obj : l) {
                String C = di2.C((String) obj);
                cr3.e(C, "getFileExtension(path)");
                Locale locale = Locale.ENGLISH;
                cr3.e(locale, "ENGLISH");
                cr3.e(C.toLowerCase(locale), "toLowerCase(...)");
                if (!cr3.a(lowerCase, "meta")) {
                    arrayList4.add(obj);
                }
            }
            ArrayList arrayList5 = new ArrayList(wu0.t(arrayList4, 10));
            for (String str3 : arrayList4) {
                arrayList5.add(j(a, str3, false, 2, null));
            }
            arrayList2.addAll(arrayList5);
        }
        ProductionEnv.debugLog("DownloadRestoreScanner", " scan image mediaBakList >>" + Integer.valueOf(arrayList2.size()));
        if (!arrayList2.isEmpty()) {
            MediaBakProvider.a.d(arrayList2);
        }
        Config.C5();
        RxBus.d().f(1256);
        ProductionEnv.debugLog("DownloadRestoreScanner", "<== scan end");
    }

    public final qr7 p() {
        return tm6.d(null, new tu2() { // from class: com.snaptube.premium.helper.DownloadRestoreHelper$startScanTask$1
            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m138invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m138invoke() {
                DownloadRestoreHelper.a.m();
            }
        }, 1, null);
    }
}
