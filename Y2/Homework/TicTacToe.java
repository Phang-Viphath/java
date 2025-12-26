import java.util.Scanner;

public class TicTacToe {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        char[][] tic = {{'_', '_', '_'}, 
                        {'_', '_', '_'},
                        {'_', '_', '_'}};
        char chess = 'X';
        String start = "Yes";
        String green = "\033[32m";
        System.out.println(green);

        do {
            System.out.println("\033[H\033[2J");
            System.out.println("======= tic tac toe =======");
            System.out.println("|-------------------------|");
            System.out.println("|          Play " + chess + "         |");
            System.out.println("|-------------------------|");
            for (int i = 0; i < 3; i++) {
                System.out.print("|      | ");
                for (int j = 0; j < 3; j++) {
                    System.out.print(tic[i][j] + " | ");
                }
                System.out.print("     |");
                System.out.println("\n|-------------------------|");
            }  
            System.out.println("===========================");
            int r, c;
            System.out.print("  Enter row (0 - 1 - 2): ");
            r = scanner.nextInt();
            System.out.print("  Enter col (0 - 1 - 2): ");
            c = scanner.nextInt();
            tic[r][c] = chess;

            if (r >= 0 && r < 3 && c >= 0 && c < 3) {
                boolean check = false;
                for (int i = 0; i < 3; i++) {
                    if ((tic[i][0] == chess && tic[i][1] == chess && tic[i][2] == chess) ||
                        (tic[0][i] == chess && tic[1][i] == chess && tic[2][i] == chess)) {
                        check = true; 
                    }
                }
                if ((tic[0][0] == chess && tic[1][1] == chess && tic[2][2] == chess) ||
                    (tic[0][2] == chess && tic[1][1] == chess && tic[2][0] == chess)) {
                    check = true;
                }
                if (check) {
                    System.out.println("\033[H\033[2J");
                    System.out.println("======= tic tac toe =======");
                    System.out.println("|-------------------------|");
                    System.out.println("|       Play " + chess + " win!       |");
                    System.out.println("|-------------------------|");
                    for (int i = 0; i < 3; i++) {
                        System.out.print("|      | ");
                        for (int j = 0; j < 3; j++) {
                            System.out.print(tic[i][j] + " | ");
                        }
                        System.out.print("     |");
                        System.out.println("\n|-------------------------|");
                    }
                    System.out.println("===========================");
                    System.out.println("+------------+------------+");
                    System.out.println("|      Start & No         |");
                    System.out.println("+------------+------------+");
                    System.out.print("|     Enter choice : ");
                    start = scanner.next();
                    System.out.println("+------------+------------+");

                    for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                            tic[i][j] = '_';
                        }
                    }
                }

                boolean check_Equal = true;
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        if (tic[i][j] == '_') {
                            check_Equal = false;
                        }
                    }
                }
                if (check_Equal) {
                    System.out.println("\033[H\033[2J");
                    System.out.println("======= tic tac toe =======");
                    System.out.println("|-------------------------|");
                    System.out.println("|       X & O Equal!      |");
                    System.out.println("|-------------------------|");
                    for (int i = 0; i < 3; i++) {
                        System.out.print("|      | ");
                        for (int j = 0; j < 3; j++) {
                            System.out.print(tic[i][j] + " | ");
                        }
                        System.out.print("     |");
                        System.out.println("\n|-------------------------|");
                    }
                    System.out.println("===========================");
                    System.out.println("+------------+------------+");
                    System.out.println("|      Start & No         |");
                    System.out.println("+------------+------------+");
                    System.out.print("|     Enter choice : ");
                    start = scanner.next();
                    System.out.println("+------------+------------+");

                    for (int i = 0; i < 3; i++) {
                        for (int j = 0; j < 3; j++) {
                            tic[i][j] = '_';
                        }
                    }
                }

                chess = (chess == 'X') ? 'O' : 'X';
            } else {
                System.out.println("+------------------------+");
                System.out.println("|        Try again       |");
                System.out.println("+------------------------+");
            }
        } while (!start.equalsIgnoreCase("No"));
        scanner.close();
    }
}
