package snap.clean.boost.fast.security.master.task;

import android.os.Environment;
import java.io.File;
import java.nio.file.Path;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.Collections;
import java.util.List;
import o.b56;
import o.f38;
import o.is6;
import o.jb1;
import o.nd3;
import o.s20;
import snap.clean.boost.fast.security.master.task.ScanRootDirManager;
/* loaded from: classes5.dex */
public class a extends f38 {
    public final nd3 d;
    public is6 e;
    public long f = -1;
    public boolean g;

    /* renamed from: snap.clean.boost.fast.security.master.task.a$a  reason: collision with other inner class name */
    /* loaded from: classes5.dex */
    public class C0603a extends is6 {
        public C0603a(nd3 nd3Var, int i, List list) {
            super(nd3Var, i, list);
        }

        @Override // o.is6, o.tf3
        public void c(File file) {
            super.c(file);
            if (a.this.isCancelled()) {
                ScanRootDirManager.SCAN_TYPE.JUNK_SCAN.setCanceled(true);
            }
        }

        @Override // o.is6, o.tf3
        public void d(Path path, BasicFileAttributes basicFileAttributes) {
            super.d(path, basicFileAttributes);
            if (a.this.isCancelled()) {
                ScanRootDirManager.SCAN_TYPE.JUNK_SCAN.setCanceled(true);
            }
        }
    }

    public a(nd3 nd3Var, boolean z) {
        this.d = nd3Var;
        this.g = z;
    }

    @Override // o.f38, android.os.AsyncTask
    /* renamed from: b */
    public Void doInBackground(Void... voidArr) {
        this.d.d();
        if (isCancelled()) {
            this.d.onCancel();
            return null;
        }
        h();
        nd3 nd3Var = this.d;
        if (nd3Var != null) {
            nd3Var.b(1.0f);
        }
        return null;
    }

    @Override // o.f38, android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(Void r2) {
        super.onPostExecute(r2);
        if (this.e != null) {
            ScanRootDirManager.j().p(this.e);
        }
    }

    @Override // o.f38
    public void d() {
        this.d.e();
        ScanRootDirManager.SCAN_TYPE.JUNK_SCAN.setCanceled(true);
    }

    @Override // android.os.AsyncTask
    /* renamed from: g */
    public void onCancelled(Void r2) {
        super.onCancelled(r2);
        ScanRootDirManager.SCAN_TYPE.JUNK_SCAN.setCanceled(true);
        nd3 nd3Var = this.d;
        if (nd3Var != null) {
            nd3Var.onCancel();
        }
        if (this.e != null) {
            ScanRootDirManager.j().p(this.e);
        }
    }

    public synchronized void h() {
        if (Environment.getExternalStorageDirectory() != null) {
            try {
                this.e = new C0603a(this.d, 0, jb1.s(s20.a.a()).h());
                long currentTimeMillis = System.currentTimeMillis();
                ScanRootDirManager.j().i(ScanRootDirManager.SCAN_TYPE.JUNK_SCAN, Collections.singletonList(this.e), this.g);
                this.f = System.currentTimeMillis() - currentTimeMillis;
            } catch (Exception e) {
                b56.b("OverScanTask", e);
            }
        }
    }

    @Override // o.f38, android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
    }
}
