/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.ArrayList;
import java.util.Collections;
import manthe.Class1215;
import manthe.Class1516;
import manthe.Class936;
import manthe.Class938;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

class Class931
extends Thread {
    final Class936 field_0;

    private Class931(Class936 class936) {
        this.field_0 = class936;
    }

    @Override
    public void run() {
        Class1516 class1516 = Class938.field_6.H().b(Class1516.class);
        this.field_0.a("Press a key");
        long l = Keyboard.getEventNanoseconds();
        long l6 = Mouse.getEventNanoseconds();
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        int n = -1;
        int n6 = -1;
        while (true) {
            int n10;
            if (Thread.interrupted()) {
                return;
            }
            if (n != -1 && !Keyboard.isKeyDown((int)n) || n6 != -1 && !Mouse.isButtonDown((int)n6) || arrayList.size() >= 3) break;
            if (l != Keyboard.getEventNanoseconds() && !Keyboard.isRepeatEvent() && Keyboard.getEventKeyState()) {
                l = Keyboard.getEventNanoseconds();
                n10 = Keyboard.getEventKey();
                if (arrayList.contains(n10)) continue;
                arrayList.add(n10);
                if (n == -1) {
                    n = n10;
                }
                if (this.field_0.a().startsWith("Bound")) {
                    this.field_0.a(this.field_0.a() + " + " + Keyboard.getKeyName((int)n10));
                } else {
                    this.field_0.a("Bound to " + Keyboard.getKeyName((int)n10));
                }
                if (!class1516.field_10.u().booleanValue()) break;
                Keyboard.next();
                continue;
            }
            Keyboard.next();
            if (Keyboard.isKeyDown(42)) continue;
            if (l6 != Mouse.getEventNanoseconds() && Mouse.getEventButtonState()) {
                l6 = Mouse.getEventNanoseconds();
                if (this.field_0.a().startsWith("Bound")) {
                    this.field_0.a(this.field_0.a() + " + M" + (Mouse.getEventButton() + 1));
                } else {
                    this.field_0.a("Bound to M" + (Mouse.getEventButton() + 1));
                    if (Mouse.getEventButton() == 0) {
                        Class936.method_0(this.field_0).a(Collections.emptyList());
                        break;
                    }
                }
                n10 = -100 + Mouse.getEventButton();
                if (n6 == -1) {
                    n6 = Mouse.getEventButton();
                }
                if (arrayList.contains(n10)) continue;
                arrayList.add(n10);
                if (!class1516.field_10.u().booleanValue()) break;
                Mouse.next();
                continue;
            }
            Mouse.next();
        }
        Class936.method_0(this.field_0).a(arrayList);
        if (Class936.method_2(this.field_0) != null) {
            try {
                Thread.sleep(1000L);
            }
            catch (InterruptedException interruptedException) {
                return;
            }
        }
        this.field_0.b();
    }

    Class931(Class936 class936, Class1215 class1215) {
        this(class936);
    }
}

