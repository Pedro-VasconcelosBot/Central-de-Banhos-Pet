
public class PetMachine {

    private boolean clean = true;

    private int water = 30;

    private int shampoo = 10;

    private Pet pet;

    public void takeAShower() {

        if (this.pet == null) {
            System.out.println("Coloque o Pet na máquina para iniciar o banho");
            return;
        }

        if (this.pet.isClean()) {
            System.out.println("Este pet já está limpo!");
            return;
        }

        if (this.water < 10) {
            System.out.println("Água insuficiente para realizar o banho!");
            return;
        }

        if (this.shampoo < 2) {
            System.out.println("Shampoo insuficiente para realizar o banho!");
            return;
        }

        this.water -= 10;
        this.shampoo -= 2;

        this.pet.setClean(true);
        this.clean = false;

        System.out.println("O pet " + pet.getName() + " está limpo!");
    }

    public void addWater() {

        if (water >= 30) {
            System.out.println("A capacidade de água da máquina está no máximo!");
            return;
        }

        water += 2;

        if (water > 30) {
            water = 30;
        }

        System.out.println("Água abastecida com sucesso!");
    }

    public void addShampoo() {

        if (shampoo >= 10) {
            System.out.println("A capacidade de shampoo da máquina está no máximo!");
            return;
        }

        shampoo += 2;

        if (shampoo > 10) {
            shampoo = 10;
        }

        System.out.println("Shampoo abastecido com sucesso!");
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public void setPet(Pet pet) {

        if (!this.clean) {
            System.out.println("A máquina está suja. É necessário limpá-la!");
            return;
        }

        if (hasPet()) {
            System.out.println("O pet " + this.pet.getName() + " já está na máquina!");
            return;
        }

        this.pet = pet;

        System.out.println("O pet " + pet.getName() + " foi colocado na máquina!");
    }

    public void removePet() {

        if (this.pet == null) {
            System.out.println("Não existe nenhum pet na máquina!");
            return;
        }

        if (!this.pet.isClean()) {
            System.out.println("O pet precisa tomar banho antes de ser retirado!");
            return;
        }

        System.out.println("O pet " + this.pet.getName() + " foi retirado da máquina!");

        this.pet = null;
        this.clean = false;
    }

    public void washMachine() {

        if (this.pet != null) {
            System.out.println("Retire o pet antes de limpar a máquina!");
            return;
        }

        if (this.clean) {
            System.out.println("A máquina já está limpa!");
            return;
        }

        if (this.water < 3) {
            System.out.println("Água insuficiente para limpar a máquina!");
            return;
        }

        if (this.shampoo < 1) {
            System.out.println("Shampoo insuficiente para limpar a máquina!");
            return;
        }

        this.water -= 3;
        this.shampoo -= 1;
        this.clean = true;

        System.out.println("A máquina está limpa!");
    }
}
