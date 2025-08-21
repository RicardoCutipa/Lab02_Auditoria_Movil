package net.pubnative.mediation.utils;

import com.snaptube.util.ProductionEnv;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
/* loaded from: classes5.dex */
public class PubnativeStringUtils {
    private static String TAG = "PubnativeStringUtils";

    public static String readStringFromInputStream(InputStream inputStream) {
        String str;
        StringBuilder sb;
        ProductionEnv.v(TAG, "readStringFromInputStream(InputStream)");
        StringBuilder sb2 = new StringBuilder();
        BufferedReader bufferedReader = null;
        try {
            try {
                BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(inputStream));
                while (true) {
                    try {
                        String readLine = bufferedReader2.readLine();
                        if (readLine != null) {
                            sb2.append(readLine);
                        } else {
                            try {
                                break;
                            } catch (IOException e) {
                                e = e;
                                str = TAG;
                                sb = new StringBuilder();
                                sb.append("readStringFromInputStream - Error:");
                                sb.append(e);
                                ProductionEnv.errorLog(str, sb.toString());
                                return sb2.toString();
                            }
                        }
                    } catch (IOException e2) {
                        e = e2;
                        bufferedReader = bufferedReader2;
                        String str2 = TAG;
                        ProductionEnv.errorLog(str2, "readStringFromInputStream - Error:" + e);
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e3) {
                                e = e3;
                                str = TAG;
                                sb = new StringBuilder();
                                sb.append("readStringFromInputStream - Error:");
                                sb.append(e);
                                ProductionEnv.errorLog(str, sb.toString());
                                return sb2.toString();
                            }
                        }
                        return sb2.toString();
                    } catch (Throwable th) {
                        th = th;
                        bufferedReader = bufferedReader2;
                        if (bufferedReader != null) {
                            try {
                                bufferedReader.close();
                            } catch (IOException e4) {
                                String str3 = TAG;
                                ProductionEnv.errorLog(str3, "readStringFromInputStream - Error:" + e4);
                            }
                        }
                        throw th;
                    }
                }
                bufferedReader2.close();
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (IOException e5) {
            e = e5;
        }
        return sb2.toString();
    }
}
