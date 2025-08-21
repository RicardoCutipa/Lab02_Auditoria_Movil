package x;

import android.util.Log;
/* compiled from: Logger.java */
/* loaded from: classes.dex */
public abstract class h {

    /* renamed from: a  reason: collision with root package name */
    public static h f4609a;

    /* compiled from: Logger.java */
    /* loaded from: classes.dex */
    public static class a extends h {

        /* renamed from: b  reason: collision with root package name */
        public int f4610b;

        public a(int i6) {
            this.f4610b = i6;
        }

        @Override // x.h
        public final void c(String str, String str2, Throwable... thArr) {
            if (this.f4610b <= 5) {
                if (thArr.length >= 1) {
                    Log.w(str, str2, thArr[0]);
                } else {
                    Log.w(str, str2);
                }
            }
        }
    }

    public static synchronized h a() {
        h hVar;
        synchronized (h.class) {
            if (f4609a == null) {
                f4609a = new a(3);
            }
            hVar = f4609a;
        }
        return hVar;
    }

    public static String b(String str) {
        int length = str.length();
        StringBuilder sb = new StringBuilder(23);
        sb.append("WM-");
        if (length >= 20) {
            sb.append(str.substring(0, 20));
        } else {
            sb.append(str);
        }
        return sb.toString();
    }

    public abstract void c(String str, String str2, Throwable... thArr);
}
