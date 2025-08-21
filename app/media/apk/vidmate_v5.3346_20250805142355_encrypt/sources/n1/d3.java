package n1;
/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum EF6 uses external variables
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
public final class d3 {

    /* renamed from: b  reason: collision with root package name */
    public static final d3 f2787b;

    /* renamed from: c  reason: collision with root package name */
    public static final d3 f2788c;

    /* renamed from: d  reason: collision with root package name */
    public static final d3[] f2789d;
    public static final /* synthetic */ d3[] e;

    /* renamed from: a  reason: collision with root package name */
    public final int f2790a;
    /* JADX INFO: Fake field, exist only in values array */
    d3 EF6;

    static {
        r3 r3Var = r3.DOUBLE;
        d3 d3Var = new d3("DOUBLE", 0, 0, 1, r3Var);
        r3 r3Var2 = r3.FLOAT;
        d3 d3Var2 = new d3("FLOAT", 1, 1, 1, r3Var2);
        r3 r3Var3 = r3.LONG;
        d3 d3Var3 = new d3("INT64", 2, 2, 1, r3Var3);
        d3 d3Var4 = new d3("UINT64", 3, 3, 1, r3Var3);
        r3 r3Var4 = r3.INT;
        d3 d3Var5 = new d3("INT32", 4, 4, 1, r3Var4);
        d3 d3Var6 = new d3("FIXED64", 5, 5, 1, r3Var3);
        d3 d3Var7 = new d3("FIXED32", 6, 6, 1, r3Var4);
        r3 r3Var5 = r3.BOOLEAN;
        d3 d3Var8 = new d3("BOOL", 7, 7, 1, r3Var5);
        r3 r3Var6 = r3.STRING;
        d3 d3Var9 = new d3("STRING", 8, 8, 1, r3Var6);
        r3 r3Var7 = r3.MESSAGE;
        d3 d3Var10 = new d3("MESSAGE", 9, 9, 1, r3Var7);
        r3 r3Var8 = r3.BYTE_STRING;
        d3 d3Var11 = new d3("BYTES", 10, 10, 1, r3Var8);
        d3 d3Var12 = new d3("UINT32", 11, 11, 1, r3Var4);
        r3 r3Var9 = r3.ENUM;
        d3 d3Var13 = new d3("ENUM", 12, 12, 1, r3Var9);
        d3 d3Var14 = new d3("SFIXED32", 13, 13, 1, r3Var4);
        d3 d3Var15 = new d3("SFIXED64", 14, 14, 1, r3Var3);
        d3 d3Var16 = new d3("SINT32", 15, 15, 1, r3Var4);
        d3 d3Var17 = new d3("SINT64", 16, 16, 1, r3Var3);
        d3 d3Var18 = new d3("GROUP", 17, 17, 1, r3Var7);
        d3 d3Var19 = new d3("DOUBLE_LIST", 18, 18, 2, r3Var);
        d3 d3Var20 = new d3("FLOAT_LIST", 19, 19, 2, r3Var2);
        d3 d3Var21 = new d3("INT64_LIST", 20, 20, 2, r3Var3);
        d3 d3Var22 = new d3("UINT64_LIST", 21, 21, 2, r3Var3);
        d3 d3Var23 = new d3("INT32_LIST", 22, 22, 2, r3Var4);
        d3 d3Var24 = new d3("FIXED64_LIST", 23, 23, 2, r3Var3);
        d3 d3Var25 = new d3("FIXED32_LIST", 24, 24, 2, r3Var4);
        d3 d3Var26 = new d3("BOOL_LIST", 25, 25, 2, r3Var5);
        d3 d3Var27 = new d3("STRING_LIST", 26, 26, 2, r3Var6);
        d3 d3Var28 = new d3("MESSAGE_LIST", 27, 27, 2, r3Var7);
        d3 d3Var29 = new d3("BYTES_LIST", 28, 28, 2, r3Var8);
        d3 d3Var30 = new d3("UINT32_LIST", 29, 29, 2, r3Var4);
        d3 d3Var31 = new d3("ENUM_LIST", 30, 30, 2, r3Var9);
        d3 d3Var32 = new d3("SFIXED32_LIST", 31, 31, 2, r3Var4);
        d3 d3Var33 = new d3("SFIXED64_LIST", 32, 32, 2, r3Var3);
        d3 d3Var34 = new d3("SINT32_LIST", 33, 33, 2, r3Var4);
        d3 d3Var35 = new d3("SINT64_LIST", 34, 34, 2, r3Var3);
        d3 d3Var36 = new d3("DOUBLE_LIST_PACKED", 35, 35, 3, r3Var);
        f2787b = d3Var36;
        d3 d3Var37 = new d3("FLOAT_LIST_PACKED", 36, 36, 3, r3Var2);
        d3 d3Var38 = new d3("INT64_LIST_PACKED", 37, 37, 3, r3Var3);
        d3 d3Var39 = new d3("UINT64_LIST_PACKED", 38, 38, 3, r3Var3);
        d3 d3Var40 = new d3("INT32_LIST_PACKED", 39, 39, 3, r3Var4);
        d3 d3Var41 = new d3("FIXED64_LIST_PACKED", 40, 40, 3, r3Var3);
        d3 d3Var42 = new d3("FIXED32_LIST_PACKED", 41, 41, 3, r3Var4);
        d3 d3Var43 = new d3("BOOL_LIST_PACKED", 42, 42, 3, r3Var5);
        d3 d3Var44 = new d3("UINT32_LIST_PACKED", 43, 43, 3, r3Var4);
        d3 d3Var45 = new d3("ENUM_LIST_PACKED", 44, 44, 3, r3Var9);
        d3 d3Var46 = new d3("SFIXED32_LIST_PACKED", 45, 45, 3, r3Var4);
        d3 d3Var47 = new d3("SFIXED64_LIST_PACKED", 46, 46, 3, r3Var3);
        d3 d3Var48 = new d3("SINT32_LIST_PACKED", 47, 47, 3, r3Var4);
        d3 d3Var49 = new d3("SINT64_LIST_PACKED", 48, 48, 3, r3Var3);
        f2788c = d3Var49;
        e = new d3[]{d3Var, d3Var2, d3Var3, d3Var4, d3Var5, d3Var6, d3Var7, d3Var8, d3Var9, d3Var10, d3Var11, d3Var12, d3Var13, d3Var14, d3Var15, d3Var16, d3Var17, d3Var18, d3Var19, d3Var20, d3Var21, d3Var22, d3Var23, d3Var24, d3Var25, d3Var26, d3Var27, d3Var28, d3Var29, d3Var30, d3Var31, d3Var32, d3Var33, d3Var34, d3Var35, d3Var36, d3Var37, d3Var38, d3Var39, d3Var40, d3Var41, d3Var42, d3Var43, d3Var44, d3Var45, d3Var46, d3Var47, d3Var48, d3Var49, new d3("GROUP_LIST", 49, 49, 2, r3Var7), new d3("MAP", 50, 50, 4, r3.VOID)};
        d3[] values = values();
        f2789d = new d3[values.length];
        for (d3 d3Var50 : values) {
            f2789d[d3Var50.f2790a] = d3Var50;
        }
    }

    public d3(String str, int i6, int i7, int i8, r3 r3Var) {
        this.f2790a = i7;
        int[] iArr = c3.f2766a;
        if (i8 != 0) {
            int i9 = iArr[i8 - 1];
            if (i9 != 1) {
                if (i9 == 2) {
                    r3Var.getClass();
                }
            } else {
                r3Var.getClass();
            }
            if (i8 == 1) {
                int i10 = c3.f2767b[r3Var.ordinal()];
                return;
            }
            return;
        }
        throw null;
    }

    public static d3[] values() {
        return (d3[]) e.clone();
    }

    public final int a() {
        return this.f2790a;
    }
}
