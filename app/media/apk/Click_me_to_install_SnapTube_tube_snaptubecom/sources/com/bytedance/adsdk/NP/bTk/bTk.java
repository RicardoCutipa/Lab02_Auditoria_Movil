package com.bytedance.adsdk.NP.bTk;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.os.Build;
import android.provider.Settings;
import com.bytedance.adsdk.NP.EW.EW.phC;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
/* loaded from: classes.dex */
public final class bTk {
    private static final ThreadLocal<PathMeasure> EW = new ThreadLocal<PathMeasure>() { // from class: com.bytedance.adsdk.NP.bTk.bTk.1
        @Override // java.lang.ThreadLocal
        /* renamed from: EW */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    };
    private static final ThreadLocal<Path> NP = new ThreadLocal<Path>() { // from class: com.bytedance.adsdk.NP.bTk.bTk.2
        @Override // java.lang.ThreadLocal
        /* renamed from: EW */
        public Path initialValue() {
            return new Path();
        }
    };
    private static final ThreadLocal<Path> lc = new ThreadLocal<Path>() { // from class: com.bytedance.adsdk.NP.bTk.bTk.3
        @Override // java.lang.ThreadLocal
        /* renamed from: EW */
        public Path initialValue() {
            return new Path();
        }
    };
    private static final ThreadLocal<float[]> Zd = new ThreadLocal<float[]>() { // from class: com.bytedance.adsdk.NP.bTk.bTk.4
        @Override // java.lang.ThreadLocal
        /* renamed from: EW */
        public float[] initialValue() {
            return new float[4];
        }
    };
    private static final float oA = (float) (Math.sqrt(2.0d) / 2.0d);

    public static int EW(float f, float f2, float f3, float f4) {
        int i = f != 0.0f ? (int) (f * 527.0f) : 17;
        if (f2 != 0.0f) {
            i = (int) (i * 31 * f2);
        }
        if (f3 != 0.0f) {
            i = (int) (i * 31 * f3);
        }
        return f4 != 0.0f ? (int) (i * 31 * f4) : i;
    }

    public static boolean NP(Matrix matrix) {
        float[] fArr = Zd.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        if (fArr[0] != fArr[2] && fArr[1] != fArr[3]) {
            return false;
        }
        return true;
    }

    public static boolean EW(int i, int i2, int i3, int i4, int i5, int i6) {
        if (i < i4) {
            return false;
        }
        if (i > i4) {
            return true;
        }
        if (i2 < i5) {
            return false;
        }
        return i2 > i5 || i3 >= i6;
    }

    public static Path EW(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 != null && pointF4 != null && (pointF3.length() != 0.0f || pointF4.length() != 0.0f)) {
            float f = pointF.x;
            float f2 = pointF2.x;
            float f3 = pointF2.y;
            path.cubicTo(pointF3.x + f, pointF.y + pointF3.y, f2 + pointF4.x, f3 + pointF4.y, f2, f3);
        } else {
            path.lineTo(pointF2.x, pointF2.y);
        }
        return path;
    }

    public static void EW(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception unused) {
            }
        }
    }

    public static float EW(Matrix matrix) {
        float[] fArr = Zd.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f = oA;
        fArr[2] = f;
        fArr[3] = f;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    public static void EW(Path path, phC phc) {
        if (phc == null || phc.bTk()) {
            return;
        }
        EW(path, ((com.bytedance.adsdk.NP.EW.NP.Zd) phc.lc()).seu() / 100.0f, ((com.bytedance.adsdk.NP.EW.NP.Zd) phc.Zd()).seu() / 100.0f, ((com.bytedance.adsdk.NP.EW.NP.Zd) phc.oA()).seu() / 360.0f);
    }

    public static void EW(Path path, float f, float f2, float f3) {
        com.bytedance.adsdk.NP.oA.EW("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = EW.get();
        Path path2 = NP.get();
        Path path3 = lc.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f == 1.0f && f2 == 0.0f) {
            com.bytedance.adsdk.NP.oA.NP("applyTrimPathIfNeeded");
        } else if (length >= 1.0f && Math.abs((f2 - f) - 1.0f) >= 0.01d) {
            float f4 = f * length;
            float f5 = f2 * length;
            float f6 = f3 * length;
            float min = Math.min(f4, f5) + f6;
            float max = Math.max(f4, f5) + f6;
            if (min >= length && max >= length) {
                min = oA.EW(min, length);
                max = oA.EW(max, length);
            }
            if (min < 0.0f) {
                min = oA.EW(min, length);
            }
            if (max < 0.0f) {
                max = oA.EW(max, length);
            }
            int i = (min > max ? 1 : (min == max ? 0 : -1));
            if (i == 0) {
                path.reset();
                com.bytedance.adsdk.NP.oA.NP("applyTrimPathIfNeeded");
                return;
            }
            if (i >= 0) {
                min -= length;
            }
            path2.reset();
            pathMeasure.getSegment(min, max, path2, true);
            if (max > length) {
                path3.reset();
                pathMeasure.getSegment(0.0f, max % length, path3, true);
                path2.addPath(path3);
            } else if (min < 0.0f) {
                path3.reset();
                pathMeasure.getSegment(min + length, length, path3, true);
                path2.addPath(path3);
            }
            path.set(path2);
            com.bytedance.adsdk.NP.oA.NP("applyTrimPathIfNeeded");
        } else {
            com.bytedance.adsdk.NP.oA.NP("applyTrimPathIfNeeded");
        }
    }

    public static float EW() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    public static float EW(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    public static Bitmap EW(Bitmap bitmap, int i, int i2) {
        if (bitmap.getWidth() == i && bitmap.getHeight() == i2) {
            return bitmap;
        }
        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap, i, i2, true);
        bitmap.recycle();
        return createScaledBitmap;
    }

    public static boolean EW(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    public static void EW(Canvas canvas, RectF rectF, Paint paint) {
        EW(canvas, rectF, paint, 31);
    }

    public static void EW(Canvas canvas, RectF rectF, Paint paint, int i) {
        com.bytedance.adsdk.NP.oA.EW("Utils#saveLayer");
        if (Build.VERSION.SDK_INT < 23) {
            canvas.saveLayer(rectF, paint, i);
        } else {
            canvas.saveLayer(rectF, paint);
        }
        com.bytedance.adsdk.NP.oA.NP("Utils#saveLayer");
    }
}
