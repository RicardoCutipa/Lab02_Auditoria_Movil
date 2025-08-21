package com.snaptube.taskManager;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import o.zb6;
/* loaded from: classes4.dex */
public class M4ANativeLib {
    private static final String LIB_NAME = "mp3cvt";
    private static final String TAG = "M4ANativeLib";
    private static boolean supported = false;

    static {
        try {
            zb6.a(PhoenixApplication.y(), LIB_NAME);
            supported = true;
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private static native long convertDASH2MPEG(String str, String str2);

    public static boolean convertDASHM4A(String str, String str2) {
        if (!isSupported() || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || str.equals(str2)) {
            return false;
        }
        if (!isDashFormat(str)) {
            ProductionEnv.d(TAG, String.format("[convertDASHM4A] file is not dash format: %s", str));
            return true;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            long convertDASH2MPEG = convertDASH2MPEG(str, str2);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            String str3 = TAG;
            ProductionEnv.d(str3, "[convertDASHM4A] errorCode = " + convertDASH2MPEG);
            ProductionEnv.d(str3, String.format("[convertDASHM4A] timeUsed = %d ms", Long.valueOf(currentTimeMillis2)));
            if (convertDASH2MPEG == 0) {
                return true;
            }
            return false;
        } catch (Throwable th) {
            th.printStackTrace();
            return false;
        }
    }

    public static Bitmap createBitmap(byte[] bArr) {
        return BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
    }

    public static byte[] getBitmapByteArray(Bitmap bitmap) {
        byte[] bArr = null;
        if (bitmap == null) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        if (bitmap.compress(Bitmap.CompressFormat.JPEG, 25, byteArrayOutputStream)) {
            bArr = byteArrayOutputStream.toByteArray();
        }
        try {
            byteArrayOutputStream.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return bArr;
    }

    public static native boolean isDashFormat(String str);

    public static boolean isSupported() {
        return supported;
    }

    public static MediaMetadataCompat loadM4aMetadata(String str) {
        boolean z;
        if (!isSupported() || TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            MediaMetadataCompat.Builder readM4aMetadata = readM4aMetadata(str);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            String str2 = TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("[loadM4aMetadata] success = ");
            if (readM4aMetadata != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ProductionEnv.d(str2, sb.toString());
            ProductionEnv.d(str2, String.format("[loadM4aMetadata] timeUsed = %d ms", Long.valueOf(currentTimeMillis2)));
            if (readM4aMetadata == null) {
                return null;
            }
            return readM4aMetadata.build();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    public static MediaMetadataCompat loadM4aMetadataByFd(int i) {
        boolean z;
        if (!isSupported()) {
            return null;
        }
        try {
            long currentTimeMillis = System.currentTimeMillis();
            MediaMetadataCompat.Builder readM4aMetadataByFD = readM4aMetadataByFD(i);
            long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
            String str = TAG;
            StringBuilder sb = new StringBuilder();
            sb.append("[loadM4aMetadata] success = ");
            if (readM4aMetadataByFD != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            ProductionEnv.d(str, sb.toString());
            ProductionEnv.d(str, String.format("[loadM4aMetadata] timeUsed = %d ms", Long.valueOf(currentTimeMillis2)));
            if (readM4aMetadataByFD == null) {
                return null;
            }
            return readM4aMetadataByFD.build();
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private static native MediaMetadataCompat.Builder readM4aMetadata(String str);

    private static native MediaMetadataCompat.Builder readM4aMetadataByFD(int i);

    public static boolean storeM4aMetadata(String str, MediaMetadataCompat mediaMetadataCompat) {
        if (!TextUtils.isEmpty(str) && mediaMetadataCompat != null) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                boolean writeM4aMetadata = writeM4aMetadata(str, mediaMetadataCompat);
                String str2 = TAG;
                ProductionEnv.d(str2, "[storeM4aMetadata] success = " + writeM4aMetadata);
                ProductionEnv.d(str2, String.format("[storeM4aMetadata] timeUsed = %d ms", Long.valueOf(System.currentTimeMillis() - currentTimeMillis)));
                return writeM4aMetadata;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    public static boolean storeM4aMetadataByFD(int i, MediaMetadataCompat mediaMetadataCompat) {
        if (i >= 0 && mediaMetadataCompat != null) {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                boolean writeM4aMetadataByFD = writeM4aMetadataByFD(i, mediaMetadataCompat);
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                String str = TAG;
                ProductionEnv.d(str, "[storeM4aMetadata] success = " + writeM4aMetadataByFD);
                ProductionEnv.d(str, String.format("[storeM4aMetadata] timeUsed = %d ms", Long.valueOf(currentTimeMillis2)));
                return writeM4aMetadataByFD;
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }
        return false;
    }

    private static native boolean writeM4aMetadata(String str, MediaMetadataCompat mediaMetadataCompat);

    private static native boolean writeM4aMetadataByFD(int i, MediaMetadataCompat mediaMetadataCompat);
}
