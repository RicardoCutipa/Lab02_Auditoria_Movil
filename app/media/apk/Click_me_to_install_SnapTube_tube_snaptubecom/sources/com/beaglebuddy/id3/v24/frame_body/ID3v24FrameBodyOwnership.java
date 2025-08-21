package com.beaglebuddy.id3.v24.frame_body;

import com.beaglebuddy.id3.enums.Currency;
import com.beaglebuddy.id3.enums.v24.Encoding;
import com.beaglebuddy.id3.enums.v24.FrameType;
import com.beaglebuddy.id3.pojo.Price;
import com.beaglebuddy.util.Utility;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Vector;
/* loaded from: classes.dex */
public class ID3v24FrameBodyOwnership extends ID3v24FrameBody {
    private static final int PURCHASE_DATE_SIZE = 8;
    private Encoding encoding;
    private List<Price> prices;
    private String purchaseDate;
    private String seller;

    public ID3v24FrameBodyOwnership() {
        this(Encoding.ISO_8859_1, new Vector(), Utility.formateDate(null), "");
    }

    public Encoding getEncoding() {
        return this.encoding;
    }

    public List<Price> getPrices() {
        return this.prices;
    }

    public String getPurchaseDate() {
        return this.purchaseDate;
    }

    public String getSeller() {
        return this.seller;
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void parse() throws IllegalArgumentException {
        try {
            setEncoding(Encoding.valueOf(this.buffer[0]));
        } catch (IllegalArgumentException unused) {
            setEncoding(Encoding.ISO_8859_1);
        }
        Encoding encoding = Encoding.ISO_8859_1;
        int nextNullTerminator = getNextNullTerminator(1, encoding);
        this.nullTerminatorIndex = nextNullTerminator;
        String[] split = new String(this.buffer, 1, nextNullTerminator - 1, encoding.getCharacterSet()).trim().split("/");
        Vector vector = new Vector();
        for (String str : split) {
            vector.add(new Price(Currency.getCurrency(str.substring(0, 3)), str.substring(3)));
        }
        setPrices(vector);
        int i = this.nullTerminatorIndex + 1;
        this.nullTerminatorIndex = i;
        this.purchaseDate = new String(this.buffer, i, 8, Encoding.ISO_8859_1.getCharacterSet()).trim();
        int i2 = this.nullTerminatorIndex + 8;
        this.nullTerminatorIndex = i2;
        byte[] bArr = this.buffer;
        this.seller = new String(bArr, i2, bArr.length - i2, this.encoding.getCharacterSet()).trim();
        this.dirty = false;
    }

    @Override // com.beaglebuddy.id3.v24.frame_body.ID3v24FrameBody
    public void setBuffer() {
        if (isDirty()) {
            Encoding encoding = Encoding.ISO_8859_1;
            byte[] stringToBytes = ID3v24FrameBodyUtility.stringToBytes(encoding, ID3v24FrameBodyUtility.pricesToString(this.prices));
            byte[] stringToBytes2 = ID3v24FrameBodyUtility.stringToBytes(encoding, this.purchaseDate);
            byte[] stringToBytes3 = ID3v24FrameBodyUtility.stringToBytes(this.encoding, this.seller);
            byte[] bArr = new byte[stringToBytes.length + 1 + stringToBytes2.length + stringToBytes3.length];
            this.buffer = bArr;
            bArr[0] = (byte) this.encoding.ordinal();
            System.arraycopy(stringToBytes, 0, this.buffer, 1, stringToBytes.length);
            int length = stringToBytes.length + 1;
            System.arraycopy(stringToBytes2, 0, this.buffer, length, stringToBytes2.length);
            System.arraycopy(stringToBytes3, 0, this.buffer, length + stringToBytes2.length, stringToBytes3.length);
            this.dirty = false;
        }
    }

    public void setEncoding(Encoding encoding) {
        if (encoding != null) {
            this.encoding = encoding;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The encoding field in the " + this.frameType.getId() + " frame may not be null.");
    }

    public void setPrices(List<Price> list) {
        if (list != null) {
            if (list.size() == 0) {
                list.add(new Price(Currency.USD, "0.00"));
            }
            for (Price price : list) {
                if (price.getCurrency() == null) {
                    throw new IllegalArgumentException("Invalid price list.  It contains two different " + price.getCurrency().getCode() + " prices.");
                }
            }
            this.dirty = true;
            this.prices = list;
            return;
        }
        throw new IllegalArgumentException("The prices field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    public void setPurchaseDate(String str) {
        if (str != null && str.length() == 8 && str.matches("\\d{8}")) {
            try {
                int intValue = Integer.valueOf(str.substring(5, 6)).intValue();
                if (intValue >= 1 && intValue <= 12) {
                    try {
                        int intValue2 = Integer.valueOf(str.substring(7, 8)).intValue();
                        if (intValue2 >= 1 && intValue2 <= 31) {
                            this.purchaseDate = str;
                            this.dirty = true;
                            return;
                        }
                        throw new IllegalArgumentException("The purchase date field in the " + this.frameType.getId() + " frame contains an invalid value, " + str + ".  It must have the format YYYYMMDD.");
                    } catch (NumberFormatException unused) {
                        throw new IllegalArgumentException("The purchase date field in the " + this.frameType.getId() + " frame contains an invalid value, " + str + ".  It must have the format YYYYMMDD.");
                    }
                }
                throw new IllegalArgumentException("The purchase date field in the " + this.frameType.getId() + " frame contains an invalid value, " + str + ".  It must have the format YYYYMMDD.");
            } catch (NumberFormatException unused2) {
                throw new IllegalArgumentException("The purchase date field in the " + this.frameType.getId() + " frame contains an invalid value, " + str + ".  It must have the format YYYYMMDD.");
            }
        }
        throw new IllegalArgumentException("The purchase date field in the " + this.frameType.getId() + " frame contains an invalid value, " + str + ".  It must have the format YYYYMMDD.");
    }

    public void setSeller(String str) {
        if (str != null && str.length() != 0) {
            this.seller = str;
            this.dirty = true;
            return;
        }
        throw new IllegalArgumentException("The seller field in the " + this.frameType.getId() + " frame may not be empty.");
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("frame body: ownership\n");
        stringBuffer.append("   bytes............: " + this.buffer.length + " bytes\n");
        stringBuffer.append("                      " + Utility.hex(this.buffer, 22) + "\n");
        stringBuffer.append("   encoding.........: " + this.encoding + "\n");
        stringBuffer.append("   price(s).........: " + ID3v24FrameBodyUtility.pricesToString(this.prices) + "\n");
        stringBuffer.append("   purchase date....: " + this.purchaseDate + "\n");
        stringBuffer.append("   seller...........: " + this.seller + "\n");
        return stringBuffer.toString();
    }

    public ID3v24FrameBodyOwnership(Encoding encoding, List<Price> list, String str, String str2) {
        super(FrameType.OWNERSHIP);
        setEncoding(encoding);
        setPrices(list);
        setPurchaseDate(str);
        setSeller(str2);
        this.dirty = true;
    }

    public ID3v24FrameBodyOwnership(InputStream inputStream, int i) throws IOException {
        super(inputStream, FrameType.OWNERSHIP, i);
    }
}
