package i2;

import android.content.Context;
import android.content.SharedPreferences;
/* compiled from: HeartBeatInfoStorage.java */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: b  reason: collision with root package name */
    public static d f1897b;

    /* renamed from: a  reason: collision with root package name */
    public final SharedPreferences f1898a;

    public d(Context context) {
        this.f1898a = context.getSharedPreferences("FirebaseAppHeartBeat", 0);
    }

    public final synchronized boolean a(long j6, String str) {
        if (this.f1898a.contains(str)) {
            if (j6 - this.f1898a.getLong(str, -1L) >= 86400000) {
                this.f1898a.edit().putLong(str, j6).apply();
                return true;
            }
            return false;
        }
        this.f1898a.edit().putLong(str, j6).apply();
        return true;
    }
}
