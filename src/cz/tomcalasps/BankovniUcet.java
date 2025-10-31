package cz.tomcalasps;

public class BankovniUcet {
    private final String cisloUctu;
    private String jmenoMajitele;
    private double stavuctu;

    public BankovniUcet(String cisloUctu, String jmenoMajitele, double stavuctu) {
        this.cisloUctu = cisloUctu;
        this.jmenoMajitele = jmenoMajitele;
        this.stavuctu = stavuctu;
    }
    public void vypisInfo(){
        System.out.println("Čislo učtu: " + cisloUctu);
        System.out.println("jméno majitele: " + jmenoMajitele);
        System.out.println("stav učtu: " +stavuctu);
    }
}
