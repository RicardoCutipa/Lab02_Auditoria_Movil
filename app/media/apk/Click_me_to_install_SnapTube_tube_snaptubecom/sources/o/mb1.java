package o;

import android.net.Uri;
import com.google.android.exoplayer2.offline.FilterableManifest;
import com.google.android.exoplayer2.offline.StreamKey;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes2.dex */
public class mb1 implements FilterableManifest {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final yh8 i;
    public final Uri j;
    public final m56 k;
    public final List l;

    public mb1(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, m56 m56Var, yh8 yh8Var, Uri uri, List list) {
        List list2;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = m56Var;
        this.i = yh8Var;
        this.j = uri;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = list;
        }
        this.l = list2;
    }

    public static ArrayList b(List list, LinkedList linkedList) {
        StreamKey streamKey = (StreamKey) linkedList.poll();
        int i = streamKey.periodIndex;
        ArrayList arrayList = new ArrayList();
        do {
            int i2 = streamKey.groupIndex;
            zc zcVar = (zc) list.get(i2);
            List list2 = zcVar.c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add((bi6) list2.get(streamKey.trackIndex));
                streamKey = (StreamKey) linkedList.poll();
                if (streamKey.periodIndex != i) {
                    break;
                }
            } while (streamKey.groupIndex == i2);
            arrayList.add(new zc(zcVar.a, zcVar.b, arrayList2, zcVar.d, zcVar.e, zcVar.f));
        } while (streamKey.periodIndex == i);
        linkedList.addFirst(streamKey);
        return arrayList;
    }

    @Override // com.google.android.exoplayer2.offline.FilterableManifest
    /* renamed from: a */
    public final mb1 copy(List list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new StreamKey(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            int d = d();
            j = C.TIME_UNSET;
            if (i >= d) {
                break;
            }
            if (((StreamKey) linkedList.peek()).periodIndex != i) {
                long e = e(i);
                if (e != C.TIME_UNSET) {
                    j2 += e;
                }
            } else {
                do5 c = c(i);
                arrayList.add(new do5(c.a, c.b - j2, b(c.c, linkedList), c.d));
            }
            i++;
        }
        long j3 = this.b;
        if (j3 != C.TIME_UNSET) {
            j = j3 - j2;
        }
        return new mb1(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList);
    }

    public final do5 c(int i) {
        return (do5) this.l.get(i);
    }

    public final int d() {
        return this.l.size();
    }

    public final long e(int i) {
        long j;
        long j2;
        if (i == this.l.size() - 1) {
            j = this.b;
            if (j == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            j2 = ((do5) this.l.get(i)).b;
        } else {
            j = ((do5) this.l.get(i + 1)).b;
            j2 = ((do5) this.l.get(i)).b;
        }
        return j - j2;
    }

    public final long f(int i) {
        return com.google.android.exoplayer2.C.a(e(i));
    }
}
