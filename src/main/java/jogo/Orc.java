package jogo;

public class Orc extends Inimigo {
    public String arma;

    public Orc() {
    }

    public Orc(Orc target) {
        super(target); // copia vida, dano, x, y
        if (target != null) {
            this.arma = target.arma; // Copia atributo específico
        }
    }

    @Override
    public Inimigo clonar() {
        return new Orc(this);
    }

    @Override
    public String getStatus() {
        return "[ORC] " + super.getStatus() + " | Arma: " + arma;
    }
}