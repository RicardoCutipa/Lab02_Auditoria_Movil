package com.beaglebuddy.ape;

import com.beaglebuddy.exception.ParseException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
/* loaded from: classes.dex */
public class APETag {
    private int filePosition;
    private APEFooter footer;
    private APEHeader header;
    private Vector<APEItem> items;
    private int size;
    private int version;

    public APETag(RandomAccessFile randomAccessFile) throws IOException, ParseException {
        int i;
        int numItems;
        byte[] bArr;
        try {
            bArr = new byte[32];
        } catch (ParseException unused) {
            findEnd(randomAccessFile);
        }
        if (randomAccessFile.read(bArr) == 32) {
            this.header = new APEHeader(bArr);
            this.filePosition = 0;
            APEHeader aPEHeader = this.header;
            if (aPEHeader != null) {
                this.version = aPEHeader.getVersion();
                this.size = this.header.getTagSize() + this.header.getSize();
                numItems = this.header.getNumItems();
            } else {
                this.version = this.footer.getVersion();
                int tagSize = this.footer.getTagSize();
                if (this.version == 2 && this.footer.getFlags().isTagContainsHeader()) {
                    i = 32;
                } else {
                    i = 0;
                }
                this.size = tagSize + i;
                numItems = this.footer.getNumItems();
            }
            APEFooter aPEFooter = this.header;
            int tagSize2 = (aPEFooter == null ? this.footer : aPEFooter).getTagSize();
            byte[] bArr2 = new byte[tagSize2];
            if (randomAccessFile.read(bArr2) == tagSize2) {
                this.items = new Vector<>();
                int i2 = 0;
                for (int i3 = 0; i3 < numItems; i3++) {
                    APEItem aPEItem = new APEItem(bArr2, i2);
                    this.items.add(aPEItem);
                    i2 += aPEItem.getSize();
                }
                int i4 = this.size;
                if (i2 < i4 && this.footer == null && i4 - i2 >= 32) {
                    byte[] bArr3 = new byte[32];
                    System.arraycopy(bArr2, i2, bArr3, 0, 32);
                    this.footer = new APEFooter(bArr3);
                    return;
                }
                return;
            }
            throw new IOException("Unable to read the APE tag items.");
        }
        throw new IOException("Unable to read the APEv2 tag header.");
    }

    private void findEnd(RandomAccessFile randomAccessFile) throws IOException, ParseException {
        byte[] bArr = new byte[32];
        try {
            randomAccessFile.seek(randomAccessFile.length() - 32);
        } catch (ParseException unused) {
            randomAccessFile.seek(randomAccessFile.length() - 160);
            if (randomAccessFile.read(bArr) == 32) {
                this.footer = new APEFooter(bArr);
                randomAccessFile.seek((randomAccessFile.length() - 128) - this.footer.getTagSize());
            } else {
                throw new IOException("Unable to read the APE tag footer.");
            }
        }
        if (randomAccessFile.read(bArr) == 32) {
            this.footer = new APEFooter(bArr);
            randomAccessFile.seek(randomAccessFile.length() - this.footer.getTagSize());
            this.filePosition = (int) randomAccessFile.getFilePointer();
            if (this.footer.getFlags().isTagContainsHeader()) {
                randomAccessFile.seek(randomAccessFile.getFilePointer() - 32);
                this.filePosition = (int) randomAccessFile.getFilePointer();
                if (randomAccessFile.read(bArr) == 32) {
                    this.header = new APEHeader(bArr);
                    return;
                }
                throw new IOException("Unable to read the APE tag header.");
            }
            return;
        }
        throw new IOException("Unable to read the APE tag footer.");
    }

    public int getFilePosition() {
        return this.filePosition;
    }

    public APEFooter getFooter() {
        return this.footer;
    }

    public APEHeader getHeader() {
        return this.header;
    }

    public List<APEItem> getItems() {
        return this.items;
    }

    public int getSize() {
        return this.size;
    }

    public int getVersion() {
        APEFooter aPEFooter = this.header;
        if (aPEFooter == null) {
            aPEFooter = this.footer;
        }
        return aPEFooter.getVersion();
    }

    public String getVersionString() {
        return "APEv" + getVersion();
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("APEv" + getVersion() + " tag\n");
        stringBuffer.append("   file position: " + this.filePosition + "\n");
        stringBuffer.append("   size.........: " + this.size + " bytes\n");
        stringBuffer.append("   header.......: " + this.header + "\n");
        stringBuffer.append("   items........: " + this.items.size() + "\n");
        Iterator<APEItem> it2 = this.items.iterator();
        while (it2.hasNext()) {
            stringBuffer.append("      " + it2.next() + "\n");
        }
        stringBuffer.append("   footer.......: " + this.footer);
        return stringBuffer.toString();
    }
}
