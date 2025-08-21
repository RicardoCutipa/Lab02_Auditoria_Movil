package x0;

import a1.c0;
import a1.d0;
import a1.e0;
import android.content.Context;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import com.google.android.gms.dynamite.DynamiteModule;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.concurrent.Callable;
import javax.annotation.CheckReturnValue;
/* compiled from: com.google.android.gms:play-services-basement@@17.2.1 */
@CheckReturnValue
/* loaded from: classes.dex */
public final class n {

    /* renamed from: a  reason: collision with root package name */
    public static volatile c0 f4657a;

    /* renamed from: b  reason: collision with root package name */
    public static final Object f4658b = new Object();

    /* renamed from: c  reason: collision with root package name */
    public static Context f4659c;

    /* JADX WARN: Type inference failed for: r9v4, types: [x0.p] */
    public static w a(final String str, final o oVar, final boolean z5, boolean z6) {
        try {
            c0 c0Var = null;
            if (f4657a == null) {
                a1.n.g(f4659c);
                synchronized (f4658b) {
                    if (f4657a == null) {
                        IBinder b6 = DynamiteModule.c(f4659c, DynamiteModule.f437j, "com.google.android.gms.googlecertificates").b("com.google.android.gms.common.GoogleCertificatesImpl");
                        int i6 = e0.f49a;
                        if (b6 != null) {
                            IInterface queryLocalInterface = b6.queryLocalInterface("com.google.android.gms.common.internal.IGoogleCertificatesApi");
                            if (queryLocalInterface instanceof c0) {
                                c0Var = (c0) queryLocalInterface;
                            } else {
                                c0Var = new d0(b6);
                            }
                        }
                        f4657a = c0Var;
                    }
                }
            }
            a1.n.g(f4659c);
            try {
                if (f4657a.A(new u(str, oVar, z5, z6), new h1.b(f4659c.getPackageManager()))) {
                    return w.f4672b;
                }
                return new y(new Callable(z5, str, oVar) { // from class: x0.p

                    /* renamed from: a  reason: collision with root package name */
                    public final boolean f4661a;

                    /* renamed from: b  reason: collision with root package name */
                    public final String f4662b;

                    /* renamed from: c  reason: collision with root package name */
                    public final o f4663c;

                    {
                        this.f4661a = z5;
                        this.f4662b = str;
                        this.f4663c = oVar;
                    }

                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        boolean z7;
                        String str2;
                        MessageDigest messageDigest;
                        boolean z8 = this.f4661a;
                        String str3 = this.f4662b;
                        o oVar2 = this.f4663c;
                        if (!z8 && n.a(str3, oVar2, true, false).f4673a) {
                            z7 = true;
                        } else {
                            z7 = false;
                        }
                        if (z7) {
                            str2 = "debug cert rejected";
                        } else {
                            str2 = "not whitelisted";
                        }
                        Object[] objArr = new Object[5];
                        objArr[0] = str2;
                        objArr[1] = str3;
                        int i7 = 0;
                        while (true) {
                            if (i7 < 2) {
                                try {
                                    messageDigest = MessageDigest.getInstance("SHA-1");
                                } catch (NoSuchAlgorithmException unused) {
                                }
                                if (messageDigest != null) {
                                    break;
                                }
                                i7++;
                            } else {
                                messageDigest = null;
                                break;
                            }
                        }
                        byte[] digest = messageDigest.digest(oVar2.F());
                        char[] cArr = new char[digest.length << 1];
                        int i8 = 0;
                        for (byte b7 : digest) {
                            int i9 = b7 & 255;
                            int i10 = i8 + 1;
                            char[] cArr2 = c1.a.e;
                            cArr[i8] = cArr2[i9 >>> 4];
                            i8 = i10 + 1;
                            cArr[i10] = cArr2[i9 & 15];
                        }
                        objArr[2] = new String(cArr);
                        objArr[3] = Boolean.valueOf(z8);
                        objArr[4] = "12451009.false";
                        return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", objArr);
                    }
                });
            } catch (RemoteException e) {
                return new w(false, e);
            }
        } catch (DynamiteModule.a e6) {
            String valueOf = String.valueOf(e6.getMessage());
            if (valueOf.length() != 0) {
                "module init: ".concat(valueOf);
            }
            return new w(false, e6);
        }
    }
}
