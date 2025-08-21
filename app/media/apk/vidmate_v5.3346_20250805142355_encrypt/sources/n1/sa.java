package n1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import com.bytedance.boost_multidex.Constants;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import h1.a;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public abstract class sa extends e1 implements p7 {
    public sa() {
        super("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    public static p7 asInterface(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface queryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
        if (queryLocalInterface instanceof p7) {
            return (p7) queryLocalInterface;
        }
        return new r9(iBinder);
    }

    @Override // n1.e1
    public final boolean E(int i6, Parcel parcel, Parcel parcel2) {
        boolean z5;
        boolean z6;
        za bbVar;
        boolean z7;
        boolean z8 = false;
        za zaVar = null;
        za zaVar2 = null;
        za zaVar3 = null;
        ab abVar = null;
        ab abVar2 = null;
        ab abVar3 = null;
        za zaVar4 = null;
        za zaVar5 = null;
        za zaVar6 = null;
        za zaVar7 = null;
        za zaVar8 = null;
        za zaVar9 = null;
        fb fbVar = null;
        za zaVar10 = null;
        za zaVar11 = null;
        za zaVar12 = null;
        za zaVar13 = null;
        za zaVar14 = null;
        switch (i6) {
            case 1:
                initialize(a.AbstractBinderC0025a.F(parcel.readStrongBinder()), (hb) q.a(parcel, hb.CREATOR), parcel.readLong());
                break;
            case 2:
                String readString = parcel.readString();
                String readString2 = parcel.readString();
                Bundle bundle = (Bundle) q.a(parcel, Bundle.CREATOR);
                if (parcel.readInt() != 0) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (parcel.readInt() != 0) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                logEvent(readString, readString2, bundle, z5, z6, parcel.readLong());
                break;
            case 3:
                String readString3 = parcel.readString();
                String readString4 = parcel.readString();
                Bundle bundle2 = (Bundle) q.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder = parcel.readStrongBinder();
                if (readStrongBinder != null) {
                    IInterface queryLocalInterface = readStrongBinder.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface instanceof za) {
                        bbVar = (za) queryLocalInterface;
                    } else {
                        bbVar = new bb(readStrongBinder);
                    }
                    zaVar = bbVar;
                }
                logEventAndBundle(readString3, readString4, bundle2, zaVar, parcel.readLong());
                break;
            case 4:
                String readString5 = parcel.readString();
                String readString6 = parcel.readString();
                h1.a F = a.AbstractBinderC0025a.F(parcel.readStrongBinder());
                ClassLoader classLoader = q.f3001a;
                if (parcel.readInt() != 0) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                setUserProperty(readString5, readString6, F, z7, parcel.readLong());
                break;
            case 5:
                String readString7 = parcel.readString();
                String readString8 = parcel.readString();
                ClassLoader classLoader2 = q.f3001a;
                if (parcel.readInt() != 0) {
                    z8 = true;
                }
                IBinder readStrongBinder2 = parcel.readStrongBinder();
                if (readStrongBinder2 != null) {
                    IInterface queryLocalInterface2 = readStrongBinder2.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface2 instanceof za) {
                        zaVar14 = (za) queryLocalInterface2;
                    } else {
                        zaVar14 = new bb(readStrongBinder2);
                    }
                }
                getUserProperties(readString7, readString8, z8, zaVar14);
                break;
            case 6:
                String readString9 = parcel.readString();
                IBinder readStrongBinder3 = parcel.readStrongBinder();
                if (readStrongBinder3 != null) {
                    IInterface queryLocalInterface3 = readStrongBinder3.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface3 instanceof za) {
                        zaVar13 = (za) queryLocalInterface3;
                    } else {
                        zaVar13 = new bb(readStrongBinder3);
                    }
                }
                getMaxUserProperties(readString9, zaVar13);
                break;
            case 7:
                setUserId(parcel.readString(), parcel.readLong());
                break;
            case 8:
                setConditionalUserProperty((Bundle) q.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 9:
                clearConditionalUserProperty(parcel.readString(), parcel.readString(), (Bundle) q.a(parcel, Bundle.CREATOR));
                break;
            case 10:
                String readString10 = parcel.readString();
                String readString11 = parcel.readString();
                IBinder readStrongBinder4 = parcel.readStrongBinder();
                if (readStrongBinder4 != null) {
                    IInterface queryLocalInterface4 = readStrongBinder4.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface4 instanceof za) {
                        zaVar12 = (za) queryLocalInterface4;
                    } else {
                        zaVar12 = new bb(readStrongBinder4);
                    }
                }
                getConditionalUserProperties(readString10, readString11, zaVar12);
                break;
            case 11:
                ClassLoader classLoader3 = q.f3001a;
                if (parcel.readInt() != 0) {
                    z8 = true;
                }
                setMeasurementEnabled(z8, parcel.readLong());
                break;
            case 12:
                resetAnalyticsData(parcel.readLong());
                break;
            case ModuleDescriptor.MODULE_VERSION /* 13 */:
                setMinimumSessionDuration(parcel.readLong());
                break;
            case Constants.MIN_SDK_VERSION /* 14 */:
                setSessionTimeoutDuration(parcel.readLong());
                break;
            case 15:
                setCurrentScreen(a.AbstractBinderC0025a.F(parcel.readStrongBinder()), parcel.readString(), parcel.readString(), parcel.readLong());
                break;
            case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                IBinder readStrongBinder5 = parcel.readStrongBinder();
                if (readStrongBinder5 != null) {
                    IInterface queryLocalInterface5 = readStrongBinder5.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface5 instanceof za) {
                        zaVar11 = (za) queryLocalInterface5;
                    } else {
                        zaVar11 = new bb(readStrongBinder5);
                    }
                }
                getCurrentScreenName(zaVar11);
                break;
            case 17:
                IBinder readStrongBinder6 = parcel.readStrongBinder();
                if (readStrongBinder6 != null) {
                    IInterface queryLocalInterface6 = readStrongBinder6.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface6 instanceof za) {
                        zaVar10 = (za) queryLocalInterface6;
                    } else {
                        zaVar10 = new bb(readStrongBinder6);
                    }
                }
                getCurrentScreenClass(zaVar10);
                break;
            case 18:
                IBinder readStrongBinder7 = parcel.readStrongBinder();
                if (readStrongBinder7 != null) {
                    IInterface queryLocalInterface7 = readStrongBinder7.queryLocalInterface("com.google.android.gms.measurement.api.internal.IStringProvider");
                    if (queryLocalInterface7 instanceof fb) {
                        fbVar = (fb) queryLocalInterface7;
                    } else {
                        fbVar = new eb(readStrongBinder7);
                    }
                }
                setInstanceIdProvider(fbVar);
                break;
            case 19:
                IBinder readStrongBinder8 = parcel.readStrongBinder();
                if (readStrongBinder8 != null) {
                    IInterface queryLocalInterface8 = readStrongBinder8.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface8 instanceof za) {
                        zaVar9 = (za) queryLocalInterface8;
                    } else {
                        zaVar9 = new bb(readStrongBinder8);
                    }
                }
                getCachedAppInstanceId(zaVar9);
                break;
            case 20:
                IBinder readStrongBinder9 = parcel.readStrongBinder();
                if (readStrongBinder9 != null) {
                    IInterface queryLocalInterface9 = readStrongBinder9.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface9 instanceof za) {
                        zaVar8 = (za) queryLocalInterface9;
                    } else {
                        zaVar8 = new bb(readStrongBinder9);
                    }
                }
                getAppInstanceId(zaVar8);
                break;
            case 21:
                IBinder readStrongBinder10 = parcel.readStrongBinder();
                if (readStrongBinder10 != null) {
                    IInterface queryLocalInterface10 = readStrongBinder10.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface10 instanceof za) {
                        zaVar7 = (za) queryLocalInterface10;
                    } else {
                        zaVar7 = new bb(readStrongBinder10);
                    }
                }
                getGmpAppId(zaVar7);
                break;
            case Constants.ENDHDR /* 22 */:
                IBinder readStrongBinder11 = parcel.readStrongBinder();
                if (readStrongBinder11 != null) {
                    IInterface queryLocalInterface11 = readStrongBinder11.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface11 instanceof za) {
                        zaVar6 = (za) queryLocalInterface11;
                    } else {
                        zaVar6 = new bb(readStrongBinder11);
                    }
                }
                generateEventId(zaVar6);
                break;
            case 23:
                beginAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 24:
                endAdUnitExposure(parcel.readString(), parcel.readLong());
                break;
            case 25:
                onActivityStarted(a.AbstractBinderC0025a.F(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 26:
                onActivityStopped(a.AbstractBinderC0025a.F(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 27:
                onActivityCreated(a.AbstractBinderC0025a.F(parcel.readStrongBinder()), (Bundle) q.a(parcel, Bundle.CREATOR), parcel.readLong());
                break;
            case 28:
                onActivityDestroyed(a.AbstractBinderC0025a.F(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 29:
                onActivityPaused(a.AbstractBinderC0025a.F(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 30:
                onActivityResumed(a.AbstractBinderC0025a.F(parcel.readStrongBinder()), parcel.readLong());
                break;
            case 31:
                h1.a F2 = a.AbstractBinderC0025a.F(parcel.readStrongBinder());
                IBinder readStrongBinder12 = parcel.readStrongBinder();
                if (readStrongBinder12 != null) {
                    IInterface queryLocalInterface12 = readStrongBinder12.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface12 instanceof za) {
                        zaVar5 = (za) queryLocalInterface12;
                    } else {
                        zaVar5 = new bb(readStrongBinder12);
                    }
                }
                onActivitySaveInstanceState(F2, zaVar5, parcel.readLong());
                break;
            case CommonUtils.DEVICE_STATE_COMPROMISEDLIBRARIES /* 32 */:
                Bundle bundle3 = (Bundle) q.a(parcel, Bundle.CREATOR);
                IBinder readStrongBinder13 = parcel.readStrongBinder();
                if (readStrongBinder13 != null) {
                    IInterface queryLocalInterface13 = readStrongBinder13.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface13 instanceof za) {
                        zaVar4 = (za) queryLocalInterface13;
                    } else {
                        zaVar4 = new bb(readStrongBinder13);
                    }
                }
                performAction(bundle3, zaVar4, parcel.readLong());
                break;
            case 33:
                logHealthData(parcel.readInt(), parcel.readString(), a.AbstractBinderC0025a.F(parcel.readStrongBinder()), a.AbstractBinderC0025a.F(parcel.readStrongBinder()), a.AbstractBinderC0025a.F(parcel.readStrongBinder()));
                break;
            case 34:
                IBinder readStrongBinder14 = parcel.readStrongBinder();
                if (readStrongBinder14 != null) {
                    IInterface queryLocalInterface14 = readStrongBinder14.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    if (queryLocalInterface14 instanceof ab) {
                        abVar3 = (ab) queryLocalInterface14;
                    } else {
                        abVar3 = new cb(readStrongBinder14);
                    }
                }
                setEventInterceptor(abVar3);
                break;
            case 35:
                IBinder readStrongBinder15 = parcel.readStrongBinder();
                if (readStrongBinder15 != null) {
                    IInterface queryLocalInterface15 = readStrongBinder15.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    if (queryLocalInterface15 instanceof ab) {
                        abVar2 = (ab) queryLocalInterface15;
                    } else {
                        abVar2 = new cb(readStrongBinder15);
                    }
                }
                registerOnMeasurementEventListener(abVar2);
                break;
            case 36:
                IBinder readStrongBinder16 = parcel.readStrongBinder();
                if (readStrongBinder16 != null) {
                    IInterface queryLocalInterface16 = readStrongBinder16.queryLocalInterface("com.google.android.gms.measurement.api.internal.IEventHandlerProxy");
                    if (queryLocalInterface16 instanceof ab) {
                        abVar = (ab) queryLocalInterface16;
                    } else {
                        abVar = new cb(readStrongBinder16);
                    }
                }
                unregisterOnMeasurementEventListener(abVar);
                break;
            case 37:
                initForTests(parcel.readHashMap(q.f3001a));
                break;
            case 38:
                IBinder readStrongBinder17 = parcel.readStrongBinder();
                if (readStrongBinder17 != null) {
                    IInterface queryLocalInterface17 = readStrongBinder17.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface17 instanceof za) {
                        zaVar3 = (za) queryLocalInterface17;
                    } else {
                        zaVar3 = new bb(readStrongBinder17);
                    }
                }
                getTestFlag(zaVar3, parcel.readInt());
                break;
            case 39:
                ClassLoader classLoader4 = q.f3001a;
                if (parcel.readInt() != 0) {
                    z8 = true;
                }
                setDataCollectionEnabled(z8);
                break;
            case 40:
                IBinder readStrongBinder18 = parcel.readStrongBinder();
                if (readStrongBinder18 != null) {
                    IInterface queryLocalInterface18 = readStrongBinder18.queryLocalInterface("com.google.android.gms.measurement.api.internal.IBundleReceiver");
                    if (queryLocalInterface18 instanceof za) {
                        zaVar2 = (za) queryLocalInterface18;
                    } else {
                        zaVar2 = new bb(readStrongBinder18);
                    }
                }
                isDataCollectionEnabled(zaVar2);
                break;
            case 41:
            default:
                return false;
            case 42:
                setDefaultEventParameters((Bundle) q.a(parcel, Bundle.CREATOR));
                break;
        }
        parcel2.writeNoException();
        return true;
    }
}
