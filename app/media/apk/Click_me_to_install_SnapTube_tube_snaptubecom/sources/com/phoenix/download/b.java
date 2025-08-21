package com.phoenix.download;

import android.content.Context;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.a;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.rpc.h;
import com.wandoujia.download.utils.StorageUtil;
import o.di2;
import o.dr1;
import o.fi0;
/* loaded from: classes3.dex */
public abstract class b {

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DownloadInfo.Status.values().length];
            a = iArr;
            try {
                iArr[DownloadInfo.Status.CREATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DownloadInfo.Status.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DownloadInfo.Status.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[DownloadInfo.Status.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[DownloadInfo.Status.FAILED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[DownloadInfo.Status.CANCELED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[DownloadInfo.Status.SUCCESS.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[DownloadInfo.Status.DELETED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static a.C0345a a() {
        return com.phoenix.download.a.h().h(DownloadInfo.Status.CREATED, DownloadInfo.Status.DOWNLOADING, DownloadInfo.Status.PENDING);
    }

    public static CharSequence b(DownloadInfo downloadInfo, boolean z) {
        int i;
        if (downloadInfo == null) {
            return null;
        }
        Context y = PhoenixApplication.y();
        switch (a.a[downloadInfo.getStatus().ordinal()]) {
            case 1:
            case 2:
                return "";
            case 3:
                return y.getString(R.string.status_downloading);
            case 4:
                h d = downloadInfo.d();
                if (d != null && d.d() == 196) {
                    return y.getString(R.string.status_offline_wifi_excuting);
                }
                if (d == null || downloadInfo.d().d() != 197) {
                    return "";
                }
                return y.getString(R.string.status_waiting_for_sdcard);
            case 5:
                if (z) {
                    i = R.string.failed;
                } else {
                    i = R.string.status_failed_no_enough_space;
                }
                if (downloadInfo.d() != null && downloadInfo.d().d() == 3001) {
                    i = R.string.network_error;
                }
                return fi0.b(y.getString(i), y.getResources().getColor(R.color.card_warning_text_color));
            case 6:
                return y.getString(R.string.status_canceled);
            case 7:
                if (downloadInfo.getContentType() == DownloadInfo.ContentType.APP) {
                    return y.getString(R.string.app_download_status_success);
                }
                return y.getString(R.string.status_success);
            default:
                return null;
        }
    }

    public static int c() {
        return dr1.A().w(a().g());
    }

    public static synchronized boolean d(long j) {
        boolean l;
        synchronized (b.class) {
            l = StorageUtil.l(j);
        }
        return l;
    }

    public static boolean e(String str, long j) {
        long j2;
        if (j == 0) {
            j = 10485760;
        }
        if (GlobalConfig.isDirectoryExist(str)) {
            j2 = di2.y(str);
        } else {
            j2 = -1;
        }
        if (j2 > j) {
            return true;
        }
        return false;
    }
}
