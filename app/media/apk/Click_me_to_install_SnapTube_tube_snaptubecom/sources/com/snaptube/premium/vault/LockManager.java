package com.snaptube.premium.vault;

import android.content.ContentValues;
import android.os.Environment;
import com.dayuwuxian.safebox.bean.MediaFile;
import com.dayuwuxian.safebox.config.Preference;
import com.dayuwuxian.safebox.exception.VaultAction;
import com.dayuwuxian.safebox.exception.VaultError;
import com.dayuwuxian.safebox.exception.VaultException;
import com.dayuwuxian.safebox.widget.LockStatus;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.phoenix.download.b;
import com.snaptube.media.MediaFileScanner;
import com.snaptube.media.model.DefaultPlaylist;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.musicPlayer.PlayFrom;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.history.DownloadHistoryHelper;
import com.snaptube.premium.locker.LockerManager;
import com.snaptube.premium.locker.LockerResult;
import com.snaptube.premium.locker.exception.LockerException;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.MediaScanUtil;
import com.wandoujia.base.utils.RxBus;
import java.io.File;
import java.io.FileFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.MutablePropertyReference0Impl;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.text.StringsKt__StringsKt;
import o.ai;
import o.am4;
import o.cr3;
import o.dd8;
import o.di2;
import o.fb0;
import o.fb1;
import o.k31;
import o.lc3;
import o.lq6;
import o.m84;
import o.mc3;
import o.no5;
import o.p84;
import o.pu2;
import o.pu6;
import o.q18;
import o.q48;
import o.qr7;
import o.rx3;
import o.ve6;
import o.vu0;
import o.vu2;
import o.w3;
import o.w94;
import o.wq7;
import o.y22;
import o.y23;
import o.y94;
import o.yh;
import rx.c;
/* loaded from: classes4.dex */
public final class LockManager {
    public static CountDownLatch c;
    public static volatile boolean d;
    public static volatile boolean e;
    public static final /* synthetic */ rx3[] b = {ve6.f(new MutablePropertyReference0Impl(LockManager.class, "hasCompatOldDatabase", "<v#0>", 0))};
    public static final LockManager a = new LockManager();
    public static final lc3 f = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).j();

    public static final void A(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void B(Throwable th) {
        th.printStackTrace();
    }

    public static final c K(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final String L(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (String) vu2Var.invoke(obj);
    }

    public static final void M(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final dd8 O(List list, boolean z, String str, String str2, w94 w94Var) {
        cr3.f(list, "$pathList");
        cr3.f(str, "$from");
        cr3.f(w94Var, "$listener");
        a.e0(list, z, str, str2, w94Var);
        return dd8.a;
    }

    public static final void T(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void U(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void V(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void W(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static /* synthetic */ void Y(LockManager lockManager, boolean z, Set set, boolean z2, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        if ((i & 2) != 0) {
            set = new HashSet();
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        lockManager.X(z, set, z2);
    }

    public static final boolean Z(File file) {
        return !cr3.a(file.getName(), ".nomedia");
    }

    public static final void a0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void b0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void c0(boolean z, boolean z2, Set set, Throwable th) {
        cr3.f(set, "$mediaList");
        k31.D(false);
        RxBus.d().f(1157);
        if (z) {
            a.X(z2, set, false);
        }
        ProductionEnv.toastExceptionForDebugging(th);
    }

    public static final c i0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (c) vu2Var.invoke(obj);
    }

    public static final Boolean j0(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        return (Boolean) vu2Var.invoke(obj);
    }

    public static final boolean x(Preference preference) {
        return ((Boolean) preference.e(null, b[0])).booleanValue();
    }

    public static final void y(Preference preference, boolean z) {
        preference.g(null, b[0], Boolean.valueOf(z));
    }

    public static final dd8 z(Preference preference) {
        cr3.f(preference, "$hasCompatOldDatabase$delegate");
        List I0 = TaskInfoDBUtils.I0(true);
        cr3.e(I0, "syncQueryMediaFileTasks(true)");
        ArrayList<TaskInfo> arrayList = new ArrayList();
        for (Object obj : I0) {
            String i = ((TaskInfo) obj).i();
            cr3.e(i, "it.filePath");
            if (wq7.M(i, a.E(), false, 2, null)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            a.v();
        }
        for (TaskInfo taskInfo : arrayList) {
            if (new File(taskInfo.i()).exists()) {
                LockerManager lockerManager = LockerManager.a;
                LockManager lockManager = a;
                String H = lockManager.H();
                String str = taskInfo.M;
                cr3.e(str, "item.originPath");
                String a2 = lockerManager.a(H, str);
                try {
                    lockManager.Q(true, taskInfo.i(), a2);
                    f.u(taskInfo.M, a2, true);
                } catch (Exception e2) {
                    ProductionEnv.logException("VaultLockDbException", new VaultException(VaultError.LOG_ERROR, null, e2, null, null, false, 58, null));
                }
            }
            cr3.e(taskInfo, "item");
            m84 b2 = p84.b(taskInfo);
            if (b2 != null) {
                LockerManager.a.h(b2);
            }
        }
        y(preference, true);
        LockManager lockManager2 = a;
        Y(lockManager2, false, null, false, 7, null);
        if (x(preference)) {
            di2.r(new File(lockManager2.E()));
        }
        return dd8.a;
    }

    public final String C() {
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        String str = File.separator;
        return absolutePath + "/snaptube" + str + "UnlockSpecialCase" + str;
    }

    public final String D(String str) {
        cr3.f(str, "originPath");
        v();
        return LockerManager.a.a(H(), str);
    }

    public final String E() {
        String contentDirectory = GlobalConfig.getContentDirectory(GlobalConfig.ContentDir.OLD_SECRET);
        cr3.e(contentDirectory, "getContentDirectory(Glob…ig.ContentDir.OLD_SECRET)");
        return contentDirectory;
    }

    public final String F(String str) {
        String str2;
        cr3.f(str, "name");
        try {
            int h0 = StringsKt__StringsKt.h0(str, "snap_secret_end", 0, false, 6, null);
            if (h0 > -1) {
                str2 = str.substring(0, h0);
                cr3.e(str2, "substring(...)");
            } else {
                str2 = str;
            }
            String obj = StringsKt__StringsKt.a1(str2).toString();
            String str3 = File.separator;
            cr3.e(str3, "separator");
            String G = wq7.G(obj, "&", str3, false, 4, null);
            if (StringsKt__StringsKt.R(str2, "&", false, 2, null)) {
                return new File(G).getName();
            }
            return str;
        } catch (Exception unused) {
            return str;
        }
    }

    public final String G(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        try {
            String name = new File(str).getName();
            cr3.e(name, "name");
            int h0 = StringsKt__StringsKt.h0(name, "snap_secret_end", 0, false, 6, null);
            if (h0 > -1) {
                name = name.substring(0, h0);
                cr3.e(name, "substring(...)");
            }
            cr3.e(name, "originPath");
            String obj = StringsKt__StringsKt.a1(name).toString();
            String str2 = File.separator;
            cr3.e(str2, "separator");
            return wq7.G(obj, "&", str2, false, 4, null);
        } catch (Exception e2) {
            ProductionEnv.errorLog("LockManager", "parse origin path failed: " + str, e2);
            return null;
        }
    }

    public final String H() {
        String J1 = Config.J1();
        cr3.e(J1, "getSecretRootDir()");
        return J1;
    }

    public final String I() {
        String K1 = Config.K1();
        cr3.e(K1, "getSecretRootDirV30()");
        return K1;
    }

    public final c J(final String str, final boolean z, final String str2) {
        c q = f.q(str);
        final LockManager$lockMediaInternal$1 lockManager$lockMediaInternal$1 = new LockManager$lockMediaInternal$1(str);
        c F = q.F(new pu2() { // from class: o.s94
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c K;
                K = LockManager.K(vu2.this, obj);
                return K;
            }
        });
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.vault.LockManager$lockMediaInternal$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public final String invoke(MediaFile mediaFile) {
                lc3 lc3Var;
                DefaultPlaylist defaultPlaylist;
                lc3 lc3Var2;
                lc3 lc3Var3;
                lc3 lc3Var4;
                String b2;
                String b3;
                if (mediaFile == null) {
                    lq6.e("lock_files_failed", str2, am4.b(str));
                    throw new VaultException(VaultError.ORIGINAL_NOT_EXIST, null, null, str, LockerManager.a.a(LockManager.a.H(), str), true, 6, null);
                }
                LockerManager lockerManager = LockerManager.a;
                m84 b4 = lockerManager.b(str);
                if (b4 != null && di2.v(b4.b())) {
                    lq6.e("lock_files_failed", str2, mediaFile);
                    throw new VaultException(VaultError.FILE_PATH_EXIST, null, null, str, b4.b(), true, 6, null);
                }
                LockManager lockManager = LockManager.a;
                LockerResult k = lockerManager.k(lockManager.H(), str, mediaFile.q());
                if (!k.c()) {
                    Exception b5 = k.b();
                    if (b5 != null) {
                        String str3 = str2;
                        boolean z2 = z;
                        String str4 = str;
                        if (b5 instanceof LockerException) {
                            mediaFile.E(mediaFile.h());
                            LockerException lockerException = (LockerException) b5;
                            mediaFile.F(lockerException.getDestPath());
                            lq6.e("lock_files_failed", str3, mediaFile);
                            if (lockerException.getErrorType() == LockerResult.ErrorType.COPY_FAIL && !b.e(di2.M(lockerException.getDestPath()), mediaFile.c())) {
                                throw new VaultException(VaultError.NOT_ENOUGH_SPACE, z2 ? VaultAction.LOCK_SINGLE : VaultAction.LOCK_PLAYLIST, null, str4, lockerException.getDestPath(), true, 4, null);
                            }
                            VaultError b6 = lq6.b(lockerException.getErrorType());
                            cr3.e(b6, "getVaultError(exception.errorType)");
                            throw new VaultException(b6, z2 ? VaultAction.LOCK_SINGLE : VaultAction.LOCK_PLAYLIST, null, str4, lockerException.getDestPath(), true, 4, null);
                        }
                        lq6.e("lock_files_failed", str3, mediaFile);
                        throw new VaultException(VaultError.UNKNOWN_ERROR, null, b5, str4, (b4 == null || (b3 = b4.b()) == null) ? lockerManager.a(lockManager.H(), str4) : b3, true, 2, null);
                    }
                    String str5 = str2;
                    String str6 = str;
                    lq6.e("lock_files_failed", str5, mediaFile);
                    throw new VaultException(VaultError.UNKNOWN_ERROR, null, null, str6, (b4 == null || (b2 = b4.b()) == null) ? lockerManager.a(lockManager.H(), str6) : b2, true, 6, null);
                }
                TaskInfo v0 = TaskInfoDBUtils.v0(str);
                if (v0 != null) {
                    String str7 = str;
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("lock", (Integer) 1);
                    contentValues.put("originPath", str7);
                    contentValues.put("filePath", k.a());
                    contentValues.put("createdTime", Long.valueOf(System.currentTimeMillis() / 1000));
                    contentValues.put("finishedTime", Long.valueOf(System.currentTimeMillis()));
                    TaskInfoDBUtils.V0(str7, contentValues);
                }
                try {
                    if (mediaFile.q() != 1) {
                        if (mediaFile.q() != 2) {
                            if (mediaFile.q() == 3) {
                            }
                            return str;
                        }
                    }
                    lc3Var = LockManager.f;
                    if (lc3Var.G(k.a()) == null && v0 != null) {
                        lc3Var4 = LockManager.f;
                        lc3Var4.z(v0);
                    }
                    int q2 = mediaFile.q();
                    if (q2 == 1) {
                        defaultPlaylist = DefaultPlaylist.ALL_VAULT_VIDEOS;
                    } else if (q2 != 2) {
                        defaultPlaylist = DefaultPlaylist.ALL_VAULT_IMAGE;
                    } else {
                        defaultPlaylist = DefaultPlaylist.ALL_VAULT_AUDIOS;
                    }
                    lc3Var2 = LockManager.f;
                    lc3Var2.u(str, k.a(), true);
                    lc3Var3 = LockManager.f;
                    lc3Var3.D(k.a(), defaultPlaylist.getId());
                    lockManager.l0(str, mediaFile.q());
                    return str;
                } catch (Exception e2) {
                    mediaFile.E(mediaFile.h());
                    mediaFile.F(k.a());
                    lq6.e("lock_files_failed", str2, mediaFile);
                    throw new VaultException(VaultError.UPDATE_MEDIA_DB_ERROR, z ? VaultAction.LOCK_SINGLE : VaultAction.LOCK_PLAYLIST, e2, str, k.a(), true);
                }
            }
        };
        c S = F.S(new pu2() { // from class: o.t94
            @Override // o.pu2
            public final Object call(Object obj) {
                String L;
                L = LockManager.L(vu2.this, obj);
                return L;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.vault.LockManager$lockMediaInternal$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                if (di2.v(str)) {
                    TaskInfoDBUtils.X0(str, false);
                }
            }
        };
        c v = S.v(new w3() { // from class: o.e94
            @Override // o.w3
            public final void call(Object obj) {
                LockManager.M(vu2.this, obj);
            }
        });
        cr3.e(v, "path: String, isLockSing… false)\n        }\n      }");
        return v;
    }

    public final qr7 N(final boolean z, final String str, final String str2, final List list, final w94 w94Var) {
        cr3.f(str, "from");
        cr3.f(list, "pathList");
        cr3.f(w94Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        qr7 v0 = c.K(new Callable() { // from class: o.r94
            @Override // java.util.concurrent.Callable
            public final Object call() {
                dd8 O;
                O = LockManager.O(list, z, str, str2, w94Var);
                return O;
            }
        }).x0(q18.b).v0(new y22());
        cr3.e(v0, "fromCallable { syncLockM…scribe(EmptySubscriber())");
        return v0;
    }

    public final c P(String str, String str2) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        c W = J(str, true, str2).x0(q18.b).W(yh.c());
        cr3.e(W, "lockMediaInternal(path, …dSchedulers.mainThread())");
        return W;
    }

    public final void Q(boolean z, String str, String str2) {
        boolean z2;
        File file = new File(str);
        try {
        } catch (Exception e2) {
            e2.printStackTrace();
            z2 = false;
        }
        if (file.exists()) {
            z2 = file.renameTo(new File(str2));
            if (z2) {
                return;
            }
            if (di2.d(file.getParentFile())) {
                File file2 = new File(str);
                File file3 = new File(str2);
                try {
                    if (file2.isFile()) {
                        if (!file3.isDirectory()) {
                            if (di2.i(file2, file3)) {
                                di2.s(str);
                                if (!z) {
                                    MediaScanUtil.e(GlobalConfig.getAppContext(), str2);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        throw new VaultException(VaultError.LOCK_UNLOCK_ERROR_TYPE_DEST_NO_FILE, null, null, str, str2, z, 6, null);
                    }
                    throw new VaultException(VaultError.LOCK_UNLOCK_ERROR_TYPE_SRC_NO_FILE, null, null, str, str2, z, 6, null);
                } catch (Exception unused) {
                    throw new VaultException(VaultError.LOCK_UNLOCK_ERROR_TYPE_COPY_ERROR, null, null, str, str2, z, 6, null);
                }
            }
            throw new VaultException(VaultError.NO_PERMISSION, null, null, str, str2, z, 6, null);
        }
        throw new VaultException(VaultError.ORIGINAL_NOT_EXIST, null, null, str, str2, z, 6, null);
    }

    public final void R(boolean z, List list) {
        RxBus.d().h(1125, Boolean.valueOf(z), list);
        RxBus.d().h(9, Long.MAX_VALUE, PlayFrom.AUTO_NEXT_BY_LOCK_FILE);
        RxBus.d().f(2);
    }

    public final boolean S(final boolean z, final String str, final String str2, final w94 w94Var, final int i, String str3) {
        LockStatus lockStatus;
        if (z) {
            lockStatus = LockStatus.Locking;
        } else {
            lockStatus = LockStatus.Unlocking;
        }
        w94Var.b(i, lockStatus, null, str, str2);
        final Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        ref$BooleanRef.element = true;
        if (z) {
            fb0 M0 = J(str3, false, str).M0();
            final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.vault.LockManager$opMediaWithStatusListener$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((String) obj);
                    return dd8.a;
                }

                public final void invoke(String str4) {
                    Ref$BooleanRef.this.element = true;
                    Thread.sleep(150L);
                    w94Var.b(i, z ? LockStatus.Locked : LockStatus.Unlocked, null, str, str2);
                }
            };
            w3 w3Var = new w3() { // from class: o.h94
                @Override // o.w3
                public final void call(Object obj) {
                    LockManager.T(vu2.this, obj);
                }
            };
            final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.vault.LockManager$opMediaWithStatusListener$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(Throwable th) {
                    ProductionEnv.printStacktrace(th);
                    Ref$BooleanRef.this.element = false;
                    w94Var.b(i, LockStatus.Error, th, str, str2);
                }
            };
            M0.d(w3Var, new w3() { // from class: o.i94
                @Override // o.w3
                public final void call(Object obj) {
                    LockManager.U(vu2.this, obj);
                }
            });
        } else {
            fb0 M02 = h0(str3, str, false).M0();
            final vu2 vu2Var3 = new vu2() { // from class: com.snaptube.premium.vault.LockManager$opMediaWithStatusListener$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Boolean) obj);
                    return dd8.a;
                }

                public final void invoke(Boolean bool) {
                    Ref$BooleanRef.this.element = true;
                    Thread.sleep(150L);
                    w94Var.b(i, z ? LockStatus.Locked : LockStatus.Unlocked, null, str, str2);
                    cr3.e(bool, "it");
                    if (bool.booleanValue()) {
                        q48.e(GlobalConfig.getAppContext(), R.string.vault_unlock_sdcard_no_path);
                    }
                }
            };
            w3 w3Var2 = new w3() { // from class: o.j94
                @Override // o.w3
                public final void call(Object obj) {
                    LockManager.V(vu2.this, obj);
                }
            };
            final vu2 vu2Var4 = new vu2() { // from class: com.snaptube.premium.vault.LockManager$opMediaWithStatusListener$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                    invoke((Throwable) obj);
                    return dd8.a;
                }

                public final void invoke(Throwable th) {
                    ProductionEnv.printStacktrace(th);
                    Ref$BooleanRef.this.element = false;
                    w94Var.b(i, LockStatus.Error, th, str, str2);
                }
            };
            M02.d(w3Var2, new w3() { // from class: o.k94
                @Override // o.w3
                public final void call(Object obj) {
                    LockManager.W(vu2.this, obj);
                }
            });
        }
        return ref$BooleanRef.element;
    }

    public final void X(final boolean z, final Set set, final boolean z2) {
        boolean z3;
        File[] listFiles;
        String[] strArr;
        int i;
        File[] listFiles2;
        File[] fileArr;
        int i2;
        File[] fileArr2;
        int i3;
        File[] fileArr3;
        cr3.f(set, "mediaList");
        if (k31.n() && !z) {
            return;
        }
        k31.D(true);
        RxBus.d().f(1156);
        final ArrayList arrayList = new ArrayList();
        long currentTimeMillis = System.currentTimeMillis();
        int i4 = 0;
        String[] strArr2 = ai.c() ? new String[]{H(), I()} : new String[]{H()};
        int length = strArr2.length;
        int i5 = 0;
        while (i5 < length) {
            File[] listFiles3 = new File(strArr2[i5]).listFiles(new FileFilter() { // from class: o.n94
                @Override // java.io.FileFilter
                public final boolean accept(File file) {
                    boolean Z;
                    Z = LockManager.Z(file);
                    return Z;
                }
            });
            if (listFiles3 != null) {
                cr3.e(listFiles3, "listFiles(FileFilter { i… != NO_MEDIA_FILE_NAME })");
                int length2 = listFiles3.length;
                int i6 = 0;
                while (i6 < length2) {
                    File file = listFiles3[i6];
                    if (file != null && (listFiles = file.listFiles()) != null) {
                        cr3.e(listFiles, "listFiles()");
                        int length3 = listFiles.length;
                        while (i4 < length3) {
                            File file2 = listFiles[i4];
                            int i7 = length3;
                            if (file2 != null && (listFiles2 = file2.listFiles()) != null) {
                                cr3.e(listFiles2, "listFiles()");
                                strArr = strArr2;
                                int length4 = listFiles2.length;
                                i = length;
                                int i8 = 0;
                                while (i8 < length4) {
                                    File file3 = listFiles2[i8];
                                    if (file3.exists() && file3.length() > 0) {
                                        fileArr = listFiles2;
                                        if (!set.contains(file3.getAbsolutePath())) {
                                            MediaFileScanner D = PhoenixApplication.D();
                                            i2 = length4;
                                            String absolutePath = file3.getAbsolutePath();
                                            fileArr2 = listFiles3;
                                            LockManager lockManager = a;
                                            i3 = length2;
                                            String absolutePath2 = file3.getAbsolutePath();
                                            fileArr3 = listFiles;
                                            cr3.e(absolutePath2, "its.absolutePath");
                                            IMediaFile A = D.A(absolutePath, lockManager.G(absolutePath2), z2);
                                            if (A != null) {
                                                arrayList.add(A);
                                            }
                                            i8++;
                                            listFiles = fileArr3;
                                            listFiles2 = fileArr;
                                            length4 = i2;
                                            listFiles3 = fileArr2;
                                            length2 = i3;
                                        }
                                    } else {
                                        fileArr = listFiles2;
                                    }
                                    i2 = length4;
                                    fileArr2 = listFiles3;
                                    i3 = length2;
                                    fileArr3 = listFiles;
                                    i8++;
                                    listFiles = fileArr3;
                                    listFiles2 = fileArr;
                                    length4 = i2;
                                    listFiles3 = fileArr2;
                                    length2 = i3;
                                }
                            } else {
                                strArr = strArr2;
                                i = length;
                            }
                            i4++;
                            strArr2 = strArr;
                            length3 = i7;
                            length = i;
                            listFiles = listFiles;
                            listFiles3 = listFiles3;
                            length2 = length2;
                        }
                    }
                    i6++;
                    strArr2 = strArr2;
                    length = length;
                    listFiles3 = listFiles3;
                    length2 = length2;
                    i4 = 0;
                }
            }
            i5++;
            strArr2 = strArr2;
            length = length;
            i4 = 0;
        }
        ProductionEnv.d("耗时:" + z2, String.valueOf(System.currentTimeMillis() - currentTimeMillis));
        lc3 o2 = PhoenixApplication.D().o();
        if (z && !z2) {
            z3 = true;
        } else {
            z3 = false;
        }
        c m = o2.m(arrayList, z3);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.vault.LockManager$resumeFromRemainFile$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(Integer num) {
                LockerManager lockerManager = LockerManager.a;
                ArrayList<IMediaFile> arrayList2 = arrayList;
                ArrayList arrayList3 = new ArrayList();
                for (IMediaFile iMediaFile : arrayList2) {
                    m84 a2 = p84.a(iMediaFile);
                    if (a2 != null) {
                        arrayList3.add(a2);
                    }
                }
                lockerManager.i(arrayList3);
            }
        };
        c W = m.w(new w3() { // from class: o.o94
            @Override // o.w3
            public final void call(Object obj) {
                LockManager.a0(vu2.this, obj);
            }
        }).x0(q18.b).W(yh.c());
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.vault.LockManager$resumeFromRemainFile$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Integer) obj);
                return dd8.a;
            }

            public final void invoke(Integer num) {
                k31.D(false);
                RxBus.d().f(1157);
                if (z2) {
                    LockManager.a.X(z, set, false);
                }
            }
        };
        W.s0(new w3() { // from class: o.p94
            @Override // o.w3
            public final void call(Object obj) {
                LockManager.b0(vu2.this, obj);
            }
        }, new w3() { // from class: o.q94
            @Override // o.w3
            public final void call(Object obj) {
                LockManager.c0(z2, z, set, (Throwable) obj);
            }
        });
    }

    public final void d0() {
        d = true;
        CountDownLatch countDownLatch = c;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    public final void e0(List list, boolean z, String str, String str2, w94 w94Var) {
        d = false;
        e = false;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        boolean z2 = false;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            String str3 = (String) obj;
            boolean S = S(z, str, str2, w94Var, i, str3);
            z2 |= !S;
            if (S) {
                arrayList.add(str3);
            }
            if (e) {
                CountDownLatch countDownLatch = new CountDownLatch(1);
                c = countDownLatch;
                countDownLatch.await();
            }
            if (d) {
                break;
            }
            e = false;
            i = i2;
        }
        w94Var.a(z2);
        R(z, arrayList);
    }

    public final MediaFile f0(IMediaFile iMediaFile) {
        MediaFile mediaFile = new MediaFile();
        mediaFile.F(iMediaFile.z());
        mediaFile.K(iMediaFile.M());
        mediaFile.B(iMediaFile.v0());
        mediaFile.L(y94.a(iMediaFile.getMediaType()));
        mediaFile.A(iMediaFile.getDuration());
        mediaFile.H(iMediaFile.f0());
        mediaFile.C(iMediaFile.y0());
        return mediaFile;
    }

    public final MediaFile g0(TaskInfo taskInfo) {
        MediaFile mediaFile = new MediaFile();
        mediaFile.F(taskInfo.i());
        mediaFile.K(taskInfo.g());
        mediaFile.B(taskInfo.d);
        mediaFile.L(y94.a(mc3.b(taskInfo.i())));
        mediaFile.A(taskInfo.s);
        mediaFile.H(taskInfo.n());
        mediaFile.C(taskInfo.p);
        return mediaFile;
    }

    public final c h0(final String str, final String str2, final boolean z) {
        c q = f.q(str);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.vault.LockManager$unlockMediaInternal$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Code restructure failed: missing block: B:7:0x0015, code lost:
                r2 = com.snaptube.premium.vault.LockManager.a.g0(r2);
             */
            @Override // o.vu2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final rx.c<? extends com.dayuwuxian.safebox.bean.MediaFile> invoke(com.snaptube.media.model.IMediaFile r2) {
                /*
                    r1 = this;
                    if (r2 == 0) goto Ld
                    com.snaptube.premium.vault.LockManager r0 = com.snaptube.premium.vault.LockManager.a
                    com.dayuwuxian.safebox.bean.MediaFile r2 = com.snaptube.premium.vault.LockManager.t(r0, r2)
                    rx.c r2 = rx.c.O(r2)
                    return r2
                Ld:
                    java.lang.String r2 = r1
                    com.snaptube.taskManager.datasets.TaskInfo r2 = com.snaptube.taskManager.provider.TaskInfoDBUtils.v0(r2)
                    if (r2 == 0) goto L1d
                    com.snaptube.premium.vault.LockManager r0 = com.snaptube.premium.vault.LockManager.a
                    com.dayuwuxian.safebox.bean.MediaFile r2 = com.snaptube.premium.vault.LockManager.u(r0, r2)
                    if (r2 != 0) goto L23
                L1d:
                    java.lang.String r2 = r1
                    com.dayuwuxian.safebox.bean.MediaFile r2 = o.am4.b(r2)
                L23:
                    rx.c r2 = rx.c.O(r2)
                    return r2
                */
                throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.vault.LockManager$unlockMediaInternal$1.invoke(com.snaptube.media.model.IMediaFile):rx.c");
            }
        };
        c F = q.F(new pu2() { // from class: o.f94
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c i0;
                i0 = LockManager.i0(vu2.this, obj);
                return i0;
            }
        });
        final vu2 vu2Var2 = new vu2() { // from class: com.snaptube.premium.vault.LockManager$unlockMediaInternal$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r8v2, types: [com.snaptube.taskManager.datasets.TaskInfo, T] */
            @Override // o.vu2
            public final Boolean invoke(MediaFile mediaFile) {
                String C;
                DefaultPlaylist defaultPlaylist;
                lc3 lc3Var;
                lc3 lc3Var2;
                T t;
                if (mediaFile != null) {
                    LockerManager lockerManager = LockerManager.a;
                    String str3 = str;
                    C = LockManager.a.C();
                    LockerResult m = lockerManager.m(str3, C);
                    if (!m.c()) {
                        Exception b2 = m.b();
                        if (b2 != null) {
                            String str4 = str2;
                            boolean z2 = z;
                            String str5 = str;
                            if (b2 instanceof LockerException) {
                                mediaFile.E(mediaFile.h());
                                LockerException lockerException = (LockerException) b2;
                                mediaFile.F(lockerException.getDestPath());
                                lq6.e("unlock_files_failed", str4, mediaFile);
                                if (lockerException.getErrorType() == LockerResult.ErrorType.COPY_FAIL && !b.e(di2.M(lockerException.getDestPath()), mediaFile.c())) {
                                    throw new VaultException(VaultError.NOT_ENOUGH_SPACE, z2 ? VaultAction.UNLOCK_SINGLE : VaultAction.UNLOCK_PLAYLIST, null, str5, lockerException.getDestPath(), false, 4, null);
                                }
                                VaultError b3 = lq6.b(lockerException.getErrorType());
                                cr3.e(b3, "getVaultError(exception.errorType)");
                                throw new VaultException(b3, z2 ? VaultAction.UNLOCK_SINGLE : VaultAction.UNLOCK_PLAYLIST, null, str5, lockerException.getDestPath(), false, 4, null);
                            }
                            lq6.e("unlock_files_failed", str4, mediaFile);
                            throw b2;
                        }
                        String str6 = str2;
                        String str7 = str;
                        lq6.e("unlock_files_failed", str6, mediaFile);
                        throw new VaultException(VaultError.UNKNOWN_ERROR, null, null, str7, m.a(), false, 6, null);
                    }
                    try {
                        String a2 = m.a();
                        ProductionEnv.d("LockManager", "lockerResult.destFilePath = " + a2);
                        String a3 = m.a();
                        if (a3 != null) {
                            String str8 = str;
                            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
                            ?? v0 = TaskInfoDBUtils.v0(str8);
                            ref$ObjectRef.element = v0;
                            boolean z3 = v0 == 0;
                            ProductionEnv.d("LockManager", "syncQueryByFilePath taskInfo is null = " + z3 + " , path = " + str8);
                            if (ref$ObjectRef.element == 0) {
                                DownloadHistoryHelper downloadHistoryHelper = DownloadHistoryHelper.a;
                                y23 e2 = downloadHistoryHelper.e(a3);
                                if (e2 != null) {
                                    ProductionEnv.d("LockManager", "findHistoryByPath history = " + e2);
                                    TaskInfo a4 = downloadHistoryHelper.a(e2);
                                    if (a4 != null) {
                                        ProductionEnv.d("LockManager", "syncInsertWithoutTrack taskInfo = " + a4);
                                        TaskInfoDBUtils.t0(a4);
                                        t = a4;
                                        ref$ObjectRef.element = t;
                                    }
                                }
                                t = 0;
                                ref$ObjectRef.element = t;
                            }
                            boolean z4 = ref$ObjectRef.element == 0;
                            ProductionEnv.d("LockManager", "taskInfo  is null = " + z4);
                            if (((TaskInfo) ref$ObjectRef.element) != null) {
                                ContentValues contentValues = new ContentValues();
                                contentValues.put("lock", (Integer) 0);
                                contentValues.put("originPath", str8);
                                contentValues.put("filePath", m.a());
                                contentValues.put("createdTime", Long.valueOf(System.currentTimeMillis() / 1000));
                                contentValues.put("finishedTime", Long.valueOf(System.currentTimeMillis()));
                                TaskInfoDBUtils.V0(((TaskInfo) ref$ObjectRef.element).i(), contentValues);
                            }
                        }
                        if (mediaFile.q() == 1 || mediaFile.q() == 2 || mediaFile.q() == 3) {
                            int q2 = mediaFile.q();
                            if (q2 == 1) {
                                defaultPlaylist = DefaultPlaylist.ALL_VIDEOS;
                            } else if (q2 != 2) {
                                defaultPlaylist = DefaultPlaylist.ALL_IMAGES;
                            } else {
                                defaultPlaylist = DefaultPlaylist.ALL_AUDIOS;
                            }
                            lc3Var = LockManager.f;
                            lc3Var.u(str, m.a(), false);
                            lc3Var2 = LockManager.f;
                            lc3Var2.D(m.a(), defaultPlaylist.getId());
                        }
                        return Boolean.valueOf(m.d());
                    } catch (Exception e3) {
                        ProductionEnv.logException("VaultUnLockDbException", e3);
                        mediaFile.E(mediaFile.h());
                        mediaFile.F(m.a());
                        lq6.e("unlock_files_failed", str2, mediaFile);
                        throw new VaultException(VaultError.UPDATE_MEDIA_DB_ERROR, z ? VaultAction.UNLOCK_SINGLE : VaultAction.UNLOCK_PLAYLIST, e3, str, m.a(), false);
                    }
                }
                lq6.e("unlock_files_failed", str2, am4.b(str));
                throw new VaultException(VaultError.ORIGINAL_NOT_EXIST, null, null, str, null, false, 6, null);
            }
        };
        c x0 = F.S(new pu2() { // from class: o.g94
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean j0;
                j0 = LockManager.j0(vu2.this, obj);
                return j0;
            }
        }).x0(pu6.d());
        cr3.e(x0, "path: String, from: Stri…scribeOn(Schedulers.io())");
        return x0;
    }

    public final c k0(String str, String str2) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(str2, "from");
        return h0(str, str2, true);
    }

    public void l0(String str, int i) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    k31.q(true);
                    return;
                }
                return;
            }
            k31.p(true);
            return;
        }
        k31.r(true);
    }

    public final boolean v() {
        if (!no5.c()) {
            return false;
        }
        String H = H();
        if (H.length() <= 0) {
            return false;
        }
        File file = new File(H, ".nomedia");
        if (file.exists()) {
            return true;
        }
        try {
            return file.createNewFile();
        } catch (Throwable th) {
            ProductionEnv.logException("CreateSecretDirException", new Throwable(file.getAbsolutePath(), th));
            return false;
        }
    }

    public final void w() {
        if (!no5.c()) {
            return;
        }
        final Preference preference = new Preference("key_compat_old_database", Boolean.FALSE, null, null, 12, null);
        if (x(preference)) {
            return;
        }
        c x0 = c.K(new Callable() { // from class: o.d94
            @Override // java.util.concurrent.Callable
            public final Object call() {
                dd8 z;
                z = LockManager.z(Preference.this);
                return z;
            }
        }).x0(pu6.d());
        final LockManager$compatOldData$2 lockManager$compatOldData$2 = new vu2() { // from class: com.snaptube.premium.vault.LockManager$compatOldData$2
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((dd8) obj);
                return dd8.a;
            }

            public final void invoke(dd8 dd8Var) {
            }
        };
        x0.s0(new w3() { // from class: o.l94
            @Override // o.w3
            public final void call(Object obj) {
                LockManager.A(vu2.this, obj);
            }
        }, new w3() { // from class: o.m94
            @Override // o.w3
            public final void call(Object obj) {
                LockManager.B((Throwable) obj);
            }
        });
    }
}
