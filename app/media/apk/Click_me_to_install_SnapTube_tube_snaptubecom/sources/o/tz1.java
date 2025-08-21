package o;

import android.os.Build;
import android.text.TextUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
/* loaded from: classes.dex */
public class tz1 implements c05 {
    public String a = "video_reward_full";
    public String b = "video_brand";
    public String c = "video_splash";
    public String d = "video_default";
    public String e = null;
    public String f = null;
    public String g = null;
    public String h = null;
    public String i = null;

    /* loaded from: classes.dex */
    public static class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(File file, File file2) {
            int i = ((file2.lastModified() - file.lastModified()) > 0L ? 1 : ((file2.lastModified() - file.lastModified()) == 0L ? 0 : -1));
            if (i == 0) {
                return 0;
            }
            if (i < 0) {
                return -1;
            }
            return 1;
        }
    }

    public static void a(File[] fileArr, int i, Set set) {
        if (i >= 0 && fileArr != null) {
            try {
                if (fileArr.length > i) {
                    List asList = Arrays.asList(fileArr);
                    Collections.sort(asList, new a());
                    while (i < asList.size()) {
                        File file = (File) asList.get(i);
                        if (set != null && !set.contains(file.getAbsolutePath())) {
                            ((File) asList.get(i)).delete();
                        }
                        i++;
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    @Override // o.c05
    public void EW(String str) {
        this.e = str;
    }

    @Override // o.c05
    public String NP() {
        if (this.h == null) {
            this.h = this.e + File.separator + this.c;
            File file = new File(this.h);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.h;
    }

    @Override // o.c05
    public synchronized void Zd() {
        try {
            List<e02> b = b();
            if (Build.VERSION.SDK_INT >= 23) {
                Set set = null;
                for (e02 e02Var : b) {
                    File[] a2 = e02Var.a();
                    if (a2 != null && a2.length >= e02Var.b()) {
                        if (set == null) {
                            set = d();
                        }
                        int b2 = e02Var.b() - 2;
                        if (b2 < 0) {
                            b2 = 0;
                        }
                        a(e02Var.a(), b2, set);
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final List b() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new e02(new File(EW()).listFiles(), l02.g()));
        arrayList.add(new e02(new File(NP()).listFiles(), l02.e()));
        arrayList.add(new e02(new File(c()).listFiles(), l02.f()));
        arrayList.add(new e02(new File(lc()).listFiles(), l02.h()));
        return arrayList;
    }

    public String c() {
        if (this.g == null) {
            this.g = this.e + File.separator + this.b;
            File file = new File(this.g);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.g;
    }

    public final Set d() {
        HashSet hashSet = new HashSet();
        for (m02 m02Var : m02.e.values()) {
            if (m02Var != null && m02Var.a() != null) {
                com.bykv.vk.openvk.EW.EW.EW.lc.lc a2 = m02Var.a();
                hashSet.add(b05.c(a2.NP(), a2.Wd()).getAbsolutePath());
                hashSet.add(b05.d(a2.NP(), a2.Wd()).getAbsolutePath());
            }
        }
        for (xz4 xz4Var : xi9.a.values()) {
            if (xz4Var != null && xz4Var.a() != null) {
                com.bykv.vk.openvk.EW.EW.EW.lc.lc a3 = xz4Var.a();
                hashSet.add(b05.c(a3.NP(), a3.Wd()).getAbsolutePath());
                hashSet.add(b05.d(a3.NP(), a3.Wd()).getAbsolutePath());
            }
        }
        return hashSet;
    }

    @Override // o.c05
    public String lc() {
        if (this.i == null) {
            this.i = this.e + File.separator + this.d;
            File file = new File(this.i);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.i;
    }

    @Override // o.c05
    public String EW() {
        if (this.f == null) {
            this.f = this.e + File.separator + this.a;
            File file = new File(this.f);
            if (!file.exists()) {
                file.mkdirs();
            }
        }
        return this.f;
    }

    @Override // o.c05
    public long NP(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        if (TextUtils.isEmpty(lcVar.NP()) || TextUtils.isEmpty(lcVar.Wd())) {
            return 0L;
        }
        return b05.a(lcVar.NP(), lcVar.Wd());
    }

    @Override // o.c05
    public boolean EW(com.bykv.vk.openvk.EW.EW.EW.lc.lc lcVar) {
        if (TextUtils.isEmpty(lcVar.NP()) || TextUtils.isEmpty(lcVar.Wd())) {
            return false;
        }
        return new File(lcVar.NP(), lcVar.Wd()).exists();
    }
}
