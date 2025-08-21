package o;

import java.util.ArrayList;
import java.util.List;
/* loaded from: classes5.dex */
public abstract class e34 {
    public final int a;
    public Object[] b;
    public Object[] c;
    public volatile int d;
    public int e;

    public e34(int i) {
        this.a = i;
    }

    public void a(Object obj) {
        if (this.d == 0) {
            Object[] objArr = new Object[this.a + 1];
            this.b = objArr;
            this.c = objArr;
            objArr[0] = obj;
            this.e = 1;
            this.d = 1;
            return;
        }
        int i = this.e;
        int i2 = this.a;
        if (i == i2) {
            Object[] objArr2 = new Object[i2 + 1];
            objArr2[0] = obj;
            this.c[i2] = objArr2;
            this.c = objArr2;
            this.e = 1;
            this.d++;
            return;
        }
        this.c[i] = obj;
        this.e = i + 1;
        this.d++;
    }

    public Object[] b() {
        return this.b;
    }

    public int c() {
        return this.d;
    }

    public List d() {
        int i = this.a;
        int i2 = this.d;
        ArrayList arrayList = new ArrayList(i2 + 1);
        Object[] b = b();
        int i3 = 0;
        while (true) {
            int i4 = 0;
            while (i3 < i2) {
                arrayList.add(b[i4]);
                i3++;
                i4++;
                if (i4 == i) {
                    break;
                }
            }
            return arrayList;
            b = b[i];
        }
    }

    public String toString() {
        return d().toString();
    }
}
