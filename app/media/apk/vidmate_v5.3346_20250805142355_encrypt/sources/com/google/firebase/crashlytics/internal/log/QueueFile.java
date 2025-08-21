package com.google.firebase.crashlytics.internal.log;

import c.b;
import com.google.firebase.crashlytics.internal.proto.CodedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.util.NoSuchElementException;
import java.util.logging.Level;
import java.util.logging.Logger;
/* loaded from: classes.dex */
class QueueFile implements Closeable {

    /* renamed from: g  reason: collision with root package name */
    public static final Logger f683g = Logger.getLogger(QueueFile.class.getName());

    /* renamed from: a  reason: collision with root package name */
    public final RandomAccessFile f684a;

    /* renamed from: b  reason: collision with root package name */
    public int f685b;

    /* renamed from: c  reason: collision with root package name */
    public int f686c;

    /* renamed from: d  reason: collision with root package name */
    public Element f687d;
    public Element e;

    /* renamed from: f  reason: collision with root package name */
    public final byte[] f688f;

    /* loaded from: classes.dex */
    public static class Element {

        /* renamed from: c  reason: collision with root package name */
        public static final Element f691c = new Element(0, 0);

        /* renamed from: a  reason: collision with root package name */
        public final int f692a;

        /* renamed from: b  reason: collision with root package name */
        public final int f693b;

        public Element(int i6, int i7) {
            this.f692a = i6;
            this.f693b = i7;
        }

        public String toString() {
            return getClass().getSimpleName() + "[position = " + this.f692a + ", length = " + this.f693b + "]";
        }
    }

    /* loaded from: classes.dex */
    public interface ElementReader {
        void read(InputStream inputStream, int i6);
    }

    public QueueFile(File file) {
        byte[] bArr = new byte[16];
        this.f688f = bArr;
        if (!file.exists()) {
            File file2 = new File(file.getPath() + ".tmp");
            RandomAccessFile randomAccessFile = new RandomAccessFile(file2, "rwd");
            try {
                randomAccessFile.setLength(4096L);
                randomAccessFile.seek(0L);
                byte[] bArr2 = new byte[16];
                int[] iArr = {CodedOutputStream.DEFAULT_BUFFER_SIZE, 0, 0, 0};
                int i6 = 0;
                int i7 = 0;
                for (int i8 = 4; i6 < i8; i8 = 4) {
                    int i9 = iArr[i6];
                    bArr2[i7] = (byte) (i9 >> 24);
                    bArr2[i7 + 1] = (byte) (i9 >> 16);
                    bArr2[i7 + 2] = (byte) (i9 >> 8);
                    bArr2[i7 + 3] = (byte) i9;
                    i7 += 4;
                    i6++;
                }
                randomAccessFile.write(bArr2);
                randomAccessFile.close();
                if (!file2.renameTo(file)) {
                    throw new IOException("Rename failed!");
                }
            } catch (Throwable th) {
                randomAccessFile.close();
                throw th;
            }
        }
        RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "rwd");
        this.f684a = randomAccessFile2;
        randomAccessFile2.seek(0L);
        randomAccessFile2.readFully(bArr);
        int u5 = u(bArr, 0);
        this.f685b = u5;
        if (u5 <= randomAccessFile2.length()) {
            this.f686c = u(bArr, 4);
            int u6 = u(bArr, 8);
            int u7 = u(bArr, 12);
            this.f687d = m(u6);
            this.e = m(u7);
            return;
        }
        StringBuilder c6 = b.c("File is truncated. Expected length: ");
        c6.append(this.f685b);
        c6.append(", Actual length: ");
        c6.append(randomAccessFile2.length());
        throw new IOException(c6.toString());
    }

    public static int u(byte[] bArr, int i6) {
        return ((bArr[i6] & 255) << 24) + ((bArr[i6 + 1] & 255) << 16) + ((bArr[i6 + 2] & 255) << 8) + (bArr[i6 + 3] & 255);
    }

    public final void F(byte[] bArr, int i6, int i7, int i8) {
        int H = H(i6);
        int i9 = H + i8;
        int i10 = this.f685b;
        if (i9 <= i10) {
            this.f684a.seek(H);
            this.f684a.readFully(bArr, i7, i8);
            return;
        }
        int i11 = i10 - H;
        this.f684a.seek(H);
        this.f684a.readFully(bArr, i7, i11);
        this.f684a.seek(16L);
        this.f684a.readFully(bArr, i7 + i11, i8 - i11);
    }

    public final void G(byte[] bArr, int i6, int i7, int i8) {
        int H = H(i6);
        int i9 = H + i8;
        int i10 = this.f685b;
        if (i9 <= i10) {
            this.f684a.seek(H);
            this.f684a.write(bArr, i7, i8);
            return;
        }
        int i11 = i10 - H;
        this.f684a.seek(H);
        this.f684a.write(bArr, i7, i11);
        this.f684a.seek(16L);
        this.f684a.write(bArr, i7 + i11, i8 - i11);
    }

    public final int H(int i6) {
        int i7 = this.f685b;
        if (i6 >= i7) {
            return (i6 + 16) - i7;
        }
        return i6;
    }

    public final void I(int i6, int i7, int i8, int i9) {
        byte[] bArr = this.f688f;
        int[] iArr = {i6, i7, i8, i9};
        int i10 = 0;
        for (int i11 = 0; i11 < 4; i11++) {
            int i12 = iArr[i11];
            bArr[i10] = (byte) (i12 >> 24);
            bArr[i10 + 1] = (byte) (i12 >> 16);
            bArr[i10 + 2] = (byte) (i12 >> 8);
            bArr[i10 + 3] = (byte) i12;
            i10 += 4;
        }
        this.f684a.seek(0L);
        this.f684a.write(this.f688f);
    }

    public final void a(int i6) {
        int i7 = i6 + 4;
        int usedBytes = this.f685b - usedBytes();
        if (usedBytes >= i7) {
            return;
        }
        int i8 = this.f685b;
        do {
            usedBytes += i8;
            i8 <<= 1;
        } while (usedBytes < i7);
        this.f684a.setLength(i8);
        this.f684a.getChannel().force(true);
        Element element = this.e;
        int H = H(element.f692a + 4 + element.f693b);
        if (H < this.f687d.f692a) {
            FileChannel channel = this.f684a.getChannel();
            channel.position(this.f685b);
            long j6 = H - 4;
            if (channel.transferTo(16L, j6, channel) != j6) {
                throw new AssertionError("Copied insufficient number of bytes!");
            }
        }
        int i9 = this.e.f692a;
        int i10 = this.f687d.f692a;
        if (i9 < i10) {
            int i11 = (this.f685b + i9) - 16;
            I(i8, this.f686c, i10, i11);
            this.e = new Element(i11, this.e.f693b);
        } else {
            I(i8, this.f686c, i10, i9);
        }
        this.f685b = i8;
    }

    public void add(byte[] bArr) {
        add(bArr, 0, bArr.length);
    }

    public synchronized void clear() {
        I(CodedOutputStream.DEFAULT_BUFFER_SIZE, 0, 0, 0);
        this.f686c = 0;
        Element element = Element.f691c;
        this.f687d = element;
        this.e = element;
        if (this.f685b > 4096) {
            this.f684a.setLength((long) CodedOutputStream.DEFAULT_BUFFER_SIZE);
            this.f684a.getChannel().force(true);
        }
        this.f685b = CodedOutputStream.DEFAULT_BUFFER_SIZE;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        this.f684a.close();
    }

    public synchronized void forEach(ElementReader elementReader) {
        int i6 = this.f687d.f692a;
        for (int i7 = 0; i7 < this.f686c; i7++) {
            Element m6 = m(i6);
            elementReader.read(new ElementInputStream(m6), m6.f693b);
            i6 = H(m6.f692a + 4 + m6.f693b);
        }
    }

    public boolean hasSpaceFor(int i6, int i7) {
        if (usedBytes() + 4 + i6 <= i7) {
            return true;
        }
        return false;
    }

    public synchronized boolean isEmpty() {
        boolean z5;
        if (this.f686c == 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        return z5;
    }

    public final Element m(int i6) {
        if (i6 == 0) {
            return Element.f691c;
        }
        this.f684a.seek(i6);
        return new Element(i6, this.f684a.readInt());
    }

    public synchronized byte[] peek() {
        if (isEmpty()) {
            return null;
        }
        Element element = this.f687d;
        int i6 = element.f693b;
        byte[] bArr = new byte[i6];
        F(bArr, element.f692a + 4, 0, i6);
        return bArr;
    }

    public synchronized void remove() {
        if (!isEmpty()) {
            if (this.f686c == 1) {
                clear();
            } else {
                Element element = this.f687d;
                int H = H(element.f692a + 4 + element.f693b);
                F(this.f688f, H, 0, 4);
                int u5 = u(this.f688f, 0);
                I(this.f685b, this.f686c - 1, H, this.e.f692a);
                this.f686c--;
                this.f687d = new Element(H, u5);
            }
        } else {
            throw new NoSuchElementException();
        }
    }

    public synchronized int size() {
        return this.f686c;
    }

    public String toString() {
        final StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName());
        sb.append('[');
        sb.append("fileLength=");
        sb.append(this.f685b);
        sb.append(", size=");
        sb.append(this.f686c);
        sb.append(", first=");
        sb.append(this.f687d);
        sb.append(", last=");
        sb.append(this.e);
        sb.append(", element lengths=[");
        try {
            forEach(new ElementReader() { // from class: com.google.firebase.crashlytics.internal.log.QueueFile.1

                /* renamed from: a  reason: collision with root package name */
                public boolean f689a = true;

                @Override // com.google.firebase.crashlytics.internal.log.QueueFile.ElementReader
                public void read(InputStream inputStream, int i6) {
                    if (this.f689a) {
                        this.f689a = false;
                    } else {
                        sb.append(", ");
                    }
                    sb.append(i6);
                }
            });
        } catch (IOException e) {
            f683g.log(Level.WARNING, "read error", (Throwable) e);
        }
        sb.append("]]");
        return sb.toString();
    }

    public int usedBytes() {
        if (this.f686c == 0) {
            return 16;
        }
        Element element = this.e;
        int i6 = element.f692a;
        int i7 = this.f687d.f692a;
        if (i6 >= i7) {
            return (i6 - i7) + 4 + element.f693b + 16;
        }
        return (((i6 + 4) + element.f693b) + this.f685b) - i7;
    }

    public synchronized void add(byte[] bArr, int i6, int i7) {
        int H;
        if (bArr != null) {
            if ((i6 | i7) >= 0 && i7 <= bArr.length - i6) {
                a(i7);
                boolean isEmpty = isEmpty();
                if (isEmpty) {
                    H = 16;
                } else {
                    Element element = this.e;
                    H = H(element.f692a + 4 + element.f693b);
                }
                Element element2 = new Element(H, i7);
                byte[] bArr2 = this.f688f;
                bArr2[0] = (byte) (i7 >> 24);
                bArr2[1] = (byte) (i7 >> 16);
                bArr2[2] = (byte) (i7 >> 8);
                bArr2[3] = (byte) i7;
                G(bArr2, H, 0, 4);
                G(bArr, H + 4, i6, i7);
                I(this.f685b, this.f686c + 1, isEmpty ? H : this.f687d.f692a, H);
                this.e = element2;
                this.f686c++;
                if (isEmpty) {
                    this.f687d = element2;
                }
            } else {
                throw new IndexOutOfBoundsException();
            }
        } else {
            throw new NullPointerException("buffer");
        }
    }

    public synchronized void peek(ElementReader elementReader) {
        if (this.f686c > 0) {
            elementReader.read(new ElementInputStream(this.f687d), this.f687d.f693b);
        }
    }

    /* loaded from: classes.dex */
    public final class ElementInputStream extends InputStream {

        /* renamed from: a  reason: collision with root package name */
        public int f694a;

        /* renamed from: b  reason: collision with root package name */
        public int f695b;

        public ElementInputStream(Element element) {
            Logger logger = QueueFile.f683g;
            this.f694a = QueueFile.this.H(element.f692a + 4);
            this.f695b = element.f693b;
        }

        @Override // java.io.InputStream
        public int read(byte[] bArr, int i6, int i7) {
            Logger logger = QueueFile.f683g;
            if (bArr != null) {
                if ((i6 | i7) >= 0 && i7 <= bArr.length - i6) {
                    int i8 = this.f695b;
                    if (i8 > 0) {
                        if (i7 > i8) {
                            i7 = i8;
                        }
                        QueueFile.this.F(bArr, this.f694a, i6, i7);
                        this.f694a = QueueFile.this.H(this.f694a + i7);
                        this.f695b -= i7;
                        return i7;
                    }
                    return -1;
                }
                throw new ArrayIndexOutOfBoundsException();
            }
            throw new NullPointerException("buffer");
        }

        @Override // java.io.InputStream
        public int read() {
            if (this.f695b == 0) {
                return -1;
            }
            QueueFile.this.f684a.seek(this.f694a);
            int read = QueueFile.this.f684a.read();
            this.f694a = QueueFile.this.H(this.f694a + 1);
            this.f695b--;
            return read;
        }
    }
}
