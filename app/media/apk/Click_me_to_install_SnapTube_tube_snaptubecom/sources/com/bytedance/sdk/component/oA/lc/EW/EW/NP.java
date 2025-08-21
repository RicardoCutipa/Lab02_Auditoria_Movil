package com.bytedance.sdk.component.oA.lc.EW.EW;

import android.util.Log;
import com.bytedance.sdk.component.oA.lc.EW.EW.EW;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.concurrent.ExecutorService;
/* loaded from: classes.dex */
public class NP implements com.bytedance.sdk.component.oA.lc {
    private long EW;
    private EW NP;

    public NP(File file, long j, ExecutorService executorService) {
        this.EW = j;
        try {
            this.NP = EW.EW(file, 20210302, 1, j, executorService);
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.toString());
        }
    }

    @Override // com.bytedance.sdk.component.oA.EW
    /* renamed from: lc */
    public boolean NP(String str) {
        boolean z = false;
        try {
            try {
                EW.lc EW = this.NP.EW(str);
                if (EW != null) {
                    z = true;
                }
                com.bytedance.sdk.component.oA.lc.lc.NP.EW(EW);
                return z;
            } catch (IOException e) {
                Log.w("LruCountDiskCache", e.getMessage());
                com.bytedance.sdk.component.oA.lc.lc.NP.EW(null);
                return false;
            }
        } catch (Throwable th) {
            com.bytedance.sdk.component.oA.lc.lc.NP.EW(null);
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v5, types: [java.io.Closeable, java.io.InputStream] */
    @Override // com.bytedance.sdk.component.oA.EW
    /* renamed from: NP  reason: avoid collision after fix types in other method */
    public byte[] EW(String str) {
        Closeable closeable;
        Closeable closeable2;
        ByteArrayOutputStream byteArrayOutputStream;
        EW ew = this.NP;
        Closeable closeable3 = null;
        if (ew != null) {
            try {
                if (str != 0) {
                    try {
                        EW.lc EW = ew.EW((String) str);
                        if (EW == null) {
                            com.bytedance.sdk.component.oA.lc.lc.NP.EW(null);
                            com.bytedance.sdk.component.oA.lc.lc.NP.EW(null);
                            return null;
                        }
                        str = EW.EW(0);
                        if (str != 0) {
                            try {
                                byteArrayOutputStream = new ByteArrayOutputStream();
                                try {
                                    byte[] bArr = new byte[1024];
                                    while (true) {
                                        int read = str.read(bArr);
                                        if (read == -1) {
                                            break;
                                        }
                                        byteArrayOutputStream.write(bArr, 0, read);
                                    }
                                } catch (IOException e) {
                                    e = e;
                                    closeable2 = str;
                                    Log.w("LruCountDiskCache", e.toString());
                                    com.bytedance.sdk.component.oA.lc.lc.NP.EW(closeable2);
                                    com.bytedance.sdk.component.oA.lc.lc.NP.EW(byteArrayOutputStream);
                                    return null;
                                }
                            } catch (IOException e2) {
                                e = e2;
                                byteArrayOutputStream = null;
                                closeable2 = str;
                                Log.w("LruCountDiskCache", e.toString());
                                com.bytedance.sdk.component.oA.lc.lc.NP.EW(closeable2);
                                com.bytedance.sdk.component.oA.lc.lc.NP.EW(byteArrayOutputStream);
                                return null;
                            } catch (Throwable th) {
                                th = th;
                                closeable = null;
                                closeable3 = str;
                                com.bytedance.sdk.component.oA.lc.lc.NP.EW(closeable3);
                                com.bytedance.sdk.component.oA.lc.lc.NP.EW(closeable);
                                throw th;
                            }
                        } else {
                            byteArrayOutputStream = null;
                        }
                        byte[] byteArray = byteArrayOutputStream.toByteArray();
                        com.bytedance.sdk.component.oA.lc.lc.NP.EW(str);
                        com.bytedance.sdk.component.oA.lc.lc.NP.EW(byteArrayOutputStream);
                        return byteArray;
                    } catch (IOException e3) {
                        e = e3;
                        closeable2 = null;
                        byteArrayOutputStream = null;
                    } catch (Throwable th2) {
                        th = th2;
                        closeable = null;
                        com.bytedance.sdk.component.oA.lc.lc.NP.EW(closeable3);
                        com.bytedance.sdk.component.oA.lc.lc.NP.EW(closeable);
                        throw th;
                    }
                }
            } catch (Throwable th3) {
                th = th3;
            }
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.bytedance.sdk.component.oA.lc
    public InputStream EW(String str) {
        EW ew = this.NP;
        if (ew == null) {
            return null;
        }
        try {
            EW.lc EW = ew.EW(str);
            if (EW != null) {
                return EW.EW(0);
            }
        } catch (IOException e) {
            Log.w("LruCountDiskCache", e.getMessage());
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.oA.EW
    public boolean EW(String str, byte[] bArr) {
        Closeable closeable;
        EW.C0120EW NP;
        EW ew = this.NP;
        if (ew == null || bArr == null || str == null) {
            return false;
        }
        Closeable closeable2 = null;
        EW.C0120EW c0120ew = null;
        try {
            try {
                NP = ew.NP(str);
            } catch (IOException e) {
                e = e;
                closeable = null;
            }
            try {
                if (NP == null) {
                    Log.w("LruCountDiskCache", "save " + str + " failed for edit null");
                    com.bytedance.sdk.component.oA.lc.lc.NP.EW(null);
                    return false;
                }
                OutputStream EW = NP.EW(0);
                if (EW == EW.lc) {
                    Log.w("LruCountDiskCache", "save " + str + " failed for null OutputStream");
                    com.bytedance.sdk.component.oA.lc.lc.NP.EW(EW);
                    return false;
                }
                EW.write(bArr);
                NP.EW();
                this.NP.EW();
                com.bytedance.sdk.component.oA.lc.lc.NP.EW(EW);
                return true;
            } catch (IOException e2) {
                e = e2;
                closeable = null;
                c0120ew = NP;
                try {
                    Log.w("LruCountDiskCache", e.toString());
                    if (c0120ew != null) {
                        try {
                            c0120ew.NP();
                        } catch (IOException unused) {
                        }
                    }
                    com.bytedance.sdk.component.oA.lc.lc.NP.EW(closeable);
                    return false;
                } catch (Throwable th) {
                    th = th;
                    closeable2 = closeable;
                    com.bytedance.sdk.component.oA.lc.lc.NP.EW(closeable2);
                    throw th;
                }
            }
        } catch (Throwable th2) {
            th = th2;
            com.bytedance.sdk.component.oA.lc.lc.NP.EW(closeable2);
            throw th;
        }
    }
}
