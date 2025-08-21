package o;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.channels.FileChannel;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
/* loaded from: classes3.dex */
public abstract class sn5 {

    /* loaded from: classes3.dex */
    public static class a implements b {
        public final /* synthetic */ Map a;

        public a(Map map) {
            this.a = map;
        }

        @Override // o.sn5.b
        public bm a(Map map) {
            Map map2 = this.a;
            if (map2 != null && !map2.isEmpty()) {
                map.putAll(this.a);
            }
            bm bmVar = new bm();
            for (Map.Entry entry : map.entrySet()) {
                bmVar.a(new cm(((Integer) entry.getKey()).intValue(), (ByteBuffer) entry.getValue()));
            }
            return bmVar;
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        bm a(Map map);
    }

    public static void a(File file, b bVar, boolean z) {
        RandomAccessFile randomAccessFile;
        b bVar2;
        boolean z2;
        byte[] bArr;
        File file2;
        FileInputStream fileInputStream;
        FileOutputStream fileOutputStream;
        FileChannel fileChannel = null;
        FileOutputStream fileOutputStream2 = null;
        FileInputStream fileInputStream2 = null;
        fileChannel = null;
        try {
            randomAccessFile = new RandomAccessFile(file, "rw");
            try {
                FileChannel channel = randomAccessFile.getChannel();
                try {
                    long h = dm.h(channel);
                    long e = dm.e(channel, h);
                    pl5 c = dm.c(channel, e);
                    long longValue = ((Long) c.b()).longValue();
                    Map f = dm.f((ByteBuffer) c.a());
                    if (((ByteBuffer) f.get(1896449818)) != null) {
                        if (f.remove(1114793335) != null) {
                            z2 = true;
                            bVar2 = bVar;
                        } else {
                            bVar2 = bVar;
                            z2 = false;
                        }
                        bm a2 = bVar2.a(f);
                        if (z2) {
                            int i = 0;
                            for (cm cmVar : a2.b()) {
                                i += cmVar.c();
                            }
                            int i2 = i + 32;
                            if (i2 % 4096 != 0) {
                                int i3 = i2 % 4096;
                                int i4 = 4084 - i3;
                                if (i4 < 0) {
                                    i4 = 8180 - i3;
                                }
                                a2.a(new cm(1114793335, ByteBuffer.allocate(i4).order(ByteOrder.LITTLE_ENDIAN)));
                            }
                        }
                        if (longValue != 0 && e != 0) {
                            randomAccessFile.seek(e);
                            if (z) {
                                file2 = new File(file.getParent(), UUID.randomUUID().toString());
                                try {
                                    fileOutputStream = new FileOutputStream(file2);
                                } catch (Throwable th) {
                                    th = th;
                                }
                                try {
                                    byte[] bArr2 = new byte[1024];
                                    while (true) {
                                        int read = randomAccessFile.read(bArr2);
                                        if (read <= 0) {
                                            break;
                                        }
                                        fileOutputStream.write(bArr2, 0, read);
                                    }
                                    fileOutputStream.close();
                                    bArr = null;
                                } catch (Throwable th2) {
                                    th = th2;
                                    fileOutputStream2 = fileOutputStream;
                                    if (fileOutputStream2 != null) {
                                        fileOutputStream2.close();
                                    }
                                    throw th;
                                }
                            } else {
                                bArr = new byte[(int) (channel.size() - e)];
                                randomAccessFile.read(bArr);
                                file2 = null;
                            }
                            channel.position(longValue);
                            long c2 = a2.c(randomAccessFile);
                            if (z) {
                                try {
                                    fileInputStream = new FileInputStream(file2);
                                } catch (Throwable th3) {
                                    th = th3;
                                }
                                try {
                                    byte[] bArr3 = new byte[1024];
                                    while (true) {
                                        int read2 = fileInputStream.read(bArr3);
                                        if (read2 <= 0) {
                                            break;
                                        }
                                        randomAccessFile.write(bArr3, 0, read2);
                                    }
                                    fileInputStream.close();
                                    file2.delete();
                                } catch (Throwable th4) {
                                    th = th4;
                                    fileInputStream2 = fileInputStream;
                                    if (fileInputStream2 != null) {
                                        fileInputStream2.close();
                                    }
                                    file2.delete();
                                    throw th;
                                }
                            } else {
                                randomAccessFile.write(bArr);
                            }
                            randomAccessFile.setLength(randomAccessFile.getFilePointer());
                            randomAccessFile.seek((channel.size() - h) - 6);
                            ByteBuffer allocate = ByteBuffer.allocate(4);
                            allocate.order(ByteOrder.LITTLE_ENDIAN);
                            allocate.putInt((int) (((c2 + e) + 8) - (e - longValue)));
                            allocate.flip();
                            randomAccessFile.write(allocate.array());
                        }
                        if (channel != null) {
                            channel.close();
                        }
                        randomAccessFile.close();
                        return;
                    }
                    throw new IOException("No APK Signature Scheme v2 block in APK Signing Block");
                } catch (Throwable th5) {
                    th = th5;
                    fileChannel = channel;
                    if (fileChannel != null) {
                        fileChannel.close();
                    }
                    if (randomAccessFile != null) {
                        randomAccessFile.close();
                    }
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (Throwable th7) {
            th = th7;
            randomAccessFile = null;
        }
    }

    public static void b(File file, int i, String str, boolean z) {
        byte[] bytes = str.getBytes("UTF-8");
        ByteBuffer allocate = ByteBuffer.allocate(bytes.length);
        allocate.order(ByteOrder.LITTLE_ENDIAN);
        allocate.put(bytes, 0, bytes.length);
        allocate.flip();
        c(file, i, allocate, z);
    }

    public static void c(File file, int i, ByteBuffer byteBuffer, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(Integer.valueOf(i), byteBuffer);
        d(file, hashMap, z);
    }

    public static void d(File file, Map map, boolean z) {
        a(file, new a(map), z);
    }
}
