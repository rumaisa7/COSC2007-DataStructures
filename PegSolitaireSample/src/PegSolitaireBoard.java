//*************************************************************************
//***You must use all the given methods without changing their signature.** 
//***However, you may add new methods using the given ones if necessary.***
//*************************************************************************
public class PegSolitaireBoard {

    protected char [][] pegBoard;

    private static final int UP = 1;
    private static final int DOWN = 2;
    private static final int LEFT = 3;
    private static final int RIGHT = 4;

    // Initializes the classic cross board:
    // blank corners (' '), pegs ('X') everywhere except center ('O').
    public PegSolitaireBoard() {
        pegBoard = new char[7][7];
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if ((i < 2 && j < 2) || (i < 2 && j > 4) ||
                    (i > 4 && j < 2) || (i > 4 && j > 4)) {
                    pegBoard[i][j] = ' ';
                } else if (i == 3 && j == 3) {
                    pegBoard[i][j] = 'O';      // center empty
                } else {
                    pegBoard[i][j] = 'X';      // peg
                }
            }
        }
    }

    // Performs a jump from (x,y) in 'direction' if legal; returns true on success.
    private boolean moveForward(int x, int y, int direction) {
        int newX = getNewX(x, direction);
        int newY = getNewY(y, direction);

        if (!isBoardCell(x, y) || pegBoard[x][y] != 'X') {
			return false;
		}
        if (!checkMove(x, y, newX, newY)) {
			return false;
		}

        int midX = (x + newX) / 2;
        int midY = (y + newY) / 2;

        pegBoard[x][y] = 'O';
        pegBoard[midX][midY] = 'O';
        pegBoard[newX][newY] = 'X';
        return true;
    }

    // Backtracks the exact jump made from (x,y) in 'direction'.
    private void moveBackward(int x, int y, int direction) {
        int newX = getNewX(x, direction);
        int newY = getNewY(y, direction);
        int midX = (x + newX) / 2;
        int midY = (y + newY) / 2;

        pegBoard[newX][newY] = 'O';
        pegBoard[midX][midY] = 'X';
        pegBoard[x][y] = 'X';
    }

    // Adds a peg (helper).
    private void addPeg(int x, int y) {
        if (isBoardCell(x, y)) {
			pegBoard[x][y] = 'X';
		}
    }

    // Removes a peg (helper).
    private void removePeg(int x, int y) {
        if (isBoardCell(x, y)) {
			pegBoard[x][y] = 'O';
		}
    }

    // Validates that (x,y) -> (newX,newY) is a legal jump.
    private boolean checkMove(int x, int y, int newX, int newY) {
        if (!isBoardCell(x, y) || !isBoardCell(newX, newY)) {
			return false;
		}
        if (pegBoard[x][y] != 'X')
		 {
			return false;       // must have a peg to move
		}
        if (pegBoard[newX][newY] != 'O')
		 {
			return false; // landing spot must be empty
		}
        int midX = (x + newX) / 2;
        int midY = (y + newY) / 2;
        if (!isBoardCell(midX, midY)) {
			return false;
		}
        return pegBoard[midX][midY] == 'X';            // jumped-over cell has a peg
    }

    // Computes landing row for a direction.
    private int getNewX(int x, int direction) {
        switch (direction) {
            case UP:    return x - 2;
            case DOWN:  return x + 2;
            case LEFT:  return x;
            case RIGHT: return x;
            default:    return x;
        }
    }

    // Computes landing column for a direction.
    private int getNewY(int y, int direction) {
        switch (direction) {
            case UP:    return y;
            case DOWN:  return y;
            case LEFT:  return y - 2;
            case RIGHT: return y + 2;
            default:    return y;
        }
    }

    // True if (i,j) is inside the playable cross (not a blank corner).
    private boolean isBoardCell(int i, int j) {
        return i >= 0 && i < 7 && j >= 0 && j < 7 && pegBoard[i][j] != ' ';
    }

    // Count remaining pegs.
    private int countPegs() {
        int c = 0;
        for (int i = 0; i < 7; i++) {
			for (int j = 0; j < 7; j++) {
				if (pegBoard[i][j] == 'X') {
					c++;
				}
			}
		}
        return c;
    }

    // Prints the board state.
    private void print() {
        for (int i = 0; i < 7; i++) {
            StringBuilder sb = new StringBuilder();
            for (int j = 0; j < 7; j++) {
                sb.append(pegBoard[i][j]).append(' ');
            }
            System.out.println(sb.toString().trim());
        }
        System.out.println();
    }

    // Recursive DFS with backtracking. Find a 31-move solution with final center peg.
    public boolean findSolution(int move) {
        // Base case: after 31 moves, exactly one peg (the center) must remain.
        if (move > 31) {
            return (pegBoard[3][3] == 'X' && countPegs() == 1);
        }

        // Try every peg and each of 4 directions.
        for (int i = 0; i < 7; i++) {
            for (int j = 0; j < 7; j++) {
                if (pegBoard[i][j] != 'X') {
					continue;
				}
                for (int dir = 1; dir <= 4; dir++) {
                    if (moveForward(i, j, dir)) {
                        System.out.println("Move " + move + " (dir " + dir + ")");
                        print();

                        if (findSolution(move + 1))
						 {
							return true; // found full path
						}

                        // backtrack and try next option
                        moveBackward(i, j, dir);
                    }
                }
            }
        }
        return false; // no solution along any branch from this state
    }
}
