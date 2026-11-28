/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class AF {
    @Expose
    @SerializedName(value="name")
    private final String a;
    @Expose
    @SerializedName(value="version")
    private final int b;

    public AF() {
        this("Minecraft", 1);
    }

    public AF(String string, int n) {
        this.a = string;
        this.b = n;
    }

    public String a() {
        return this.a;
    }

    public int b() {
        return this.b;
    }
}

