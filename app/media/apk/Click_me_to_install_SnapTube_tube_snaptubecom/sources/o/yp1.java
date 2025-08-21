package o;

import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.card.models.CardViewModel;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.files.pojo.DownloadData;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes4.dex */
public final class yp1 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(List list, DownloadData downloadData) {
            cr3.f(list, "list");
            cr3.f(downloadData, "downloadData");
            if (c(list, downloadData)) {
                return false;
            }
            list.add(0, downloadData);
            return true;
        }

        public final boolean b(List list, List list2) {
            cr3.f(list, "originList");
            HashSet hashSet = new HashSet();
            HashSet hashSet2 = new HashSet();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                DownloadData downloadData = (DownloadData) it2.next();
                hashSet.add(Long.valueOf(downloadData.f()));
                hashSet2.add(downloadData.e());
            }
            boolean z = false;
            if (list2 != null) {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    DownloadData downloadData2 = (DownloadData) it3.next();
                    if (!hashSet.contains(Long.valueOf(downloadData2.f())) && !hashSet2.contains(downloadData2.e())) {
                        list.add(downloadData2);
                        z = true;
                    }
                }
            }
            return z;
        }

        /* JADX WARN: Removed duplicated region for block: B:5:0x0014  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean c(java.util.List r3, com.snaptube.premium.files.pojo.DownloadData r4) {
            /*
                r2 = this;
                java.lang.String r0 = "downloadDataList"
                o.cr3.f(r3, r0)
                java.lang.String r0 = "newData"
                o.cr3.f(r4, r0)
                java.util.Iterator r3 = r3.iterator()
            Le:
                boolean r0 = r3.hasNext()
                if (r0 == 0) goto L2c
                java.lang.Object r0 = r3.next()
                com.snaptube.premium.files.pojo.DownloadData r0 = (com.snaptube.premium.files.pojo.DownloadData) r0
                boolean r1 = r0.b(r4)
                if (r1 != 0) goto L2a
                java.lang.String r1 = r4.e()
                boolean r0 = r0.c(r1)
                if (r0 == 0) goto Le
            L2a:
                r3 = 1
                return r3
            L2c:
                r3 = 0
                return r3
            */
            throw new UnsupportedOperationException("Method not decompiled: o.yp1.a.c(java.util.List, com.snaptube.premium.files.pojo.DownloadData):boolean");
        }

        public final kn3 d(VideoMyThingsCardModel videoMyThingsCardModel) {
            cr3.f(videoMyThingsCardModel, "videoMyThingsCardModel");
            String filePath = videoMyThingsCardModel.q().n().getFilePath();
            cr3.e(filePath, "videoMyThingsCardModel.l…l.localVideoInfo.filePath");
            return new kn3(filePath, videoMyThingsCardModel.getPlaybackState(), videoMyThingsCardModel.q().n().getCreateTime(), videoMyThingsCardModel.q().n().getFinishTime());
        }

        public final VideoMyThingsCardModel e(kn3 kn3Var) {
            cr3.f(kn3Var, "insertAdPosInfo");
            return new oo8(kn3Var);
        }

        public final DownloadData f(LocalVideoAlbumInfo localVideoAlbumInfo) {
            CardViewModel.MediaType mediaType;
            TaskInfo taskInfo;
            cr3.f(localVideoAlbumInfo, "albumInfo");
            VideoMyThingsCardModel a = com.snaptube.premium.model.a.a(localVideoAlbumInfo);
            TaskInfo taskInfo2 = localVideoAlbumInfo.getTaskInfo();
            if (taskInfo2 != null && taskInfo2.o0 && (((taskInfo = localVideoAlbumInfo.getTaskInfo()) != null && taskInfo.v()) || localVideoAlbumInfo.getTaskInfo().i == TaskInfo.TaskStatus.PENDING)) {
                a.g(mx7.a(localVideoAlbumInfo.getTaskInfo()));
                cr3.e(a, "myVideoMyThingsCardModel");
                return new DownloadData(1, a);
            }
            CardViewModel B = a.B();
            if (B != null) {
                mediaType = B.getMediaType();
            } else {
                mediaType = null;
            }
            if (mediaType == CardViewModel.MediaType.APK) {
                return new DownloadData(101, a);
            }
            return new DownloadData(2, a);
        }

        public final DownloadData g(TaskInfo taskInfo) {
            cr3.f(taskInfo, "taskInfo");
            LocalVideoAlbumInfo S = taskInfo.S();
            cr3.e(S, "taskInfo.toAlbumInfo()");
            return f(S);
        }

        public final void h(List list) {
            cr3.f(list, "downloadDataList");
            HashSet hashSet = new HashSet();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                DownloadData downloadData = (DownloadData) it2.next();
                String e = downloadData.e();
                if (e != null && !hashSet.add(e) && downloadData.g() != 100) {
                    it2.remove();
                }
            }
        }

        public final DownloadData i(List list, long j) {
            cr3.f(list, "downloadDataList");
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                DownloadData downloadData = (DownloadData) it2.next();
                if (downloadData.a(j)) {
                    return downloadData;
                }
            }
            return null;
        }

        public final DownloadData j(List list, String str) {
            cr3.f(list, "downloadDataList");
            cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                DownloadData downloadData = (DownloadData) it2.next();
                if (downloadData.c(str)) {
                    return downloadData;
                }
            }
            return null;
        }

        public final boolean k(TaskInfo taskInfo) {
            TaskInfo.ContentType contentType;
            DownloadInfo.ContentType contentType2 = taskInfo.r;
            if ((contentType2 == DownloadInfo.ContentType.APP && (contentType = taskInfo.B) != TaskInfo.ContentType.EXTENSION && contentType != TaskInfo.ContentType.PLUGIN) || (taskInfo.b == TaskInfo.TaskType.TASK_PATCH && contentType2 == DownloadInfo.ContentType.PATCH)) {
                return true;
            }
            return false;
        }

        public final boolean l(TaskInfo taskInfo) {
            if (taskInfo != null && taskInfo.o0) {
                return false;
            }
            return m(taskInfo);
        }

        public final boolean m(TaskInfo taskInfo) {
            if (taskInfo == null || !taskInfo.x) {
                return false;
            }
            DownloadInfo.ContentType contentType = taskInfo.r;
            if (contentType != DownloadInfo.ContentType.AUDIO && contentType != DownloadInfo.ContentType.VIDEO && contentType != DownloadInfo.ContentType.IMAGE && contentType != DownloadInfo.ContentType.VIDEO_YOUTUBE && !k(taskInfo)) {
                return false;
            }
            return true;
        }

        public final boolean n(List list, List list2, List list3) {
            cr3.f(list, "list");
            HashMap hashMap = new HashMap();
            HashMap hashMap2 = new HashMap();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                DownloadData downloadData = (DownloadData) it2.next();
                hashMap.put(Long.valueOf(downloadData.f()), downloadData);
                hashMap2.put(downloadData.e(), downloadData);
            }
            boolean z = false;
            if (list2 != null) {
                Iterator it3 = list2.iterator();
                while (it3.hasNext()) {
                    DownloadData downloadData2 = (DownloadData) hashMap.get(Long.valueOf(((Number) it3.next()).longValue()));
                    if (downloadData2 != null && list.remove(downloadData2)) {
                        z = true;
                    }
                }
            }
            if (list3 != null) {
                Iterator it4 = list3.iterator();
                while (it4.hasNext()) {
                    DownloadData downloadData3 = (DownloadData) hashMap2.get((String) it4.next());
                    if (downloadData3 != null && list.remove(downloadData3)) {
                        z = true;
                    }
                }
            }
            return z;
        }

        public final boolean o(List list, DownloadData downloadData) {
            cr3.f(list, "downloadDataList");
            if (downloadData == null) {
                return false;
            }
            int i = 0;
            for (Object obj : list) {
                int i2 = i + 1;
                if (i < 0) {
                    vu0.s();
                }
                if (((DownloadData) obj).b(downloadData)) {
                    list.remove(i);
                    list.add(i, downloadData);
                    return true;
                }
                i = i2;
            }
            return false;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }
}
