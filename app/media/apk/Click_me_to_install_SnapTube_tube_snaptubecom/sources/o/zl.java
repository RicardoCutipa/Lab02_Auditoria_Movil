package o;

import android.os.Environment;
import android.text.TextUtils;
import java.io.File;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import o.vw3;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes5.dex */
public class zl extends f38 {
    public a d;
    public vw3 e = new vw3();

    /* loaded from: classes5.dex */
    public interface a {
        void a(List list);
    }

    public zl(a aVar) {
        this.d = aVar;
    }

    public static /* synthetic */ int i(vw3 vw3Var, vw3 vw3Var2) {
        return vw3Var2.compareTo(vw3Var);
    }

    @Override // o.f38, android.os.AsyncTask
    /* renamed from: b */
    public Void doInBackground(Void... voidArr) {
        if (isCancelled()) {
            return null;
        }
        File externalStorageDirectory = Environment.getExternalStorageDirectory();
        if (externalStorageDirectory != null) {
            try {
                j(externalStorageDirectory, 0);
            } catch (Exception e) {
                b56.a("ApkScanTask", e.getMessage());
            }
        }
        if (this.e.d() > 0) {
            Collections.sort(this.e.b(), new Comparator() { // from class: o.yl
                @Override // java.util.Comparator
                public final int compare(Object obj, Object obj2) {
                    int i;
                    i = zl.i((vw3) obj, (vw3) obj2);
                    return i;
                }
            });
        }
        return null;
    }

    @Override // o.f38, android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(Void r3) {
        a aVar = this.d;
        if (aVar != null) {
            aVar.a(this.e.b());
        }
        super.onPostExecute(r3);
    }

    public final vw3 h(File file) {
        return new vw3.b().i(file.length()).h(file.getName()).j(file.getAbsolutePath()).g();
    }

    public final void j(File file, int i) {
        File[] listFiles;
        if (file != null && file.exists() && i <= 5 && !isCancelled() && (listFiles = file.listFiles()) != null) {
            for (File file2 : listFiles) {
                if (isCancelled()) {
                    return;
                }
                if (file2.isFile()) {
                    if (xs4.b(file2) && file2.length() > 0) {
                        vw3 h = h(file2);
                        h.j(GarbageType.TYPE_APK);
                        il c = gi2.c(file2.getAbsolutePath());
                        if (c != null && !TextUtils.isEmpty(c.a())) {
                            h.k(c.a());
                        }
                        this.e.b().add(h);
                        vw3 vw3Var = this.e;
                        vw3Var.i(vw3Var.d() + h.d());
                    }
                } else if (i < 5) {
                    j(file2, i + 1);
                }
            }
        }
    }

    @Override // o.f38
    public void d() {
    }
}
