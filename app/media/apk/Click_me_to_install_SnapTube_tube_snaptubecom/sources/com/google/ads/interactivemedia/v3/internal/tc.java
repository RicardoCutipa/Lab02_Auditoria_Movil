package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes2.dex */
public class tc implements la {
    public final long a;
    public final long b;
    public final long c;
    public final boolean d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final pj i;
    public final Uri j;
    public final ow k;
    private final List<ov> l;

    public tc(long j, long j2, long j3, boolean z, long j4, long j5, long j6, long j7, ow owVar, pj pjVar, Uri uri, List<ov> list) {
        List<ov> list2;
        this.a = j;
        this.b = j2;
        this.c = j3;
        this.d = z;
        this.e = j4;
        this.f = j5;
        this.g = j6;
        this.h = j7;
        this.k = owVar;
        this.i = pjVar;
        this.j = uri;
        if (list == null) {
            list2 = Collections.emptyList();
        } else {
            list2 = list;
        }
        this.l = list2;
    }

    public int a() {
        return this.l.size();
    }

    public long b(int i) {
        long j;
        long j2;
        if (i == this.l.size() - 1) {
            j = this.b;
            if (j == C.TIME_UNSET) {
                return C.TIME_UNSET;
            }
            j2 = this.l.get(i).b;
        } else {
            j = this.l.get(i + 1).b;
            j2 = this.l.get(i).b;
        }
        return j - j2;
    }

    public long c(int i) {
        return at.b(b(i));
    }

    public ov a(int i) {
        return this.l.get(i);
    }

    private static ArrayList<rr> a(List<rr> list, LinkedList<lc> linkedList) {
        lc poll = linkedList.poll();
        int i = poll.a;
        ArrayList<rr> arrayList = new ArrayList<>();
        do {
            int i2 = poll.b;
            rr rrVar = list.get(i2);
            List<oy> list2 = rrVar.c;
            ArrayList arrayList2 = new ArrayList();
            do {
                arrayList2.add(list2.get(poll.c));
                poll = linkedList.poll();
                if (poll.a != i) {
                    break;
                }
            } while (poll.b == i2);
            arrayList.add(new rr(rrVar.a, rrVar.b, arrayList2, rrVar.d, rrVar.e));
        } while (poll.a == i);
        linkedList.addFirst(poll);
        return arrayList;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.la
    /* renamed from: b */
    public tc a(List<lc> list) {
        long j;
        LinkedList linkedList = new LinkedList(list);
        Collections.sort(linkedList);
        linkedList.add(new lc(-1, -1, -1));
        ArrayList arrayList = new ArrayList();
        long j2 = 0;
        int i = 0;
        while (true) {
            int a = a();
            j = C.TIME_UNSET;
            if (i >= a) {
                break;
            }
            if (((lc) linkedList.peek()).a != i) {
                long b = b(i);
                if (b != C.TIME_UNSET) {
                    j2 += b;
                }
            } else {
                ov a2 = a(i);
                arrayList.add(new ov(a2.a, a2.b - j2, a(a2.c, linkedList), a2.d));
            }
            i++;
        }
        long j3 = this.b;
        if (j3 != C.TIME_UNSET) {
            j = j3 - j2;
        }
        return new tc(this.a, j, this.c, this.d, this.e, this.f, this.g, this.h, this.k, this.i, this.j, arrayList);
    }
}
