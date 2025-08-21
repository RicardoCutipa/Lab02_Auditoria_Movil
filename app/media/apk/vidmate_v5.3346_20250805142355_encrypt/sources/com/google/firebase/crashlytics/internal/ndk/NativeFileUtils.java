package com.google.firebase.crashlytics.internal.ndk;

import android.content.Context;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
/* loaded from: classes.dex */
public final class NativeFileUtils {
    public NativeFileUtils() {
        throw null;
    }

    public static byte[] binaryImagesJsonFromMapsFile(File file, Context context) {
        if (file != null && file.exists()) {
            BufferedReader bufferedReader = null;
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new FileReader(file));
                try {
                    byte[] a6 = new BinaryImagesConverter(context, new Sha1FileIdStrategy()).a(bufferedReader2);
                    CommonUtils.closeQuietly(bufferedReader2);
                    return a6;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = bufferedReader2;
                    CommonUtils.closeQuietly(bufferedReader);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } else {
            return new byte[0];
        }
    }
}
