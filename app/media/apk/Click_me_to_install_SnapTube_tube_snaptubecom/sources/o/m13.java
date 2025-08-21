package o;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.util.Log;
import androidx.annotation.VisibleForTesting;
import java.io.File;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public final class m13 {
    public static final boolean g;
    public static final boolean h;
    public static final File i;
    public static volatile m13 j;
    public static volatile int k;
    public final int b;
    public final int c;
    public int d;
    public boolean e = true;
    public final AtomicBoolean f = new AtomicBoolean(false);
    public final boolean a = f();

    static {
        boolean z;
        int i2 = Build.VERSION.SDK_INT;
        boolean z2 = false;
        if (i2 < 29) {
            z = true;
        } else {
            z = false;
        }
        g = z;
        if (i2 >= 26) {
            z2 = true;
        }
        h = z2;
        i = new File("/proc/self/fd");
        k = -1;
    }

    @VisibleForTesting
    public m13() {
        if (Build.VERSION.SDK_INT >= 28) {
            this.b = 20000;
            this.c = 0;
            return;
        }
        this.b = 700;
        this.c = 128;
    }

    public static m13 b() {
        if (j == null) {
            synchronized (m13.class) {
                try {
                    if (j == null) {
                        j = new m13();
                    }
                } finally {
                }
            }
        }
        return j;
    }

    public static boolean f() {
        if (!g() && !h()) {
            return true;
        }
        return false;
    }

    public static boolean g() {
        if (Build.VERSION.SDK_INT != 26) {
            return false;
        }
        for (String str : Arrays.asList("SC-04J", "SM-N935", "SM-J720", "SM-G570F", "SM-G570M", "SM-G960", "SM-G965", "SM-G935", "SM-G930", "SM-A520", "SM-A720F", "moto e5", "moto e5 play", "moto e5 plus", "moto e5 cruise", "moto g(6) forge", "moto g(6) play")) {
            if (Build.MODEL.startsWith(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean h() {
        if (Build.VERSION.SDK_INT != 27) {
            return false;
        }
        return Arrays.asList("LG-M250", "LG-M320", "LG-Q710AL", "LG-Q710PL", "LGM-K121K", "LGM-K121L", "LGM-K121S", "LGM-X320K", "LGM-X320L", "LGM-X320S", "LGM-X401L", "LGM-X401S", "LM-Q610.FG", "LM-Q610.FGN", "LM-Q617.FG", "LM-Q617.FGN", "LM-Q710.FG", "LM-Q710.FGN", "LM-X220PM", "LM-X220QMA", "LM-X410PM").contains(Build.MODEL);
    }

    public final boolean a() {
        if (g && !this.f.get()) {
            return true;
        }
        return false;
    }

    public final int c() {
        if (k != -1) {
            return k;
        }
        return this.b;
    }

    public final synchronized boolean d() {
        try {
            boolean z = true;
            int i2 = this.d + 1;
            this.d = i2;
            if (i2 >= 50) {
                this.d = 0;
                int length = i.list().length;
                long c = c();
                if (length >= c) {
                    z = false;
                }
                this.e = z;
                if (!z && Log.isLoggable("Downsampler", 5)) {
                    Log.w("Downsampler", "Excluding HARDWARE bitmap config because we're over the file descriptor limit, file descriptors " + length + ", limit " + c);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.e;
    }

    public boolean e(int i2, int i3, boolean z, boolean z2) {
        if (!z) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by caller");
            }
            return false;
        } else if (!this.a) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by device model");
            }
            return false;
        } else if (!h) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by sdk");
            }
            return false;
        } else if (a()) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed by app state");
            }
            return false;
        } else if (z2) {
            if (Log.isLoggable("HardwareConfig", 2)) {
                Log.v("HardwareConfig", "Hardware config disallowed because exif orientation is required");
            }
            return false;
        } else {
            int i4 = this.c;
            if (i2 < i4) {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because width is too small");
                }
                return false;
            } else if (i3 < i4) {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because height is too small");
                }
                return false;
            } else if (!d()) {
                if (Log.isLoggable("HardwareConfig", 2)) {
                    Log.v("HardwareConfig", "Hardware config disallowed because there are insufficient FDs");
                }
                return false;
            } else {
                return true;
            }
        }
    }

    public boolean i(int i2, int i3, BitmapFactory.Options options, boolean z, boolean z2) {
        Bitmap.Config config;
        boolean e = e(i2, i3, z, z2);
        if (e) {
            config = Bitmap.Config.HARDWARE;
            options.inPreferredConfig = config;
            options.inMutable = false;
        }
        return e;
    }
}
