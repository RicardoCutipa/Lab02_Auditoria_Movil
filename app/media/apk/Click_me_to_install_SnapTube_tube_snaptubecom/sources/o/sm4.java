package o;

import android.text.TextUtils;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.history.DownloadHistoryHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.wandoujia.base.utils.MediaScanUtil;
import dagger.Lazy;
import java.io.File;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
/* loaded from: classes3.dex */
public class sm4 implements nc3 {
    public static final int[] d = {0, 1, 2, 3};
    public final ExecutorService b = Executors.newSingleThreadExecutor();
    public final List c = new LinkedList();
    public final Lazy a = jp1.a(new a());

    /* loaded from: classes3.dex */
    public class a implements a76 {
        public a() {
        }

        @Override // o.a76
        /* renamed from: a */
        public lc3 get() {
            return ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).j();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements pu2 {
        public final /* synthetic */ long a;

        public b(long j) {
            this.a = j;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(Long l) {
            return ((lc3) sm4.this.a.get()).i(l.longValue(), this.a);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements pu2 {
        public c() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(List list) {
            return ((lc3) sm4.this.a.get()).h(list);
        }
    }

    /* loaded from: classes3.dex */
    public class d implements Callable {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public List call() {
            return TaskInfoDBUtils.D0();
        }
    }

    /* loaded from: classes3.dex */
    public class e implements Callable {
        public final /* synthetic */ List a;
        public final /* synthetic */ boolean b;
        public final /* synthetic */ w3 c;

        public e(List list, boolean z, w3 w3Var) {
            this.a = list;
            this.b = z;
            this.c = w3Var;
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            this.c.call(Integer.valueOf(sm4.this.f(this.a, this.b)));
            return null;
        }
    }

    /* loaded from: classes3.dex */
    public class f implements w3 {
        public final /* synthetic */ w3 a;

        public f(w3 w3Var) {
            this.a = w3Var;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Integer num) {
            w3 w3Var = this.a;
            boolean z = true;
            if (num.intValue() != 1) {
                z = false;
            }
            w3Var.call(Boolean.valueOf(z));
        }
    }

    @Override // o.nc3
    public String a(String str) {
        return (String) gn6.e(((lc3) this.a.get()).a(str));
    }

    @Override // o.nc3
    public void b(String str) {
        ((lc3) this.a.get()).b(str).x0(q18.b).u0(ud5.a());
    }

    @Override // o.nc3
    public int c(String str, String str2) {
        Integer num = (Integer) gn6.e(((lc3) this.a.get()).c(str, str2));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // o.nc3
    public int d(String str, String str2) {
        Integer num = (Integer) gn6.e(((lc3) this.a.get()).d(str, str2));
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    @Override // o.nc3
    public void e(String str, long j) {
        ((lc3) this.a.get()).G(str).x0(q18.b).F(new b(j)).u0(ud5.a());
    }

    @Override // o.nc3
    public int f(List list, boolean z) {
        boolean z2;
        if (list == null || list.isEmpty()) {
            return 0;
        }
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            String str = (String) it2.next();
            File file = new File(str);
            if (!z && file.exists() && (!di2.d(file.getParentFile()) || !di2.q(file))) {
                z2 = false;
            } else {
                z2 = true;
            }
            wh7.a(str);
            SubtitleManager.e(str);
            if (!z && z2) {
                MediaScanUtil.b(PhoenixApplication.y(), str);
            }
            if (z2) {
                arrayList.add(str);
            }
        }
        if (arrayList.isEmpty()) {
            return 0;
        }
        List<IMediaFile> P = ((lc3) this.a.get()).P(arrayList);
        List V = ((lc3) this.a.get()).V(arrayList);
        List w0 = TaskInfoDBUtils.w0(V);
        HashSet hashSet = new HashSet(V);
        if (!w0.isEmpty()) {
            long[] jArr = new long[w0.size()];
            for (int i = 0; i < w0.size(); i++) {
                TaskInfo taskInfo = (TaskInfo) w0.get(i);
                jArr[i] = taskInfo.a;
                hashSet.remove(taskInfo.i());
            }
            x(w0);
            TaskInfoDBUtils.m0(jArr);
            DownloadHistoryHelper.d(w0);
        }
        ArrayList arrayList2 = new ArrayList(P.size());
        for (IMediaFile iMediaFile : P) {
            if (hashSet.contains(iMediaFile.z())) {
                arrayList2.add(iMediaFile);
            }
        }
        if (!arrayList2.isEmpty()) {
            w(arrayList2);
        }
        return arrayList.size();
    }

    @Override // o.nc3
    public void g(long j, long j2) {
        ((lc3) this.a.get()).i(j, j2).x0(q18.b).u0(ud5.a());
    }

    @Override // o.nc3
    public void h() {
        rx.c.K(new d()).F(new c()).x0(q18.b).u0(ud5.a());
    }

    @Override // o.nc3
    public void i(String str) {
        try {
            ((lc3) this.a.get()).x(Long.valueOf(str).longValue()).x0(q18.b).u0(ud5.a());
        } catch (NumberFormatException unused) {
        }
    }

    @Override // o.nc3
    public void j(tn4 tn4Var) {
        synchronized (this) {
            try {
                if (!this.c.contains(tn4Var)) {
                    this.c.add(tn4Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // o.nc3
    public int k(String str) {
        try {
            Integer num = (Integer) gn6.e(((lc3) this.a.get()).U(Long.valueOf(str).longValue()));
            if (num == null) {
                return 0;
            }
            return num.intValue();
        } catch (NumberFormatException unused) {
            return 0;
        }
    }

    @Override // o.nc3
    public List l(List list) {
        return (List) gn6.e(((lc3) this.a.get()).H(list));
    }

    @Override // o.nc3
    public List m() {
        return ((lc3) this.a.get()).p();
    }

    @Override // o.nc3
    public void n(String str, boolean z, w3 w3Var) {
        if (w3Var == null) {
            w3Var = new w3() { // from class: o.qm4
                @Override // o.w3
                public final void call(Object obj) {
                    sm4.u((Boolean) obj);
                }
            };
        }
        if (TextUtils.isEmpty(str)) {
            w3Var.call(Boolean.TRUE);
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(str);
        o(arrayList, z, new f(w3Var));
    }

    @Override // o.nc3
    public void o(List list, boolean z, w3 w3Var) {
        if (w3Var == null) {
            w3Var = new w3() { // from class: o.rm4
                @Override // o.w3
                public final void call(Object obj) {
                    sm4.v((Integer) obj);
                }
            };
        }
        rx.c.K(new e(list, z, w3Var)).x0(q18.b).u0(ud5.a());
    }

    @Override // o.nc3
    public void p(TaskInfo taskInfo) {
        ((lc3) this.a.get()).K(taskInfo).x0(q18.b).u0(ud5.a());
    }

    @Override // o.nc3
    public void q(String str, long j) {
        try {
            ((lc3) this.a.get()).W(Long.valueOf(str).longValue(), j).x0(q18.b).u0(ud5.a());
        } catch (NumberFormatException unused) {
        }
    }

    public final void w(List list) {
        LinkedList<tn4> linkedList;
        synchronized (this) {
            linkedList = new LinkedList(this.c);
        }
        for (tn4 tn4Var : linkedList) {
            tn4Var.a(list);
        }
    }

    public final void x(List list) {
        LinkedList<tn4> linkedList;
        synchronized (this) {
            linkedList = new LinkedList(this.c);
        }
        for (tn4 tn4Var : linkedList) {
            tn4Var.b(list);
        }
    }

    public static /* synthetic */ void u(Boolean bool) {
    }

    public static /* synthetic */ void v(Integer num) {
    }
}
