package com.beaglebuddy.mpeg;

import com.beaglebuddy.exception.ParseException;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class MPEGFrame {
    private int filePosition;
    private LAMEHeader lameHeader;
    private MPEGAudioSamples mpegAudioSamples;
    private MPEGFrameHeader mpegFrameHeader;
    private MPEGSideInformation mpegSideInformation;
    private VBRIHeader vbriHeader;
    private XingHeader xingHeader;

    public MPEGFrame() {
        this.mpegFrameHeader = null;
        this.mpegSideInformation = null;
        this.xingHeader = null;
        this.vbriHeader = null;
        this.lameHeader = null;
        this.mpegAudioSamples = null;
        this.filePosition = 0;
    }

    public int getFilePosition() {
        return this.filePosition;
    }

    public LAMEHeader getLAMEHeader() {
        return this.lameHeader;
    }

    public MPEGFrameHeader getMPEGFrameHeader() {
        return this.mpegFrameHeader;
    }

    public int getSize() {
        return this.mpegFrameHeader.getFrameSize();
    }

    public VBRIHeader getVBRIHeader() {
        return this.vbriHeader;
    }

    public XingHeader getXingHeader() {
        return this.xingHeader;
    }

    public void setFilePosition(int i) {
        this.filePosition = i;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("mpeg audio frame\n");
        stringBuffer.append("   file position......: " + this.filePosition + "\n");
        StringBuilder sb = new StringBuilder();
        sb.append(this.mpegFrameHeader);
        sb.append("\n");
        stringBuffer.append(sb.toString());
        stringBuffer.append(this.mpegSideInformation + "\n");
        if (this.xingHeader != null) {
            stringBuffer.append(this.xingHeader + "\n");
        }
        if (this.vbriHeader != null) {
            stringBuffer.append(this.vbriHeader + "\n");
        }
        if (this.lameHeader != null) {
            stringBuffer.append(this.lameHeader + "\n");
        }
        stringBuffer.append(this.mpegAudioSamples);
        return stringBuffer.toString();
    }

    public MPEGFrame(InputStream inputStream) throws IOException, ParseException {
        MPEGFrameHeader mPEGFrameHeader = new MPEGFrameHeader(inputStream);
        this.mpegFrameHeader = mPEGFrameHeader;
        int frameSize = mPEGFrameHeader.getFrameSize() - this.mpegFrameHeader.getSize();
        byte[] bArr = new byte[frameSize];
        int read = inputStream.read(bArr);
        if (read == frameSize) {
            this.mpegSideInformation = new MPEGSideInformation(bArr, this.mpegFrameHeader.getSideInfoSize());
            this.mpegAudioSamples = new MPEGAudioSamples(bArr, this.mpegFrameHeader.getSideInfoSize());
        } else if (read != -1) {
            byte[] bArr2 = new byte[1];
            if (inputStream.read(bArr2) == -1) {
                throw new ParseException("EOF", bArr2);
            }
            throw new IOException("Unable to read mpeg audio frame");
        } else {
            throw new ParseException("EOF", bArr);
        }
    }

    public MPEGFrame(byte[] bArr, InputStream inputStream) throws IOException, ParseException {
        int size;
        int size2;
        MPEGFrameHeader mPEGFrameHeader = new MPEGFrameHeader(bArr, inputStream);
        this.mpegFrameHeader = mPEGFrameHeader;
        int frameSize = mPEGFrameHeader.getFrameSize() - this.mpegFrameHeader.getSize();
        byte[] bArr2 = new byte[frameSize];
        int read = inputStream.read(bArr2);
        if (read != frameSize) {
            if (read != -1) {
                byte[] bArr3 = new byte[1];
                if (inputStream.read(bArr3) == -1) {
                    throw new ParseException("EOF", bArr3);
                }
                throw new IOException("Unable to read mpeg audio frame.");
            }
            throw new ParseException("EOF", bArr2);
        }
        MPEGSideInformation mPEGSideInformation = new MPEGSideInformation(bArr2, this.mpegFrameHeader.getSideInfoSize());
        this.mpegSideInformation = mPEGSideInformation;
        int size3 = mPEGSideInformation.getSize();
        if (frameSize - size3 >= 8) {
            try {
                XingHeader xingHeader = new XingHeader(bArr2, size3);
                this.xingHeader = xingHeader;
                size = xingHeader.getSize();
            } catch (ParseException unused) {
                if (this.mpegFrameHeader.isProtectedByCRC()) {
                    try {
                        XingHeader xingHeader2 = new XingHeader(bArr2, size3 - 2);
                        this.xingHeader = xingHeader2;
                        size = xingHeader2.getSize() - 2;
                    } catch (ParseException unused2) {
                    }
                }
            }
            size3 += size;
        }
        if (this.xingHeader == null) {
            if (frameSize - size3 >= 26) {
                VBRIHeader vBRIHeader = new VBRIHeader(bArr2, size3);
                this.vbriHeader = vBRIHeader;
                size2 = vBRIHeader.getSize();
            }
            this.mpegAudioSamples = new MPEGAudioSamples(bArr2, size3);
        }
        if (frameSize - size3 >= 20) {
            LAMEHeader lAMEHeader = new LAMEHeader(bArr2, size3);
            this.lameHeader = lAMEHeader;
            size2 = lAMEHeader.getSize();
        }
        this.mpegAudioSamples = new MPEGAudioSamples(bArr2, size3);
        size3 += size2;
        this.mpegAudioSamples = new MPEGAudioSamples(bArr2, size3);
    }
}
