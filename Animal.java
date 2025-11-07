public abstract class Animal {
    protected String tipo;
    protected int energia;
    protected int saude;
    protected int felicidade;
    protected int higiene;

    public Animal(String tipo) {
        this.tipo = tipo;
        this.energia = 100;
        this.saude = 100;
        this.felicidade = 100;
        this.higiene = 100;
    }

    public void brincar() {
        alterarAtributos(15, -10, 10, -5);
        System.out.println(tipo + " se divertiu!");
    }

    public void dormir() {
        alterarAtributos(0, 20, 0, -10);
        System.out.println(tipo + " descansou!");
    }

    public void comer() {
        alterarAtributos(0, 10, 10, -5);
        System.out.println(tipo + " comeu e ficou satisfeito!");
    }

    public void cuidarHigiene() {
        alterarAtributos(0, 0, 0, 20);
        System.out.println(tipo + " tomou banho!");
    }

    public void cuidarSaude() {
        alterarAtributos(0, 20, 0, 0);
        System.out.println(tipo + " foi ao veterinário!");
    }

    protected void alterarAtributos(int felicidade, int energia, int saude, int higiene) {
        this.felicidade = limitar(this.felicidade + felicidade);
        this.energia = limitar(this.energia + energia);
        this.saude = limitar(this.saude + saude);
        this.higiene = limitar(this.higiene + higiene);
        validarEstado();
    }

    protected int limitar(int valor) {
        return Math.max(0, Math.min(100, valor));
    }

    protected void validarEstado() {
        if (felicidade == 0) {
            saude = limitar(saude - 20);
            System.out.println("⚠️ " + tipo + " está triste! Saúde diminuída!");
        }
        if (energia == 0) {
            felicidade = limitar(felicidade - 15);
            System.out.println("⚠️ " + tipo + " está exausto!");
        }
        if (higiene == 0) {
            saude = limitar(saude - 10);
            System.out.println("⚠️ " + tipo + " está sujo! Saúde afetada!");
        }
        if (saude == 0) {
            morrer();
        }
    }

    public void mostrarStatus() {
        System.out.println("\n---- STATUS DO " + tipo.toUpperCase() + " ----");
        System.out.println("Energia: " + energia);
        System.out.println("Saúde: " + saude);
        System.out.println("Felicidade: " + felicidade);
        System.out.println("Higiene: " + higiene);
        System.out.println("----------------------------");
    }

    public void morrer() {
        System.out.println("💀 Seu " + tipo + " morreu...");
        System.exit(0);
    }
}
