package com.snaptube.base.http;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
/* loaded from: classes3.dex */
public class HostResolveResult implements Serializable {
    @SerializedName("Answer")
    private List<Answer> answer;
    @SerializedName("Question")
    private List<Question> question;
    @SerializedName("Status")
    private int status;

    /* loaded from: classes3.dex */
    public static class Answer implements Serializable {
        private String data;
        private String name;
        @SerializedName("TTL")
        private int ttl;
        private int type;

        public String getData() {
            return this.data;
        }

        public String getName() {
            return this.name;
        }

        public int getTtl() {
            return this.ttl;
        }

        public int getType() {
            return this.type;
        }

        public void setData(String str) {
            this.data = str;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setTtl(int i) {
            this.ttl = i;
        }

        public void setType(int i) {
            this.type = i;
        }
    }

    /* loaded from: classes3.dex */
    public static class Question implements Serializable {
        private String name;
        private int type;

        public String getName() {
            return this.name;
        }

        public int getType() {
            return this.type;
        }

        public void setName(String str) {
            this.name = str;
        }

        public void setType(int i) {
            this.type = i;
        }
    }

    public List<Answer> getAnswer() {
        return this.answer;
    }

    public List<Question> getQuestion() {
        return this.question;
    }

    public int getStatus() {
        return this.status;
    }

    public void setAnswer(List<Answer> list) {
        this.answer = list;
    }

    public void setQuestion(List<Question> list) {
        this.question = list;
    }

    public void setStatus(int i) {
        this.status = i;
    }
}
