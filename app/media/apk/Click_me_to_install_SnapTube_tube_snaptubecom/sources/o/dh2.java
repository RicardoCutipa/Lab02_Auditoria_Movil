package o;
/* loaded from: classes4.dex */
public class dh2 implements fc1 {
    public final String a;
    public final byte[] b = new byte[0];
    public bn1 c;

    public dh2(String str) {
        this.a = str;
    }

    public void finalize() {
        bn1 bn1Var = this.c;
        if (bn1Var != null) {
            bn1Var.close();
        }
        super.finalize();
    }
}
