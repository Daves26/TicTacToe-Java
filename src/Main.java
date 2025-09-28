import java.util.Scanner;

public class Main{
    public static void main(String[] args){
        boolean noWinner = true;
        String currentPlayer = "1 (X)";
        char[] table = {'1', '2', '3', '4', '5', '6' ,'7' ,'8' ,'9'};
        while(noWinner){
            int selectedPosition = -1;
            while(true){
                Scanner scanner = new Scanner(System.in);
                System.out.println("Player " + currentPlayer + " What's your move?");
                selectedPosition = scanner.nextInt() - 1;

                if (table[selectedPosition] != 'X' && table[selectedPosition] != 'o'){
                    break;
                }

                System.out.println("That position is already occupied! Select a different one");
            }

            if(currentPlayer.equals("1 (X)")){
                table[selectedPosition] = 'X';
                currentPlayer = "2 (o)";
            } else {
                table[selectedPosition] = 'o';
                currentPlayer = "1 (X)";
            }

            System.out.println(
                    table[0]+"|"+table[1]+"|"+table[2]
                    +"\n-+-+-\n"
                    +table[3]+"|"+table[4]+"|"+table[5]
                    +"\n-+-+-\n"
                    +table[6]+"|"+table[7]+"|"+table[8]
            );

            if (checkWinner(table)){
                noWinner = false;
                System.out.println("We have a winner!");
                return;
            }
        }
    }

    public static boolean checkWinner(char[] table){
        if ((table[0] == table[1]) && (table[1] == table[2])){
            return true;
        } else if ((table[3] == table[4]) && (table[4] == table[5])){
            return true;
        } else if ((table[6] == table[7]) && (table[7] == table[8])){
            return true;
        } else if ((table[0] == table[3]) && (table[3] == table[6])){
            return true;
        } else if ((table[1] == table[4]) && (table[4] == table[7])){
            return true;
        } else if ((table[2] == table[5]) && (table[5] == table[8])){
            return true;
        } else if ((table[0] == table[4]) && (table[4] == table[8])){
            return true;
        } else if ((table[2] == table[4]) && (table[4] == table[6])){
            return true;
        } else {
            return false;
        }
    }
}