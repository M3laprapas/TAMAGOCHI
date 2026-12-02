import java.util.*;
import java.io.*;
import java.util.concurrent.ThreadLocalRandom;

public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================================");
        Scanner sc = new Scanner(System.in);
        int comida1 = 1;
        int comida2 = 1;
        int comida3 = 1;

        int energia = 10;
        int hambre = 10;
        int felicidad = 10;
        int dinero = 0;
        String masc = "";
        String nom = "";
        boolean embarazado = false;

        int juego = 1; // 1 = menu, 2 = custom, 3 = juego

        while (juego == 1){
            System.out.println("Tamagochi 2\n 1.Jugar\n 2.Salir");
            System.out.println("=========================================================");

            int op = sc.nextInt();

            switch (op){
                case 1:
                    System.out.println("Vale");
                    System.out.println("=========================================================");
                    juego = 2;
                    break;
                case 2:
                    System.out.println("Tu te lo pierdes");
                    System.out.println("=========================================================");
                    juego = 4;
                    break;
                default:
                    System.out.println("selecciona una opcion valida");
                    System.out.println("=========================================================");
                    break;
            }

        }

        while (juego == 2){

            System.out.println("¿Como quieres que se llame tu mascota?");
            System.out.println("=========================================================");
            nom = sc.next();

            System.out.println("¿Seguro que quieres que se llame " + nom +"?\nLa verdad me parece un nombre muy malo, yo tengo un nombre mejor.\n1. Seguir con el mismo nombre aburrido\n2. Tener un nombre super chulo");
            System.out.println("=========================================================");
            int op2 = sc.nextByte();

            switch (op2){
                case 1:
                    System.out.println("Vale tio");
                    System.out.println("=========================================================");
                    break;

                case 2:
                    nom = "Manopaja999";
                    System.out.println("Pues ahora se va a llamar Manopaja999");
                    System.out.println("=========================================================");
                    break;
                default:
                    nom = "tontopolla";
                    System.out.println("Pues por poner una opcion no valida ahora se va a llamar tontopolla como el dueño\n");
                    System.out.println("=========================================================");
                    break;
            }
            System.out.println("Que mascota quieres?");
            System.out.println("=========================================================");
            System.out.println("1👻\n2🐶\n3🐱\n4🦒\n5🐷\n6🐮\n7🫃🏿");
            System.out.println("=========================================================");

            int op3 = sc.nextByte();

            switch (op3){
                case 1:
                    masc = "👻";
                    break;
                case 2:
                    masc = "🐶";
                    break;
                case 3:
                    masc = "🐱";
                    break;
                case 4:
                    masc = "🦒";
                    break;
                case 5:
                    masc = "🐷";
                    break;
                case 6:
                    masc = "🐮";
                    break;
                case 7:
                    embarazado = true;
                    System.out.println("Modo dificil activado");
                    System.out.println("=========================================================");
                    masc = "🫃🏿";
                    break;
                default:
                    masc = "💩";
                    break;
            }
            System.out.println("Tu mascota sera "+masc+"\nY se llamara "+nom);
            System.out.println("Que empieze el juego");
            System.out.println("=========================================================");
            juego=3;
        }

        while (juego==3){
            if (energia > 0 && felicidad > 0 && hambre > 0){
                System.out.println(masc + " " + nom);
                System.out.println("Energia:"+energia+" Hambre:"+hambre+" Felicidad:"+felicidad+" Dinero:"+dinero);
                System.out.println("¿Que quieres hacer?");
                System.out.println("1.Comer\n2.Jugar\n3.Dormir\n4.Comprar");
                System.out.println("=========================================================");
                int op4 = sc.nextByte();
                switch (op4){
                    case 1:
                        System.out.println("¿Que le quieres dar para comer?");
                        System.out.println("1.Comida:"+comida1+"\n2.🤤:"+comida2+"\n3.Birra:"+comida3);
                        System.out.println("=========================================================");
                        int feed = sc.nextByte();

                        if (feed == 1 && comida1 > 0){
                            comida1 = comida1 - 1;
                            hambre = hambre + 3;
                            energia =  energia - 1;
                            System.out.println(nom + "come comida y reduce +3 de hambre y pierde -1 de energia");
                            System.out.println("=========================================================");
                        }
                        else if (feed == 2 && comida2 > 0){
                            comida2 = comida2 - 1;
                            hambre = hambre - 2;
                            energia =  energia + 2;
                            System.out.println("A" + nom + "le aumenta el hambre -2 pero de algun modo le añade +2 de energia");
                            System.out.println("=========================================================");
                        }
                        else if (feed == 3 && comida3 > 0 && embarazado== false){
                            comida3 = comida3 - 1;
                            hambre = hambre + 5;
                            energia =  energia -1;
                            System.out.println("A" +nom + "se le reduce el hambre en +5 porque se le infla la panza de cervecero/a pero se le sube y pierde -1 de energia");
                            System.out.println("=========================================================");
                        }
                        else if (feed == 3 && comida3 > 0 && embarazado== true){
                            hambre = 0;
                            energia = 0;
                            System.out.println("¿¿¿Hermado estas loco, como vas a tomarte una birra estando embarazado/a???");
                            System.out.println("=========================================================");
                        }
                        else if (comida1 < 0 || comida2 < 0 || comida3 < 0){
                            System.out.println("No tienes comida, ve a la tienda a comprar");
                            System.out.println("=========================================================");
                        }
                        break;
                    case 2:
                        System.out.println("A que quieres jugar?\n1.Piedra, papel o tijeras\n2.Todo o nada\n3.salir");
                        System.out.println("=========================================================");
                        int op5 = sc.nextByte();
                        switch (op5){
                            case 1:
                                int ppt = ThreadLocalRandom.current().nextInt(1, 4);
                                System.out.println("¿Que quieres sacar?\n1.piedra\n2.papel\n3.tijeras");
                                int pptj = sc.nextByte();
                                if (pptj<=0 || pptj>=4){
                                    System.out.println("Pues ahora por gracioso ya no juegas");
                                    System.exit(0);
                                }
                                else if (ppt == pptj) {
                                    System.out.println("Empate, no has ganado nada");
                                    System.out.println("=========================================================");
                                }
                                else if (ppt == 1 && pptj == 2) {
                                    System.out.println("HAS GANADO 3 MONEDAS Y 2 DE FELICIDAD");
                                    System.out.println("=========================================================");
                                    dinero = dinero + 3;
                                    felicidad = felicidad +2;
                                }
                                else if (ppt == 2 && pptj == 3) {
                                    System.out.println("HAS GANADO 3 MONEDAS Y 2 DE FELICIDAD");
                                    System.out.println("=========================================================");
                                    dinero = dinero + 3;
                                    felicidad = felicidad +2;
                                }
                                else if (ppt == 3 && pptj == 1) {
                                    System.out.println("HAS GANADO 3 MONEDAS Y 2 DE FELICIDAD");
                                    System.out.println("=========================================================");
                                    dinero = dinero + 3;
                                    felicidad = felicidad +2;
                                }
                                else {
                                    System.out.println("Has perdido....");
                                    System.out.println("=========================================================");
                                }
                                break;
                            case 2:
                                System.out.println("Quien se aproxime mas al numero aleatirio gana (0-100).\nSi ganas duplicas tu dinero, pero si pierdes te quedas sin nada.");
                                System.out.println("¿Que numero eliges?");
                                System.out.println("=========================================================");
                                int nj = sc.nextInt();
                                int n1 = ThreadLocalRandom.current().nextInt(1, 101);
                                System.out.println("Has elegido:"+nj+"\nLa mascota ha elegido:"+n1);
                                int n2 = ThreadLocalRandom.current().nextInt(1,101);
                                System.out.println("LA MAQUINA HA ELEGIDO: "+n2);
                                int difj = (n2 - nj)*(n2 - nj);
                                int dif1 = (n2 - n1)*(n2 - n1);
                                if (dif1 > difj){
                                    System.out.println("HAS GANADOOOOOOOOO\nSE TE ACABA DE DUPLICAR EL DINEROOO");
                                    System.out.println("=========================================================");
                                    dinero = dinero*2;
                                }
                                else {
                                    System.out.println("Has perdido, acabas de perder todo tu dinero fracasado");
                                    System.out.println("=========================================================");
                                    dinero = 0;
                                }
                                break;
                            default:
                                System.out.println("Sales");
                                break;
                        }
                        break;
                    case 3:
                        System.out.println("La mascota se va a dormir y gana 2 de energia y pierde 1 de felicidad y le entra más hambre");
                        System.out.println("=========================================================");
                        energia = energia + 2;
                        felicidad = felicidad -1;
                        hambre = hambre -1;
                        break;
                    case 4:
                        System.out.println("¿Que quieres comprar?\n1.Comida 2$ \n2.🤤 1$ \n3.Una birra 5$\n4.Salir\nNota: Si estas embarazado/a tienes que pagar 2$ extra porque a la tienda no le mola la sobrepoblacion o algo asi.");
                        System.out.println("=========================================================");
                        int op6 = sc.nextByte();
                        if (embarazado == false){
                            if (op6 == 1 && dinero >= 2){
                                System.out.println("Has comprado comida por 2$");
                                dinero = dinero - 2;
                                comida1 = comida1 + 1;
                                System.out.println("=========================================================");
                            }
                            else if (op6 == 2 && dinero >= 1){
                                System.out.println("Has comprado 🤤 por 1$");
                                dinero = dinero -1;
                                comida2 = comida2 +1;
                                System.out.println("=========================================================");
                            }
                            else if (op6 == 3 && dinero >=5){
                                System.out.println("Has comprado una birra por 5$");
                                dinero = dinero -5;
                                comida3 = comida3 +1;
                                System.out.println("=========================================================");
                            }
                            else {
                                System.out.println("NO PUEDES COMPRAR");
                                System.out.println("=========================================================");
                            }
                        }
                        else {
                            if (op6 == 1 && dinero >= 4){
                                System.out.println("Has comprado comida por 2$");
                                dinero = dinero - 4;
                                comida1 = comida1 + 1;
                                System.out.println("=========================================================");
                            }
                            else if (op6 == 2 && dinero >= 3){
                                System.out.println("Has comprado 🤤 por 1$");
                                dinero = dinero -3;
                                comida2 = comida2 +1;
                                System.out.println("=========================================================");
                            }
                            else if (op6 == 3 && dinero >=7){
                                System.out.println("Has comprado una birra por 5$");
                                dinero = dinero -7;
                                comida3 = comida3 +1;
                                System.out.println("=========================================================");
                            }
                            else {
                                System.out.println("NO PUEDES COMPRAR");
                                System.out.println("=========================================================");
                            }
                        }
                        break;
                }
            }
            else {
                System.out.println("Has perdido, tu mascota virtual se ha muerto");
                System.out.println("Que quieres hacer?");
                System.out.println("1.Volver a empezar\n2.Salir");
                int opfin = sc.nextByte();

                switch (opfin){
                    case 1:
                        juego = 2;
                        comida1 = 1;
                        comida2 = 1;
                        comida3 = 1;
                        energia = 10;
                        hambre = 10;
                        felicidad = 10;
                        dinero = 0;
                        masc = "";
                        nom = "";
                        embarazado = false;
                        break;
                    case 2:
                        juego=4;
                }
            }
        }
        while (juego == 4){
            System.exit(0);
        }
    }
}
