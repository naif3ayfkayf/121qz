/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class Class22 {
    @Expose
    @SerializedName(value="name")
    private final String field_0;
    @Expose
    @SerializedName(value="version")
    private final int field_1;

    public Class22() {
        this("Minecraft", 1);
    }

    public Class22(String string, int n) {
        this.field_0 = string;
        this.field_1 = n;
    }

    public String a() {
        return this.field_0;
    }

    public int b() {
        return this.field_1;
    }
}

