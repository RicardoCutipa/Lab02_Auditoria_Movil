package n1;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class r9 extends a implements p7 {
    public r9(IBinder iBinder) {
        super(iBinder, "com.google.android.gms.measurement.api.internal.IAppMeasurementDynamiteService");
    }

    @Override // n1.p7
    public final void beginAdUnitExposure(String str, long j6) {
        Parcel E = E();
        E.writeString(str);
        E.writeLong(j6);
        G(E, 23);
    }

    @Override // n1.p7
    public final void clearConditionalUserProperty(String str, String str2, Bundle bundle) {
        Parcel E = E();
        E.writeString(str);
        E.writeString(str2);
        q.c(E, bundle);
        G(E, 9);
    }

    @Override // n1.p7
    public final void endAdUnitExposure(String str, long j6) {
        Parcel E = E();
        E.writeString(str);
        E.writeLong(j6);
        G(E, 24);
    }

    @Override // n1.p7
    public final void generateEventId(za zaVar) {
        Parcel E = E();
        q.b(E, zaVar);
        G(E, 22);
    }

    @Override // n1.p7
    public final void getCachedAppInstanceId(za zaVar) {
        Parcel E = E();
        q.b(E, zaVar);
        G(E, 19);
    }

    @Override // n1.p7
    public final void getConditionalUserProperties(String str, String str2, za zaVar) {
        Parcel E = E();
        E.writeString(str);
        E.writeString(str2);
        q.b(E, zaVar);
        G(E, 10);
    }

    @Override // n1.p7
    public final void getCurrentScreenClass(za zaVar) {
        Parcel E = E();
        q.b(E, zaVar);
        G(E, 17);
    }

    @Override // n1.p7
    public final void getCurrentScreenName(za zaVar) {
        Parcel E = E();
        q.b(E, zaVar);
        G(E, 16);
    }

    @Override // n1.p7
    public final void getGmpAppId(za zaVar) {
        Parcel E = E();
        q.b(E, zaVar);
        G(E, 21);
    }

    @Override // n1.p7
    public final void getMaxUserProperties(String str, za zaVar) {
        Parcel E = E();
        E.writeString(str);
        q.b(E, zaVar);
        G(E, 6);
    }

    @Override // n1.p7
    public final void getUserProperties(String str, String str2, boolean z5, za zaVar) {
        Parcel E = E();
        E.writeString(str);
        E.writeString(str2);
        ClassLoader classLoader = q.f3001a;
        E.writeInt(z5 ? 1 : 0);
        q.b(E, zaVar);
        G(E, 5);
    }

    @Override // n1.p7
    public final void initialize(h1.a aVar, hb hbVar, long j6) {
        Parcel E = E();
        q.b(E, aVar);
        q.c(E, hbVar);
        E.writeLong(j6);
        G(E, 1);
    }

    @Override // n1.p7
    public final void logEvent(String str, String str2, Bundle bundle, boolean z5, boolean z6, long j6) {
        Parcel E = E();
        E.writeString(str);
        E.writeString(str2);
        q.c(E, bundle);
        E.writeInt(z5 ? 1 : 0);
        E.writeInt(z6 ? 1 : 0);
        E.writeLong(j6);
        G(E, 2);
    }

    @Override // n1.p7
    public final void logHealthData(int i6, String str, h1.a aVar, h1.a aVar2, h1.a aVar3) {
        Parcel E = E();
        E.writeInt(i6);
        E.writeString(str);
        q.b(E, aVar);
        q.b(E, aVar2);
        q.b(E, aVar3);
        G(E, 33);
    }

    @Override // n1.p7
    public final void onActivityCreated(h1.a aVar, Bundle bundle, long j6) {
        Parcel E = E();
        q.b(E, aVar);
        q.c(E, bundle);
        E.writeLong(j6);
        G(E, 27);
    }

    @Override // n1.p7
    public final void onActivityDestroyed(h1.a aVar, long j6) {
        Parcel E = E();
        q.b(E, aVar);
        E.writeLong(j6);
        G(E, 28);
    }

    @Override // n1.p7
    public final void onActivityPaused(h1.a aVar, long j6) {
        Parcel E = E();
        q.b(E, aVar);
        E.writeLong(j6);
        G(E, 29);
    }

    @Override // n1.p7
    public final void onActivityResumed(h1.a aVar, long j6) {
        Parcel E = E();
        q.b(E, aVar);
        E.writeLong(j6);
        G(E, 30);
    }

    @Override // n1.p7
    public final void onActivitySaveInstanceState(h1.a aVar, za zaVar, long j6) {
        Parcel E = E();
        q.b(E, aVar);
        q.b(E, zaVar);
        E.writeLong(j6);
        G(E, 31);
    }

    @Override // n1.p7
    public final void onActivityStarted(h1.a aVar, long j6) {
        Parcel E = E();
        q.b(E, aVar);
        E.writeLong(j6);
        G(E, 25);
    }

    @Override // n1.p7
    public final void onActivityStopped(h1.a aVar, long j6) {
        Parcel E = E();
        q.b(E, aVar);
        E.writeLong(j6);
        G(E, 26);
    }

    @Override // n1.p7
    public final void registerOnMeasurementEventListener(ab abVar) {
        Parcel E = E();
        q.b(E, abVar);
        G(E, 35);
    }

    @Override // n1.p7
    public final void setConditionalUserProperty(Bundle bundle, long j6) {
        Parcel E = E();
        q.c(E, bundle);
        E.writeLong(j6);
        G(E, 8);
    }

    @Override // n1.p7
    public final void setCurrentScreen(h1.a aVar, String str, String str2, long j6) {
        Parcel E = E();
        q.b(E, aVar);
        E.writeString(str);
        E.writeString(str2);
        E.writeLong(j6);
        G(E, 15);
    }

    @Override // n1.p7
    public final void setDataCollectionEnabled(boolean z5) {
        Parcel E = E();
        ClassLoader classLoader = q.f3001a;
        E.writeInt(z5 ? 1 : 0);
        G(E, 39);
    }

    @Override // n1.p7
    public final void setUserProperty(String str, String str2, h1.a aVar, boolean z5, long j6) {
        Parcel E = E();
        E.writeString(str);
        E.writeString(str2);
        q.b(E, aVar);
        E.writeInt(z5 ? 1 : 0);
        E.writeLong(j6);
        G(E, 4);
    }
}
