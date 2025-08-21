package o;

import android.content.Context;
import com.snaptube.media.model.IMediaFile;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class hn4 {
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
        public int compare(IMediaFile iMediaFile, IMediaFile iMediaFile2) {
            String M;
            int i = this.a;
            if (i != 0 && i != 1) {
                if (i != 3 && i != 2) {
                    return 0;
                }
                String str = null;
                if (iMediaFile == null) {
                    M = null;
                } else {
                    M = iMediaFile.M();
                }
                if (iMediaFile2 != null) {
                    str = iMediaFile2.M();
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
            Date A = iMediaFile.A();
            if (A == null) {
                A = new Date(0L);
            }
            Date A2 = iMediaFile2.A();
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

    public static List a(Context context, List list) {
        ArrayList arrayList = new ArrayList();
        if (list != null && list.size() != 0) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                IMediaFile iMediaFile = (IMediaFile) it2.next();
                if (iMediaFile != null && di2.v(iMediaFile.z())) {
                    bn5.c().a(context, iMediaFile.z());
                    arrayList.add(iMediaFile);
                }
            }
        }
        return arrayList;
    }
}
