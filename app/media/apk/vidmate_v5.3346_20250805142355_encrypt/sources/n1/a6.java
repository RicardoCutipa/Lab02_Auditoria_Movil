package n1;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum d uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:391)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:320)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public class a6 {

    /* renamed from: b  reason: collision with root package name */
    public static final a6 f2718b;

    /* renamed from: c  reason: collision with root package name */
    public static final a6 f2719c;

    /* renamed from: d  reason: collision with root package name */
    public static final a6 f2720d;
    public static final a6 e;

    /* renamed from: f  reason: collision with root package name */
    public static final a6 f2721f;

    /* renamed from: g  reason: collision with root package name */
    public static final a6 f2722g;

    /* renamed from: h  reason: collision with root package name */
    public static final a6 f2723h;

    /* renamed from: i  reason: collision with root package name */
    public static final a6 f2724i;

    /* renamed from: j  reason: collision with root package name */
    public static final c6 f2725j;

    /* renamed from: k  reason: collision with root package name */
    public static final b6 f2726k;

    /* renamed from: l  reason: collision with root package name */
    public static final e6 f2727l;

    /* renamed from: m  reason: collision with root package name */
    public static final d6 f2728m;

    /* renamed from: n  reason: collision with root package name */
    public static final a6 f2729n;

    /* renamed from: o  reason: collision with root package name */
    public static final a6 f2730o;

    /* renamed from: p  reason: collision with root package name */
    public static final a6 f2731p;

    /* renamed from: q  reason: collision with root package name */
    public static final a6 f2732q;

    /* renamed from: r  reason: collision with root package name */
    public static final a6 f2733r;

    /* renamed from: s  reason: collision with root package name */
    public static final a6 f2734s;

    /* renamed from: t  reason: collision with root package name */
    public static final /* synthetic */ a6[] f2735t;

    /* renamed from: a  reason: collision with root package name */
    public final f6 f2736a;

    static {
        a6 a6Var = new a6("DOUBLE", 0, f6.e, 1);
        f2718b = a6Var;
        a6 a6Var2 = new a6("FLOAT", 1, f6.f2820d, 5);
        f2719c = a6Var2;
        f6 f6Var = f6.f2819c;
        a6 a6Var3 = new a6("INT64", 2, f6Var, 0);
        f2720d = a6Var3;
        a6 a6Var4 = new a6("UINT64", 3, f6Var, 0);
        e = a6Var4;
        f6 f6Var2 = f6.f2818b;
        a6 a6Var5 = new a6("INT32", 4, f6Var2, 0);
        f2721f = a6Var5;
        a6 a6Var6 = new a6("FIXED64", 5, f6Var, 1);
        f2722g = a6Var6;
        a6 a6Var7 = new a6("FIXED32", 6, f6Var2, 5);
        f2723h = a6Var7;
        a6 a6Var8 = new a6("BOOL", 7, f6.f2821f, 0);
        f2724i = a6Var8;
        c6 c6Var = new c6();
        f2725j = c6Var;
        f6 f6Var3 = f6.f2825j;
        b6 b6Var = new b6(f6Var3);
        f2726k = b6Var;
        e6 e6Var = new e6(f6Var3);
        f2727l = e6Var;
        d6 d6Var = new d6(f6.f2823h);
        f2728m = d6Var;
        a6 a6Var9 = new a6("UINT32", 12, f6Var2, 0);
        f2729n = a6Var9;
        a6 a6Var10 = new a6("ENUM", 13, f6.f2824i, 0);
        f2730o = a6Var10;
        a6 a6Var11 = new a6("SFIXED32", 14, f6Var2, 5);
        f2731p = a6Var11;
        a6 a6Var12 = new a6("SFIXED64", 15, f6Var, 1);
        f2732q = a6Var12;
        a6 a6Var13 = new a6("SINT32", 16, f6Var2, 0);
        f2733r = a6Var13;
        a6 a6Var14 = new a6("SINT64", 17, f6Var, 0);
        f2734s = a6Var14;
        f2735t = new a6[]{a6Var, a6Var2, a6Var3, a6Var4, a6Var5, a6Var6, a6Var7, a6Var8, c6Var, b6Var, e6Var, d6Var, a6Var9, a6Var10, a6Var11, a6Var12, a6Var13, a6Var14};
    }

    public /* synthetic */ a6() {
        throw null;
    }

    public a6(String str, int i6, f6 f6Var, int i7) {
        this.f2736a = f6Var;
    }

    public static a6[] values() {
        return (a6[]) f2735t.clone();
    }
}
