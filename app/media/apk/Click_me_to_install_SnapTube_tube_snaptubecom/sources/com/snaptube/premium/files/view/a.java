package com.snaptube.premium.files.view;

import com.dayuwuxian.safebox.bean.MediaFile;
import com.phoenix.card.models.CardViewModel;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.premium.files.view.DownloadThumbView;
import com.snaptube.premium.model.VideoMyThingsCardModel;
import com.snaptube.taskManager.datasets.TaskInfo;
import o.cr3;
import o.sl4;
import o.zp1;
/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: com.snaptube.premium.files.view.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public /* synthetic */ class C0406a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CardViewModel.MediaType.values().length];
            try {
                iArr[CardViewModel.MediaType.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardViewModel.MediaType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardViewModel.MediaType.IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CardViewModel.MediaType.AUDIO_WITH_META.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CardViewModel.MediaType.APK.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    public static final void a(DownloadThumbView downloadThumbView, MediaFile mediaFile) {
        cr3.f(downloadThumbView, "<this>");
        cr3.f(mediaFile, GuardianManager.MODEL);
        String a = mediaFile.a();
        if (a == null || a.length() == 0) {
            a = mediaFile.n();
        }
        downloadThumbView.X(g(Integer.valueOf(mediaFile.q())), sl4.a(a), mediaFile.h());
    }

    public static final void b(DownloadThumbView downloadThumbView, CardViewModel.MediaType mediaType, String str, String str2) {
        cr3.f(downloadThumbView, "<this>");
        downloadThumbView.X(f(mediaType), sl4.a(str), sl4.a(str2));
    }

    public static final void c(DownloadThumbView downloadThumbView, TaskCardModel taskCardModel) {
        cr3.f(downloadThumbView, "<this>");
        cr3.f(taskCardModel, GuardianManager.MODEL);
        String str = taskCardModel.p().b().l;
        if (str == null || str.length() == 0) {
            str = taskCardModel.e().getIcon();
        }
        String str2 = str;
        if (taskCardModel.p().b().h0 > 0) {
            String i = taskCardModel.p().b().i();
            TaskInfo b = taskCardModel.p().b();
            cr3.e(b, "taskInfo");
            if (zp1.a(b)) {
                downloadThumbView.X(DownloadThumbView.Type.AUDIO_CONVERTING, sl4.a(str2), taskCardModel.p().b().f487o);
                return;
            }
            b(downloadThumbView, taskCardModel.e().getMediaType(), str2, i);
            return;
        }
        e(downloadThumbView, taskCardModel.e().getMediaType(), str2, null, 4, null);
    }

    public static final void d(DownloadThumbView downloadThumbView, VideoMyThingsCardModel videoMyThingsCardModel) {
        CardViewModel.MediaType mediaType;
        cr3.f(downloadThumbView, "<this>");
        cr3.f(videoMyThingsCardModel, GuardianManager.MODEL);
        CardViewModel B = videoMyThingsCardModel.B();
        if (B != null) {
            mediaType = B.getMediaType();
        } else {
            mediaType = null;
        }
        if (mediaType == null) {
            mediaType = CardViewModel.MediaType.UNKNOWN;
        }
        String j = com.snaptube.premium.model.a.j(videoMyThingsCardModel.q().n());
        String filePath = videoMyThingsCardModel.q().n().getFilePath();
        int i = C0406a.a[mediaType.ordinal()];
        if (i != 1 && i != 2) {
            b(downloadThumbView, mediaType, com.snaptube.premium.model.a.d(mediaType, videoMyThingsCardModel.q().n()), filePath);
        } else {
            b(downloadThumbView, mediaType, j, filePath);
        }
    }

    public static /* synthetic */ void e(DownloadThumbView downloadThumbView, CardViewModel.MediaType mediaType, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        b(downloadThumbView, mediaType, str, str2);
    }

    public static final DownloadThumbView.Type f(CardViewModel.MediaType mediaType) {
        int i;
        if (mediaType == null) {
            i = -1;
        } else {
            i = C0406a.a[mediaType.ordinal()];
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            return DownloadThumbView.Type.OTHER;
                        }
                        return DownloadThumbView.Type.APK;
                    }
                } else {
                    return DownloadThumbView.Type.IMAGE;
                }
            } else {
                return DownloadThumbView.Type.VIDEO;
            }
        }
        return DownloadThumbView.Type.AUDIO;
    }

    public static final DownloadThumbView.Type g(Integer num) {
        if (num != null && num.intValue() == 1) {
            return DownloadThumbView.Type.VIDEO;
        }
        if (num != null && num.intValue() == 2) {
            return DownloadThumbView.Type.AUDIO;
        }
        if (num != null && num.intValue() == 3) {
            return DownloadThumbView.Type.IMAGE;
        }
        return DownloadThumbView.Type.OTHER;
    }
}
