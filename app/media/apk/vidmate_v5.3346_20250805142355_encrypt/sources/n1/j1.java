package n1;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.StrictMode;
import android.util.Log;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Map;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class j1 {
    public static t1<k1> a(Context context) {
        boolean z5;
        boolean z6;
        t1 t1Var;
        String str;
        String str2 = Build.TYPE;
        String str3 = Build.TAGS;
        String str4 = Build.HARDWARE;
        if ((!str2.equals("eng") && !str2.equals("userdebug")) || ((!str4.equals("goldfish") && !str4.equals("ranchu") && !str4.equals("robolectric")) || (!str3.contains("dev-keys") && !str3.contains("test-keys")))) {
            z5 = false;
        } else {
            z5 = true;
        }
        if (!z5) {
            return s1.f3055a;
        }
        int i6 = b1.f2746a;
        if (Build.VERSION.SDK_INT >= 24) {
            z6 = true;
        } else {
            z6 = false;
        }
        if (z6 && !context.isDeviceProtectedStorage()) {
            context = context.createDeviceProtectedStorageContext();
        }
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        try {
            StrictMode.allowThreadDiskWrites();
            try {
                File file = new File(context.getDir("phenotype_hermetic", 0), "overrides.txt");
                if (file.exists()) {
                    t1Var = new u1(file);
                } else {
                    t1Var = s1.f3055a;
                }
            } catch (RuntimeException unused) {
                t1Var = s1.f3055a;
            }
            if (t1Var.a()) {
                try {
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream((File) t1Var.b())));
                    HashMap hashMap = new HashMap();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            String[] split = readLine.split(" ", 3);
                            if (split.length != 3) {
                                if (readLine.length() != 0) {
                                    str = "Invalid: ".concat(readLine);
                                } else {
                                    str = new String("Invalid: ");
                                }
                                Log.e("HermeticFileOverrides", str);
                            } else {
                                String str5 = split[0];
                                String decode = Uri.decode(split[1]);
                                String decode2 = Uri.decode(split[2]);
                                if (!hashMap.containsKey(str5)) {
                                    hashMap.put(str5, new HashMap());
                                }
                                ((Map) hashMap.get(str5)).put(decode, decode2);
                            }
                        } else {
                            k1 k1Var = new k1(hashMap);
                            bufferedReader.close();
                            return new u1(k1Var);
                        }
                    }
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            } else {
                return s1.f3055a;
            }
        } finally {
            StrictMode.setThreadPolicy(allowThreadDiskReads);
        }
    }
}
