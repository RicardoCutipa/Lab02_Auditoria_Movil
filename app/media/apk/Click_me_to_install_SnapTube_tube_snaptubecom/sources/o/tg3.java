package o;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.tencent.matrix.lifecycle.supervisor.ProcessToken;
import o.qg3;
/* loaded from: classes4.dex */
public interface tg3 extends IInterface {
    void F(ProcessToken processToken);

    void J(ProcessToken processToken);

    void b(ProcessToken processToken);

    void l(String str);

    String o();

    void r(ProcessToken[] processTokenArr, qg3 qg3Var);

    void v(ProcessToken processToken);

    /* loaded from: classes4.dex */
    public static abstract class a extends Binder implements tg3 {
        public a() {
            attachInterface(this, "com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i, Parcel parcel, Parcel parcel2, int i2) {
            if (i != 1598968902) {
                ProcessToken processToken = null;
                switch (i) {
                    case 1:
                        parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                        r((ProcessToken[]) parcel.createTypedArray(ProcessToken.CREATOR), qg3.a.f0(parcel.readStrongBinder()));
                        parcel2.writeNoException();
                        return true;
                    case 2:
                        parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                        if (parcel.readInt() != 0) {
                            processToken = ProcessToken.CREATOR.createFromParcel(parcel);
                        }
                        J(processToken);
                        parcel2.writeNoException();
                        return true;
                    case 3:
                        parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                        l(parcel.readString());
                        parcel2.writeNoException();
                        return true;
                    case 4:
                        parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                        if (parcel.readInt() != 0) {
                            processToken = ProcessToken.CREATOR.createFromParcel(parcel);
                        }
                        F(processToken);
                        parcel2.writeNoException();
                        return true;
                    case 5:
                        parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                        if (parcel.readInt() != 0) {
                            processToken = ProcessToken.CREATOR.createFromParcel(parcel);
                        }
                        v(processToken);
                        parcel2.writeNoException();
                        return true;
                    case 6:
                        parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                        if (parcel.readInt() != 0) {
                            processToken = ProcessToken.CREATOR.createFromParcel(parcel);
                        }
                        b(processToken);
                        parcel2.writeNoException();
                        return true;
                    case 7:
                        parcel.enforceInterface("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
                        String o2 = o();
                        parcel2.writeNoException();
                        parcel2.writeString(o2);
                        return true;
                    default:
                        return super.onTransact(i, parcel, parcel2, i2);
                }
            }
            parcel2.writeString("com.tencent.matrix.lifecycle.supervisor.ISupervisorProxy");
            return true;
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
