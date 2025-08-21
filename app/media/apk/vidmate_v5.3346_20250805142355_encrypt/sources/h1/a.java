package h1;

import android.os.IBinder;
import android.os.IInterface;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public interface a extends IInterface {

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* renamed from: h1.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static abstract class AbstractBinderC0025a extends l1.a implements a {

        /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
        /* renamed from: h1.a$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0026a extends l1.b implements a {
            public C0026a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.dynamic.IObjectWrapper");
            }
        }

        public AbstractBinderC0025a() {
            super("com.google.android.gms.dynamic.IObjectWrapper");
        }

        public static a F(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.dynamic.IObjectWrapper");
            if (queryLocalInterface instanceof a) {
                return (a) queryLocalInterface;
            }
            return new C0026a(iBinder);
        }
    }
}
