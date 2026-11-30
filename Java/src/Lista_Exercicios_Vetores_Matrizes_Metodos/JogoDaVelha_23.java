/* 23. Jogo da velha
* Dois jogadores (X e O) se alternam digitando linha e coluna (1 a 3) em uma matriz 3×3 de
* char. Não aceite posição ocupada ou fora do tabuleiro. O jogo termina com vitória (linha,
* coluna ou diagonal) ou empate.
*    1   2   3
* 1  O | O | X
*   ---+---+--
* 2    | X |
*   ---+---+--
* 3    |   |
* Jogador X - linha e coluna (1 a 3): 3 1
* ...
* Jogador X venceu!
*/
package Lista_Exercicios_Vetores_Matrizes_Metodos;
import java.util.Scanner;
public class JogoDaVelha_23 {
    static boolean fimPartida = false;
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        //char[][] tabuleiro = { { '-', '-', '-' }, { '-', '-', '-' }, { '-', '-', '-' } };
        char[][] tabuleiro = { { 'X', 'O', '-' }, { '-', 'X', 'O' }, { '-', 'X', 'O' } };
        String[][] jogador = { { "RAFAEL", "X" }, { "CARINA", "O" } };

        inputJogador(scan, jogador);
        
        while (!fimPartida) {
            menu();
            renderizarTabuleiro(tabuleiro);
            jogada(tabuleiro, jogador, scan);
        }
    }

    public static boolean empateJogo(char[][] tabuleiro){
        byte cont = 0;
        for (int i = 0; i < tabuleiro.length; i++) {
            for (int j = 0; j < tabuleiro[0].length; j++) {
                if(tabuleiro[i][j] == '-'){
                    cont++;
                }
            }
        }

        if (cont > 0) {
            return false;
        }else{
            System.out.print("   >> O jogo empatou <<\n");
            return true;
        }
    }

    public static boolean regrasJogo(char[][] tabuleiro, String[][] jogador, int i){
        String jogadorNome = "";
        char letraJogador = '-';
        if(i == 0){
            letraJogador = jogador[0][1].charAt(0);
            jogadorNome = String.format("\n>> Jogador %s venceu ", jogador[0][0]);
        }else{
            letraJogador = jogador[1][1].charAt(0);
            jogadorNome = String.format("\n>> Jogador %s venceu ", jogador[1][0]);
        }
        
        // Linha 1 na horizontal
        if(letraJogador == tabuleiro[0][0] & letraJogador == tabuleiro[0][1] && letraJogador == tabuleiro[0][2]){
            System.out.println(jogadorNome + "- Linha 1 Horizontal <<");
            return true;

        // Linha 2 na horizontal
        }else if(letraJogador == tabuleiro[1][0] & letraJogador == tabuleiro[1][1] && letraJogador == tabuleiro[1][2]){
            System.out.println(jogadorNome + "- Linha 2 Horizontal <<");
            return true;

        // Linha 3 na horizontal
        }else if(letraJogador == tabuleiro[2][0] & letraJogador == tabuleiro[2][1] && letraJogador == tabuleiro[2][2]){
            System.out.println(jogadorNome + "- Linha 3 Horizontal <<");
            return true;

        // Coluna 1 na vertical
        }else if(letraJogador == tabuleiro[0][0] & letraJogador == tabuleiro[1][0] && letraJogador == tabuleiro[2][0]){
            System.out.println(jogadorNome + "- Coluna 1 Vertical <<");
            return true;

        // Coluna 2 na vertical
        }else if(letraJogador == tabuleiro[0][1] & letraJogador == tabuleiro[1][1] && letraJogador == tabuleiro[2][1]){
            System.out.println(jogadorNome + "- Coluna 2 Vertical <<");
            return true;

        // Coluna 3 na vertical
        }else if(letraJogador == tabuleiro[0][2] & letraJogador == tabuleiro[1][2] && letraJogador == tabuleiro[2][2]){
            System.out.println(jogadorNome + "- Coluna 3 Vertical <<");
            return true;

        // Diagonal
        }else if(letraJogador == tabuleiro[0][0] & letraJogador == tabuleiro[1][1] && letraJogador == tabuleiro[2][2]){
            System.out.println(jogadorNome + "- Diagonal <<");
            return true;
        
        // Diagonal invertida
        }else if(letraJogador == tabuleiro[0][2] & letraJogador == tabuleiro[1][1] && letraJogador == tabuleiro[2][0]){
            System.out.println(jogadorNome + "- Diagonal Invertida <<");
            return true;
        }else{
            return false;
        }
    }

    public static void jogada(char[][] tabuleiro, String[][] jogador, Scanner scan) {
        int linha = 0, coluna = 0;
        boolean jogadaValida = true;

        System.out.println();
        for (int i = 0; i < 2; i++) { //Laço que controla a jogada dos 2 jogadores apenas 1 vez.

            while (jogadaValida) { //Laço que controla a repetição da partida caso o jogado escolha uma posição já ocupada.
                System.out.printf(" %s, digite a Linha (1 a 3): ", jogador[i][0]);
                linha = scan.nextInt();
                while (linha < 1 || linha > 3) {
                    System.out.printf(" Linha %d inválida. Digite novamente: ", linha);
                    linha = scan.nextInt();
                }

                System.out.printf(" %s, digite a Coluna (1 a 3): ", jogador[i][0]);
                coluna = scan.nextInt();
                while (coluna < 1 || coluna > 3) {
                    System.out.printf(" Coluna %d inválida. Digite novamente: ", coluna);
                    coluna = scan.nextInt();
                }

                if (tabuleiro[linha-1][coluna-1] == '-') {
                    tabuleiro[linha - 1][coluna - 1] = jogador[i][1].charAt(0); // Escreve no tabuleiro.
                    jogadaValida = false; // Sai do laço While

                    //↓ Renderiza o tabuleiro de novo para o próximo jogador visualizar apenas na primeira passada.
                    if(i == 0){
                        menu();
                        renderizarTabuleiro(tabuleiro);
                        System.out.println();
                    }
                    
                } else {
                    System.out.printf("\nPosição já está ocupada, tente de novo jogador %s! ", jogador[i][0]);
                    pausa();
                }
            }

            jogadaValida = true; //Volta a validar a jogada para o proximo jogador.

            if(regrasJogo(tabuleiro, jogador, i)){ //Aqui renderiza novamente a Interfaca Gráfica caso o segundo jogador ganhe.
                menu();
                renderizarTabuleiro(tabuleiro);
            }

            fimPartida = regrasJogo(tabuleiro, jogador, i); //Muda a variável global para não ocntinuar no while. 
            
            if(!fimPartida) fimPartida = empateJogo(tabuleiro); //Aqui evita de imprimir quem ganhou e que empatou e também imprimi que foi empate caso o jogo não tenha sido ganho por algum jogador.

            if(fimPartida){ // Encerra esse for para não continuar para o próximo jogador.
                break;
            }
        }
    }

    public static void renderizarTabuleiro(char[][] tabuleiro) {
        System.out.println("\n|=========================|");
        for (int i = 0; i < tabuleiro.length; i++) {
            System.out.print("\t");
            for (int j = 0; j < tabuleiro[0].length; j++) {

                System.out.printf(" %c ", tabuleiro[i][j]);
                if (j < tabuleiro[0].length - 1) {
                    System.out.print("|");
                }
            }
            if (i < tabuleiro.length - 1) {
                System.out.print("\n\t-----------\n");
            }
        }
        System.out.println();
        System.out.print("|=========================|");
    }

    public static void inputJogador(Scanner scan, String[][] jogador) {
        System.out.print("Digite o nome do 1º jogador: ");
        jogador[0][0] = scan.nextLine();
        System.out.print("Digite o nome do 2º jogador: ");
        jogador[1][0] = scan.nextLine();
    }

    public static void menu() {
        System.out.println("\n- - J o g o   d a   V e l h a - -");
    }

    public static void pausa() {
        System.out.print("Enter para continuar...");

        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println();
    }
}
