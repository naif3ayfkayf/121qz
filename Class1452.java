/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import manthe.Class1516;
import manthe.Class255;
import manthe.Class281;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public abstract class Class1452 {
    private final List<Integer> field_0 = new CopyOnWriteArrayList<Integer>();
    private String field_1;
    private static Class281[] field_2;

    public abstract void h();

    public List<Integer> c() {
        return this.field_0;
    }

    public void a(List<Integer> list) {
        this.field_0.clear();
        this.field_0.addAll(list);
        if (this instanceof Class1516 && !this.f()) {
            this.a(Collections.singletonList(54));
        }
    }

    public boolean a(int n) {
        if (this.c().isEmpty()) {
            return false;
        }
        if (this.c().size() == 1) {
            if (this.c().contains(n)) {
                this.h();
                return true;
            }
        } else {
            int n6 = 0;
            for (int n10 : this.c()) {
                if (n10 == n) {
                    ++n6;
                    continue;
                }
                if (n10 < 0) {
                    if (!Mouse.isButtonDown((int)(100 + n10))) continue;
                    ++n6;
                    continue;
                }
                if (!Keyboard.isKeyDown((int)n10)) continue;
                ++n6;
            }
            if (n6 == this.c().size()) {
                this.h();
                return true;
            }
        }
        return false;
    }

    public boolean d() {
        if (this.c().isEmpty()) {
            return false;
        }
        if (this.c().size() == 1) {
            return Class255.a(this.c().get(0));
        }
        int n = 0;
        for (int n6 : this.c()) {
            if (!Class255.a(n6)) continue;
            ++n;
        }
        return n == this.c().size();
    }

    public String a() {
        StringBuilder stringBuilder = new StringBuilder();
        int n = 0;
        while (n < this.field_0.size()) {
            int n6 = this.field_0.get(n);
            if (n6 != 0) {
                stringBuilder.append(this.b(n6));
                if (n != this.field_0.size() - 1) {
                    stringBuilder.append("+");
                }
            }
            ++n;
        }
        return stringBuilder.toString();
    }

    public boolean f() {
        boolean bl = !this.field_0.isEmpty();
        for (Integer n : this.field_0) {
            if (n != 0) continue;
            bl = false;
            break;
        }
        return bl;
    }

    public String i() {
        return this.field_1;
    }

    public String b(int n) {
        if (n >= 0) {
            return Keyboard.getKeyName((int)n);
        }
        return "M" + (101 + n);
    }

    public void c(int n) {
        if (this instanceof Class1516 && n == 0) {
            n = 54;
        }
        this.field_1 = n >= 0 ? Keyboard.getKeyName((int)n) : "M" + (101 + n);
    }

    protected JsonArray method_0() {
        JsonArray jsonArray = new JsonArray();
        Iterator<Integer> iterator = this.c().iterator();
        while (iterator.hasNext()) {
            Integer n = iterator.next();
            jsonArray.add(new Gson().toJsonTree((Object)n));
        }
        return jsonArray;
    }

    protected void method_1(JsonArray jsonArray) {
        this.c().clear();
        Iterator iterator = jsonArray.iterator();
        while (iterator.hasNext()) {
            JsonElement jsonElement = (JsonElement)iterator.next();
            int n = jsonElement.getAsInt();
            if (n == 0) continue;
            this.c().add(n);
        }
        return;
    }

    public abstract String g();

    public abstract boolean j();

    public static void b(Class281[] class281Array) {
        field_2 = class281Array;
    }

    public static Class281[] e() {
        return field_2;
    }

    static {
        if (Class1452.e() != null) {
            Class1452.b(new Class281[4]);
        }
    }
}

