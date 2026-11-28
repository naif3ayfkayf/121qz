/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import manthe.Class22;
import manthe.Class946;

public class Class989
implements Class946 {
    @Expose
    @SerializedName(value="agent")
    private final Class22 field_0;
    @Expose
    @SerializedName(value="username")
    private final String field_1;
    @Expose
    @SerializedName(value="password")
    private final String field_2;
    @Expose(serialize=false, deserialize=false)
    @SerializedName(value="clientToken")
    private final String field_3;

    public Class989(String string, String string2) {
        this(string, string2, "", new Class22());
    }

    public Class989(String string, String string2, Class22 class22) {
        this(string, string2, "", class22);
    }

    public Class989(String string, String string2, String string3) {
        this(string, string2, string3, new Class22());
    }

    public Class989(String string, String string2, String string3, Class22 class22) {
        this.field_0 = class22;
        this.field_1 = string;
        this.field_2 = string2;
        this.field_3 = string3;
    }
}

