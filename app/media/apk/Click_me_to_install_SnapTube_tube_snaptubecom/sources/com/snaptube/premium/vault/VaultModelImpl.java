package com.snaptube.premium.vault;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.dayuwuxian.safebox.bean.MediaType;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.media.MediaFileScanner;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.action.OpenMediaFileAction;
import com.snaptube.premium.action.e;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.files.downloaded.view.DownloadItemActionDialog;
import com.snaptube.premium.files.view.DownloadThumbView;
import com.snaptube.premium.helper.LocalAudioPlayHelper;
import com.snaptube.premium.locker.LockerManager;
import com.snaptube.premium.vault.VaultModelImpl;
import com.snaptube.premium.vault.ui.ImageChooseLandingActivity;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;
import o.am4;
import o.cr3;
import o.dd8;
import o.di2;
import o.dp4;
import o.dw;
import o.eg2;
import o.ek8;
import o.fk8;
import o.g6;
import o.gn6;
import o.hj3;
import o.hn4;
import o.k31;
import o.lc3;
import o.lp4;
import o.m84;
import o.mc3;
import o.nf1;
import o.pu2;
import o.pu6;
import o.q18;
import o.qe3;
import o.tu2;
import o.u3;
import o.vu2;
import o.vv7;
import o.w3;
import o.wu0;
import o.xp0;
import o.y94;
import o.yh;
import org.jetbrains.annotations.Nullable;
import rx.c;
/* loaded from: classes4.dex */
public final class VaultModelImpl implements fk8 {
    public static final a c = new a(null);
    public static int d;
    public static int e;
    public final Context a;
    public final lc3 b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final int a() {
            return VaultModelImpl.e;
        }

        public final int b() {
            return VaultModelImpl.d;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public VaultModelImpl(Context context, lc3 lc3Var) {
        cr3.f(context, "context");
        cr3.f(lc3Var, "db");
        this.a = context;
        this.b = lc3Var;
    }

    public static final boolean R(File file) {
        return !cr3.a(file.getName(), ".nomedia");
    }

    public static final List a0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    public static final List b0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    public static final List c0(int i, VaultModelImpl vaultModelImpl) {
        cr3.f(vaultModelImpl, "this$0");
        List e2 = LockerManager.a.e(i);
        int i2 = 0;
        if (i == MediaType.VIDEO.getId()) {
            if (e2 != null) {
                i2 = e2.size();
            }
            k31.w(i2);
        } else if (i == MediaType.AUDIO.getId()) {
            if (e2 != null) {
                i2 = e2.size();
            }
            k31.u(i2);
        } else if (i == MediaType.IMAGE.getId()) {
            if (e2 != null) {
                i2 = e2.size();
            }
            k31.v(i2);
        }
        try {
            vaultModelImpl.Q();
        } catch (Exception unused) {
        }
        if (e2 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : e2) {
                if (di2.v(((m84) obj).b())) {
                    arrayList.add(obj);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static final c d0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final List e0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (List) vu2Var.invoke(obj);
    }

    public static final c f0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final void g0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void h0(Throwable th) {
        ProductionEnv.printStacktrace(th);
    }

    public final MediaFile M(IMediaFile iMediaFile) {
        MediaFile mediaFile = new MediaFile();
        mediaFile.F(iMediaFile.z());
        mediaFile.D(iMediaFile.getId());
        mediaFile.K(iMediaFile.getTitle());
        mediaFile.B(iMediaFile.v0());
        mediaFile.L(y94.a(iMediaFile.getMediaType()));
        mediaFile.J(iMediaFile.L());
        mediaFile.A(S(iMediaFile));
        mediaFile.H(iMediaFile.f0());
        mediaFile.C(iMediaFile.y0());
        if (iMediaFile.t0()) {
            mediaFile.E(iMediaFile.p0());
        }
        mediaFile.G(iMediaFile.e0());
        mediaFile.M(iMediaFile.x0());
        mediaFile.I(iMediaFile.D());
        return mediaFile;
    }

    public final MediaFile N(qe3 qe3Var) {
        String str;
        String str2;
        long j;
        int i;
        String str3;
        String str4;
        String str5;
        boolean z;
        String str6;
        MediaFile mediaFile = new MediaFile();
        IMediaFile f = qe3Var.f();
        String str7 = null;
        if (f != null) {
            str = f.z();
        } else {
            str = null;
        }
        mediaFile.F(str);
        IMediaFile f2 = qe3Var.f();
        if (f2 != null) {
            str2 = f2.getTitle();
        } else {
            str2 = null;
        }
        mediaFile.K(str2);
        IMediaFile f3 = qe3Var.f();
        long j2 = 0;
        if (f3 != null) {
            j = f3.v0();
        } else {
            j = 0;
        }
        mediaFile.B(j);
        IMediaFile f4 = qe3Var.f();
        if (f4 != null) {
            i = f4.getMediaType();
        } else {
            i = 3;
        }
        mediaFile.L(y94.a(i));
        IMediaFile f5 = qe3Var.f();
        if (f5 != null) {
            str3 = f5.L();
        } else {
            str3 = null;
        }
        mediaFile.J(str3);
        IMediaFile f6 = qe3Var.f();
        if (f6 != null) {
            j2 = f6.getDuration();
        }
        mediaFile.A(j2);
        IMediaFile f7 = qe3Var.f();
        if (f7 != null) {
            str4 = f7.f0();
        } else {
            str4 = null;
        }
        mediaFile.H(str4);
        IMediaFile f8 = qe3Var.f();
        if (f8 != null) {
            str5 = f8.y0();
        } else {
            str5 = null;
        }
        mediaFile.C(str5);
        IMediaFile f9 = qe3Var.f();
        if (f9 != null && f9.t0()) {
            IMediaFile f10 = qe3Var.f();
            if (f10 != null) {
                str6 = f10.p0();
            } else {
                str6 = null;
            }
            mediaFile.E(str6);
        }
        IMediaFile f11 = qe3Var.f();
        if (f11 != null) {
            str7 = f11.e0();
        }
        mediaFile.G(str7);
        IMediaFile f12 = qe3Var.f();
        boolean z2 = false;
        if (f12 != null) {
            z = f12.x0();
        } else {
            z = false;
        }
        mediaFile.M(z);
        IMediaFile f13 = qe3Var.f();
        if (f13 != null) {
            z2 = f13.D();
        }
        mediaFile.I(z2);
        String id = qe3Var.getId();
        cr3.e(id, "item.id");
        mediaFile.D(Long.parseLong(id));
        return mediaFile;
    }

    public final List O(List list, int i) {
        if (list != null) {
            ArrayList<qe3> arrayList = new ArrayList();
            for (Object obj : list) {
                if (P((qe3) obj, i)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(wu0.t(arrayList, 10));
            for (qe3 qe3Var : arrayList) {
                arrayList2.add(N(qe3Var));
            }
            return arrayList2;
        }
        return null;
    }

    public final boolean P(qe3 qe3Var, int i) {
        boolean z;
        Integer num;
        IMediaFile f;
        IMediaFile f2;
        IMediaFile f3;
        if (qe3Var != null && (f3 = qe3Var.f()) != null) {
            z = f3.t0();
        } else {
            z = false;
        }
        if (!z) {
            return false;
        }
        String str = null;
        if (qe3Var != null && (f2 = qe3Var.f()) != null) {
            num = Integer.valueOf(f2.getMediaType());
        } else {
            num = null;
        }
        if (!Z(num, i)) {
            return false;
        }
        if (qe3Var != null && (f = qe3Var.f()) != null) {
            str = f.z();
        }
        if (!new File(str).exists()) {
            return false;
        }
        return true;
    }

    public final void Q() {
        int i;
        int i2;
        int i3;
        File[] listFiles;
        File[] listFiles2;
        File[] fileArr;
        int i4;
        File[] listFiles3 = new File(LockManager.a.H()).listFiles(new FileFilter() { // from class: o.pk8
            @Override // java.io.FileFilter
            public final boolean accept(File file) {
                boolean R;
                R = VaultModelImpl.R(file);
                return R;
            }
        });
        if (listFiles3 != null) {
            int length = listFiles3.length;
            int i5 = 0;
            int i6 = 0;
            int i7 = 0;
            i2 = 0;
            while (i5 < length) {
                File file = listFiles3[i5];
                if (file != null && (listFiles = file.listFiles()) != null) {
                    cr3.e(listFiles, "listFiles()");
                    int length2 = listFiles.length;
                    int i8 = 0;
                    while (i8 < length2) {
                        File file2 = listFiles[i8];
                        if (file2 != null && (listFiles2 = file2.listFiles()) != null) {
                            cr3.e(listFiles2, "listFiles()");
                            int length3 = listFiles2.length;
                            int i9 = 0;
                            while (i9 < length3) {
                                File file3 = listFiles2[i9];
                                if (file3.exists() && file3.length() > 0) {
                                    MediaFileScanner D = PhoenixApplication.D();
                                    String absolutePath = file3.getAbsolutePath();
                                    fileArr = listFiles3;
                                    LockManager lockManager = LockManager.a;
                                    String absolutePath2 = file3.getAbsolutePath();
                                    i4 = length;
                                    cr3.e(absolutePath2, "its.absolutePath");
                                    IMediaFile A = D.A(absolutePath, lockManager.G(absolutePath2), true);
                                    if (A != null) {
                                        int mediaType = A.getMediaType();
                                        if (mediaType != 1) {
                                            if (mediaType != 2) {
                                                if (mediaType == 3) {
                                                    i6++;
                                                }
                                            } else {
                                                i7++;
                                            }
                                        } else {
                                            i2++;
                                        }
                                    }
                                } else {
                                    fileArr = listFiles3;
                                    i4 = length;
                                }
                                i9++;
                                listFiles3 = fileArr;
                                length = i4;
                            }
                        }
                        i8++;
                        listFiles3 = listFiles3;
                        length = length;
                    }
                }
                i5++;
                listFiles3 = listFiles3;
                length = length;
            }
            i = i6;
            i3 = i7;
        } else {
            i = 0;
            i2 = 0;
            i3 = 0;
        }
        d = i;
        k31.y(i);
        e = i3;
        k31.t(i3);
        k31.x(i2);
    }

    public final long S(IMediaFile iMediaFile) {
        if (mc3.b(iMediaFile.z()) == 2 && mc3.b(iMediaFile.z()) == 3) {
            if (iMediaFile.getDuration() <= 0) {
                return lp4.b(iMediaFile.z());
            }
            return iMediaFile.getDuration();
        }
        return iMediaFile.getDuration();
    }

    public final List T(List list) {
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(M((IMediaFile) it2.next()));
        }
        return arrayList;
    }

    public final List U(List list, boolean z) {
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(N((qe3) it2.next()));
        }
        return arrayList;
    }

    public final int V(String str, int i) {
        if (i != 0) {
            return i;
        }
        int c0 = StringsKt__StringsKt.c0(str, "snap_secret_end", 0, false, 6, null);
        if (c0 > 0) {
            String substring = str.substring(0, c0);
            cr3.e(substring, "substring(...)");
            return lp4.d(substring);
        }
        return i;
    }

    public final int W(int i) {
        if (i != 1) {
            return i != 2 ? 1 : 2;
        }
        return 3;
    }

    public final Context X() {
        return this.a;
    }

    public final lc3 Y() {
        return this.b;
    }

    public final boolean Z(Integer num, int i) {
        if (num != null && num.intValue() == 3 && i == 1) {
            return true;
        }
        if (num != null && num.intValue() == 2 && i == 2) {
            return true;
        }
        return false;
    }

    @Override // o.fk8
    public void a(List list, boolean z, tu2 tu2Var) {
        cr3.f(list, "paths");
        ek8.e(ek8.a, this.a, z, list, null, tu2Var, null, null, 104, null);
    }

    @Override // o.fk8
    public dw b() {
        Object obj;
        AppCompatActivity appCompatActivity;
        Iterator it2 = g6.b().iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                if (((Activity) obj) instanceof ExploreActivity) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        Activity activity = (Activity) obj;
        if (activity instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) activity;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity == null) {
            return null;
        }
        return LocalAudioPlayHelper.a.a(appCompatActivity);
    }

    @Override // o.fk8
    public void c() {
        xp0.n0(0);
    }

    @Override // o.fk8
    public void d() {
        NavigationManager.r0(this.a, true);
        dp4.e();
    }

    @Override // o.fk8
    public void e() {
        xp0.n0(xp0.u() + 1);
    }

    @Override // o.fk8
    public void f(MediaFile mediaFile, ImageView imageView) {
        cr3.f(mediaFile, "mediaFile");
        cr3.f(imageView, "imageView");
        if (mediaFile.q() == 3) {
            hj3.g(imageView, mediaFile.h(), R.drawable.pic_default_image_cover);
        }
    }

    @Override // o.fk8
    public View g() {
        return null;
    }

    @Override // o.fk8
    public Long h(long j) {
        IMediaFile f = ((qe3) gn6.e(this.b.w(j))).f();
        if (f != null) {
            return Long.valueOf(f.getId());
        }
        return null;
    }

    @Override // o.fk8
    public void i(boolean z, List list) {
        LockManager.a.R(z, list);
    }

    @Override // o.fk8
    public void j(Context context, List list, List list2, List list3) {
        eg2.g("vault", null, 2, null);
        NavigationManager.J(context, "vault", list, list2, list3, Config.Q3());
    }

    @Override // o.fk8
    public c k(boolean z, int i) {
        long j;
        lc3 lc3Var = this.b;
        if (i == 1) {
            j = 3;
        } else {
            j = 2;
        }
        c J = lc3Var.J(j, false);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.vault.VaultModelImpl$loadDownloadMedia$3
            {
                super(1);
            }

            @Override // o.vu2
            public final List<IMediaFile> invoke(List<IMediaFile> list) {
                return hn4.a(VaultModelImpl.this.X(), list);
            }
        };
        c S = J.S(new pu2() { // from class: o.ik8
            @Override // o.pu2
            public final Object call(Object obj) {
                List a0;
                a0 = VaultModelImpl.a0(vu2.this, obj);
                return a0;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.vault.VaultModelImpl$loadDownloadMedia$4
            {
                super(1);
            }

            @Override // o.vu2
            public final List<MediaFile> invoke(List<IMediaFile> list) {
                List<MediaFile> T;
                VaultModelImpl vaultModelImpl = VaultModelImpl.this;
                cr3.e(list, "it");
                T = vaultModelImpl.T(list);
                return T;
            }
        };
        c W = S.S(new pu2() { // from class: o.jk8
            @Override // o.pu2
            public final Object call(Object obj) {
                List b0;
                b0 = VaultModelImpl.b0(vu2.this, obj);
                return b0;
            }
        }).x0(q18.b).W(yh.c());
        cr3.e(W, "override fun loadDownloa…edulers.mainThread())\n  }");
        return W;
    }

    @Override // o.fk8
    public c l(final int i) {
        c K = c.K(new Callable() { // from class: o.lk8
            @Override // java.util.concurrent.Callable
            public final Object call() {
                List c0;
                c0 = VaultModelImpl.c0(i, this);
                return c0;
            }
        });
        final VaultModelImpl$loadLockerMedia$2 vaultModelImpl$loadLockerMedia$2 = new vu2() { // from class: com.snaptube.premium.vault.VaultModelImpl$loadLockerMedia$2
            @Override // o.vu2
            public final c<? extends m84> invoke(@Nullable List<m84> list) {
                return c.I(list);
            }
        };
        c b = K.F(new pu2() { // from class: o.mk8
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c d0;
                d0 = VaultModelImpl.d0(vu2.this, obj);
                return d0;
            }
        }).b(200);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.vault.VaultModelImpl$loadLockerMedia$3
            {
                super(1);
            }

            @Override // o.vu2
            public final List<MediaFile> invoke(List<m84> list) {
                MediaFile M;
                ArrayList arrayList = new ArrayList();
                if (list != null) {
                    VaultModelImpl vaultModelImpl = VaultModelImpl.this;
                    lc3 Y = vaultModelImpl.Y();
                    ArrayList arrayList2 = new ArrayList(wu0.t(list, 10));
                    for (m84 m84Var : list) {
                        arrayList2.add(m84Var.b());
                    }
                    List<IMediaFile> P = Y.P(arrayList2);
                    for (m84 m84Var2 : list) {
                        boolean z = false;
                        MediaFile mediaFile = null;
                        if (P != null) {
                            cr3.e(P, "mediaFilesFromDb");
                            for (IMediaFile iMediaFile : P) {
                                if (TextUtils.equals(iMediaFile.z(), m84Var2.b())) {
                                    cr3.e(iMediaFile, "it");
                                    M = vaultModelImpl.M(iMediaFile);
                                    mediaFile = M;
                                    z = true;
                                }
                            }
                        }
                        if (!z) {
                            mediaFile = am4.b(m84Var2.b());
                        }
                        if (mediaFile != null) {
                            if (mediaFile.q() == 0) {
                                mediaFile.L(m84Var2.c());
                            }
                            arrayList.add(mediaFile);
                        }
                    }
                }
                return CollectionsKt___CollectionsKt.J0(arrayList);
            }
        };
        c S = b.S(new pu2() { // from class: o.nk8
            @Override // o.pu2
            public final Object call(Object obj) {
                List e0;
                e0 = VaultModelImpl.e0(vu2.this, obj);
                return e0;
            }
        });
        final VaultModelImpl$loadLockerMedia$4 vaultModelImpl$loadLockerMedia$4 = new vu2() { // from class: com.snaptube.premium.vault.VaultModelImpl$loadLockerMedia$4
            @Override // o.vu2
            public final c<? extends MediaFile> invoke(List<MediaFile> list) {
                return c.I(list);
            }
        };
        c W = S.F(new pu2() { // from class: o.ok8
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c f0;
                f0 = VaultModelImpl.f0(vu2.this, obj);
                return f0;
            }
        }).O0().x0(q18.b).W(yh.c());
        cr3.e(W, "override fun loadLockerM…edulers.mainThread())\n  }");
        return W;
    }

    @Override // o.fk8
    public void m() {
        ImageChooseLandingActivity.e.a(this.a);
    }

    @Override // o.fk8
    public String n(String str) {
        cr3.f(str, Format.Fields.TAG);
        if (cr3.a("extract_audio", str)) {
            return "MP3 128K";
        }
        String formatAndRateStrByTag = YoutubeCodec.getFormatAndRateStrByTag(str);
        cr3.e(formatAndRateStrByTag, "getFormatAndRateStrByTag(tag)");
        return formatAndRateStrByTag;
    }

    @Override // o.fk8
    public void o(Context context, boolean z, List list) {
        cr3.f(context, "context");
        cr3.f(list, "paths");
        k31.B(false);
        NavigationManager.E0(context, list, z, "vault");
    }

    @Override // o.fk8
    public void p(final MediaFile mediaFile) {
        cr3.f(mediaFile, "mediaFile");
        DownloadItemActionDialog downloadItemActionDialog = new DownloadItemActionDialog(vv7.i(this.a));
        downloadItemActionDialog.i0(R.drawable.shape_corner_8dp_tr_tl_bg);
        downloadItemActionDialog.n0("safebox_item");
        downloadItemActionDialog.l0(R.color.gray_weak);
        String p = mediaFile.p();
        long b = mediaFile.b();
        ek8 ek8Var = ek8.a;
        DownloadThumbView b0 = downloadItemActionDialog.b0();
        cr3.e(b0, "dialog.thumbView");
        u3 a2 = ek8Var.a(b0, mediaFile);
        downloadItemActionDialog.j0(-1);
        downloadItemActionDialog.k0(p, b, mediaFile.j(), "", ek8Var.b(mediaFile.q()), a2, ek8Var.c(this.a, mediaFile));
        downloadItemActionDialog.o0(new DownloadItemActionDialog.b() { // from class: o.kk8
        });
        downloadItemActionDialog.show();
    }

    @Override // o.fk8
    public c q(String str, String str2) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        return LockManager.a.P(str, str2);
    }

    @Override // o.fk8
    public void r(View view) {
    }

    @Override // o.fk8
    public void s(final String str, int i) {
        if (str == null) {
            return;
        }
        final int V = V(str, i);
        c W = this.b.Y(str).x0(pu6.d()).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.vault.VaultModelImpl$openLocalMedia$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((String) obj);
                return dd8.a;
            }

            public final void invoke(String str2) {
                int i2 = V;
                if (i2 == 1) {
                    e.l(this.X(), "snaptube.builtin.player", str, str2, true, OpenMediaFileAction.From.VAULT_PLAY_VIDEO);
                } else if (i2 == 2) {
                    e.l(this.X(), "snaptube.builtin.player", str, str2, false, OpenMediaFileAction.From.VAULT_PLAY_MUSIC);
                } else if (i2 == 3) {
                    NavigationManager.m0(this.X(), str, true);
                }
            }
        };
        W.s0(new w3() { // from class: o.gk8
            @Override // o.w3
            public final void call(Object obj) {
                VaultModelImpl.g0(vu2.this, obj);
            }
        }, new w3() { // from class: o.hk8
            @Override // o.w3
            public final void call(Object obj) {
                VaultModelImpl.h0((Throwable) obj);
            }
        });
    }

    @Override // o.fk8
    public void t() {
    }

    @Override // o.fk8
    public void u(MediaFile mediaFile, DownloadThumbView downloadThumbView) {
        cr3.f(mediaFile, "mediaFile");
        cr3.f(downloadThumbView, "downloadThumbView");
        int q = mediaFile.q();
        if (q == 1 || q == 2) {
            com.snaptube.premium.files.view.a.a(downloadThumbView, mediaFile);
        }
    }

    @Override // o.fk8
    public void v(MediaFile mediaFile) {
        cr3.f(mediaFile, "mediaFile");
        s(mediaFile.h(), mediaFile.q());
    }
}
