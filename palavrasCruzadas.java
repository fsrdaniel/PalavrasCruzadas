package caçaPalavra2;
import java.util.Scanner;
public class palavrasCruzadas {
	
	static char[][] grade = new char [20][20];
    static boolean[] respondido;
    static Scanner sc = new Scanner(System.in);
	

	static void introducao (int fase) {
	
	System.out.println(" - ========================== - ");
	System.out.println(" Bem-Vindo Ao Caça Palavras ");
	System.out.println(" - ========================== - ");
	System.out.println("Rodada:" + fase);
	System.out.println("Encontre todas as palavras escondidas: ");
	}
	
	public static void main(String[] args) {
		int rodadasTotal = 3;
		for (int rodadaAtual = 1; rodadaAtual <= rodadasTotal; rodadaAtual++) {
				jogarFase(rodadaAtual);
		}
			System.out.println("Parabéns! Você completou o Jogo.");
			System.out.println(" ");
			System.out.println("Fim.");
	}
	
	static void jogarFase(int fase) {        
		inicializarGrade();
		String[] dicas;
		String[] respostas;
		int[] linhas;
		int[] colunas;
		boolean[] vertical;
		switch (fase) {
			case 1:
				dicas = new String [] {
					 "1. Qual tipo de pessoa que frequenta escola ou universidade? (9 Letras)",
	                 "2. Estilo de Animação famosa no Japão, que acabou fazendo muito sucesso no Brasil no final dos anos 90 e começo dos anos 2000. (6 letras)",
	                 "3. País famoso por seus pratos com massa e geralmente estereotipado como gângsters no cinema americano. (6 letras)",
	                 "4. Quando uma roupa não é passada a ferro, geralmente, ela fica? (8 letras)",
	                 "5. Palavra que utilizamos para expressar gratidão ou reconhecimento por uma ação ou favor recebido. (8 Letras)"
				};
				respostas = new String [] {"ESTUDANTE", "ANIMES", "ITALIA", "AMASSADA", "OBRIGADO"};
				linhas = new int[]{2, 5, 1, 2, 9};
                colunas = new int[]{2, 2, 4, 7, 2};
                vertical = new boolean[]{false, false, true, true, false};
                break;
             
			case 2:
				dicas = new String [] {
						"1. Qual é o maior planeta do sistema solar? (7 Letras)",
	                    "2. Qual é a cor do ícone do programa Skype? (4 Letras)",
	                    "3. Profissional que salva vidas. (6 Letras)",
	                    "4. Combustível fóssil preto descoberto através da mineração. (8 Letras)",
	                    "5. Metal dourado precioso e muito valioso. (4 Letras)",
	                    "6. Liquido que compoe de 60% a 70% do corpo humano.(4 Letras)"
				};
				respostas = new String[]{"JUPITER", "AZUL", "MEDICO", "PETROLEO", "OURO", "AGUA"};
                linhas = new int[]{5, 8, 9, 3, 3, 3};
                colunas = new int[]{2, 3, 5, 6, 8, 3};
                vertical = new boolean[]{false, false, false, true, true, true};
                break;
                
			case 3:
                dicas = new String[]{
                    "1. O sistema de comunicação Morse é transmitido através de? (7 Letras)",
                    "2. Área da ciencia que estuda o comportamento e trata a subconsciência da mente humana. (10 Letras) ",
                    "3. Qual é o órgão mais importante para o funcionamento do corpo humano? (7 Letras)",
                    "4. País de origem do famoso ex-jogador Zidane.(6 Letras)",
                    "5. contrario de mãe. (3 Letras)",
                    "6. Processo de adquirir conhecimento. (11 Letras)",
                    "7. Estudo ou matéria relacionada ao estudo de maquinas e dados no mundo tecnológico. (12 Letras)" 
                };
                respostas = new String[]{"CODIGOS", "PSICOLOGIA", "CEREBRO", "FRANCA", "PAI", "APRENDIZADO", "INFORMATICA"};
                linhas = new int[]{1, 0, 5, 4, 8, 9, 6};
                colunas = new int[]{8, 14, 5, 10, 12, 2, 0};
                vertical = new boolean[]{false, true, false, true, false, false, false};
                break;
                
			default:
                return;
		}
		respondido = new boolean[respostas.length];
		introducao(fase);
		int acertos = 0;

		while (acertos < respostas.length) {
			mostrarDicas(dicas);
			exibirGrade();
			System.out.print("Digite sua resposta: ");
			String entrada = sc.nextLine().toUpperCase();
			boolean acertou = false;

			for (int i = 0; i < respostas.length; i++) {
				if (respondido[i] == false && entrada.equals(respostas[i])) {   			
					inserirPalavra(respostas[i], linhas[i], colunas[i], vertical[i]);
					respondido[i] = true;
					acertos = acertos + 1;
					acertou = true;
					System.out.println("Você acertou!\n");
				} 	
			} 

			if (acertou == false) {
			    if (entrada.matches("\\d+")) {
			        System.out.println("Números não fazem parte do sistema, APENAS CARACTERES!");
			    } else if (entrada.matches("\\s+")) {
			        System.out.println("Caractere inválido!");
			    } else {
			        System.out.println("Resposta errada ou já respondida. Tente novamente.\n");
			    }
			}
		}	
	}
	static void inicializarGrade() {
		for (int i = 0; i < grade.length; i++) {
			for (int j = 0; j < grade[i].length; j++) {
				grade[i][j] = '-';
			}
		}
	}

	static void exibirGrade() {
		System.out.println("Grade:");
		for (int i = 0; i < grade.length; i++) {
			for (int j = 0; j < grade[i].length; j++) {
				System.out.print(grade[i][j] + "-");
			}
			System.out.println();
		}
	}

	static void mostrarDicas(String[] dicas) {
		System.out.println("\nDicas:");
		for (int i = 0; i < dicas.length; i++) {
			System.out.println(dicas[i]);
		}
	}

	static void inserirPalavra(String palavra, int linha, int coluna, boolean vertical) {
		for (int i = 0; i < palavra.length(); i++) {
			if (vertical == true) {
				if (linha + i < grade.length) {
					grade[linha + i][coluna] = palavra.charAt(i);
				}
			} else {
				if (coluna + i < grade[0].length) {
					grade[linha][coluna + i] = palavra.charAt(i);
				}
			}
		}
	}

}


