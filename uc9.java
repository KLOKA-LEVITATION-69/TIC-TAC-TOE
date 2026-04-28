boolean checkWin(char sym) {

   
    for (int i = 0; i < 3; i++) {
        if (board[i][0] == sym &&
            board[i][1] == sym &&
            board[i][2] == sym) {
            return true;
        }
    }

    
    for (int i = 0; i < 3; i++) {
        if (board[0][i] == sym &&
            board[1][i] == sym &&
            board[2][i] == sym) {
            return true;
        }
    }

   
    if (board[0][0] == sym &&
        board[1][1] == sym &&
        board[2][2] == sym) {
        return true;
    }

    if (board[0][2] == sym &&
        board[1][1] == sym &&
        board[2][0] == sym) {
        return true;
    }

    return false;
}