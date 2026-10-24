package tictactoe;

import java.util.Scanner;

public class TicTacToeGame {
	
	public static void main(String[] args) {
		
		System.out.println("Let's Start Our Game");
		
		// Creating Our Board
		char[][] board = new char[3][3];
		
		// Initializing Empty values in our Board
		for(int row = 0 ; row < board.length ; row++) {
			for(int col = 0 ; col < board[row].length ; col++) {
				board[row][col] = ' ';
			}
		}
		
		// Initializing our players 
		char player = 'X';
		boolean gameOver = false;
		Scanner sc = new Scanner(System.in);
		
		// Run Till Any one of the Player Wins the Game
		while(!gameOver) {
			printBoard(board);
			
			// Taking the input from our user
			System.out.println("Player " + player + " Enter to Play: ");
			int row = sc.nextInt();
			int col = sc.nextInt();
			
			// check if the block player has chosen is empty empty then place the tag
			if(board[row][col] == ' ') {
				board[row][col] = player;
				
				// check whether any player is winner or not
				gameOver = won(board,player);
				
				// if player won end game else continue by changing player
				if(gameOver) {
					System.out.println("*****Player " + player + " has won the Game ********");
				}else {
//					player = (player == 'X') ? 'O' : 'X';
					
//					  Above statement means
					  if(player == 'X'){
					  		player = 'O';
					  }else{
					  		player = 'X';
					  }
					 
				}
//				printBoard(board);
			}else {
				System.out.println("Enter the Valid Value");
			}
			
		}
	}
	
	public static void printBoard(char[][] board) {
		for(int row = 0 ; row < board.length ; row++) {
			for(int col = 0 ; col < board[row].length ; col++) {
				System.out.print(board[row][col] + " | ");
			}
			System.out.println();
		}
	}
	
	public static boolean won(char[][] board , char player) {
		// check for row
		for(int row = 0 ; row < board.length ; row++) {
			if(board[row][0] == player && board[row][1] == player && board[row][2] == player) {
				return true;
			}
		}
		
		// check for column
		for(int col = 0 ; col < board.length ; col++) {
			if(board[0][col] == player && board[1][col] == player && board[2][col] == player ) {
				return true;
			}
		}
		
		// Checking for Both Diagonal
		if(board[0][0] == player && board[1][1] == player && board[2][2] == player) {
			return true;
		}
		
		if(board[2][0] == player && board[1][1] == player && board[0][2] == player) {
			return true;
		}
		
		return false;
	}
}
