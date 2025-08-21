package o;

import android.content.Context;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.media.model.IPlaylist;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class gw5 {
    public static final Comparator a = new a(0);
    public static final Comparator b = new a(1);
    public static final Comparator c = new a(2);
    public static final Comparator d = new a(3);

    /* loaded from: classes3.dex */
    public static class a implements Comparator {
        public final int a;

        public a(int i) {
            this.a = i;
        }

        @Override // java.util.Comparator
        /* renamed from: a */
        public int compare(qe3 qe3Var, qe3 qe3Var2) {
            String M;
            int i = this.a;
            if (i != 0 && i != 1) {
                if (i != 3 && i != 2) {
                    return 0;
                }
                IMediaFile f = qe3Var.f();
                IMediaFile f2 = qe3Var2.f();
                String str = null;
                if (f == null) {
                    M = null;
                } else {
                    M = f.M();
                }
                if (f2 != null) {
                    str = f2.M();
                }
                if (M == null) {
                    M = "";
                }
                if (str == null) {
                    str = "";
                }
                int compareTo = M.compareTo(str);
                if (this.a != 3) {
                    return compareTo * (-1);
                }
                return compareTo;
            }
            Date A = qe3Var.A();
            if (A == null) {
                A = new Date(0L);
            }
            Date A2 = qe3Var2.A();
            if (A2 == null) {
                A2 = new Date(0L);
            }
            int compareTo2 = A.compareTo(A2);
            if (this.a != 1) {
                return compareTo2 * (-1);
            }
            return compareTo2;
        }
    }

    public static Comparator a(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return null;
                    }
                    return d;
                }
                return c;
            }
            return b;
        }
        return a;
    }

    public static List b(Context context, List list) {
        IMediaFile f;
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                qe3 qe3Var = (qe3) it2.next();
                if (qe3Var.a() && (f = qe3Var.f()) != null && di2.v(f.z())) {
                    bn5.c().a(context, f.z());
                    arrayList.add(qe3Var);
                }
            }
        }
        return arrayList;
    }

    public static List c(IPlaylist iPlaylist) {
        List<qe3> f;
        ArrayList arrayList = new ArrayList();
        if (iPlaylist != null && iPlaylist.a() && (f = iPlaylist.f()) != null && !f.isEmpty()) {
            for (qe3 qe3Var : f) {
                if (qe3Var.a() && qe3Var.f() != null) {
                    arrayList.add(qe3Var);
                }
            }
            Comparator a2 = a(iPlaylist.b());
            if (a2 != null) {
                Collections.sort(arrayList, a2);
            }
        }
        return arrayList;
    }
}
