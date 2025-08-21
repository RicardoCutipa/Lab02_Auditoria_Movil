package com.google.android.exoplayer2.offline;

import android.net.Uri;
import com.google.android.exoplayer2.offline.DownloadRequest;
import java.io.DataInputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import o.cv;
import o.ni8;
/* loaded from: classes2.dex */
public final class a {
    public final cv a;

    public a(File file) {
        this.a = new cv(file);
    }

    public static String c(Uri uri, String str) {
        if (str == null) {
            return uri.toString();
        }
        return str;
    }

    public static DownloadRequest e(DataInputStream dataInputStream) {
        byte[] bArr;
        boolean z;
        String readUTF;
        String readUTF2 = dataInputStream.readUTF();
        int readInt = dataInputStream.readInt();
        Uri parse = Uri.parse(dataInputStream.readUTF());
        boolean readBoolean = dataInputStream.readBoolean();
        int readInt2 = dataInputStream.readInt();
        String str = null;
        if (readInt2 != 0) {
            byte[] bArr2 = new byte[readInt2];
            dataInputStream.readFully(bArr2);
            bArr = bArr2;
        } else {
            bArr = null;
        }
        boolean z2 = false;
        if (readInt == 0 && DownloadRequest.TYPE_PROGRESSIVE.equals(readUTF2)) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        if (!z) {
            int readInt3 = dataInputStream.readInt();
            for (int i = 0; i < readInt3; i++) {
                arrayList.add(f(readUTF2, readInt, dataInputStream));
            }
        }
        if (readInt < 2 && (DownloadRequest.TYPE_DASH.equals(readUTF2) || DownloadRequest.TYPE_HLS.equals(readUTF2) || DownloadRequest.TYPE_SS.equals(readUTF2))) {
            z2 = true;
        }
        if (!z2 && dataInputStream.readBoolean()) {
            str = dataInputStream.readUTF();
        }
        if (readInt < 3) {
            readUTF = c(parse, str);
        } else {
            readUTF = dataInputStream.readUTF();
        }
        if (!readBoolean) {
            return new DownloadRequest(readUTF, readUTF2, parse, arrayList, str, bArr);
        }
        throw new DownloadRequest.UnsupportedRequestException();
    }

    public static StreamKey f(String str, int i, DataInputStream dataInputStream) {
        int readInt;
        int readInt2;
        int i2;
        if ((DownloadRequest.TYPE_HLS.equals(str) || DownloadRequest.TYPE_SS.equals(str)) && i == 0) {
            readInt = dataInputStream.readInt();
            readInt2 = dataInputStream.readInt();
            i2 = 0;
        } else {
            int readInt3 = dataInputStream.readInt();
            int readInt4 = dataInputStream.readInt();
            int readInt5 = dataInputStream.readInt();
            i2 = readInt3;
            readInt = readInt4;
            readInt2 = readInt5;
        }
        return new StreamKey(i2, readInt, readInt2);
    }

    public void a() {
        this.a.a();
    }

    public boolean b() {
        return this.a.c();
    }

    public DownloadRequest[] d() {
        if (!b()) {
            return new DownloadRequest[0];
        }
        try {
            InputStream d = this.a.d();
            DataInputStream dataInputStream = new DataInputStream(d);
            int readInt = dataInputStream.readInt();
            if (readInt <= 0) {
                int readInt2 = dataInputStream.readInt();
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < readInt2; i++) {
                    try {
                        arrayList.add(e(dataInputStream));
                    } catch (DownloadRequest.UnsupportedRequestException unused) {
                    }
                }
                DownloadRequest[] downloadRequestArr = (DownloadRequest[]) arrayList.toArray(new DownloadRequest[0]);
                ni8.o(d);
                return downloadRequestArr;
            }
            throw new IOException("Unsupported action file version: " + readInt);
        } catch (Throwable th) {
            ni8.o(null);
            throw th;
        }
    }
}
