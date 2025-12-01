package jogo;

public class Mago extends Inimigo {
    public int mana;

    public Mago() {
    }

    public Mago(Mago target) {
        super(target);
        if (target != null) {
            this.mana = target.mana;
        }
    }

    @Override
    public Inimigo clonar() {
        return new Mago(this);
    }

    @Override
    public String getStatus() {
        return "[MAGO] " + super.getStatus() + " | Mana: " + mana;
    }
}