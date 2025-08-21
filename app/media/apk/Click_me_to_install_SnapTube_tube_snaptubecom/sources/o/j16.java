package o;

import java.util.LinkedList;
import java.util.List;
/* loaded from: classes3.dex */
public class j16 {
    public static j16 d = new j16();
    public int a;
    public List b = new LinkedList();
    public List c = new LinkedList();

    public static j16 a() {
        return d;
    }

    public void b(int i) {
        this.a++;
    }

    public void c(int i) {
        this.b.add(Integer.valueOf(i));
    }

    public void e(String str) {
        this.c.add(str);
    }

    public void d() {
    }
}
