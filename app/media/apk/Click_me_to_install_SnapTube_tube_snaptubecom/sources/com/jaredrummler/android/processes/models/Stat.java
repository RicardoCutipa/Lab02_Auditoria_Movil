package com.jaredrummler.android.processes.models;

import android.os.Parcel;
import android.os.Parcelable;
import java.io.IOException;
import java.util.Locale;
import o.lc5;
/* loaded from: classes2.dex */
public final class Stat extends ProcFile {
    public static final Parcelable.Creator<Stat> CREATOR = new a();
    private final String[] fields;

    /* loaded from: classes2.dex */
    public class a implements Parcelable.Creator {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a */
        public Stat createFromParcel(Parcel parcel) {
            return new Stat(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b */
        public Stat[] newArray(int i) {
            return new Stat[i];
        }
    }

    public static Stat get(int i) throws IOException {
        return new Stat(String.format(Locale.ENGLISH, "/proc/%d/stat", Integer.valueOf(i)));
    }

    public long arg_end() {
        return lc5.e(this.fields[48]);
    }

    public long arg_start() {
        return lc5.e(this.fields[47]);
    }

    public long blocked() {
        return lc5.e(this.fields[31]);
    }

    public long cguest_time() {
        return lc5.e(this.fields[43]);
    }

    public long cmajflt() {
        return lc5.e(this.fields[12]);
    }

    public long cminflt() {
        return lc5.e(this.fields[10]);
    }

    public long cnswap() {
        return lc5.e(this.fields[36]);
    }

    public long cstime() {
        return lc5.e(this.fields[16]);
    }

    public long cutime() {
        return lc5.e(this.fields[15]);
    }

    public long delayacct_blkio_ticks() {
        return lc5.e(this.fields[41]);
    }

    public long end_data() {
        return lc5.e(this.fields[45]);
    }

    public long endcode() {
        return lc5.e(this.fields[26]);
    }

    public long env_end() {
        return lc5.e(this.fields[50]);
    }

    public long env_start() {
        return lc5.e(this.fields[49]);
    }

    public int exit_code() {
        return lc5.c(this.fields[51]);
    }

    public int exit_signal() {
        return lc5.c(this.fields[37]);
    }

    public int flags() {
        return lc5.c(this.fields[8]);
    }

    public String getComm() {
        return this.fields[1].replace("(", "").replace(")", "");
    }

    public int getPid() {
        return lc5.c(this.fields[0]);
    }

    public long guest_time() {
        return lc5.e(this.fields[42]);
    }

    public long itrealvalue() {
        return lc5.e(this.fields[20]);
    }

    public long kstkeip() {
        return lc5.e(this.fields[29]);
    }

    public long kstkesp() {
        return lc5.e(this.fields[28]);
    }

    public long majflt() {
        return lc5.e(this.fields[11]);
    }

    public long minflt() {
        return lc5.e(this.fields[9]);
    }

    public int nice() {
        return lc5.c(this.fields[18]);
    }

    public long nswap() {
        return lc5.e(this.fields[35]);
    }

    public long num_threads() {
        return lc5.e(this.fields[19]);
    }

    public int pgrp() {
        return lc5.c(this.fields[4]);
    }

    public int policy() {
        return lc5.c(this.fields[40]);
    }

    public int ppid() {
        return lc5.c(this.fields[3]);
    }

    public long priority() {
        return lc5.e(this.fields[17]);
    }

    public int processor() {
        return lc5.c(this.fields[38]);
    }

    public long rss() {
        return lc5.e(this.fields[23]);
    }

    public long rsslim() {
        return lc5.e(this.fields[24]);
    }

    public int rt_priority() {
        return lc5.c(this.fields[39]);
    }

    public int session() {
        return lc5.c(this.fields[5]);
    }

    public long sigcatch() {
        return lc5.e(this.fields[33]);
    }

    public long sigignore() {
        return lc5.e(this.fields[32]);
    }

    public long signal() {
        return lc5.e(this.fields[30]);
    }

    public long start_brk() {
        return lc5.e(this.fields[46]);
    }

    public long start_data() {
        return lc5.e(this.fields[44]);
    }

    public long startcode() {
        return lc5.e(this.fields[25]);
    }

    public long startstack() {
        return lc5.e(this.fields[27]);
    }

    public long starttime() {
        return lc5.e(this.fields[21]);
    }

    public char state() {
        return this.fields[2].charAt(0);
    }

    public long stime() {
        return lc5.e(this.fields[14]);
    }

    public int tpgid() {
        return lc5.c(this.fields[7]);
    }

    public int tty_nr() {
        return lc5.c(this.fields[6]);
    }

    public long utime() {
        return lc5.e(this.fields[13]);
    }

    public long vsize() {
        return lc5.e(this.fields[22]);
    }

    public long wchan() {
        return lc5.e(this.fields[34]);
    }

    @Override // com.jaredrummler.android.processes.models.ProcFile, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeStringArray(this.fields);
    }

    public Stat(String str) {
        super(str);
        this.fields = this.content.split("\\s+");
    }

    public Stat(Parcel parcel) {
        super(parcel);
        this.fields = parcel.createStringArray();
    }
}
