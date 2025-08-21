package o;

import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentTransaction;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FilenameFilter;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.SortedSet;
import java.util.TreeSet;
import java.util.concurrent.atomic.AtomicInteger;
/* loaded from: classes2.dex */
public class m71 {
    public static final Charset d = Charset.forName("UTF-8");
    public static final int e = 15;
    public static final h71 f = new h71();
    public static final Comparator g = new Comparator() { // from class: o.i71
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int u;
            u = m71.u((File) obj, (File) obj2);
            return u;
        }
    };
    public static final FilenameFilter h = new FilenameFilter() { // from class: o.j71
        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String str) {
            boolean v;
            v = m71.v(file, str);
            return v;
        }
    };
    public final AtomicInteger a = new AtomicInteger(0);
    public final zh2 b;
    public final x57 c;

    public m71(zh2 zh2Var, x57 x57Var) {
        this.b = zh2Var;
        this.c = x57Var;
    }

    public static String A(File file) {
        byte[] bArr = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        FileInputStream fileInputStream = new FileInputStream(file);
        while (true) {
            try {
                int read = fileInputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    String str = new String(byteArrayOutputStream.toByteArray(), d);
                    fileInputStream.close();
                    return str;
                }
            } catch (Throwable th) {
                try {
                    fileInputStream.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        }
    }

    public static void F(File file, String str) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), d);
        try {
            outputStreamWriter.write(str);
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static void G(File file, String str, long j) {
        OutputStreamWriter outputStreamWriter = new OutputStreamWriter(new FileOutputStream(file), d);
        try {
            outputStreamWriter.write(str);
            file.setLastModified(h(j));
            outputStreamWriter.close();
        } catch (Throwable th) {
            try {
                outputStreamWriter.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    public static int f(List list, int i) {
        int size = list.size();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            File file = (File) it2.next();
            if (size <= i) {
                return size;
            }
            zh2.r(file);
            size--;
        }
        return size;
    }

    public static long h(long j) {
        return j * 1000;
    }

    public static String m(int i, boolean z) {
        String str;
        String format = String.format(Locale.US, "%010d", Integer.valueOf(i));
        if (z) {
            str = "_";
        } else {
            str = "";
        }
        return NotificationCompat.CATEGORY_EVENT + format + str;
    }

    public static String o(String str) {
        return str.substring(0, e);
    }

    public static boolean s(String str) {
        if (str.startsWith(NotificationCompat.CATEGORY_EVENT) && str.endsWith("_")) {
            return true;
        }
        return false;
    }

    public static boolean t(File file, String str) {
        if (str.startsWith(NotificationCompat.CATEGORY_EVENT) && !str.endsWith("_")) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ int u(File file, File file2) {
        return file2.getName().compareTo(file.getName());
    }

    public static /* synthetic */ boolean v(File file, String str) {
        return str.startsWith(NotificationCompat.CATEGORY_EVENT);
    }

    public static int x(File file, File file2) {
        return o(file.getName()).compareTo(o(file2.getName()));
    }

    public final void B(File file, CrashlyticsReport.d dVar, String str) {
        try {
            h71 h71Var = f;
            F(this.b.f(str), h71Var.E(h71Var.D(A(file)).m(dVar)));
        } catch (IOException e2) {
            jb4 f2 = jb4.f();
            f2.l("Could not synthesize final native report file for " + file, e2);
        }
    }

    public final void C(String str, long j) {
        boolean z;
        List<File> o2 = this.b.o(str, h);
        if (o2.isEmpty()) {
            jb4 f2 = jb4.f();
            f2.i("Session " + str + " has no events.");
            return;
        }
        Collections.sort(o2);
        ArrayList arrayList = new ArrayList();
        loop0: while (true) {
            z = false;
            for (File file : o2) {
                try {
                    arrayList.add(f.g(A(file)));
                } catch (IOException e2) {
                    jb4 f3 = jb4.f();
                    f3.l("Could not add event to report for " + file, e2);
                }
                if (z || s(file.getName())) {
                    z = true;
                }
            }
        }
        if (arrayList.isEmpty()) {
            jb4 f4 = jb4.f();
            f4.k("Could not parse event files for session " + str);
            return;
        }
        D(this.b.n(str, "report"), arrayList, j, z, zg8.j(str, this.b));
    }

    public final void D(File file, List list, long j, boolean z, String str) {
        File k;
        try {
            h71 h71Var = f;
            CrashlyticsReport l = h71Var.D(A(file)).n(j, z, str).l(xk3.a(list));
            CrashlyticsReport.e j2 = l.j();
            if (j2 == null) {
                return;
            }
            if (z) {
                k = this.b.i(j2.h());
            } else {
                k = this.b.k(j2.h());
            }
            F(k, h71Var.E(l));
        } catch (IOException e2) {
            jb4 f2 = jb4.f();
            f2.l("Could not synthesize final report file for " + file, e2);
        }
    }

    public final int E(String str, int i) {
        List o2 = this.b.o(str, new FilenameFilter() { // from class: o.k71
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String str2) {
                boolean t;
                t = m71.t(file, str2);
                return t;
            }
        });
        Collections.sort(o2, new Comparator() { // from class: o.l71
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                int x;
                x = m71.x((File) obj, (File) obj2);
                return x;
            }
        });
        return f(o2, i);
    }

    public final SortedSet e(String str) {
        this.b.a();
        SortedSet p = p();
        if (str != null) {
            p.remove(str);
        }
        if (p.size() <= 8) {
            return p;
        }
        while (p.size() > 8) {
            String str2 = (String) p.last();
            jb4 f2 = jb4.f();
            f2.b("Removing session over cap: " + str2);
            this.b.b(str2);
            p.remove(str2);
        }
        return p;
    }

    public final void g() {
        int i = this.c.b().a.b;
        List n = n();
        int size = n.size();
        if (size <= i) {
            return;
        }
        for (File file : n.subList(i, size)) {
            file.delete();
        }
    }

    public void i() {
        j(this.b.l());
        j(this.b.j());
        j(this.b.g());
    }

    public final void j(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            ((File) it2.next()).delete();
        }
    }

    public void k(String str, long j) {
        for (String str2 : e(str)) {
            jb4 f2 = jb4.f();
            f2.i("Finalizing report for session " + str2);
            C(str2, j);
            this.b.b(str2);
        }
        g();
    }

    public void l(String str, CrashlyticsReport.d dVar) {
        File n = this.b.n(str, "report");
        jb4 f2 = jb4.f();
        f2.b("Writing native session report for " + str + " to file: " + n);
        B(n, dVar, str);
    }

    public final List n() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(this.b.j());
        arrayList.addAll(this.b.g());
        Comparator comparator = g;
        Collections.sort(arrayList, comparator);
        List l = this.b.l();
        Collections.sort(l, comparator);
        arrayList.addAll(l);
        return arrayList;
    }

    public SortedSet p() {
        return new TreeSet(this.b.c()).descendingSet();
    }

    public long q(String str) {
        return this.b.n(str, "start-time").lastModified();
    }

    public boolean r() {
        if (this.b.l().isEmpty() && this.b.j().isEmpty() && this.b.g().isEmpty()) {
            return false;
        }
        return true;
    }

    public List w() {
        List<File> n = n();
        ArrayList arrayList = new ArrayList();
        for (File file : n) {
            try {
                arrayList.add(n71.a(f.D(A(file)), file.getName(), file));
            } catch (IOException e2) {
                jb4 f2 = jb4.f();
                f2.l("Could not load report file " + file + "; deleting", e2);
                file.delete();
            }
        }
        return arrayList;
    }

    public void y(CrashlyticsReport.e.d dVar, String str, boolean z) {
        int i = this.c.b().a.a;
        try {
            F(this.b.n(str, m(this.a.getAndIncrement(), z)), f.h(dVar));
        } catch (IOException e2) {
            jb4 f2 = jb4.f();
            f2.l("Could not persist event for session " + str, e2);
        }
        E(str, i);
    }

    public void z(CrashlyticsReport crashlyticsReport) {
        CrashlyticsReport.e j = crashlyticsReport.j();
        if (j == null) {
            jb4.f().b("Could not get session for report");
            return;
        }
        String h2 = j.h();
        try {
            F(this.b.n(h2, "report"), f.E(crashlyticsReport));
            G(this.b.n(h2, "start-time"), "", j.k());
        } catch (IOException e2) {
            jb4 f2 = jb4.f();
            f2.c("Could not persist report for session " + h2, e2);
        }
    }
}
