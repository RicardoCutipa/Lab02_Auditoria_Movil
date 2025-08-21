package com.mbridge.msdk.foundation.tools;

import androidx.fragment.app.FragmentTransaction;
import com.mbridge.msdk.foundation.tools.f;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.ByteOrder;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
/* loaded from: classes3.dex */
public class FastKV {
    static final int ASYNC_BLOCKING = 1;
    private static final String A_SUFFIX = ".kva";
    private static final int BASE_GC_BYTES_THRESHOLD = 4096;
    private static final int BASE_GC_KEYS_THRESHOLD = 80;
    private static final String BOTH_FILES_ERROR = "both files error";
    private static final String B_SUFFIX = ".kvb";
    private static final String C_SUFFIX = ".kvc";
    private static final int DATA_SIZE_LIMIT = 536870912;
    private static final int DATA_START = 12;
    private static final int DOUBLE_LIMIT;
    private static final byte[] EMPTY_ARRAY = new byte[0];
    static final String GC_FINISH = "gc finish";
    private static final int INTERNAL_LIMIT = 2048;
    private static final String MAP_FAILED = "map failed";
    static final int NON_BLOCKING = 0;
    private static final String OPEN_FILE_FAILED = "open file failed";
    private static final int PAGE_SIZE;
    private static final String PARSE_DATA_FAILED = "parse dara failed";
    static final int SYNC_BLOCKING = 2;
    private static final String TEMP_SUFFIX = ".tmp";
    static final String TRUNCATE_FINISH = "truncate finish";
    private static final int TRUNCATE_THRESHOLD;
    private static final int[] TYPE_SIZE;
    private MappedByteBuffer aBuffer;
    private FileChannel aChannel;
    private MappedByteBuffer bBuffer;
    private FileChannel bChannel;
    private long checksum;
    private int dataEnd;
    private final Map<String, a> encoderMap;
    private p fastBuffer;
    private int invalidBytes;
    private final String name;
    private final String path;
    private int removeStart;
    private boolean sizeChanged;
    private String tempExternalName;
    private int updateSize;
    private int updateStart;
    private int writingMode;
    private final Map<String, f.b> data = new HashMap();
    private final Executor executor = new s();
    private final ArrayList<c> invalids = new ArrayList<>();
    private final b logger = q.b;
    private boolean autoCommit = true;

    /* loaded from: classes3.dex */
    public static class Builder {
        private static final Map<String, FastKV> INSTANCE_MAP = new ConcurrentHashMap();
        private a[] encoders;
        private final String name;
        private final String path;
        private int writingMode = 0;

        public Builder(String str, String str2) {
            if (str != null && !str.isEmpty()) {
                if (str2 != null && !str2.isEmpty()) {
                    if (!str.endsWith("/")) {
                        str = str + '/';
                    }
                    this.path = str;
                    this.name = str2;
                    return;
                }
                throw new IllegalArgumentException("name is empty");
            }
            throw new IllegalArgumentException("path is empty");
        }

        public Builder asyncBlocking() {
            this.writingMode = 1;
            return this;
        }

        public Builder blocking() {
            this.writingMode = 2;
            return this;
        }

        public FastKV build() {
            String str = this.path + this.name;
            Map<String, FastKV> map = INSTANCE_MAP;
            FastKV fastKV = map.get(str);
            if (fastKV == null) {
                synchronized (Builder.class) {
                    try {
                        fastKV = map.get(str);
                        if (fastKV == null) {
                            fastKV = new FastKV(this.path, this.name, this.encoders, this.writingMode);
                            map.put(str, fastKV);
                        }
                    } finally {
                    }
                }
            }
            return fastKV;
        }

        public Builder encoder(a[] aVarArr) {
            this.encoders = aVarArr;
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public interface a<T> {
        T a(byte[] bArr, int i, int i2);

        String a();

        byte[] a(T t);
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a(String str, Exception exc);

        void a(String str, String str2);

        void b(String str, Exception exc);
    }

    /* loaded from: classes3.dex */
    public static class c implements Comparable<c> {
        int a;
        int b;

        public c(int i, int i2) {
            this.b = i;
            this.a = i2;
        }

        @Override // java.lang.Comparable
        public final /* bridge */ /* synthetic */ int compareTo(c cVar) {
            return this.b - cVar.b;
        }
    }

    static {
        int a2 = ap.a();
        PAGE_SIZE = a2;
        int max = Math.max(a2 << 1, 16384);
        DOUBLE_LIMIT = max;
        TRUNCATE_THRESHOLD = max << 1;
        TYPE_SIZE = new int[]{0, 1, 4, 4, 8, 8};
    }

    public FastKV(String str, String str2, a[] aVarArr, int i) {
        this.path = str;
        this.name = str2;
        this.writingMode = i;
        HashMap hashMap = new HashMap();
        hashMap.put("StringSet", am.a);
        if (aVarArr != null && aVarArr.length > 0) {
            for (a aVar : aVarArr) {
                String a2 = aVar.a();
                if (hashMap.containsKey(a2)) {
                    error("duplicate encoder tag:" + a2);
                } else {
                    hashMap.put(a2, aVar);
                }
            }
        }
        this.encoderMap = hashMap;
        loadData();
    }

    private void addObject(String str, Object obj, byte[] bArr, byte b2) {
        boolean z;
        String str2;
        int length;
        f.b hVar;
        int saveArray = saveArray(str, bArr, b2);
        if (saveArray != 0) {
            String str3 = this.tempExternalName;
            if (str3 != null) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                this.tempExternalName = null;
                str2 = str3;
                length = 32;
            } else {
                str2 = obj;
                length = bArr.length;
            }
            if (b2 == 6) {
                hVar = new f.i(this.updateStart, saveArray, (String) str2, length, z);
            } else if (b2 == 7) {
                hVar = new f.a(this.updateStart, saveArray, str2, length, z);
            } else {
                hVar = new f.h(this.updateStart, saveArray, str2, length, z);
            }
            this.data.put(str, hVar);
            updateChange();
        }
    }

    private void addOrUpdate(String str, Object obj, byte[] bArr, f.j jVar, byte b2) {
        if (jVar == null) {
            addObject(str, obj, bArr, b2);
        } else if (!jVar.b && jVar.e == bArr.length) {
            updateBytes(jVar.a, bArr);
            jVar.d = obj;
        } else {
            updateObject(str, obj, bArr, jVar);
        }
        checkIfCommit();
    }

    private int bytesThreshold() {
        int i = this.dataEnd;
        if (i <= 16384) {
            return 4096;
        }
        if (i > 65536) {
            return 16384;
        }
        return FragmentTransaction.TRANSIT_EXIT_MASK;
    }

    private void checkGC() {
        int i;
        if (this.invalidBytes < (bytesThreshold() << 1)) {
            int size = this.invalids.size();
            if (this.dataEnd < 16384) {
                i = 80;
            } else {
                i = 160;
            }
            if (size < i) {
                return;
            }
        }
        gc(0);
    }

    private void checkIfCommit() {
        if (this.writingMode != 0 && this.autoCommit) {
            commitToCFile();
        }
    }

    private void checkKey(String str) {
        if (str != null && !str.isEmpty()) {
            return;
        }
        throw new IllegalArgumentException("key is empty");
    }

    private void checkKeySize(int i) {
        if (i <= 255) {
            return;
        }
        throw new IllegalArgumentException("key's length must less than 256");
    }

    private void checkValueSize(int i, boolean z) {
        if (z) {
            if (i != 32) {
                throw new IllegalStateException("name size not match");
            }
        } else if (i >= 0 && i < INTERNAL_LIMIT) {
        } else {
            throw new IllegalStateException("value size out of bound");
        }
    }

    private void clearData() {
        this.dataEnd = 12;
        this.checksum = 0L;
        clearInvalid();
        this.data.clear();
        p pVar = this.fastBuffer;
        if (pVar != null && pVar.a.length == PAGE_SIZE) {
            pVar.b(0, 0);
            this.fastBuffer.a(4, 0L);
            return;
        }
        this.fastBuffer = new p(PAGE_SIZE);
    }

    private void clearInvalid() {
        this.invalidBytes = 0;
        this.invalids.clear();
    }

    private boolean commitToCFile() {
        int i = this.writingMode;
        if (i == 1) {
            this.executor.execute(new Runnable() { // from class: com.mbridge.msdk.foundation.tools.FastKV.1
                @Override // java.lang.Runnable
                public final void run() {
                    FastKV.this.writeToCFile();
                }
            });
        } else if (i == 2) {
            return writeToCFile();
        }
        return true;
    }

    private void copyBuffer(MappedByteBuffer mappedByteBuffer, MappedByteBuffer mappedByteBuffer2, int i) {
        FileChannel fileChannel;
        if (mappedByteBuffer.capacity() != mappedByteBuffer2.capacity()) {
            try {
                if (mappedByteBuffer2 == this.bBuffer) {
                    fileChannel = this.bChannel;
                } else {
                    fileChannel = this.aChannel;
                }
                MappedByteBuffer map = fileChannel.map(FileChannel.MapMode.READ_WRITE, 0L, mappedByteBuffer.capacity());
                map.order(ByteOrder.LITTLE_ENDIAN);
                if (mappedByteBuffer2 == this.bBuffer) {
                    this.bBuffer = map;
                } else {
                    this.aBuffer = map;
                }
                mappedByteBuffer2 = map;
            } catch (IOException e) {
                error(e);
                toBlockingMode();
                return;
            }
        }
        mappedByteBuffer.rewind();
        mappedByteBuffer2.rewind();
        mappedByteBuffer.limit(i);
        mappedByteBuffer2.put(mappedByteBuffer);
        mappedByteBuffer.limit(mappedByteBuffer.capacity());
    }

    private void countInvalid(int i, int i2) {
        this.invalidBytes += i2 - i;
        this.invalids.add(new c(i, i2));
    }

    private void deleteCFiles() {
        try {
            String str = this.path;
            ap.a(new File(str, this.name + C_SUFFIX));
            String str2 = this.path;
            ap.a(new File(str2, this.name + TEMP_SUFFIX));
        } catch (Exception e) {
            error(e);
        }
    }

    private void ensureSize(int i) {
        int length = this.fastBuffer.a.length;
        int i2 = this.dataEnd + i;
        if (i2 >= length) {
            int i3 = this.invalidBytes;
            if (i3 > i && i3 > bytesThreshold()) {
                gc(i);
                return;
            }
            int newCapacity = getNewCapacity(length, i2);
            byte[] bArr = new byte[newCapacity];
            System.arraycopy(this.fastBuffer.a, 0, bArr, 0, this.dataEnd);
            this.fastBuffer.a = bArr;
            if (this.writingMode == 0) {
                try {
                    FileChannel fileChannel = this.aChannel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    long j = newCapacity;
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                    this.aBuffer = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j);
                    this.bBuffer = map2;
                    map2.order(byteOrder);
                } catch (IOException e) {
                    error(new Exception(MAP_FAILED, e));
                    this.fastBuffer.b(0, this.dataEnd - 12);
                    this.fastBuffer.a(4, this.checksum);
                    toBlockingMode();
                }
            }
        }
    }

    private void error(Exception exc) {
        b bVar = this.logger;
        if (bVar != null) {
            bVar.a(this.name, exc);
        }
    }

    private void fastPutString(String str, String str2, f.i iVar) {
        int a2 = p.a(str2);
        if (iVar == null) {
            int a3 = p.a(str);
            checkKeySize(a3);
            int i = a3 + 4;
            this.updateSize = i + a2;
            preparePutBytes();
            this.fastBuffer.a((byte) 6);
            putKey(str, a3);
            putStringValue(str2, a2);
            Map<String, f.b> map = this.data;
            int i2 = this.updateStart;
            map.put(str, new f.i(i2, i2 + i, str2, a2, false));
            updateChange();
        } else {
            int i3 = iVar.a;
            int i4 = i3 - iVar.c;
            int i5 = iVar.e;
            boolean z = false;
            String str3 = null;
            if (i5 == a2) {
                this.checksum ^= this.fastBuffer.a(i3, i5);
                if (a2 == str2.length()) {
                    str2.getBytes(0, a2, this.fastBuffer.a, iVar.a);
                } else {
                    p pVar = this.fastBuffer;
                    pVar.b = iVar.a;
                    pVar.b(str2);
                }
                this.updateStart = iVar.a;
                this.updateSize = a2;
            } else {
                this.updateSize = i4 + a2;
                preparePutBytes();
                this.fastBuffer.a((byte) 6);
                int i6 = i4 - 3;
                p pVar2 = this.fastBuffer;
                byte[] bArr = pVar2.a;
                System.arraycopy(bArr, iVar.c + 1, bArr, pVar2.b, i6);
                this.fastBuffer.b += i6;
                putStringValue(str2, a2);
                remove((byte) 6, iVar.c, iVar.a + iVar.e);
                if (iVar.b) {
                    str3 = (String) iVar.d;
                }
                iVar.b = false;
                int i7 = this.updateStart;
                iVar.c = i7;
                iVar.a = i7 + i4;
                iVar.e = a2;
                z = true;
            }
            iVar.d = str2;
            updateChange();
            if (z) {
                checkGC();
            }
            if (str3 != null) {
                ap.a(new File(this.path + this.name, str3));
            }
        }
        checkIfCommit();
    }

    private byte[] getArrayFromFile(f.a aVar) {
        try {
            byte[] b2 = ap.b(new File(this.path + this.name, (String) aVar.d));
            if (b2 == null) {
                return EMPTY_ARRAY;
            }
            return b2;
        } catch (Exception e) {
            error(e);
            return EMPTY_ARRAY;
        }
    }

    private int getNewCapacity(int i, int i2) {
        if (i2 <= DATA_SIZE_LIMIT) {
            int i3 = PAGE_SIZE;
            if (i2 <= i3) {
                return i3;
            }
            while (i < i2) {
                int i4 = DOUBLE_LIMIT;
                if (i <= i4) {
                    i <<= 1;
                } else {
                    i += i4;
                }
            }
            return i;
        }
        throw new IllegalStateException("data size out of limit");
    }

    private Object getObjectFromFile(f.h hVar) {
        try {
            byte[] b2 = ap.b(new File(this.path + this.name, (String) hVar.d));
            if (b2 != null) {
                int i = b2[0] & 255;
                String str = new String(b2, 1, i, StandardCharsets.UTF_8);
                a aVar = this.encoderMap.get(str);
                if (aVar != null) {
                    int i2 = i + 1;
                    return aVar.a(b2, i2, b2.length - i2);
                }
                warning(new Exception("No encoder for tag:" + str));
                return null;
            }
            warning(new Exception("Read object data failed"));
            return null;
        } catch (Exception e) {
            error(e);
            return null;
        }
    }

    private String getStringFromFile(f.i iVar) {
        try {
            byte[] b2 = ap.b(new File(this.path + this.name, (String) iVar.d));
            if (b2 != null && b2.length != 0) {
                return new String(b2, StandardCharsets.UTF_8);
            }
            return "";
        } catch (Exception e) {
            error(e);
        }
        return "";
    }

    private void info(String str) {
        b bVar = this.logger;
        if (bVar != null) {
            bVar.a(this.name, str);
        }
    }

    private boolean isABFileEqual() {
        p pVar = new p(this.dataEnd);
        this.bBuffer.rewind();
        this.bBuffer.get(pVar.a, 0, this.dataEnd);
        byte[] bArr = this.fastBuffer.a;
        byte[] bArr2 = pVar.a;
        for (int i = 0; i < this.dataEnd; i++) {
            if (bArr[i] != bArr2[i]) {
                return false;
            }
        }
        return true;
    }

    private synchronized void loadData() {
        try {
            long nanoTime = System.nanoTime();
            if (!loadFromCFile() && this.writingMode == 0) {
                loadFromABFile();
            }
            if (this.fastBuffer == null) {
                this.fastBuffer = new p(PAGE_SIZE);
            }
            if (this.logger != null) {
                info("loading finish, data len:" + this.dataEnd + ", get keys:" + this.data.size() + ", use time:" + ((System.nanoTime() - nanoTime) / 1000000) + " ms");
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void loadFromABFile() {
        long j;
        long j2;
        FastKV fastKV = this;
        File file = new File(fastKV.path, fastKV.name + A_SUFFIX);
        File file2 = new File(fastKV.path, fastKV.name + B_SUFFIX);
        try {
            if (ap.c(file) && ap.c(file2)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                long length = randomAccessFile.length();
                long length2 = randomAccessFile2.length();
                fastKV.aChannel = randomAccessFile.getChannel();
                fastKV.bChannel = randomAccessFile2.getChannel();
                try {
                    FileChannel fileChannel = fastKV.aChannel;
                    FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                    int i = (length > 0L ? 1 : (length == 0L ? 0 : -1));
                    if (i > 0) {
                        j = length;
                    } else {
                        j = PAGE_SIZE;
                    }
                    MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                    fastKV.aBuffer = map;
                    ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                    map.order(byteOrder);
                    FileChannel fileChannel2 = fastKV.bChannel;
                    int i2 = (length2 > 0L ? 1 : (length2 == 0L ? 0 : -1));
                    if (i2 > 0) {
                        j2 = length2;
                    } else {
                        j2 = PAGE_SIZE;
                    }
                    MappedByteBuffer map2 = fileChannel2.map(mapMode, 0L, j2);
                    fastKV.bBuffer = map2;
                    map2.order(byteOrder);
                    fastKV.fastBuffer = new p(fastKV.aBuffer.capacity());
                    if (i == 0 && i2 == 0) {
                        fastKV.dataEnd = 12;
                        return;
                    }
                    int i3 = fastKV.aBuffer.getInt();
                    long j3 = fastKV.aBuffer.getLong();
                    int i4 = fastKV.bBuffer.getInt();
                    long j4 = fastKV.bBuffer.getLong();
                    if (i3 >= 0) {
                        if (i3 <= length - 12) {
                            fastKV = this;
                            fastKV.dataEnd = i3 + 12;
                            fastKV.aBuffer.rewind();
                            fastKV.aBuffer.get(fastKV.fastBuffer.a, 0, fastKV.dataEnd);
                            if (j3 == fastKV.fastBuffer.a(12, i3) && parseData() == 0) {
                                fastKV.checksum = j3;
                                if (length != length2 || !isABFileEqual()) {
                                    fastKV.warning(new Exception("B file error"));
                                    fastKV.copyBuffer(fastKV.aBuffer, fastKV.bBuffer, fastKV.dataEnd);
                                    return;
                                }
                                return;
                            }
                        } else {
                            fastKV = this;
                        }
                    }
                    if (i4 >= 0 && i4 <= length2 - 12) {
                        fastKV.data.clear();
                        clearInvalid();
                        fastKV.dataEnd = i4 + 12;
                        if (fastKV.fastBuffer.a.length != fastKV.bBuffer.capacity()) {
                            fastKV.fastBuffer = new p(fastKV.bBuffer.capacity());
                        }
                        fastKV.bBuffer.rewind();
                        fastKV.bBuffer.get(fastKV.fastBuffer.a, 0, fastKV.dataEnd);
                        if (j4 == fastKV.fastBuffer.a(12, i4) && parseData() == 0) {
                            fastKV.warning(new Exception("A file error"));
                            fastKV.copyBuffer(fastKV.bBuffer, fastKV.aBuffer, fastKV.dataEnd);
                            fastKV.checksum = j4;
                            return;
                        }
                    }
                    fastKV.error(BOTH_FILES_ERROR);
                    resetData();
                    return;
                } catch (IOException e) {
                    fastKV.error(e);
                    toBlockingMode();
                    fastKV.tryBlockingIO(file, file2);
                    return;
                }
            }
            fastKV.error(new Exception(OPEN_FILE_FAILED));
            toBlockingMode();
        } catch (Exception e2) {
            fastKV.error(e2);
            clearData();
            toBlockingMode();
        }
    }

    private boolean loadFromCFile() {
        String str = this.path;
        File file = new File(str, this.name + C_SUFFIX);
        String str2 = this.path;
        File file2 = new File(str2, this.name + TEMP_SUFFIX);
        boolean z = false;
        try {
            if (!file.exists()) {
                if (file2.exists()) {
                    file = file2;
                } else {
                    file = null;
                }
            }
            if (file != null) {
                if (loadWithBlockingIO(file)) {
                    if (this.writingMode != 0) {
                        return false;
                    }
                    if (writeToABFile(this.fastBuffer)) {
                        info("recover from c file");
                        try {
                            deleteCFiles();
                            return true;
                        } catch (Exception e) {
                            e = e;
                            z = true;
                            error(e);
                            return z;
                        }
                    }
                    this.writingMode = 1;
                    return false;
                }
                clearData();
                deleteCFiles();
                return false;
            } else if (this.writingMode == 0) {
                return false;
            } else {
                String str3 = this.path;
                File file3 = new File(str3, this.name + A_SUFFIX);
                String str4 = this.path;
                File file4 = new File(str4, this.name + B_SUFFIX);
                if (!file3.exists() || !file4.exists()) {
                    return false;
                }
                tryBlockingIO(file3, file4);
                return false;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private boolean loadWithBlockingIO(File file) throws IOException {
        long length = file.length();
        if (length != 0 && length <= 536870912) {
            int i = (int) length;
            int newCapacity = getNewCapacity(PAGE_SIZE, i);
            p pVar = this.fastBuffer;
            if (pVar != null && pVar.a.length == newCapacity) {
                pVar.b = 0;
            } else {
                pVar = new p(new byte[newCapacity]);
                this.fastBuffer = pVar;
            }
            ap.a(file, pVar.a, i);
            int c2 = pVar.c();
            long b2 = pVar.b();
            this.dataEnd = c2 + 12;
            if (c2 >= 0 && c2 <= i - 12 && b2 == pVar.a(12, c2) && parseData() == 0) {
                this.checksum = b2;
                return true;
            }
        }
        return false;
    }

    private void mergeInvalids() {
        int size = this.invalids.size() - 1;
        c cVar = this.invalids.get(size);
        while (size > 0) {
            int i = size - 1;
            c cVar2 = this.invalids.get(i);
            if (cVar.b == cVar2.a) {
                cVar2.a = cVar.a;
                this.invalids.remove(size);
            }
            cVar = cVar2;
            size = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x017f, code lost:
        throw new java.lang.Exception(com.mbridge.msdk.foundation.tools.FastKV.PARSE_DATA_FAILED);
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int parseData() {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.FastKV.parseData():int");
    }

    private void preparePutBytes() {
        ensureSize(this.updateSize);
        int i = this.dataEnd;
        this.updateStart = i;
        this.dataEnd = this.updateSize + i;
        this.fastBuffer.b = i;
        this.sizeChanged = true;
    }

    private void putKey(String str, int i) {
        this.fastBuffer.a((byte) i);
        if (i == str.length()) {
            p pVar = this.fastBuffer;
            str.getBytes(0, i, pVar.a, pVar.b);
            this.fastBuffer.b += i;
            return;
        }
        this.fastBuffer.b(str);
    }

    private void putStringValue(String str, int i) {
        this.fastBuffer.a((short) i);
        if (i == str.length()) {
            p pVar = this.fastBuffer;
            str.getBytes(0, i, pVar.a, pVar.b);
            return;
        }
        this.fastBuffer.b(str);
    }

    private void resetBuffer(MappedByteBuffer mappedByteBuffer) throws IOException {
        FileChannel fileChannel;
        int capacity = mappedByteBuffer.capacity();
        int i = PAGE_SIZE;
        if (capacity != i) {
            if (mappedByteBuffer == this.aBuffer) {
                fileChannel = this.aChannel;
            } else {
                fileChannel = this.bChannel;
            }
            FileChannel fileChannel2 = fileChannel;
            fileChannel2.truncate(i);
            MappedByteBuffer map = fileChannel2.map(FileChannel.MapMode.READ_WRITE, 0L, i);
            map.order(ByteOrder.LITTLE_ENDIAN);
            if (mappedByteBuffer == this.aBuffer) {
                this.aBuffer = map;
            } else {
                this.bBuffer = map;
            }
            mappedByteBuffer = map;
        }
        mappedByteBuffer.putInt(0, 0);
        mappedByteBuffer.putLong(4, 0L);
    }

    private void resetData() {
        if (this.writingMode == 0) {
            try {
                resetBuffer(this.aBuffer);
                resetBuffer(this.bBuffer);
            } catch (IOException unused) {
                toBlockingMode();
            }
        }
        clearData();
        ap.a(new File(this.path + this.name));
    }

    private int saveArray(String str, byte[] bArr, byte b2) {
        this.tempExternalName = null;
        if (bArr.length < INTERNAL_LIMIT) {
            return wrapArray(str, bArr, b2);
        }
        info("large value, key: " + str + ", size: " + bArr.length);
        String b3 = ap.b();
        if (ap.a(new File(this.path + this.name, b3), bArr)) {
            this.tempExternalName = b3;
            byte[] bArr2 = new byte[32];
            b3.getBytes(0, 32, bArr2, 0);
            return wrapArray(str, bArr2, (byte) (b2 | 64));
        }
        error("save large value failed");
        return 0;
    }

    private long shiftCheckSum(long j, int i) {
        int i2 = (i & 7) << 3;
        return (j >>> (64 - i2)) | (j << i2);
    }

    private void syncABBuffer(MappedByteBuffer mappedByteBuffer) {
        if (this.sizeChanged && mappedByteBuffer != this.aBuffer) {
            mappedByteBuffer.putInt(0, this.dataEnd - 12);
        }
        mappedByteBuffer.putLong(4, this.checksum);
        int i = this.removeStart;
        if (i != 0) {
            mappedByteBuffer.put(i, this.fastBuffer.a[i]);
        }
        if (this.updateSize != 0) {
            mappedByteBuffer.position(this.updateStart);
            mappedByteBuffer.put(this.fastBuffer.a, this.updateStart, this.updateSize);
        }
    }

    private void toBlockingMode() {
        this.writingMode = 1;
        ap.a(this.aChannel);
        ap.a(this.bChannel);
        this.aChannel = null;
        this.bChannel = null;
        this.aBuffer = null;
        this.bBuffer = null;
    }

    private void truncate(int i) {
        int i2 = PAGE_SIZE;
        int newCapacity = getNewCapacity(i2, i + i2);
        byte[] bArr = this.fastBuffer.a;
        if (newCapacity >= bArr.length) {
            return;
        }
        byte[] bArr2 = new byte[newCapacity];
        System.arraycopy(bArr, 0, bArr2, 0, this.dataEnd);
        this.fastBuffer.a = bArr2;
        if (this.writingMode == 0) {
            try {
                long j = newCapacity;
                this.aChannel.truncate(j);
                FileChannel fileChannel = this.aChannel;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                this.aBuffer = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                this.bChannel.truncate(j);
                MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j);
                this.bBuffer = map2;
                map2.order(byteOrder);
            } catch (IOException e) {
                error(new Exception(MAP_FAILED, e));
                toBlockingMode();
            }
        }
        info(TRUNCATE_FINISH);
    }

    private void tryBlockingIO(File file, File file2) {
        try {
            if (loadWithBlockingIO(file)) {
                return;
            }
        } catch (IOException e) {
            warning(e);
        }
        clearData();
        try {
            if (loadWithBlockingIO(file2)) {
                return;
            }
        } catch (IOException e2) {
            warning(e2);
        }
        clearData();
    }

    private void updateBoolean(byte b2, int i) {
        long shiftCheckSum = this.checksum ^ shiftCheckSum(1L, i);
        this.checksum = shiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, shiftCheckSum);
            this.aBuffer.put(i, b2);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.put(i, b2);
        } else {
            this.fastBuffer.a(4, shiftCheckSum);
        }
        this.fastBuffer.a[i] = b2;
    }

    private void updateBytes(int i, byte[] bArr) {
        int length = bArr.length;
        this.checksum ^= this.fastBuffer.a(i, length);
        p pVar = this.fastBuffer;
        pVar.b = i;
        pVar.a(bArr);
        long a2 = this.checksum ^ this.fastBuffer.a(i, length);
        this.checksum = a2;
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            this.aBuffer.putLong(4, this.checksum);
            this.aBuffer.position(i);
            this.aBuffer.put(bArr);
            this.aBuffer.putInt(0, this.dataEnd - 12);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.position(i);
            this.bBuffer.put(bArr);
            return;
        }
        this.fastBuffer.a(4, a2);
    }

    private void updateChange() {
        this.checksum ^= this.fastBuffer.a(this.updateStart, this.updateSize);
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            syncABBuffer(this.aBuffer);
            this.aBuffer.putInt(0, this.dataEnd - 12);
            syncABBuffer(this.bBuffer);
        } else {
            if (this.sizeChanged) {
                this.fastBuffer.b(0, this.dataEnd - 12);
            }
            this.fastBuffer.a(4, this.checksum);
        }
        this.sizeChanged = false;
        this.removeStart = 0;
        this.updateSize = 0;
    }

    private void updateInt32(int i, long j, int i2) {
        long shiftCheckSum = shiftCheckSum(j, i2) ^ this.checksum;
        this.checksum = shiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, shiftCheckSum);
            this.aBuffer.putInt(i2, i);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putInt(i2, i);
        } else {
            this.fastBuffer.a(4, shiftCheckSum);
        }
        this.fastBuffer.b(i2, i);
    }

    private void updateInt64(long j, long j2, int i) {
        long shiftCheckSum = shiftCheckSum(j2, i) ^ this.checksum;
        this.checksum = shiftCheckSum;
        if (this.writingMode == 0) {
            this.aBuffer.putLong(4, shiftCheckSum);
            this.aBuffer.putLong(i, j);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.putLong(i, j);
        } else {
            this.fastBuffer.a(4, shiftCheckSum);
        }
        this.fastBuffer.a(i, j);
    }

    private void updateObject(String str, Object obj, byte[] bArr, f.j jVar) {
        String str2;
        boolean z;
        int saveArray = saveArray(str, bArr, jVar.a());
        if (saveArray != 0) {
            if (jVar.b) {
                str2 = (String) jVar.d;
            } else {
                str2 = null;
            }
            remove(jVar.a(), jVar.c, jVar.a + jVar.e);
            String str3 = this.tempExternalName;
            if (str3 != null) {
                z = true;
            } else {
                z = false;
            }
            jVar.c = this.updateStart;
            jVar.a = saveArray;
            jVar.b = z;
            if (z) {
                jVar.d = str3;
                jVar.e = 32;
                this.tempExternalName = null;
            } else {
                jVar.d = obj;
                jVar.e = bArr.length;
            }
            updateChange();
            checkGC();
            if (str2 != null) {
                ap.a(new File(this.path + this.name, str2));
            }
        }
    }

    private void updateOffset(int i, int[] iArr) {
        for (f.b bVar : this.data.values()) {
            int i2 = bVar.a;
            if (i2 > i) {
                int length = (iArr.length >> 1) - 1;
                int i3 = 0;
                while (true) {
                    if (i3 > length) {
                        break;
                    }
                    int i4 = (i3 + length) >>> 1;
                    int i5 = iArr[i4 << 1];
                    if (i5 < i2) {
                        i3 = i4 + 1;
                    } else if (i5 <= i2) {
                        length = i4;
                        break;
                    } else {
                        length = i4 - 1;
                    }
                }
                int i6 = iArr[(length << 1) + 1];
                bVar.a -= i6;
                if (bVar.a() >= 6) {
                    ((f.j) bVar).c -= i6;
                }
            }
        }
    }

    private void warning(Exception exc) {
        b bVar = this.logger;
        if (bVar != null) {
            bVar.b(this.name, exc);
        }
    }

    private int wrapArray(String str, byte[] bArr, byte b2) {
        wrapHeader(str, b2, bArr.length + 2);
        this.fastBuffer.a((short) bArr.length);
        p pVar = this.fastBuffer;
        int i = pVar.b;
        pVar.a(bArr);
        return i;
    }

    private void wrapHeader(String str, byte b2) {
        wrapHeader(str, b2, TYPE_SIZE[b2]);
    }

    private boolean writeToABFile(p pVar) {
        int length = pVar.a.length;
        File file = new File(this.path, this.name + A_SUFFIX);
        File file2 = new File(this.path, this.name + B_SUFFIX);
        try {
            if (ap.c(file) && ap.c(file2)) {
                RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file2, "rw");
                long j = length;
                randomAccessFile.setLength(j);
                randomAccessFile2.setLength(j);
                this.aChannel = randomAccessFile.getChannel();
                this.bChannel = randomAccessFile2.getChannel();
                FileChannel fileChannel = this.aChannel;
                FileChannel.MapMode mapMode = FileChannel.MapMode.READ_WRITE;
                MappedByteBuffer map = fileChannel.map(mapMode, 0L, j);
                this.aBuffer = map;
                ByteOrder byteOrder = ByteOrder.LITTLE_ENDIAN;
                map.order(byteOrder);
                MappedByteBuffer map2 = this.bChannel.map(mapMode, 0L, j);
                this.bBuffer = map2;
                map2.order(byteOrder);
                this.aBuffer.put(pVar.a, 0, this.dataEnd);
                this.bBuffer.put(pVar.a, 0, this.dataEnd);
                return true;
            }
            throw new Exception(OPEN_FILE_FAILED);
        } catch (Exception e) {
            error(e);
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized boolean writeToCFile() {
        try {
            try {
                String str = this.path;
                File file = new File(str, this.name + TEMP_SUFFIX);
                if (ap.c(file)) {
                    RandomAccessFile randomAccessFile = new RandomAccessFile(file, "rw");
                    randomAccessFile.setLength(this.dataEnd);
                    randomAccessFile.write(this.fastBuffer.a, 0, this.dataEnd);
                    randomAccessFile.close();
                    String str2 = this.path;
                    File file2 = new File(str2, this.name + C_SUFFIX);
                    if (file2.exists()) {
                        if (file2.delete()) {
                        }
                    }
                    if (file.renameTo(file2)) {
                        return true;
                    }
                    warning(new Exception("rename failed"));
                }
            } catch (Exception e) {
                error(e);
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void clear() {
        resetData();
        if (this.writingMode != 0) {
            deleteCFiles();
        }
    }

    public synchronized boolean commit() {
        this.autoCommit = true;
        return commitToCFile();
    }

    public synchronized boolean contains(String str) {
        return this.data.containsKey(str);
    }

    public synchronized void disableAutoCommit() {
        this.autoCommit = false;
    }

    public synchronized void force() {
        if (this.writingMode == 0) {
            this.aBuffer.force();
            this.bBuffer.force();
        }
    }

    public void gc(int i) {
        boolean z;
        int i2;
        Collections.sort(this.invalids);
        mergeInvalids();
        c cVar = this.invalids.get(0);
        int i3 = cVar.b;
        int i4 = this.dataEnd;
        int i5 = i4 - this.invalidBytes;
        int i6 = i5 - 12;
        int i7 = i5 - i3;
        int i8 = i4 - i3;
        if (i6 < i8 + i7) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            this.checksum ^= this.fastBuffer.a(i3, i8);
        }
        int size = this.invalids.size();
        int i9 = size - 1;
        int i10 = this.dataEnd - this.invalids.get(i9).a;
        if (i10 > 0) {
            i2 = size;
        } else {
            i2 = i9;
        }
        int[] iArr = new int[i2 << 1];
        int i11 = cVar.b;
        int i12 = cVar.a;
        for (int i13 = 1; i13 < size; i13++) {
            c cVar2 = this.invalids.get(i13);
            int i14 = cVar2.b - i12;
            byte[] bArr = this.fastBuffer.a;
            System.arraycopy(bArr, i12, bArr, i11, i14);
            int i15 = (i13 - 1) << 1;
            iArr[i15] = i12;
            iArr[i15 + 1] = i12 - i11;
            i11 += i14;
            i12 = cVar2.a;
        }
        if (i10 > 0) {
            byte[] bArr2 = this.fastBuffer.a;
            System.arraycopy(bArr2, i12, bArr2, i11, i10);
            int i16 = i9 << 1;
            iArr[i16] = i12;
            iArr[i16 + 1] = i12 - i11;
        }
        clearInvalid();
        if (z) {
            this.checksum = this.fastBuffer.a(12, i6);
        } else {
            this.checksum ^= this.fastBuffer.a(i3, i7);
        }
        this.dataEnd = i5;
        if (this.writingMode == 0) {
            this.aBuffer.putInt(0, -1);
            this.aBuffer.putLong(4, this.checksum);
            this.aBuffer.position(i3);
            this.aBuffer.put(this.fastBuffer.a, i3, i7);
            this.aBuffer.putInt(0, i6);
            this.bBuffer.putInt(0, i6);
            this.bBuffer.putLong(4, this.checksum);
            this.bBuffer.position(i3);
            this.bBuffer.put(this.fastBuffer.a, i3, i7);
        } else {
            this.fastBuffer.b(0, i6);
            this.fastBuffer.a(4, this.checksum);
        }
        updateOffset(i3, iArr);
        int i17 = i5 + i;
        if (this.fastBuffer.a.length - i17 > TRUNCATE_THRESHOLD) {
            truncate(i17);
        }
        info(GC_FINISH);
    }

    public synchronized Map<String, Object> getAll() {
        Object valueOf;
        int size = this.data.size();
        if (size == 0) {
            return new HashMap();
        }
        HashMap hashMap = new HashMap(((size * 4) / 3) + 1);
        for (Map.Entry<String, f.b> entry : this.data.entrySet()) {
            String key = entry.getKey();
            f.b value = entry.getValue();
            switch (value.a()) {
                case 1:
                    valueOf = Boolean.valueOf(((f.c) value).b);
                    break;
                case 2:
                    valueOf = Integer.valueOf(((f.C0301f) value).b);
                    break;
                case 3:
                    valueOf = Float.valueOf(((f.e) value).b);
                    break;
                case 4:
                    valueOf = Long.valueOf(((f.g) value).b);
                    break;
                case 5:
                    valueOf = Double.valueOf(((f.d) value).b);
                    break;
                case 6:
                    f.i iVar = (f.i) value;
                    if (iVar.b) {
                        valueOf = getStringFromFile(iVar);
                        break;
                    } else {
                        valueOf = iVar.d;
                        break;
                    }
                case 7:
                    f.a aVar = (f.a) value;
                    if (aVar.b) {
                        valueOf = getArrayFromFile(aVar);
                        break;
                    } else {
                        valueOf = aVar.d;
                        break;
                    }
                case 8:
                    f.h hVar = (f.h) value;
                    if (hVar.b) {
                        valueOf = getObjectFromFile(hVar);
                        break;
                    } else {
                        valueOf = ((f.h) value).d;
                        break;
                    }
                default:
                    valueOf = null;
                    break;
            }
            hashMap.put(key, valueOf);
        }
        return hashMap;
    }

    public byte[] getArray(String str) {
        return getArray(str, EMPTY_ARRAY);
    }

    public synchronized boolean getBoolean(String str) {
        return getBoolean(str, false);
    }

    public double getDouble(String str) {
        return getDouble(str, 0.0d);
    }

    public float getFloat(String str) {
        return getFloat(str, 0.0f);
    }

    public int getInt(String str) {
        return getInt(str, 0);
    }

    public synchronized long getLong(String str) {
        f.g gVar;
        gVar = (f.g) this.data.get(str);
        return gVar == null ? 0L : gVar.b;
    }

    public synchronized <T> T getObject(String str) {
        T t;
        try {
            f.h hVar = (f.h) this.data.get(str);
            if (hVar != null) {
                if (hVar.b) {
                    t = (T) getObjectFromFile(hVar);
                } else {
                    t = (T) hVar.d;
                }
                return t;
            }
            return null;
        } catch (Throwable th) {
            throw th;
        }
    }

    public String getString(String str) {
        return getString(str, "");
    }

    public synchronized Set<String> getStringSet(String str) {
        return (Set) getObject(str);
    }

    public void putAll(Map<String, Object> map) {
        putAll(map, null);
    }

    public synchronized void putArray(String str, byte[] bArr) {
        try {
            checkKey(str);
            if (bArr == null) {
                remove(str);
            } else {
                addOrUpdate(str, bArr, bArr, (f.a) this.data.get(str), (byte) 7);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putBoolean(String str, boolean z) {
        try {
            checkKey(str);
            f.c cVar = (f.c) this.data.get(str);
            if (cVar == null) {
                wrapHeader(str, (byte) 1);
                p pVar = this.fastBuffer;
                int i = pVar.b;
                pVar.a(z ? (byte) 1 : (byte) 0);
                updateChange();
                this.data.put(str, new f.c(i, z));
                checkIfCommit();
            } else if (cVar.b != z) {
                cVar.b = z;
                updateBoolean(z ? (byte) 1 : (byte) 0, cVar.a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putDouble(String str, double d) {
        try {
            checkKey(str);
            f.d dVar = (f.d) this.data.get(str);
            if (dVar == null) {
                wrapHeader(str, (byte) 5);
                p pVar = this.fastBuffer;
                int i = pVar.b;
                pVar.a(Double.doubleToRawLongBits(d));
                updateChange();
                this.data.put(str, new f.d(i, d));
                checkIfCommit();
            } else if (dVar.b != d) {
                long doubleToRawLongBits = Double.doubleToRawLongBits(d);
                dVar.b = d;
                updateInt64(doubleToRawLongBits, Double.doubleToRawLongBits(dVar.b) ^ doubleToRawLongBits, dVar.a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putFloat(String str, float f) {
        try {
            checkKey(str);
            f.e eVar = (f.e) this.data.get(str);
            if (eVar == null) {
                wrapHeader(str, (byte) 3);
                p pVar = this.fastBuffer;
                int i = pVar.b;
                pVar.b(Float.floatToRawIntBits(f));
                updateChange();
                this.data.put(str, new f.e(i, f));
                checkIfCommit();
            } else if (eVar.b != f) {
                int floatToRawIntBits = Float.floatToRawIntBits(f);
                eVar.b = f;
                updateInt32(floatToRawIntBits, (Float.floatToRawIntBits(eVar.b) ^ floatToRawIntBits) & 4294967295L, eVar.a);
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putInt(String str, int i) {
        try {
            checkKey(str);
            f.C0301f c0301f = (f.C0301f) this.data.get(str);
            if (c0301f == null) {
                wrapHeader(str, (byte) 2);
                p pVar = this.fastBuffer;
                int i2 = pVar.b;
                pVar.b(i);
                updateChange();
                this.data.put(str, new f.C0301f(i2, i));
                checkIfCommit();
            } else {
                int i3 = c0301f.b;
                if (i3 != i) {
                    c0301f.b = i;
                    updateInt32(i, (i3 ^ i) & 4294967295L, c0301f.a);
                    checkIfCommit();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putLong(String str, long j) {
        try {
            checkKey(str);
            f.g gVar = (f.g) this.data.get(str);
            if (gVar == null) {
                wrapHeader(str, (byte) 4);
                p pVar = this.fastBuffer;
                int i = pVar.b;
                pVar.a(j);
                updateChange();
                this.data.put(str, new f.g(i, j));
                checkIfCommit();
            } else {
                long j2 = gVar.b;
                if (j2 != j) {
                    gVar.b = j;
                    updateInt64(j, j ^ j2, gVar.a);
                    checkIfCommit();
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized <T> void putObject(String str, T t, a<T> aVar) {
        byte[] bArr;
        checkKey(str);
        if (aVar != null) {
            String a2 = aVar.a();
            if (a2 != null && !a2.isEmpty() && a2.length() <= 50) {
                if (this.encoderMap.containsKey(a2)) {
                    if (t == null) {
                        remove(str);
                        return;
                    }
                    try {
                        bArr = aVar.a(t);
                    } catch (Exception e) {
                        error(e);
                        bArr = null;
                    }
                    if (bArr == null) {
                        remove(str);
                        return;
                    }
                    int a3 = p.a(a2);
                    p pVar = new p(a3 + 1 + bArr.length);
                    pVar.a((byte) a3);
                    pVar.b(a2);
                    pVar.a(bArr);
                    addOrUpdate(str, t, pVar.a, (f.h) this.data.get(str), (byte) 8);
                    return;
                }
                throw new IllegalArgumentException("Encoder hasn't been registered");
            }
            throw new IllegalArgumentException("Invalid encoder tag:" + a2);
        }
        throw new IllegalArgumentException("Encoder is null");
    }

    public synchronized void putString(String str, String str2) {
        byte[] bytes;
        try {
            checkKey(str);
            if (str2 == null) {
                remove(str);
            } else {
                f.i iVar = (f.i) this.data.get(str);
                if (str2.length() * 3 < INTERNAL_LIMIT) {
                    fastPutString(str, str2, iVar);
                } else {
                    if (str2.isEmpty()) {
                        bytes = EMPTY_ARRAY;
                    } else {
                        bytes = str2.getBytes(StandardCharsets.UTF_8);
                    }
                    addOrUpdate(str, str2, bytes, iVar, (byte) 6);
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putStringSet(String str, Set<String> set) {
        try {
            if (set == null) {
                remove(str);
            } else {
                putObject(str, set, am.a);
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void remove(String str) {
        try {
            f.b bVar = this.data.get(str);
            if (bVar != null) {
                this.data.remove(str);
                byte a2 = bVar.a();
                String str2 = null;
                if (a2 <= 5) {
                    int a3 = p.a(str);
                    int i = bVar.a;
                    remove(a2, i - (a3 + 2), i + TYPE_SIZE[a2]);
                } else {
                    f.j jVar = (f.j) bVar;
                    remove(a2, jVar.c, jVar.a + jVar.e);
                    if (jVar.b) {
                        str2 = (String) jVar.d;
                    }
                }
                byte b2 = (byte) (a2 | Byte.MIN_VALUE);
                if (this.writingMode == 0) {
                    this.aBuffer.putLong(4, this.checksum);
                    this.aBuffer.put(this.removeStart, b2);
                    this.bBuffer.putLong(4, this.checksum);
                    this.bBuffer.put(this.removeStart, b2);
                } else {
                    this.fastBuffer.a(4, this.checksum);
                }
                this.removeStart = 0;
                if (str2 != null) {
                    ap.a(new File(this.path + this.name, str2));
                }
                checkGC();
                checkIfCommit();
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized String toString() {
        return "FastKV: path:" + this.path + " name:" + this.name;
    }

    private void wrapHeader(String str, byte b2, int i) {
        int a2 = p.a(str);
        checkKeySize(a2);
        this.updateSize = a2 + 2 + i;
        preparePutBytes();
        this.fastBuffer.a(b2);
        putKey(str, a2);
    }

    public synchronized byte[] getArray(String str, byte[] bArr) {
        try {
            f.a aVar = (f.a) this.data.get(str);
            if (aVar != null) {
                return aVar.b ? getArrayFromFile(aVar) : (byte[]) aVar.d;
            }
            return bArr;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean getBoolean(String str, boolean z) {
        f.c cVar = (f.c) this.data.get(str);
        if (cVar != null) {
            z = cVar.b;
        }
        return z;
    }

    public synchronized double getDouble(String str, double d) {
        f.d dVar = (f.d) this.data.get(str);
        if (dVar != null) {
            d = dVar.b;
        }
        return d;
    }

    public synchronized float getFloat(String str, float f) {
        f.e eVar = (f.e) this.data.get(str);
        if (eVar != null) {
            f = eVar.b;
        }
        return f;
    }

    public synchronized int getInt(String str, int i) {
        f.C0301f c0301f = (f.C0301f) this.data.get(str);
        if (c0301f != null) {
            i = c0301f.b;
        }
        return i;
    }

    public synchronized String getString(String str, String str2) {
        try {
            f.i iVar = (f.i) this.data.get(str);
            if (iVar != null) {
                return iVar.b ? getStringFromFile(iVar) : (String) iVar.d;
            }
            return str2;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void putAll(Map<String, Object> map, Map<Class, a> map2) {
        try {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && !key.isEmpty()) {
                    if (value instanceof String) {
                        putString(key, (String) value);
                    } else if (value instanceof Boolean) {
                        putBoolean(key, ((Boolean) value).booleanValue());
                    } else if (value instanceof Integer) {
                        putInt(key, ((Integer) value).intValue());
                    } else if (value instanceof Long) {
                        putLong(key, ((Long) value).longValue());
                    } else if (value instanceof Float) {
                        putFloat(key, ((Float) value).floatValue());
                    } else if (value instanceof Double) {
                        putDouble(key, ((Double) value).doubleValue());
                    } else if (value instanceof Set) {
                        Set set = (Set) value;
                        if (!set.isEmpty() && (set.iterator().next() instanceof String)) {
                            putStringSet(key, (Set) value);
                        }
                    } else if (value instanceof byte[]) {
                        putArray(key, (byte[]) value);
                    } else if (map2 != null) {
                        a aVar = map2.get(value.getClass());
                        if (aVar != null) {
                            putObject(key, value, aVar);
                        } else {
                            warning(new Exception("missing encoder for type:" + value.getClass()));
                        }
                    } else {
                        warning(new Exception("missing encoders"));
                    }
                }
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    private void error(String str) {
        b bVar = this.logger;
        if (bVar != null) {
            bVar.a(this.name, new Exception(str));
        }
    }

    public synchronized long getLong(String str, long j) {
        f.g gVar = (f.g) this.data.get(str);
        if (gVar != null) {
            j = gVar.b;
        }
        return j;
    }

    private void remove(byte b2, int i, int i2) {
        countInvalid(i, i2);
        byte b3 = (byte) (b2 | Byte.MIN_VALUE);
        byte[] bArr = this.fastBuffer.a;
        this.checksum = (((bArr[i] ^ b3) & 255) << ((i & 7) << 3)) ^ this.checksum;
        bArr[i] = b3;
        this.removeStart = i;
    }
}
