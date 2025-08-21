package com.snaptube.premium.model;

import android.app.Activity;
import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.phoenix.card.models.CardViewModel;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.MediaScanUtil;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import o.bk6;
import o.di2;
import o.dr7;
import o.e08;
import o.e74;
import o.sl4;
import o.vv7;
import o.ws4;
import o.yi0;
/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: com.snaptube.premium.model.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class C0420a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[VideoType.values().length];
            a = iArr;
            try {
                iArr[VideoType.MOVIE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[VideoType.BT_MOVIE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class b implements VideoMyThingsCardModel {
        public LocalVideoAlbumInfo a;
        public int b;
        public TaskCardModel c;
        public e74 d;
        public CardViewModel e;

        /* renamed from: com.snaptube.premium.model.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0421a implements e74 {
            public C0421a() {
            }

            @Override // o.e74
            public LocalVideoAlbumInfo n() {
                return b.this.a;
            }
        }

        @Override // com.snaptube.premium.model.VideoMyThingsCardModel
        public CardViewModel B() {
            if (this.e == null) {
                this.e = new yi0(this.a);
            }
            return this.e;
        }

        @Override // com.snaptube.premium.model.VideoMyThingsCardModel
        public VideoType D() {
            if (this.a.getNetVideoInfo() != null) {
                return VideoType.getVideoType(this.a.getNetVideoInfo().getType());
            }
            return null;
        }

        @Override // o.lx7
        public void g(TaskCardModel taskCardModel) {
            this.c = taskCardModel;
        }

        @Override // o.qt5
        public int getPlaybackState() {
            return this.b;
        }

        @Override // com.snaptube.premium.model.VideoMyThingsCardModel
        public long getVideoId() {
            return this.a.getId();
        }

        @Override // com.snaptube.premium.model.VideoMyThingsCardModel
        public void h(LocalVideoAlbumInfo localVideoAlbumInfo) {
            this.a = localVideoAlbumInfo;
        }

        @Override // o.lx7
        public TaskCardModel k() {
            return this.c;
        }

        @Override // com.snaptube.premium.model.VideoMyThingsCardModel
        public e74 q() {
            if (this.d == null) {
                this.d = new C0421a();
            }
            return this.d;
        }

        public b(LocalVideoAlbumInfo localVideoAlbumInfo) {
            h(localVideoAlbumInfo);
        }
    }

    public static VideoMyThingsCardModel a(LocalVideoAlbumInfo localVideoAlbumInfo) {
        return new b(localVideoAlbumInfo);
    }

    public static String b(LocalVideoAlbumInfo localVideoAlbumInfo) {
        VideoType k = k(localVideoAlbumInfo);
        if (k != null) {
            int i = C0420a.a[k.ordinal()];
            if (i == 1 || i == 2) {
                long i2 = i(localVideoAlbumInfo);
                if (i2 == 0) {
                    return PhoenixApplication.y().getString(R.string.unknown);
                }
                return e08.m(i2);
            }
            return "";
        }
        return "";
    }

    public static List c(Context context, boolean z, LocalVideoAlbumInfo localVideoAlbumInfo) {
        int i;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        VideoType k = k(localVideoAlbumInfo);
        if (localVideoAlbumInfo != null) {
            String filePath = localVideoAlbumInfo.getFilePath();
            boolean z2 = false;
            if (localVideoAlbumInfo.getNetVideoInfo() != null && !TextUtils.isEmpty(filePath)) {
                int c = MediaScanUtil.c(ws4.d(ws4.b(filePath)));
                if (k != VideoType.BT_MOVIE && ws4.f(c)) {
                    z2 = true;
                }
                i = c;
            } else {
                i = 0;
            }
            if (localVideoAlbumInfo.getNetVideoInfo() != null) {
                String source = localVideoAlbumInfo.getNetVideoInfo().getSource();
                Activity i2 = vv7.i(context);
                if (k != VideoType.BT_MOVIE && !TextUtils.isEmpty(source) && z2 && (i2 instanceof AppCompatActivity)) {
                    dr7.f(i2, ((AppCompatActivity) i2).getSupportFragmentManager(), arrayList, source, localVideoAlbumInfo.getVideoTitle(), localVideoAlbumInfo.getCover(), localVideoAlbumInfo.getDuration(), "downloaded_item");
                }
            }
            if (z) {
                dr7.m(context, arrayList, filePath, "myfiles_download");
            }
            if (n(i)) {
                dr7.i(context, arrayList, filePath, localVideoAlbumInfo.getDisplayName(), e(localVideoAlbumInfo), localVideoAlbumInfo.getDuration(), "downloaded");
            }
            dr7.q(context, arrayList2, localVideoAlbumInfo);
            dr7.e(context, arrayList2, localVideoAlbumInfo.getId(), localVideoAlbumInfo.getFilePath(), "myfiles_download");
        }
        ArrayList arrayList3 = new ArrayList();
        if (!arrayList.isEmpty()) {
            arrayList3.add(arrayList);
        }
        if (!arrayList2.isEmpty()) {
            arrayList3.add(arrayList2);
        }
        return arrayList3;
    }

    public static String d(CardViewModel.MediaType mediaType, LocalVideoAlbumInfo localVideoAlbumInfo) {
        boolean z;
        if (localVideoAlbumInfo == null) {
            return null;
        }
        String filePath = localVideoAlbumInfo.getFilePath();
        if (m(mediaType)) {
            String j = j(localVideoAlbumInfo);
            if (localVideoAlbumInfo.getNetVideoInfo() != null && localVideoAlbumInfo.getNetVideoInfo().hasMediaMeta) {
                z = true;
            } else {
                z = false;
            }
            if (TextUtils.isEmpty(j) && TextUtils.equals(localVideoAlbumInfo.getContentType(), DownloadInfo.ContentType.PATCH.name())) {
                return bk6.a(GlobalConfig.getAppContext(), R.drawable.icon);
            }
            return f(filePath, j, z);
        }
        return filePath;
    }

    public static String e(LocalVideoAlbumInfo localVideoAlbumInfo) {
        return d(null, localVideoAlbumInfo);
    }

    public static String f(String str, String str2, boolean z) {
        String C = di2.C(str);
        if (MediaUtil.i(C) && z && str != null) {
            return str;
        }
        if (MediaUtil.e(C)) {
            return str;
        }
        String a = sl4.a(str2);
        if (!TextUtils.isEmpty(a)) {
            return a;
        }
        return str;
    }

    public static List g(Context context, LocalVideoAlbumInfo localVideoAlbumInfo) {
        boolean z;
        ArrayList arrayList = new ArrayList();
        VideoType k = k(localVideoAlbumInfo);
        if (localVideoAlbumInfo != null) {
            String filePath = localVideoAlbumInfo.getFilePath();
            if (localVideoAlbumInfo.getNetVideoInfo() != null && !TextUtils.isEmpty(filePath)) {
                int c = MediaScanUtil.c(ws4.d(ws4.b(filePath)));
                dr7.h(context, arrayList, filePath, "myfiles_download");
                if (c == 1) {
                    dr7.k(context, arrayList, filePath);
                }
                if (k != VideoType.BT_MOVIE && ws4.f(c)) {
                    dr7.a(context, arrayList, filePath, "downloaded");
                    z = true;
                } else {
                    z = false;
                }
                if (n(c)) {
                    dr7.i(context, arrayList, filePath, localVideoAlbumInfo.getDisplayName(), e(localVideoAlbumInfo), localVideoAlbumInfo.getDuration(), "downloaded");
                }
            } else {
                z = false;
            }
            dr7.e(context, arrayList, localVideoAlbumInfo.getId(), localVideoAlbumInfo.getFilePath(), "myfiles_download");
            if (localVideoAlbumInfo.getNetVideoInfo() != null) {
                String source = localVideoAlbumInfo.getNetVideoInfo().getSource();
                Activity i = vv7.i(context);
                VideoType videoType = VideoType.BT_MOVIE;
                if (k != videoType && !TextUtils.isEmpty(source) && z && (i instanceof AppCompatActivity)) {
                    dr7.f(i, ((AppCompatActivity) i).getSupportFragmentManager(), arrayList, source, localVideoAlbumInfo.getVideoTitle(), localVideoAlbumInfo.getCover(), localVideoAlbumInfo.getDuration(), "downloaded_item");
                }
                if (k != videoType) {
                    dr7.j(context, arrayList, source, localVideoAlbumInfo.getVideoTitle(), "downloaded_item");
                }
            }
            dr7.l(context, arrayList, filePath);
            dr7.q(context, arrayList, localVideoAlbumInfo);
        }
        return arrayList;
    }

    public static String h(LocalVideoAlbumInfo localVideoAlbumInfo) {
        return b(localVideoAlbumInfo);
    }

    public static long i(LocalVideoAlbumInfo localVideoAlbumInfo) {
        if (localVideoAlbumInfo.getVideoList() != null && !localVideoAlbumInfo.getVideoList().isEmpty()) {
            File file = new File(localVideoAlbumInfo.getVideoList().get(0).getFilePath());
            long length = file.length();
            if (length > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                return length;
            }
            if (file.isDirectory()) {
                return di2.G(file);
            }
            return length;
        }
        return 0L;
    }

    public static String j(LocalVideoAlbumInfo localVideoAlbumInfo) {
        if (localVideoAlbumInfo != null && localVideoAlbumInfo.getNetVideoInfo() != null && localVideoAlbumInfo.getNetVideoInfo().getCover() != null) {
            return localVideoAlbumInfo.getNetVideoInfo().getCover().getL();
        }
        return null;
    }

    public static VideoType k(LocalVideoAlbumInfo localVideoAlbumInfo) {
        if (localVideoAlbumInfo != null && localVideoAlbumInfo.getNetVideoInfo() != null) {
            return VideoType.getVideoType(localVideoAlbumInfo.getNetVideoInfo().getType());
        }
        return null;
    }

    public static boolean l(Context context, LocalVideoAlbumInfo localVideoAlbumInfo) {
        if (localVideoAlbumInfo == null) {
            return false;
        }
        String filePath = localVideoAlbumInfo.getFilePath();
        if (localVideoAlbumInfo.getNetVideoInfo() == null || TextUtils.isEmpty(filePath)) {
            return false;
        }
        return true;
    }

    public static boolean m(CardViewModel.MediaType mediaType) {
        if (mediaType != null && mediaType != CardViewModel.MediaType.APK && mediaType != CardViewModel.MediaType.VIDEO && mediaType != CardViewModel.MediaType.UNKNOWN) {
            return false;
        }
        return true;
    }

    public static boolean n(int i) {
        return 1 == i;
    }
}
