package com.beaglebuddy.id3.v23;

import com.beaglebuddy.id3.enums.ID3TagVersion;
import com.beaglebuddy.id3.enums.v23.FrameType;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.util.Iterator;
import java.util.List;
import java.util.Vector;
/* loaded from: classes.dex */
public class ID3v23Tag {
    public static int DEFAULT_PADDING_SIZE = 256;
    private ID3v23TagExtendedHeader extendedHeader;
    private List<ID3v23Frame> frames;
    private ID3v23TagHeader header;
    private List<ID3v23Frame> invalidFrames;
    private byte[] padding;

    public ID3v23Tag() {
        this.header = new ID3v23TagHeader();
        this.extendedHeader = null;
        this.frames = new Vector();
        this.invalidFrames = new Vector();
        this.padding = new byte[DEFAULT_PADDING_SIZE];
    }

    public ID3v23Frame addFrame(FrameType frameType) {
        return addFrame(new ID3v23Frame(frameType));
    }

    public ID3v23TagExtendedHeader getExtendedHeader() throws IllegalStateException {
        if (this.header.isExtendedHeaderPresent()) {
            return this.extendedHeader;
        }
        throw new IllegalStateException("The extended header may not be read from the ID3v2.3 tag header when the extendedHeaderPresent flag is false.");
    }

    public ID3v23Frame getFrame(FrameType frameType) {
        for (ID3v23Frame iD3v23Frame : this.frames) {
            if (iD3v23Frame.getHeader().getFrameType() == frameType) {
                return iD3v23Frame;
            }
        }
        return null;
    }

    public List<ID3v23Frame> getFrames() {
        return this.frames;
    }

    public ID3v23TagHeader getHeader() {
        return this.header;
    }

    public List<ID3v23Frame> getInvalidFrames() {
        return this.invalidFrames;
    }

    public byte[] getPadding() {
        return this.padding;
    }

    public int getSize() {
        return this.header.getSize() + this.header.getTagSize();
    }

    public ID3TagVersion getVersion() {
        return ID3TagVersion.ID3V2_3;
    }

    public boolean isDirty() {
        boolean isDirty = this.header.isDirty();
        if (this.header.isExtendedHeaderPresent()) {
            if (!isDirty && !this.extendedHeader.isDirty()) {
                isDirty = false;
            } else {
                isDirty = true;
            }
        }
        if (!isDirty) {
            for (ID3v23Frame iD3v23Frame : this.frames) {
                if (iD3v23Frame.isDirty()) {
                    isDirty = true;
                }
            }
        }
        return isDirty;
    }

    public ID3v23Frame removeFrame(FrameType frameType) {
        ID3v23Frame iD3v23Frame;
        Iterator<ID3v23Frame> it2 = this.frames.iterator();
        while (true) {
            if (it2.hasNext()) {
                iD3v23Frame = it2.next();
                if (iD3v23Frame.getHeader().getFrameType() == frameType) {
                    break;
                }
            } else {
                iD3v23Frame = null;
                break;
            }
        }
        if (iD3v23Frame != null) {
            this.frames.remove(iD3v23Frame);
        }
        return iD3v23Frame;
    }

    public List<ID3v23Frame> removeFrames(FrameType frameType) {
        Vector vector = new Vector();
        for (ID3v23Frame iD3v23Frame : this.frames) {
            if (iD3v23Frame.getHeader().getFrameType() == frameType) {
                vector.add(iD3v23Frame);
            }
        }
        Iterator it2 = vector.iterator();
        while (it2.hasNext()) {
            this.frames.remove((ID3v23Frame) it2.next());
        }
        return vector;
    }

    public void save(OutputStream outputStream) throws IOException {
        setBuffer();
        this.header.save(outputStream);
        if (this.header.isExtendedHeaderPresent()) {
            this.extendedHeader.save(outputStream);
        }
        for (ID3v23Frame iD3v23Frame : this.frames) {
            iD3v23Frame.save(outputStream);
        }
        outputStream.write(this.padding);
    }

    public void setBuffer() {
        this.header.setBuffer();
        int size = this.header.getSize();
        if (this.header.isExtendedHeaderPresent()) {
            this.extendedHeader.setBuffer();
            size += this.extendedHeader.getSize();
        }
        for (ID3v23Frame iD3v23Frame : this.frames) {
            iD3v23Frame.setBuffer();
            size += iD3v23Frame.getSize();
        }
        this.header.setTagSize((size + getPadding().length) - 10);
        this.header.setBuffer();
    }

    public void setExtendedHeader(ID3v23TagExtendedHeader iD3v23TagExtendedHeader) {
        boolean z;
        this.extendedHeader = iD3v23TagExtendedHeader;
        ID3v23TagHeader iD3v23TagHeader = this.header;
        if (iD3v23TagExtendedHeader != null) {
            z = true;
        } else {
            z = false;
        }
        iD3v23TagHeader.setExtendedHeaderPresent(z);
    }

    public void setFrames(List<ID3v23Frame> list) {
        this.frames = list;
    }

    public void setHeader(ID3v23TagHeader iD3v23TagHeader) {
        this.header = iD3v23TagHeader;
    }

    public void setPadding(int i) {
        this.padding = new byte[i];
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("ID3v2.3 tag\n");
        stringBuffer.append("   num frames: " + this.frames.size() + "\n");
        stringBuffer.append("   tag size..: " + (getSize() - this.padding.length) + " bytes\n");
        stringBuffer.append("   padding...: " + this.padding.length + " bytes\n");
        StringBuilder sb = new StringBuilder();
        sb.append(this.header.toString());
        sb.append("\n");
        stringBuffer.append(sb.toString());
        if (this.header.isExtendedHeaderPresent()) {
            stringBuffer.append(this.extendedHeader.toString() + "\n");
        }
        for (ID3v23Frame iD3v23Frame : this.frames) {
            stringBuffer.append(iD3v23Frame.toString());
        }
        return stringBuffer.toString();
    }

    public ID3v23Frame addFrame(ID3v23Frame iD3v23Frame) {
        this.frames.add(iD3v23Frame);
        return iD3v23Frame;
    }

    public List<ID3v23Frame> getFrames(FrameType frameType) {
        Vector vector = new Vector();
        for (ID3v23Frame iD3v23Frame : this.frames) {
            if (iD3v23Frame.getHeader().getFrameType() == frameType) {
                vector.add(iD3v23Frame);
            }
        }
        return vector;
    }

    public ID3v23Tag(InputStream inputStream) throws IOException {
        int i;
        ID3v23TagHeader iD3v23TagHeader = new ID3v23TagHeader(inputStream);
        this.header = iD3v23TagHeader;
        if (iD3v23TagHeader.isExtendedHeaderPresent()) {
            this.extendedHeader = new ID3v23TagExtendedHeader(inputStream);
        }
        this.frames = new Vector();
        this.invalidFrames = new Vector();
        int tagSize = this.header.getTagSize() + 10;
        int size = this.header.getSize();
        int size2 = this.header.isExtendedHeaderPresent() ? this.extendedHeader.getSize() : 0;
        while (true) {
            i = size + size2;
            if (i >= tagSize) {
                break;
            }
            ID3v23FrameHeader iD3v23FrameHeader = new ID3v23FrameHeader(inputStream);
            if (iD3v23FrameHeader.isPadding()) {
                break;
            }
            ID3v23Frame iD3v23Frame = new ID3v23Frame(iD3v23FrameHeader, inputStream);
            if (iD3v23Frame.isValid()) {
                this.frames.add(iD3v23Frame);
            } else {
                this.invalidFrames.add(iD3v23Frame);
            }
            size = i + iD3v23Frame.getHeader().getSize();
            size2 = iD3v23Frame.getBody().getSize();
        }
        int i2 = tagSize - i;
        this.padding = new byte[i2];
        if (i < tagSize) {
            int i3 = i2 - 1;
            byte[] bArr = new byte[i3];
            inputStream.read(bArr);
            System.arraycopy(bArr, 0, this.padding, 1, i3);
        }
    }

    public void removeFrames() {
        this.frames = new Vector();
    }

    public void save(RandomAccessFile randomAccessFile) throws IOException {
        setBuffer();
        this.header.save(randomAccessFile);
        if (this.header.isExtendedHeaderPresent()) {
            this.extendedHeader.save(randomAccessFile);
        }
        for (ID3v23Frame iD3v23Frame : this.frames) {
            iD3v23Frame.save(randomAccessFile);
        }
        randomAccessFile.write(this.padding);
    }
}
