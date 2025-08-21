package o;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.reyclerbin.MediaBakProvider;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import rx.subjects.PublishSubject;
/* loaded from: classes4.dex */
public class l74 {
    public static l74 c;
    public static final Comparator d = new Comparator() { // from class: o.i74
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int l;
            l = l74.l((LocalVideoAlbumInfo) obj, (LocalVideoAlbumInfo) obj2);
            return l;
        }
    };
    public static final Comparator e = new Comparator() { // from class: o.j74
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int m;
            m = l74.m((TaskInfo) obj, (TaskInfo) obj2);
            return m;
        }
    };
    public List a = new ArrayList();
    public List b = new ArrayList();

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        public void call(Object obj) {
            l74.this.p();
        }
    }

    /* loaded from: classes4.dex */
    public class b extends ContentObserver {
        public final /* synthetic */ PublishSubject a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Handler handler, PublishSubject publishSubject) {
            super(handler);
            this.a = publishSubject;
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z, Uri uri) {
            this.a.onNext(null);
        }

        @Override // android.database.ContentObserver
        public void onChange(boolean z) {
            this.a.onNext(null);
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(long j, LocalVideoAlbumInfo localVideoAlbumInfo);
    }

    /* loaded from: classes4.dex */
    public interface d {
        void a();
    }

    /* loaded from: classes4.dex */
    public class e extends iq6 {
        public String c;
        public boolean d;

        public e(String str, boolean z) {
            this.c = str;
            this.d = z;
        }

        @Override // o.iq6
        /* renamed from: h */
        public LocalVideoAlbumInfo b(Void... voidArr) {
            TaskInfo v0;
            if (TaskInfoDBUtils.k1(this.c, this.d) <= 0 || (v0 = TaskInfoDBUtils.v0(this.c)) == null) {
                return null;
            }
            return v0.S();
        }

        @Override // o.iq6
        /* renamed from: i */
        public void g(LocalVideoAlbumInfo localVideoAlbumInfo) {
            if (localVideoAlbumInfo == null) {
                return;
            }
            l74.this.o(localVideoAlbumInfo);
        }
    }

    public l74() {
        PublishSubject W0 = PublishSubject.W0();
        W0.n(500L, TimeUnit.MILLISECONDS).x0(q18.b).W(yh.c()).r0(new a());
        PhoenixApplication.y().getContentResolver().registerContentObserver(TaskInfoDBUtils.F(), true, new b(new Handler(Looper.getMainLooper()), W0));
    }

    public static l74 i() {
        if (c == null) {
            synchronized (l74.class) {
                try {
                    if (c == null) {
                        c = new l74();
                    }
                } finally {
                }
            }
        }
        return c;
    }

    public static /* synthetic */ int l(LocalVideoAlbumInfo localVideoAlbumInfo, LocalVideoAlbumInfo localVideoAlbumInfo2) {
        String contentType = localVideoAlbumInfo.getContentType();
        DownloadInfo.ContentType contentType2 = DownloadInfo.ContentType.APP;
        if (TextUtils.equals(contentType, contentType2.name()) && !TextUtils.equals(localVideoAlbumInfo2.getContentType(), contentType2.name())) {
            return -1;
        }
        if (!TextUtils.equals(localVideoAlbumInfo.getContentType(), contentType2.name()) && TextUtils.equals(localVideoAlbumInfo2.getContentType(), contentType2.name())) {
            return 1;
        }
        return (int) (localVideoAlbumInfo2.getCreateTime() - localVideoAlbumInfo.getCreateTime());
    }

    public static /* synthetic */ int m(TaskInfo taskInfo, TaskInfo taskInfo2) {
        boolean z = taskInfo instanceof com.snaptube.taskManager.datasets.a;
        if (z && !(taskInfo2 instanceof com.snaptube.taskManager.datasets.a)) {
            return -1;
        }
        if ((taskInfo2 instanceof com.snaptube.taskManager.datasets.a) && !z) {
            return 1;
        }
        TaskInfo.TaskStatus taskStatus = taskInfo.i;
        if (taskStatus != taskInfo2.i) {
            return taskStatus.ordinal() - taskInfo2.i.ordinal();
        }
        return (int) (taskInfo2.m - taskInfo.m);
    }

    public synchronized void d(c cVar) {
        this.b.add(new WeakReference(cVar));
    }

    public synchronized void e(d dVar) {
        this.a.add(new WeakReference(dVar));
    }

    public void f(List list, List list2) {
        if (list2 != null && !list2.isEmpty()) {
            HashSet hashSet = new HashSet();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                LocalVideoAlbumInfo localVideoAlbumInfo = (LocalVideoAlbumInfo) it2.next();
                if (!TextUtils.isEmpty(localVideoAlbumInfo.getFilePath())) {
                    hashSet.add(localVideoAlbumInfo.getFilePath());
                }
            }
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = new LinkedList();
            Iterator it3 = list2.iterator();
            while (it3.hasNext()) {
                lk4 lk4Var = (lk4) it3.next();
                if (!hashSet.contains(lk4Var.g())) {
                    linkedList.add(lk4Var.k());
                } else {
                    linkedList2.add(lk4Var);
                }
            }
            list.addAll(linkedList);
            if (!linkedList2.isEmpty()) {
                MediaBakProvider.b(linkedList2);
            }
        }
    }

    public void g(Context context, List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            LocalVideoAlbumInfo localVideoAlbumInfo = (LocalVideoAlbumInfo) it2.next();
            if (!new File(localVideoAlbumInfo.getFilePath()).exists()) {
                it2.remove();
                if (!ap7.n().r(localVideoAlbumInfo.getFilePath())) {
                    arrayList.add(localVideoAlbumInfo.getFilePath());
                }
            } else {
                bn5.c().a(context, localVideoAlbumInfo.getFilePath());
            }
        }
        vc5.m(arrayList).b(50).w(new l31() { // from class: o.k74
            @Override // o.l31
            public final void accept(Object obj) {
                pm4.o((List) obj, false);
            }
        });
    }

    public List h() {
        try {
            return MediaBakProvider.c();
        } catch (Exception e2) {
            ProductionEnv.printStacktrace(e2);
            return Collections.emptyList();
        }
    }

    public List j(Context context) {
        return n(context, TaskInfoDBUtils.K0());
    }

    public List n(Context context, List list) {
        g(context, list);
        f(list, h());
        return list;
    }

    public void o(LocalVideoAlbumInfo localVideoAlbumInfo) {
        ArrayList<c> arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it2 = this.b.iterator();
                while (it2.hasNext()) {
                    c cVar = (c) ((WeakReference) it2.next()).get();
                    if (cVar == null) {
                        it2.remove();
                    } else {
                        arrayList.add(cVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (arrayList.size() <= 0) {
            return;
        }
        for (c cVar2 : arrayList) {
            cVar2.a(localVideoAlbumInfo.getId(), localVideoAlbumInfo);
        }
    }

    public void p() {
        ArrayList<d> arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it2 = this.a.iterator();
                while (it2.hasNext()) {
                    d dVar = (d) ((WeakReference) it2.next()).get();
                    if (dVar == null) {
                        it2.remove();
                    } else {
                        arrayList.add(dVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (d dVar2 : arrayList) {
            dVar2.a();
        }
    }

    public void q(String str) {
        new e(str, false).c(new Void[0]);
    }
}
