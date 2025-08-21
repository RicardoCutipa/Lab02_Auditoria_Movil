package com.beaglebuddy.mpeg;

import com.beaglebuddy.exception.ParseException;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
/* loaded from: classes.dex */
public class MPEGSideInformation {
    public static final int HEADER_MAX_SIZE = 32;
    public static final int HEADER_MIN_SIZE = 17;
    private byte[] data;

    public MPEGSideInformation() {
        this.data = null;
    }

    public byte[] getData() {
        return this.data;
    }

    public int getSize() {
        byte[] bArr = this.data;
        if (bArr == null) {
            return 0;
        }
        return bArr.length;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("mpeg audio frame side information\n");
        stringBuffer.append("   size.: " + this.data.length + " bytes\n");
        StringBuilder sb = new StringBuilder();
        sb.append("   bytes: ");
        sb.append(Utility.hex(this.data, 10));
        stringBuffer.append(sb.toString());
        return stringBuffer.toString();
    }

    public MPEGSideInformation(byte[] bArr, int i) throws ParseException {
        if (i != 17 && i != 32) {
            throw new ParseException("Invalid size specified for MPEG side information, " + i + ".  It must be either 17 or 32.", bArr);
        } else if (bArr.length >= i) {
            byte[] bArr2 = new byte[i];
            this.data = bArr2;
            System.arraycopy(bArr, 0, bArr2, 0, i);
        } else {
            throw new ParseException("MPEG audio frame size, " + bArr.length + ", is too small for the " + i + " byte MPEG side information.", bArr);
        }
    }

    public MPEGSideInformation(InputStream inputStream, int i) throws IOException, ParseException {
        if (i != 17 && i != 32) {
            throw new ParseException("Invalid size specified for MPEG side information, " + i + ".  It must be either 17 or 32.", new byte[0]);
        }
        byte[] bArr = new byte[i];
        this.data = bArr;
        int read = inputStream.read(bArr);
        if (read != this.data.length) {
            if (read != -1) {
                if (inputStream.read() == -1) {
                    throw new ParseException("EOF reached while reading the MPEG side information.", this.data);
                }
                throw new IOException("Unable to read the side information from the mpeg audio frame in the mp3 file.");
            }
            throw new ParseException("EOF reached while reading the MPEG side information.", this.data);
        }
    }
}
