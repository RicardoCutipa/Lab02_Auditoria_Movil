package n1;

import java.nio.charset.Charset;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class f4 {

    /* renamed from: b  reason: collision with root package name */
    public static final e4 f2810b = new e4();

    /* renamed from: a  reason: collision with root package name */
    public final o4 f2811a;

    public f4() {
        o4 o4Var;
        o4[] o4VarArr = new o4[2];
        o4VarArr[0] = g3.f2835a;
        try {
            o4Var = (o4) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            o4Var = f2810b;
        }
        o4VarArr[1] = o4Var;
        h4 h4Var = new h4(o4VarArr);
        Charset charset = l3.f2928a;
        this.f2811a = h4Var;
    }
}
