package com.bykv.vk.openvk.EW.EW.NP.NP;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Set;
import o.tj9;
/* loaded from: classes.dex */
public class e {
    public static final Set f = new HashSet();
    public static final Set g = new HashSet();
    public final ArrayList a;
    public final int b;
    public int c = -1;
    public int d;
    public final int e;

    /* loaded from: classes.dex */
    public class a {
        public final String a;
        public int b;

        public a(String str) {
            this.a = str;
        }

        public void a() {
            e.f.add(this.a);
        }

        public void b() {
            e.g.add(this.a);
        }

        public String toString() {
            return this.a;
        }
    }

    public e(List list) {
        int i;
        if (!list.isEmpty()) {
            int size = list.size();
            this.b = size;
            this.a = new ArrayList(size);
            Iterator it2 = list.iterator();
            ArrayList arrayList = null;
            ArrayList arrayList2 = null;
            while (it2.hasNext()) {
                String str = (String) it2.next();
                a aVar = new a(str);
                if (f.contains(str)) {
                    arrayList2 = arrayList2 == null ? new ArrayList() : arrayList2;
                    arrayList2.add(aVar);
                } else if (g.contains(str)) {
                    arrayList = arrayList == null ? new ArrayList() : arrayList;
                    arrayList.add(aVar);
                } else {
                    this.a.add(aVar);
                }
            }
            if (arrayList != null) {
                this.a.addAll(arrayList);
            }
            if (arrayList2 != null) {
                this.a.addAll(arrayList2);
            }
            Integer num = tj9.j;
            if (num != null && num.intValue() > 0) {
                i = num.intValue();
            } else {
                i = this.b >= 2 ? 1 : 2;
            }
            this.e = i;
            return;
        }
        throw new IllegalArgumentException("urls can't be empty");
    }

    public boolean a() {
        if (this.d < this.e) {
            return true;
        }
        return false;
    }

    public a b() {
        if (a()) {
            int i = this.c + 1;
            if (i >= this.b - 1) {
                this.c = -1;
                this.d++;
            } else {
                this.c = i;
            }
            a aVar = (a) this.a.get(i);
            aVar.b = (this.d * this.b) + this.c;
            return aVar;
        }
        throw new NoSuchElementException();
    }

    public e(String str) {
        ArrayList arrayList = new ArrayList(1);
        this.a = arrayList;
        arrayList.add(new a(str));
        this.b = 1;
        this.e = 1;
    }
}
