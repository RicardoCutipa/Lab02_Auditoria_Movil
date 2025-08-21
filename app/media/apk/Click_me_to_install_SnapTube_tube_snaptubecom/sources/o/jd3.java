package o;

import android.database.Cursor;
import android.text.TextUtils;
import androidx.fragment.app.FragmentTransaction;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.StringWriter;
import java.io.Writer;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public abstract class jd3 {
    public static void a(Cursor cursor) {
        if (cursor != null) {
            cursor.close();
        }
    }

    public static void b(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    public static void c(InputStream inputStream, Writer writer, String str) {
        if (str == null) {
            str = "utf-8";
        }
        InputStreamReader inputStreamReader = new InputStreamReader(inputStream, str);
        char[] cArr = new char[FragmentTransaction.TRANSIT_EXIT_MASK];
        while (true) {
            int read = inputStreamReader.read(cArr);
            if (-1 != read) {
                writer.write(cArr, 0, read);
            } else {
                return;
            }
        }
    }

    public static String d(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.substring(str.lastIndexOf(".") + 1);
    }

    public static List e(File file) {
        File[] listFiles;
        ArrayList arrayList = new ArrayList();
        if (file != null && file.exists()) {
            if (file.isFile()) {
                String d = d(file.getName());
                if (f(d) || g(d)) {
                    arrayList.add(file);
                }
            } else if (file.isDirectory() && (listFiles = file.listFiles()) != null) {
                for (File file2 : listFiles) {
                    arrayList.addAll(e(file2));
                }
            }
        }
        return arrayList;
    }

    public static boolean f(String str) {
        if (!"mp3".equalsIgnoreCase(str) && !"aac".equalsIgnoreCase(str) && !"m4a".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static boolean g(String str) {
        if (!DownloadInfo.EXT_MP4.equalsIgnoreCase(str) && !"3gp".equalsIgnoreCase(str) && !"wmv".equalsIgnoreCase(str) && !CampaignEx.JSON_KEY_ST_TS.equalsIgnoreCase(str) && !"rmvb".equalsIgnoreCase(str) && !"mov".equalsIgnoreCase(str) && !"m4v".equalsIgnoreCase(str) && !"avi".equalsIgnoreCase(str) && !"m3u8".equalsIgnoreCase(str) && !"3gpp".equalsIgnoreCase(str) && !"3gpp2".equalsIgnoreCase(str) && !"mkv".equalsIgnoreCase(str) && !"flv".equalsIgnoreCase(str) && !"divx".equalsIgnoreCase(str) && !"f4v".equalsIgnoreCase(str) && !"rm".equalsIgnoreCase(str) && !"asf".equalsIgnoreCase(str) && !"ram".equalsIgnoreCase(str) && !"mpg".equalsIgnoreCase(str) && !"v8".equalsIgnoreCase(str) && !"swf".equalsIgnoreCase(str) && !"m2v".equalsIgnoreCase(str) && !"asx".equalsIgnoreCase(str) && !"ra".equalsIgnoreCase(str) && !"ndivx".equalsIgnoreCase(str) && !"xvid".equalsIgnoreCase(str)) {
            return false;
        }
        return true;
    }

    public static byte[] h(InputStream inputStream) {
        ByteArrayOutputStream byteArrayOutputStream;
        Throwable th;
        try {
            byteArrayOutputStream = new ByteArrayOutputStream();
        } catch (Throwable th2) {
            byteArrayOutputStream = null;
            th = th2;
        }
        try {
            byte[] bArr = new byte[FragmentTransaction.TRANSIT_EXIT_MASK];
            while (true) {
                int read = inputStream.read(bArr);
                if (read > 0) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    b(inputStream);
                    b(byteArrayOutputStream);
                    return byteArray;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            b(inputStream);
            b(byteArrayOutputStream);
            throw th;
        }
    }

    public static String i(InputStream inputStream, String str) {
        StringWriter stringWriter = new StringWriter();
        try {
            c(inputStream, stringWriter, str);
            return stringWriter.toString();
        } finally {
            b(inputStream);
            b(stringWriter);
        }
    }
}
