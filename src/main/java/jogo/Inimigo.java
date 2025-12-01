package jogo;

public abstract class Inimigo {
    public int x;
    public int y;
    public int vida;
    public int dano;

    public Inimigo() {
    }

    // construtor de cópia
    public Inimigo(Inimigo target) {
        if (target != null) {
            this.x = target.x;
            this.y = target.y;
            this.vida = target.vida;
            this.dano = target.dano;
        }
    }

    public abstract Inimigo clonar();

    // exibir status
    public String getStatus() {
        return "Pos: (" + x + "," + y + ") | Vida: " + vida + " | Dano: " + dano;
    }
}