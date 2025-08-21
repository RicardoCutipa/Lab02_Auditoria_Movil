package com.wandoujia.download.model.segments;

import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.model.DlinkInfo;
import com.wandoujia.download.model.DownloadUrlInfo;
import com.wandoujia.download.model.DserviceInfo;
import com.wandoujia.download.model.SegmentInfo;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import o.d03;
import o.gt1;
import o.tx1;
/* loaded from: classes4.dex */
public class DownloadConfigInfo implements Serializable {
    private static final long serialVersionUID = 3342084427733310475L;
    private String resSign;
    private long segSize;
    private String totalCrc;
    private long totalSize;
    private List<DownloadUrlInfo> backupUrls = new ArrayList();
    private List<DownloadBlockInfo> blocks = new ArrayList();
    private List<SegmentInfo> segInfos = new ArrayList();

    /* loaded from: classes4.dex */
    public class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(DownloadUrlInfo downloadUrlInfo, DownloadUrlInfo downloadUrlInfo2) {
            if (downloadUrlInfo.getWeight() < downloadUrlInfo2.getWeight()) {
                return 1;
            }
            return -1;
        }
    }

    public static int a() {
        if (gt1.a(GlobalConfig.getAppContext()) <= 60) {
            return 1;
        }
        return 3;
    }

    public static DownloadConfigInfo fromDServiceInfo(DserviceInfo dserviceInfo) {
        long j;
        tx1.e(dserviceInfo.getDownload_urls());
        DownloadUrlInfo downloadUrlInfo = dserviceInfo.getDownload_urls().get(0);
        long c = tx1.c(downloadUrlInfo);
        if (c < 0) {
            if (dserviceInfo.getMeta() != null) {
                c = dserviceInfo.getMeta().getTotal_size();
            } else {
                c = downloadUrlInfo.getSize();
            }
        }
        int a2 = a();
        long j2 = c / a2;
        DownloadConfigInfo downloadConfigInfo = new DownloadConfigInfo();
        downloadConfigInfo.setBackupUrls(dserviceInfo.getDownload_urls());
        downloadConfigInfo.setTotalSize(c);
        for (int i = 0; i < a2; i++) {
            long j3 = i * j2;
            if (i < a2 - 1) {
                j = ((i + 1) * j2) - 1;
            } else {
                j = c - 1;
            }
            downloadConfigInfo.blocks.add(new DownloadBlockInfo(i, j3, j, 0L, 0));
        }
        return downloadConfigInfo;
    }

    public static DownloadConfigInfo fromDlinkInfo(DlinkInfo dlinkInfo) {
        if (dlinkInfo != null) {
            DownloadConfigInfo downloadConfigInfo = new DownloadConfigInfo();
            Collections.sort(dlinkInfo.songLinkEntries, new a());
            downloadConfigInfo.setBackupUrls(dlinkInfo.songLinkEntries);
            downloadConfigInfo.blocks.add(new DownloadBlockInfo(0, 0L, 0L, 0L, 0));
            return downloadConfigInfo;
        }
        throw new IllegalStateException("dlinkinfo cann't be null");
    }

    public static DownloadConfigInfo fromJson(String str) {
        return (DownloadConfigInfo) d03.b(str, DownloadConfigInfo.class);
    }

    public List<DownloadUrlInfo> getBackupUrls() {
        return this.backupUrls;
    }

    public List<DownloadBlockInfo> getBlocks() {
        return this.blocks;
    }

    public List<SegmentInfo> getSegInfos() {
        return this.segInfos;
    }

    public long getSegSize() {
        return this.segSize;
    }

    public long getTotalSize() {
        return this.totalSize;
    }

    public void setBackupUrls(List<DownloadUrlInfo> list) {
        this.backupUrls = list;
    }

    public void setResSign(String str) {
        this.resSign = str;
    }

    public void setSegInfos(List<SegmentInfo> list) {
        this.segInfos = list;
    }

    public void setSegSize(long j) {
        this.segSize = j;
    }

    public void setTotalCrc(String str) {
        this.totalCrc = str;
    }

    public void setTotalSize(long j) {
        this.totalSize = j;
    }

    public String toJson() {
        try {
            return d03.h(this);
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public void updateBlockInfo(int i, long j) {
        synchronized (this.blocks) {
            try {
                DownloadBlockInfo downloadBlockInfo = this.blocks.get(i);
                if (downloadBlockInfo != null) {
                    downloadBlockInfo.setCurrentSize(j);
                } else {
                    throw new IllegalStateException("try to update not existed block info");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
