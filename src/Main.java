
public class Main {
    public static void main(String[] args) {
        Doce balaMole = new Doce(2346, "Bala Mole Sortida florestal 400g", 12.48, 19.99, 60);
        Doce balaCanela = new Doce(14785, "Bala Café Brazilian Coffee 500g", 9.89, 14.5, 32);
        
        double lucroBalaMole = balaMole.calcularLucroUnitario();
        double lucroBalaCanela = balaCanela.calcularLucroUnitario();
        
        Embalagem hamb02 = new Embalagem(1208, "Hamburgueira De Isopor Ultratherm H02 - Media C/200 Unidades", 65, 99.9, 200);
        Embalagem copoCristal = new Embalagem(15689, "Copo Descartável 150ml Cristalcopo c/25x100 un", 72.5, 99.9, 200);
        
        double lucroHamb02 = hamb02.calcularLucroUnitario();
        double lucroCopoCristal = copoCristal.calcularLucroUnitario();

        System.out.printf("Lucro Unitário do item %s - R$ %.2f", hamb02.getDescricao(), lucroHamb02);
        System.out.printf("\nLucro Unitário do item %s - R$ %.2f", copoCristal.getDescricao(), lucroCopoCristal);
        System.out.printf("\nLucro Unitário do item %s - R$ %.2f", balaMole.getNome(), lucroBalaMole);
        System.out.printf("\nLucro Unitário do item %s - R$ %.2f", balaCanela.getNome(), lucroBalaCanela);

    }
}
