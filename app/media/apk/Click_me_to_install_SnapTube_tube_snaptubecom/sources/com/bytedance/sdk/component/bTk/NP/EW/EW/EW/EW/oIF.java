package com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW;

import android.content.Context;
import android.database.Cursor;
import android.text.TextUtils;
import com.bytedance.sdk.component.bTk.NP.EW.dZO;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oIF extends lc {
    protected List<String> EW;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW lc;

    public oIF(Context context, com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew) {
        super(context);
        this.EW = new ArrayList();
        this.lc = ew;
        if (ew == null) {
            this.lc = com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW.lc();
        }
    }

    public byte EW() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.lc
    public String NP() {
        return dZO.oIF().Zd().Zd();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x002b, code lost:
        if (r1 == null) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x002e, code lost:
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0024, code lost:
        if (r1 != null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0026, code lost:
        r1.close();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int Zd() {
        /*
            r9 = this;
            r0 = 0
            android.content.Context r1 = r9.oA()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r2 = r9.NP()     // Catch: java.lang.Throwable -> L2a
            java.lang.String r3 = "count(1)"
            java.lang.String[] r3 = new java.lang.String[]{r3}     // Catch: java.lang.Throwable -> L2a
            r7 = 0
            r8 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            android.database.Cursor r1 = com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(r1, r2, r3, r4, r5, r6, r7, r8)     // Catch: java.lang.Throwable -> L2a
            if (r1 == 0) goto L24
            r1.moveToFirst()     // Catch: java.lang.Throwable -> L22
            int r0 = r1.getInt(r0)     // Catch: java.lang.Throwable -> L22
            goto L24
        L22:
            goto L2b
        L24:
            if (r1 == 0) goto L2e
        L26:
            r1.close()     // Catch: java.lang.Exception -> L2e
            goto L2e
        L2a:
            r1 = 0
        L2b:
            if (r1 == 0) goto L2e
            goto L26
        L2e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.oIF.Zd():int");
    }

    public byte lc() {
        return (byte) 2;
    }

    public static String lc(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW(int i, String str) {
        long EW = com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW(i, oA());
        if (EW <= 0) {
            EW = 1;
        } else if (EW > 100) {
            EW = 100;
        }
        ArrayList arrayList = new ArrayList();
        this.EW.clear();
        Cursor EW2 = com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(oA(), NP(), new String[]{"id", "value", "encrypt"}, null, null, null, null, str + " DESC limit " + EW);
        if (EW2 != null) {
            while (EW2.moveToNext()) {
                try {
                    try {
                        String string = EW2.getString(EW2.getColumnIndex("id"));
                        String string2 = EW2.getString(EW2.getColumnIndex("value"));
                        if (EW2.getInt(EW2.getColumnIndex("encrypt")) == 1) {
                            string2 = dZO.oIF().Mw().EW(string2);
                        }
                        if (TextUtils.isEmpty(string2)) {
                            this.EW.add(string);
                        } else if (arrayList.size() > 100) {
                            break;
                        } else {
                            com.bytedance.sdk.component.bTk.NP.EW.Zd.EW.EW ew = new com.bytedance.sdk.component.bTk.NP.EW.Zd.EW.EW(string, new JSONObject(string2));
                            ew.NP(lc());
                            ew.EW(EW());
                            arrayList.add(ew);
                        }
                    } catch (Throwable unused) {
                    }
                } finally {
                    try {
                        EW2.close();
                        if (!this.EW.isEmpty()) {
                            EW(this.EW);
                            this.EW.clear();
                        }
                    } catch (Exception unused2) {
                    }
                }
            }
        }
        return arrayList;
    }

    public List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> NP(String str) {
        com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew = this.lc;
        if (ew == null) {
            return new ArrayList();
        }
        return EW(ew.NP(), str);
    }

    public void NP(List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> list) {
        if (list == null || list.size() == 0) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (com.bytedance.sdk.component.bTk.NP.EW.Zd.EW ew : list) {
            linkedList.add(ew.lc());
            com.bytedance.sdk.component.bTk.NP.EW.lc.EW.AJB(ew);
        }
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("PADLT", NP() + " stats repo delete: " + linkedList.size());
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(oA(), "DELETE FROM " + NP() + " WHERE " + EW("id", linkedList, 1000, true));
        lc(linkedList);
    }

    private void NP(int i, long j) {
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(oA(), NP(), "gen_time <? AND retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)});
    }

    public void EW(List<String> list) {
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("PADLT", NP() + " stats repo delete: " + list.size());
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(oA(), "DELETE FROM " + NP() + " WHERE " + EW("id", list, 1000, true));
        com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.ltG(), list.size());
        lc(list);
    }

    public void EW(int i, long j) {
        NP(i, j);
    }

    public boolean EW(int i) {
        return this.lc != null && Zd() >= this.lc.EW();
    }

    private static String EW(String str, List<?> list, int i, boolean z) {
        int i2;
        String str2 = z ? " IN " : " NOT IN ";
        String str3 = z ? " OR " : " AND ";
        int min = Math.min(i, 1000);
        int size = list.size();
        if (size % min == 0) {
            i2 = size / min;
        } else {
            i2 = (size / min) + 1;
        }
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = i3 * min;
            String EW = EW(TextUtils.join("','", list.subList(i4, Math.min(i4 + min, size))), "");
            if (i3 != 0) {
                sb.append(str3);
            }
            sb.append(str);
            sb.append(str2);
            sb.append("('");
            sb.append(EW);
            sb.append("')");
        }
        String sb2 = sb.toString();
        return EW(sb2, str + str2 + "('')");
    }

    private static String EW(String str, String str2) {
        return !TextUtils.isEmpty(str) ? str : str2;
    }
}
