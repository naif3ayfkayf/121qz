/*
 * Decompiled with CFR 0.152.
 */
package manthe;

import java.util.Iterator;
import manthe.Class1266;
import manthe.Class1400;
import manthe.Class261;
import org.objectweb.asm.tree.AbstractInsnNode;
import org.objectweb.asm.tree.ClassNode;
import org.objectweb.asm.tree.InsnList;
import org.objectweb.asm.tree.LabelNode;
import org.objectweb.asm.tree.LocalVariableNode;
import org.objectweb.asm.tree.MethodNode;
import org.objectweb.asm.tree.VarInsnNode;

public class Class1437
implements Class1400 {
    private String field_0;
    protected InsnList field_1 = new InsnList();
    protected InsnList field_2 = new InsnList();
    protected LocalVariableNode field_3;
    protected VarInsnNode field_4;
    protected VarInsnNode field_5;
    protected String field_6;
    private String field_7 = null;
    private boolean field_8;
    private String field_9;

    public Class1437(String string) {
        this.field_0 = string;
    }

    void method_0(LabelNode labelNode) {
        if (this.field_3 != null) {
            this.field_3.start = labelNode;
        }
    }

    @Override
    public InsnList e() {
        return this.field_1;
    }

    @Override
    public InsnList b() {
        return this.field_2;
    }

    @Override
    public void a(ClassNode classNode, MethodNode methodNode) {
        if (this.field_0.equals("this") && methodNode.localVariables.size() == 0) {
            Object object;
            String string = "L" + classNode.name + ";";
            LabelNode labelNode = null;
            LabelNode labelNode2 = null;
            Iterator iterator = methodNode.instructions.iterator();
            block0: while (iterator.hasNext()) {
                object = (AbstractInsnNode)iterator.next();
                if (!(object instanceof LabelNode)) continue;
                labelNode = (LabelNode)object;
                while (iterator.hasNext()) {
                    iterator.next();
                    if (iterator.hasNext()) continue;
                    while (iterator.hasPrevious()) {
                        object = (AbstractInsnNode)iterator.previous();
                        if (!(object instanceof LabelNode)) continue;
                        labelNode2 = (LabelNode)object;
                        break block0;
                    }
                }
            }
            object = new LocalVariableNode("this", string, null, labelNode, labelNode2, 0);
            methodNode.localVariables.add((LocalVariableNode)object);
            this.field_3 = object;
            this.field_4 = new VarInsnNode(25, 0);
            this.field_1.add(this.field_4);
            this.field_5 = new VarInsnNode(58, 0);
            this.field_2.add(this.field_5);
            this.field_6 = string;
            return;
        }
        Iterator<LocalVariableNode> iterator = methodNode.localVariables.iterator();
        while (iterator.hasNext()) {
            LocalVariableNode localVariableNode = iterator.next();
            if (!localVariableNode.name.equals(this.field_0)) continue;
            this.field_3 = localVariableNode;
            this.field_4 = new VarInsnNode(Class1266.b(localVariableNode.desc), localVariableNode.index);
            this.field_1.add(this.field_4);
            this.field_5 = new VarInsnNode(Class1266.d(localVariableNode.desc), localVariableNode.index);
            this.field_2.add(this.field_5);
            this.field_6 = this.field_3.desc;
        }
        return;
    }

    @Override
    public String c() {
        if (this.field_7 != null) {
            return this.field_7;
        }
        return this.field_6;
    }

    @Override
    public boolean a() {
        return this.field_8;
    }

    @Override
    public Class1400 a(Class clazz) {
        this.field_8 = true;
        this.field_9 = clazz.getName().replace(".", "/");
        return this;
    }

    @Override
    public String d() {
        return this.field_9;
    }

    public Class1437 b(Class clazz) {
        this.field_7 = Class261.a(clazz);
        return this;
    }
}

