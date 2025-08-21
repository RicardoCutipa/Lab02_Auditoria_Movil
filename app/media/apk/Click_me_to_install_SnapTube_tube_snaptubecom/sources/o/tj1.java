package o;

import android.net.Uri;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Pair;
import java.io.File;
import java.util.List;
import o.fr0;
/* loaded from: classes5.dex */
public class tj1 extends AsyncTask {
    public final a a;

    /* loaded from: classes5.dex */
    public interface a {
        void a(boolean z);

        void b(uf3 uf3Var, boolean z);

        void onStart();
    }

    public tj1(a aVar) {
        this.a = aVar;
    }

    @Override // android.os.AsyncTask
    /* renamed from: a */
    public Boolean doInBackground(List... listArr) {
        boolean z;
        for (uf3 uf3Var : listArr[0]) {
            if (isCancelled()) {
                return Boolean.FALSE;
            }
            try {
            } catch (Exception e) {
                b56.c(e);
            }
            if (!TextUtils.isEmpty(uf3Var.z())) {
                Uri parse = Uri.parse(uf3Var.z());
                if ("content".equals(parse.getScheme())) {
                    z = fr0.a.g(s20.a.a(), parse);
                } else {
                    String z2 = uf3Var.z();
                    String str = File.separator;
                    if (!z2.startsWith(str)) {
                        String[] split = uf3Var.z().split(str);
                        fr0.a aVar = fr0.a;
                        s20 s20Var = s20.a;
                        z = aVar.g(s20Var.a(), xr6.a(split[0], split[1]));
                        if (z) {
                            jb1.s(s20Var.a()).j().delete(uf3Var.z());
                        }
                    } else {
                        z = gi2.a(new File(uf3Var.z()));
                    }
                }
                publishProgress(new Pair(uf3Var, Boolean.valueOf(z)));
            }
            z = false;
            publishProgress(new Pair(uf3Var, Boolean.valueOf(z)));
        }
        return Boolean.TRUE;
    }

    @Override // android.os.AsyncTask
    /* renamed from: b */
    public void onCancelled(Boolean bool) {
        super.onCancelled(bool);
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(false);
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: c */
    public void onPostExecute(Boolean bool) {
        super.onPostExecute(bool);
        if (this.a != null) {
            jb1.s(s20.a.a()).g();
            this.a.a(bool.booleanValue());
        }
    }

    @Override // android.os.AsyncTask
    /* renamed from: d */
    public void onProgressUpdate(Pair... pairArr) {
        if (pairArr != null && pairArr.length != 0) {
            for (Pair pair : pairArr) {
                a aVar = this.a;
                if (aVar != null) {
                    aVar.b((uf3) pair.first, ((Boolean) pair.second).booleanValue());
                }
            }
        }
    }

    @Override // android.os.AsyncTask
    public void onPreExecute() {
        super.onPreExecute();
        a aVar = this.a;
        if (aVar != null) {
            aVar.onStart();
        }
    }
}
