package o;

import android.text.TextUtils;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.dayuwuxian.safebox.exception.VaultError;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.premium.locker.LockerResult;
import com.snaptube.premium.log.ReportPropertyBuilder;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.util.List;
import kotlin.Pair;
/* loaded from: classes2.dex */
public class lq6 {

    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[LockerResult.ErrorType.values().length];
            a = iArr;
            try {
                iArr[LockerResult.ErrorType.CREATE_NO_MEDIA_ERROR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[LockerResult.ErrorType.DEST_IS_NULL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[LockerResult.ErrorType.SRC_NOT_EXIST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[LockerResult.ErrorType.DEST_EXIST.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[LockerResult.ErrorType.NO_PERMISSION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[LockerResult.ErrorType.SRC_IS_NOT_FILE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[LockerResult.ErrorType.DEST_IS_NOT_FILE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[LockerResult.ErrorType.COPY_FAIL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public static String a(int i) {
        if (i == 3) {
            return AppearanceType.IMAGE;
        }
        if (i == 2) {
            return MimeTypes.BASE_TYPE_AUDIO;
        }
        return "video";
    }

    public static VaultError b(LockerResult.ErrorType errorType) {
        switch (a.a[errorType.ordinal()]) {
            case 1:
                return VaultError.CREATE_SECRET_DIRECTORY_FAIL;
            case 2:
                return VaultError.MAKE_TARGET_PATH_FAIL;
            case 3:
                return VaultError.ORIGINAL_NOT_EXIST;
            case 4:
                return VaultError.FILE_PATH_EXIST;
            case 5:
                return VaultError.NO_PERMISSION;
            case 6:
                return VaultError.LOCK_UNLOCK_ERROR_TYPE_SRC_NO_FILE;
            case 7:
                return VaultError.LOCK_UNLOCK_ERROR_TYPE_DEST_NO_FILE;
            case 8:
                return VaultError.LOCK_UNLOCK_ERROR_TYPE_COPY_ERROR;
            default:
                return VaultError.UNKNOWN_ERROR;
        }
    }

    public static void c(String str) {
        d(str, null);
    }

    public static void d(String str, String str2) {
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Vault");
        e.setAction(str);
        if (!TextUtils.isEmpty(str2)) {
            e.setProperty("position_source", str2);
        }
        e.reportEvent();
    }

    public static void e(String str, String str2, MediaFile mediaFile) {
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Vault");
        e.setAction(str);
        if (mediaFile != null) {
            e.setProperty("music_file_size", Float.valueOf(((float) mediaFile.c()) / 1048576.0f)).setProperty("type", a(mediaFile.q())).setProperty("origin_path", mediaFile.f()).setProperty("target_path", mediaFile.h());
        }
        if (!TextUtils.isEmpty(str2)) {
            e.setProperty("position_source", str2);
        }
        e.reportEvent();
    }

    public static void f(String str, String str2, String str3, String str4, List list) {
        int size;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            f4 += (float) ((MediaFile) list.get(i4)).c();
            if (((MediaFile) list.get(i4)).q() == 2) {
                i++;
                f2 += (float) ((MediaFile) list.get(i4)).c();
            } else if (((MediaFile) list.get(i4)).q() == 1) {
                i3++;
                f += (float) ((MediaFile) list.get(i4)).c();
            } else if (((MediaFile) list.get(i4)).q() == 3) {
                i2++;
                f3 += (float) ((MediaFile) list.get(i4)).c();
            }
        }
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Vault");
        e.setAction(str).setProperty("task_amount", Integer.valueOf(size)).setProperty("file_size", Float.valueOf((f4 * 1.0f) / 1048576.0f)).setProperty("music_task_amount", Integer.valueOf(i)).setProperty("image_task_amount", Integer.valueOf(i2)).setProperty("video_task_amount", Integer.valueOf(i3)).setProperty("music_file_size", Float.valueOf((f2 * 1.0f) / 1048576.0f)).setProperty("image_file_size", Float.valueOf((f3 * 1.0f) / 1048576.0f)).setProperty("video_file_size", Float.valueOf((f * 1.0f) / 1048576.0f));
        if (size >= 1 && list.get(0) != null) {
            e.setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, ((MediaFile) list.get(0)).h());
        }
        if (!TextUtils.isEmpty(str2)) {
            e.setProperty("position_source", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            e.setProperty("from", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            e.setProperty("scene", str4);
        }
        e.reportEvent();
    }

    public static void g(String str, String str2, String str3, List list) {
        f(str, str2, null, str3, list);
    }

    public static void h(String str, List list) {
        g(str, null, null, list);
    }

    public static void i(String str, String str2, boolean z) {
        String str3;
        nf3 e = ReportPropertyBuilder.e();
        nf3 action = e.setEventName("Vault").setAction(str);
        if (z) {
            str3 = "vault_image";
        } else {
            str3 = "myfiles_download";
        }
        action.setProperty("position_source", str3).setProperty("content_url", str2);
        e.reportEvent();
    }

    public static void j(int i, int i2, int i3, String str) {
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Vault");
        e.setAction("click_vault_faq");
        if (!TextUtils.isEmpty(str)) {
            e.setProperty("position_source", str);
        }
        e.setProperty("music_task_amount", Integer.valueOf(i2)).setProperty("video_task_amount", Integer.valueOf(i)).setProperty("image_task_amount", Integer.valueOf(i3));
        e.reportEvent();
    }

    public static void k(String str, String str2, String str3, String str4) {
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Vault");
        e.setAction(str).setProperty("content_source", str2);
        e.setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str3);
        e.setProperty("origin_position", str4);
        e.reportEvent();
    }

    public static void l(String str) {
        m(str, null);
    }

    public static void m(String str, String str2) {
        n(str, str2, null);
    }

    public static void n(String str, String str2, String str3) {
        o(str, str2, str3, null);
    }

    public static void o(String str, String str2, String str3, String str4) {
        p(str, str2, str3, str4, false);
    }

    public static void p(String str, String str2, String str3, String str4, boolean z) {
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("$AppViewScreen");
        e.setProperty("$url", str);
        if (!TextUtils.isEmpty(str2)) {
            e.setProperty("from", str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            e.setProperty("status", str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            e.setProperty("trigger_tag", str4);
        }
        e.reportEvent();
    }

    public static void q(String str, String str2) {
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Vault");
        e.setAction(str);
        if (!TextUtils.isEmpty(str2)) {
            e.setProperty("trigger_tag", str2);
        }
        e.reportEvent();
    }

    public static void r(String str, String str2) {
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Feedback");
        e.setAction(str);
        if (!TextUtils.isEmpty(str2)) {
            e.setProperty("position_source", str2);
        }
        e.reportEvent();
    }

    public static void s(String str, List list, String str2, Pair pair) {
        int size;
        if (list == null) {
            size = 0;
        } else {
            size = list.size();
        }
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        float f = 0.0f;
        float f2 = 0.0f;
        float f3 = 0.0f;
        float f4 = 0.0f;
        for (int i4 = 0; i4 < size; i4++) {
            f4 += (float) ((MediaFile) list.get(i4)).c();
            if (((MediaFile) list.get(i4)).q() == 2) {
                i++;
                f2 += (float) ((MediaFile) list.get(i4)).c();
            } else if (((MediaFile) list.get(i4)).q() == 1) {
                i3++;
                f += (float) ((MediaFile) list.get(i4)).c();
            } else if (((MediaFile) list.get(i4)).q() == 3) {
                i2++;
                f3 += (float) ((MediaFile) list.get(i4)).c();
            }
        }
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Vault");
        e.setAction(str).setProperty("task_amount", Integer.valueOf(size)).setProperty("file_size", Float.valueOf((f4 * 1.0f) / 1048576.0f)).setProperty("music_task_amount", Integer.valueOf(i)).setProperty("image_task_amount", Integer.valueOf(i2)).setProperty("video_task_amount", Integer.valueOf(i3)).setProperty("music_file_size", Float.valueOf((f2 * 1.0f) / 1048576.0f)).setProperty("image_file_size", Float.valueOf((f3 * 1.0f) / 1048576.0f)).setProperty("video_file_size", Float.valueOf((f * 1.0f) / 1048576.0f)).setProperty("arg2", pair.getFirst()).setProperty("arg6", pair.getSecond());
        if (!TextUtils.isEmpty(str2)) {
            e.setProperty("from", str2);
        }
        e.reportEvent();
    }

    public static void t(boolean z, String str, String str2, String str3, String str4, int i, String str5, String str6) {
        String str7;
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("Vault");
        nf3 property = e.setAction("lock_unlock_fail").setProperty(MBridgeConstans.DYNAMIC_VIEW_WX_PATH, str3 + ":::" + str4).setProperty("error_type", str);
        if (z) {
            str7 = "lock";
        } else {
            str7 = "unlock";
        }
        property.setProperty("type", str7);
        e.setProperty("arg2", Integer.valueOf(i));
        if (!TextUtils.isEmpty(str2)) {
            e.setProperty("error", str2);
        }
        if (str5 != null) {
            e.setProperty("position_source", str5);
        }
        if (str6 != null) {
            e.setProperty("scene", str6);
        }
        e.reportEvent();
    }

    public static void u(String str) {
        nf3 e = ReportPropertyBuilder.e();
        e.setEventName("behavior");
        e.setAction("refresh").setProperty("position_source", str);
        e.reportEvent();
    }
}
