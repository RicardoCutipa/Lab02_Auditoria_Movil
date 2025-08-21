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
public class EW extends lc {
    protected List<String> EW;
    private com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW Zd;
    private final Context lc;

    public EW(Context context, com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew) {
        super(context);
        this.EW = new ArrayList();
        this.lc = context;
        this.Zd = ew;
        if (ew == null) {
            this.Zd = com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW.lc();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0027, code lost:
        if (r0 != null) goto L10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:11:0x0029, code lost:
        r0.close();
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0033, code lost:
        if (r0 == null) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int EW() {
        /*
            r10 = this;
            r0 = 0
            r1 = 0
            android.content.Context r2 = r10.oA()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            java.lang.String r3 = r10.NP()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            java.lang.String r4 = "count(1)"
            java.lang.String[] r4 = new java.lang.String[]{r4}     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            r8 = 0
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            android.database.Cursor r0 = com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(r2, r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            if (r0 == 0) goto L27
            r0.moveToFirst()     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            int r1 = r0.getInt(r1)     // Catch: java.lang.Throwable -> L23 java.lang.Exception -> L25
            goto L27
        L23:
            r1 = move-exception
            goto L2d
        L25:
            goto L33
        L27:
            if (r0 == 0) goto L36
        L29:
            r0.close()     // Catch: java.lang.Exception -> L36
            goto L36
        L2d:
            if (r0 == 0) goto L32
            r0.close()     // Catch: java.lang.Exception -> L32
        L32:
            throw r1
        L33:
            if (r0 == 0) goto L36
            goto L29
        L36:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.EW.EW():int");
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.EW.EW.EW.lc
    public String NP() {
        com.bytedance.sdk.component.bTk.NP.EW.EW.oA Zd = dZO.oIF().Zd();
        if (Zd != null) {
            return Zd.NP();
        }
        return null;
    }

    public byte Zd() {
        return (byte) 0;
    }

    public byte lc() {
        return (byte) 2;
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
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("PADLT", NP() + " adevent repo delete: " + linkedList.size());
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(oA(), "DELETE FROM " + NP() + " WHERE " + EW("id", linkedList, 1000, true));
        lc(linkedList);
    }

    public List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW(int i, String str) {
        String str2;
        String[] strArr;
        String str3;
        byte b;
        Cursor EW;
        long EW2 = com.bytedance.sdk.component.bTk.NP.EW.NP.EW.EW(i, oA());
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc(NP() + " query db max :" + EW2 + " limit:" + i);
        if (EW2 <= 0) {
            EW2 = 1;
        } else if (EW2 > 100) {
            EW2 = 100;
        }
        String str4 = str + " DESC limit " + EW2;
        ArrayList arrayList = new ArrayList();
        this.EW.clear();
        long PS = dZO.oIF().PS();
        if (PS > 0) {
            strArr = new String[]{String.valueOf(System.currentTimeMillis() - PS)};
            str2 = "gen_time>?";
        } else {
            str2 = null;
            strArr = null;
        }
        if (com.bytedance.sdk.component.bTk.NP.EW.lc.EW.Zd() && Zd() == 3) {
            b = 3;
            str3 = "id";
            EW = com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(oA(), NP(), new String[]{"id", "value", "encrypt", "channel"}, str2, strArr, null, null, str4);
        } else {
            str3 = "id";
            b = 3;
            EW = com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(oA(), NP(), new String[]{str3, "value", "encrypt"}, str2, strArr, null, null, str4);
        }
        Cursor cursor = EW;
        if (cursor != null) {
            try {
                com.bytedance.sdk.component.bTk.NP.EW.oA Mw = dZO.oIF().Mw();
                while (cursor.moveToNext()) {
                    try {
                        String string = cursor.getString(cursor.getColumnIndex(str3));
                        String string2 = cursor.getString(cursor.getColumnIndex("value"));
                        int i2 = cursor.getInt(cursor.getColumnIndex("encrypt"));
                        int i3 = (com.bytedance.sdk.component.bTk.NP.EW.lc.EW.Zd() && Zd() == b) ? cursor.getInt(cursor.getColumnIndex("channel")) : 0;
                        if (i2 == 1) {
                            try {
                                string2 = Mw.EW(string2);
                            } catch (Throwable th) {
                                th = th;
                                com.bytedance.sdk.component.bTk.NP.EW.lc.lc.Zd(th.getMessage());
                            }
                        }
                        if (TextUtils.isEmpty(string2)) {
                            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("log_show_query : value is null");
                            this.EW.add(string);
                        } else if (arrayList.size() > 100) {
                            break;
                        } else {
                            JSONObject jSONObject = new JSONObject(string2);
                            com.bytedance.sdk.component.bTk.NP.EW.Zd.EW.EW ew = new com.bytedance.sdk.component.bTk.NP.EW.Zd.EW.EW(string, jSONObject);
                            ew.EW(Zd());
                            ew.NP(lc());
                            if (com.bytedance.sdk.component.bTk.NP.EW.lc.EW.Zd() && Zd() == b) {
                                ew.EW(i3);
                            }
                            com.bytedance.sdk.component.bTk.NP.EW.lc.EW.EW(jSONObject, ew);
                            arrayList.add(ew);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
                try {
                    cursor.close();
                    if (!this.EW.isEmpty()) {
                        EW(this.EW);
                        this.EW.clear();
                    }
                } catch (Exception unused) {
                }
            } catch (Throwable th3) {
                try {
                    cursor.close();
                    if (!this.EW.isEmpty()) {
                        EW(this.EW);
                        this.EW.clear();
                    }
                } catch (Exception unused2) {
                }
                throw th3;
            }
        }
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc(NP() + " query db actually size :" + arrayList.size());
        return arrayList;
    }

    private void NP(int i, long j) {
        if (j > 0 || i > 0) {
            int EW = com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(oA(), NP(), "gen_time <? OR retry >?", new String[]{String.valueOf(System.currentTimeMillis() - j), String.valueOf(i)});
            com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("PADLT", NP() + " delete expire item counts: " + EW + ", exp inter is " + j);
        }
    }

    public static String NP(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    public List<com.bytedance.sdk.component.bTk.NP.EW.Zd.EW> EW(String str) {
        com.bytedance.sdk.component.bTk.NP.EW.Zd.NP.EW ew = this.Zd;
        if (ew == null) {
            return new ArrayList();
        }
        return EW(ew.NP(), str);
    }

    public void EW(List<String> list) {
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.EW("PADLT", NP() + " adevent repo delete: " + list.size());
        com.bytedance.sdk.component.bTk.NP.EW.EW.EW.lc.EW(oA(), "DELETE FROM " + NP() + " WHERE " + EW("id", list, 1000, true));
        com.bytedance.sdk.component.bTk.NP.EW.lc.NP.EW(com.bytedance.sdk.component.bTk.NP.EW.NP.Zd.Zd.ltG(), list.size());
        lc(list);
    }

    public void EW(int i, long j) {
        NP(i, j);
    }

    public boolean EW(int i) {
        if (this.Zd == null) {
            return false;
        }
        int EW = EW();
        int EW2 = this.Zd.EW();
        com.bytedance.sdk.component.bTk.NP.EW.lc.lc.lc(NP() + " check dbCount:" + EW + " MaxCacheCount:" + EW2 + " message:" + i);
        return (com.bytedance.sdk.component.bTk.NP.EW.lc.EW.lc() && (i == 1 || i == 2)) ? EW > 0 : EW >= EW2;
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
