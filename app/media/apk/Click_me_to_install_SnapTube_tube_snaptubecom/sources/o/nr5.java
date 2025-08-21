package o;
/* loaded from: classes3.dex */
public class nr5 implements Comparable {
    public String a;
    public String b;
    public String c;
    public String d;
    public int e;

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(nr5 nr5Var) {
        int i = this.e;
        int i2 = nr5Var.e;
        if (i == i2) {
            return 0;
        }
        if (i > i2) {
            return 1;
        }
        return -1;
    }
}
