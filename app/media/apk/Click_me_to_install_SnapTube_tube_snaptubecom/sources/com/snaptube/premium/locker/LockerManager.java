package com.snaptube.premium.locker;

import android.content.Context;
import android.media.MediaScannerConnection;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.locker.LockerResult;
import com.snaptube.premium.locker.db.LockFileDB;
import com.snaptube.premium.locker.exception.LockerException;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.util.List;
import kotlin.b;
import o.cr3;
import o.di2;
import o.i14;
import o.li7;
import o.m84;
import o.n84;
import o.qd3;
import o.tu2;
import o.ws4;
import o.zb3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class LockerManager {
    public static final LockerManager a = new LockerManager();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.locker.LockerManager$lockFileDao$2
        @Override // o.tu2
        @NotNull
        public final n84 invoke() {
            LockFileDB.a aVar = LockFileDB.a;
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            return aVar.b(appContext).k();
        }
    });
    public static zb3 c;

    public final String a(String str, String str2) {
        cr3.f(str, "dir");
        cr3.f(str2, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        zb3 zb3Var = c;
        if (zb3Var == null) {
            return null;
        }
        if (zb3Var == null) {
            cr3.w("locker");
            zb3Var = null;
        }
        return zb3Var.b(str, str2);
    }

    public final m84 b(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        return c().i(str);
    }

    public final n84 c() {
        return (n84) b.getValue();
    }

    public final String d(String str) {
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        return c().b(str);
    }

    public final List e(int i) {
        return c().f(i);
    }

    public final List f(String str) {
        cr3.f(str, "query");
        if (li7.e(str)) {
            return c().d(str, li7.a(str));
        }
        String d = li7.d(str);
        ProductionEnv.d("queryRegex=" + d);
        if (d == null) {
            n84 c2 = c();
            return c2.e("%" + str + "%");
        }
        return c().h(d);
    }

    public final void g(qd3 qd3Var) {
        cr3.f(qd3Var, "pathValidator");
        c = new a(qd3Var);
    }

    public final void h(m84 m84Var) {
        cr3.f(m84Var, "lockFile");
        c().a(m84Var);
    }

    public final void i(List list) {
        cr3.f(list, "lockFiles");
        c().c(list);
    }

    public final boolean j() {
        if (c != null) {
            return true;
        }
        return false;
    }

    public final LockerResult k(String str, String str2, int i) {
        cr3.f(str, "dir");
        cr3.f(str2, "originFilePath");
        try {
            zb3 zb3Var = c;
            if (zb3Var == null) {
                cr3.w("locker");
                zb3Var = null;
            }
            String a2 = zb3Var.a(str, str2);
            LockerManager lockerManager = a;
            lockerManager.l(str2);
            lockerManager.c().a(new m84(a2, str2, i, 0L, 8, null));
            return LockerResult.f.c(a2);
        } catch (Exception e) {
            return LockerResult.f.a("lock fail", e);
        }
    }

    public final void l(String str) {
        try {
            MediaScannerConnection.scanFile(GlobalConfig.getAppContext(), new String[]{str}, new String[]{ws4.d(ws4.b(str))}, null);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
    }

    public final LockerResult m(String str, String str2) {
        m84 i;
        boolean z;
        File parentFile;
        File parentFile2;
        cr3.f(str, MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
        cr3.f(str2, "backupDir");
        if (di2.v(str)) {
            i = c().j(str);
        } else {
            i = c().i(str);
        }
        zb3 zb3Var = null;
        if (i == null) {
            LockerResult.a aVar = LockerResult.f;
            return LockerResult.a.b(aVar, str + " not exist", null, 2, null);
        }
        File file = new File(i.d());
        if (file.isFile() && file.exists()) {
            return LockerResult.f.a("unlock fail", new LockerException(LockerResult.ErrorType.DEST_EXIST, null, null, null, 14, null));
        }
        try {
            if (!di2.o(file)) {
                file = new File(str2, di2.D(i.d()));
                File parentFile3 = file.getParentFile();
                if ((parentFile3 == null || !parentFile3.exists()) && (parentFile2 = file.getParentFile()) != null) {
                    parentFile2.mkdirs();
                }
                if (!di2.o(file)) {
                    return LockerResult.f.a("unlock fail", new LockerException(LockerResult.ErrorType.NO_PERMISSION, null, str, file.getAbsolutePath()));
                }
                file.delete();
                z = true;
            } else {
                file.delete();
                z = false;
            }
            File parentFile4 = file.getParentFile();
            if ((parentFile4 == null || !parentFile4.exists()) && (parentFile = file.getParentFile()) != null) {
                parentFile.mkdirs();
            }
            zb3 zb3Var2 = c;
            if (zb3Var2 == null) {
                cr3.w("locker");
            } else {
                zb3Var = zb3Var2;
            }
            String b2 = i.b();
            String absolutePath = file.getAbsolutePath();
            cr3.e(absolutePath, "targetFile.absolutePath");
            zb3Var.c(b2, absolutePath);
            c().g(i.d());
            String absolutePath2 = file.getAbsolutePath();
            cr3.e(absolutePath2, "targetFile.absolutePath");
            l(absolutePath2);
            return LockerResult.f.d(file.getAbsolutePath(), z);
        } catch (Exception e) {
            return LockerResult.f.a("unlock fail", e);
        }
    }
}
