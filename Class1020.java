/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.JsonObject;
import java.awt.Color;
import java.util.concurrent.atomic.AtomicBoolean;
import javassist.bytecode.CodeAttribute$RuntimeCopyException;
import manthe.Class1056;
import manthe.Class184;
import manthe.Class186;
import manthe.Class895;

public class Class1020 {
    private Class184 field_0;
    private String field_1;
    private int field_2;
    private int field_3 = -1;
    private Class1056 field_4;
    private AtomicBoolean field_5 = new AtomicBoolean(true);
    private static boolean field_6;

    public Class1020(String string, int n) {
        this.field_0 = new Class184(n);
        this.field_1 = string;
        int[] nArray = Class186.a(string);
        this.field_2 = nArray[0];
        this.field_3 = nArray[1];
        this.method_0();
    }

    public Class1020(JsonObject jsonObject) {
        if (jsonObject.get("blockname") != null && !jsonObject.get("blockname").isJsonNull()) {
            this.field_1 = jsonObject.get("blockname").getAsString();
            this.method_0();
        }
        if (jsonObject.get("blockid") != null && !jsonObject.get("blockid").isJsonNull()) {
            this.field_2 = jsonObject.get("blockid").getAsInt();
        }
        if (jsonObject.get("color") != null && !jsonObject.get("color").isJsonNull()) {
            this.field_0 = new Class184(jsonObject.get("color").getAsInt());
        }
        if (jsonObject.get("enabled") != null && !jsonObject.get("enabled").isJsonNull()) {
            this.field_5.set(jsonObject.get("enabled").getAsBoolean());
        }
        Class895.field_5.a(this);
    }

    private void method_0() {
        if (this.field_1.contains(":")) {
            String[] stringArray = this.field_1.split(":");
            try {
                this.field_3 = Integer.parseInt(stringArray[1]);
                this.field_2 = Integer.parseInt(stringArray[0]);
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
    }

    public int g() {
        return this.field_2;
    }

    public Color b() {
        return this.field_0;
    }

    public JsonObject d() {
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("blockname", this.field_1);
        jsonObject.addProperty("blockid", (Number)this.field_2);
        jsonObject.addProperty("color", (Number)this.field_0.getRGB());
        jsonObject.addProperty("enabled", Boolean.valueOf(this.field_5.get()));
        return jsonObject;
    }

    public String i() {
        return this.field_1;
    }

    public Class1056 j() {
        return this.field_4;
    }

    public void a(Class1056 class1056) {
        this.field_4 = class1056;
    }

    public int h() {
        return this.field_3;
    }

    public boolean a(int n, int n6) {
        if (!this.field_5.get()) {
            return false;
        }
        return this.field_2 == n && (this.field_3 == -1 || this.field_3 == n6);
    }

    public void a(int n) {
        Color color = new Color(n);
        this.field_0.a(color);
    }

    public void c(boolean bl) {
        this.field_5.set(bl);
    }

    public boolean a() {
        return this.field_5.get();
    }

    public AtomicBoolean k() {
        return this.field_5;
    }

    public static void b(boolean bl) {
        field_6 = bl;
    }

    public static boolean e() {
        return field_6;
    }

    public static boolean f() {
        boolean bl = Class1020.e();
        return !bl;
    }

    private static CodeAttribute$RuntimeCopyException method_1(CodeAttribute$RuntimeCopyException codeAttribute$RuntimeCopyException) {
        return codeAttribute$RuntimeCopyException;
    }

    static {
        if (!Class1020.f()) {
            Class1020.b(true);
        }
    }
}

