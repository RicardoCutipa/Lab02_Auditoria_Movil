package a1;

import android.accounts.Account;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
/* loaded from: classes.dex */
public interface h extends IInterface {

    /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
    /* loaded from: classes.dex */
    public static abstract class a extends l1.a implements h {

        /* renamed from: a  reason: collision with root package name */
        public static final /* synthetic */ int f62a = 0;

        /* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
        /* renamed from: a1.h$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static class C0001a extends l1.b implements h {
            public C0001a(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.common.internal.IAccountAccessor");
            }

            @Override // a1.h
            public final Account g() {
                Parcel F = F(E(), 2);
                Account account = (Account) l1.c.a(F, Account.CREATOR);
                F.recycle();
                return account;
            }
        }
    }

    Account g();
}
