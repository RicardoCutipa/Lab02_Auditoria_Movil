package g2;

import g2.e;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.TimeZone;
/* compiled from: JsonDataEncoderBuilder.java */
/* loaded from: classes.dex */
public final class e implements f2.b<e> {
    public static final a e = new a();

    /* renamed from: a  reason: collision with root package name */
    public final HashMap f1491a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f1492b;

    /* renamed from: c  reason: collision with root package name */
    public g2.a f1493c;

    /* renamed from: d  reason: collision with root package name */
    public boolean f1494d;

    /* compiled from: JsonDataEncoderBuilder.java */
    /* loaded from: classes.dex */
    public static final class a implements e2.e<Date> {

        /* renamed from: a  reason: collision with root package name */
        public static final SimpleDateFormat f1495a;

        static {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
            f1495a = simpleDateFormat;
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        }

        @Override // e2.a
        public final void encode(Object obj, e2.f fVar) {
            fVar.c(f1495a.format((Date) obj));
        }
    }

    public e() {
        HashMap hashMap = new HashMap();
        this.f1491a = hashMap;
        HashMap hashMap2 = new HashMap();
        this.f1492b = hashMap2;
        this.f1493c = g2.a.f1487a;
        this.f1494d = false;
        hashMap2.put(String.class, new e2.e() { // from class: g2.b
            @Override // e2.a
            public final void encode(Object obj, e2.f fVar) {
                e.a aVar = e.e;
                fVar.c((String) obj);
            }
        });
        hashMap.remove(String.class);
        hashMap2.put(Boolean.class, new e2.e() { // from class: g2.c
            @Override // e2.a
            public final void encode(Object obj, e2.f fVar) {
                e.a aVar = e.e;
                fVar.d(((Boolean) obj).booleanValue());
            }
        });
        hashMap.remove(Boolean.class);
        hashMap2.put(Date.class, e);
        hashMap.remove(Date.class);
    }

    public final void a(Class cls, e2.c cVar) {
        this.f1491a.put(cls, cVar);
        this.f1492b.remove(cls);
    }
}
