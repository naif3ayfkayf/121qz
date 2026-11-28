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
import manthe.cb_0;
import manthe.cy_0;
import manthe.zu_0;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

/*
 * Renamed from manthe.yt
 */
public abstract class yt_0 {
    private final List<Integer> a = new CopyOnWriteArrayList<Integer>();
    private String c;
    private static cy_0[] b;

    public abstract void h();

    public List<Integer> c() {
        return this.a;
    }

    public void a(List<Integer> list) {
        this.a.clear();
        this.a.addAll(list);
        if (this instanceof zu_0 && !this.f()) {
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
            return cb_0.a(this.c().get(0));
        }
        int n = 0;
        for (int n6 : this.c()) {
            if (!cb_0.a(n6)) continue;
            ++n;
        }
        return n == this.c().size();
    }

    public String a() {
        StringBuilder stringBuilder = new StringBuilder();
        int n = 0;
        while (n < this.a.size()) {
            int n6 = this.a.get(n);
            if (n6 != 0) {
                stringBuilder.append(this.b(n6));
                if (n != this.a.size() - 1) {
                    stringBuilder.append("+");
                }
            }
            ++n;
        }
        return stringBuilder.toString();
    }

    public boolean f() {
        boolean bl = !this.a.isEmpty();
        for (Integer n : this.a) {
            if (n != 0) continue;
            bl = false;
            break;
        }
        return bl;
    }

    public String i() {
        return this.c;
    }

    public String b(int n) {
        if (n >= 0) {
            return Keyboard.getKeyName((int)n);
        }
        return "M" + (101 + n);
    }

    public void c(int n) {
        if (this instanceof zu_0 && n == 0) {
            n = 54;
        }
        this.c = n >= 0 ? Keyboard.getKeyName((int)n) : "M" + (101 + n);
    }

    protected JsonArray b() {
        JsonArray jsonArray = new JsonArray();
        Iterator<Integer> iterator = this.c().iterator();
        while (iterator.hasNext()) {
            Integer n = iterator.next();
            jsonArray.add(new Gson().toJsonTree((Object)n));
        }
        return jsonArray;
    }

    protected void a(JsonArray jsonArray) {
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

    public static void b(cy_0[] cy_0Array) {
        b = cy_0Array;
    }

    public static cy_0[] e() {
        return b;
    }

    static {
        if (yt_0.e() != null) {
            yt_0.b(new cy_0[4]);
        }
    }
}

