package cz.tomcalasps;

public class Main {
    public static void main(String[] args) {

        System.out.print("projekt se tridou bankovniUcet v2");
        BankovniUcet bu01 = new BankovniUcet("127-2566771/0100","Jan Novak",0);
        bu01.vypisInfo();

    }
}